# Android Testing Standards

## Purpose

Ensure all Android code is covered by maintainable and readable tests.

## Testing Stack

### Unit Testing

* JUnit5
* MockK
* Coroutines Test
* Truth Assertions

<!-- ### UI Testing

* Compose UI Test
* Espresso (Legacy Views) -->

### Coverage Targets

| Layer      | Coverage Target |
| ---------- | --------------- |
| ViewModel  | 90%+            |
| Use Cases  | 95%+            |
<!-- | Repository | 80%+            | -->
<!-- | UI         | Critical Flows  | -->

---

## Naming Convention

### Test Class

```kotlin
LoginViewModelTest
GetUserProfileUseCaseTest
UserRepositoryTest
```

### Test Method

Use:

```kotlin
fun `given valid credentials when login called then emit success state`()
```

Avoid:

```kotlin
fun testLogin()
```

---

## Test Structure

Use AAA Pattern

```kotlin
@Test
fun `given valid credentials when login called then emit success state`() = runTest {

    // Arrange
    every {
        loginRepository.login("admin", "password")
    } returns User("John")

    // Act
    viewModel.login("admin", "password")

    // Assert
    assertEquals(
        LoginUiState.Success,
        viewModel.uiState.value
    )
}
```

---

## MockK Rules

### Create Mocks

```kotlin
private val repository = mockk<LoginRepository>()
```

### Verify Calls

```kotlin
verify(exactly = 1) {
    repository.login(any(), any())
}
```

### Coroutine Functions

```kotlin
coEvery {
    repository.fetchUsers()
} returns users

coVerify {
    repository.fetchUsers()
}
```

Avoid:

```kotlin
every {
    suspendFunction()
}
```

---

## ViewModel Testing

Always test:

* Initial state
* Success state
* Loading state
* Error state

Example:

```kotlin
@Test
fun `given api success when fetchUsers called then update ui state`() = runTest {

    coEvery {
        repository.fetchUsers()
    } returns listOf(User("John"))

    viewModel.fetchUsers()

    assertTrue(
        viewModel.uiState.value is UserUiState.Success
    )
}
```

---

## Repository Testing

Mock remote and local sources.

Verify:

* Data mapping
* Cache handling
* Error handling

Example:

```kotlin
@Test
fun `given remote success when getUsers called then return mapped users`() = runTest {

    coEvery {
        api.getUsers()
    } returns apiUsers

    val result = repository.getUsers()

    assertEquals(3, result.size)
}
```

---

## Compose UI Testing

### Test Tags

Every interactive component must have a test tag.

```kotlin
Button(
    modifier = Modifier.testTag("login_button")
)
```

### Assertions

```kotlin
composeTestRule
    .onNodeWithTag("login_button")
    .assertIsDisplayed()
```

### Click Events

```kotlin
composeTestRule
    .onNodeWithTag("login_button")
    .performClick()
```

---

## Coroutine Testing

Always use:

```kotlin
@RunWith(AndroidJUnit4::class)
```

For unit tests:

```kotlin
runTest { }
```

Use:

```kotlin
StandardTestDispatcher()
```

Avoid:

```kotlin
runBlocking
Thread.sleep()
```

---

## Assertions

Preferred:

```kotlin
assertThat(result).isEqualTo(expected)
```

or

```kotlin
assertEquals(expected, actual)
```

Avoid:

```kotlin
println(result)
```

---

## Pull Request Checklist

* [ ] New feature has unit tests
* [ ] ViewModel tested
* [ ] Error scenarios tested
* [ ] UI interactions tested
* [ ] MockK used correctly
* [ ] No Thread.sleep()
* [ ] Test names follow Given-When-Then format
* [ ] Coverage maintained

```
```
