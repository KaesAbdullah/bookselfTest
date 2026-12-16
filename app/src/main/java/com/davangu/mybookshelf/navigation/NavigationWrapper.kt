package com.davangu.mybookshelf.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.davangu.mybookshelf.data.repository.LocalBooksRepository
import com.davangu.mybookshelf.domain.model.Book
import com.davangu.mybookshelf.navigation.Routes.*
import com.davangu.mybookshelf.screens.addedit.AddEditScreen
import com.davangu.mybookshelf.screens.addedit.AddEditViewModel
import com.davangu.mybookshelf.screens.home.HomeScreen
import com.davangu.mybookshelf.screens.home.HomeViewModel
import com.davangu.mybookshelf.screens.login.LoginScreen
import com.davangu.mybookshelf.screens.login.LoginViewModel

@Composable
fun NavigationWrapper() {
    //val backStack =  rememberNavBackStack(Login)
    val backStack =  rememberNavBackStack(Home("paco"))

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider =
            entryProvider {
                entry<Login> {
                    LoginScreen(
                        loginViewModel = LoginViewModel(),
                        goToHome = {
                            backStack.add(Home(user = it))
                        }
                    )
                }
                entry<Home> { key ->
                    HomeScreen(
                        name = key.user,
                        onBack = { backStack.removeAt(backStack.lastIndex) },
                        goToAddScreen = { backStack.add(AddEdit(Book())) },
                        goToEditScreen = { backStack.add(AddEdit()) },
                        homeViewModel = HomeViewModel(LocalBooksRepository())
                    )
                }
                entry<AddEdit> { key ->
                    AddEditScreen(AddEditViewModel(key.book))
                }
        }
    )
}



