import tensorflow as tf
import numpy as np
import json

from tensorflow.keras.preprocessing.text import Tokenizer
from tensorflow.keras.preprocessing.sequence import pad_sequences
import tensorflow as tf
from tensorflow.keras.layers import TextVectorization
from tensorflow.keras import Sequential
from tensorflow.keras.layers import Embedding, GlobalAveragePooling1D, Dense
# --------------------------------------------------
# Training Data
# --------------------------------------------------

texts = [
    "show my orders",
    "track package",
    "open wallet",
    "show order history",
    "where is my package",
    "check shipment",
    "wallet balance",
    "open payment wallet"
]

# 0 = Orders
# 1 = Tracking
# 2 = Wallet

labels = [
    0,
    1,
    2,
    0,
    1,
    1,
    2,
    2
]

# --------------------------------------------------
# Tokenizer
# --------------------------------------------------

MAX_WORDS = 1000
MAX_LEN = 20

tokenizer = Tokenizer(
    num_words=MAX_WORDS,
    oov_token="<OOV>"
)

tokenizer.fit_on_texts(texts)

sequences = tokenizer.texts_to_sequences(texts)

X = pad_sequences(
    sequences,
    maxlen=MAX_LEN,
    padding="post",
    truncating="post"
)

y = np.array(labels)

print("Vocabulary:")
print(tokenizer.word_index)

# --------------------------------------------------
# Model
# --------------------------------------------------

model = tf.keras.Sequential([
    tf.keras.layers.Input(shape=(MAX_LEN,), dtype=tf.int32),

    tf.keras.layers.Embedding(
        input_dim=MAX_WORDS,
        output_dim=16
    ),

    tf.keras.layers.GlobalAveragePooling1D(),

    tf.keras.layers.Dense(
        16,
        activation="relu"
    ),

    tf.keras.layers.Dense(
        3,
        activation="softmax"
    )
])

model.compile(
    optimizer="adam",
    loss="sparse_categorical_crossentropy",
    metrics=["accuracy"]
)

model.summary()

# --------------------------------------------------
# Train
# --------------------------------------------------

model.fit(
    X,
    y,
    epochs=100,
    verbose=1
)

# --------------------------------------------------
# Test Prediction
# --------------------------------------------------

test_text = "wallet"

test_sequence = tokenizer.texts_to_sequences([test_text])

test_input = pad_sequences(
    test_sequence,
    maxlen=MAX_LEN,
    padding="post"
)

prediction = model.predict(test_input)

print("\nPrediction:")
print(prediction)

print("\nPredicted Label:")
print(np.argmax(prediction))

# --------------------------------------------------
# Save Vocabulary
# --------------------------------------------------

with open("vocab.json", "w") as f:
    json.dump(tokenizer.word_index, f, indent=2)

print("\nSaved vocab.json")

# --------------------------------------------------
# Save Label Mapping
# --------------------------------------------------

label_map = {
    "0": "ORDERS",
    "1": "TRACKING",
    "2": "WALLET"
}

with open("labels.json", "w") as f:
    json.dump(label_map, f, indent=2)

print("Saved labels.json")

# --------------------------------------------------
# Convert to TFLite
# --------------------------------------------------

converter = tf.lite.TFLiteConverter.from_keras_model(model)

tflite_model = converter.convert()

with open("intent_model.tflite", "wb") as f:
    f.write(tflite_model)

print("Saved intent_model.tflite")

# --------------------------------------------------
# Verify TFLite Model
# --------------------------------------------------

interpreter = tf.lite.Interpreter(
    model_path="intent_model.tflite"
)

interpreter.allocate_tensors()

print("\nInput Details:")
print(interpreter.get_input_details())

print("\nOutput Details:")
print(interpreter.get_output_details())
def main():
    print("Hello from ai-search!")


if __name__ == "__main__":
    main()
