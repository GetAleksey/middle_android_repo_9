package ru.yandex.loginapp

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class LoginViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private lateinit var viewModel: LoginViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        viewModel = LoginViewModel()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `should set state to EmptyFieldsError when login with empty credentials`() = runTest {
        assertEquals(LoginScreenState.Default, viewModel.state.value)

        viewModel.login(email = "", password = "")

        assertEquals(LoginScreenState.EmptyFieldsError, viewModel.state.value)
    }

    @Test
    fun `should set state to EmailValidationError when login with invalid email`() = runTest {
        assertEquals(LoginScreenState.Default, viewModel.state.value)

        viewModel.login(email = "invalid", password = "password")

        assertEquals(LoginScreenState.EmailValidationError, viewModel.state.value)
    }

    @Test
    fun `should set state to Loading when login with valid credentials`() = runTest {
        assertEquals(LoginScreenState.Default, viewModel.state.value)

        viewModel.login(email = "valid@yandex.ru", password = "password")
        runCurrent()

        assertEquals(LoginScreenState.Loading, viewModel.state.value)
    }

    @Test
    fun `should set state to Success after successful login`() = runTest {
        assertEquals(LoginScreenState.Default, viewModel.state.value)

        viewModel.login(email = "valid@yandex.ru", password = "password")
        advanceUntilIdle()

        assertEquals(LoginScreenState.Success, viewModel.state.value)
    }
}