package com.kashyap.buildwithai

import android.os.Bundle
import android.view.inputmethod.EditorInfo
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private val aiSearchView by lazy { findViewById<EditText>(R.id.aiSearch) }
    private val aiSearchTextView by lazy { findViewById<TextView>(R.id.aiSearchResult) }
    private val predictor: IntentPredictor by lazy {
        IntentPredictor(modelRunner)
    }
    private val modelRunner: ModelRunner by lazy {
        ModelRunner(context = applicationContext)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        aiSearchView.setOnKeyListener { v, actionId, event ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                validateInput()
                return@setOnKeyListener true // Consume the event
            }
            false
        }
        findViewById<Button>(R.id.submitButton).setOnClickListener {
            validateInput()
        }
    }

    private fun validateInput() {
        val prompt = aiSearchView?.text.toString()
        val intent = predictor.predict(prompt)

        //aiSearchView.setText(intent.logString())
        aiSearchTextView.setText( intent.logString())
        FeatureRouter().open(intent)
    }

}