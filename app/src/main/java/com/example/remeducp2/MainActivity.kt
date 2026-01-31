package com.example.remeducp2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.remeducp2.data.database.AppDatabase
import com.example.remeducp2.data.repository.LibraryRepository
import com.example.remeducp2.tampilan.CategoryScreen
import com.example.remeducp2.ui.theme.Remeducp2Theme
import com.example.remeducp2.viewmodel.LibraryViewModel
import com.example.remeducp2.viewmodel.LibraryViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            val database = AppDatabase.getDatabase(applicationContext)


            val repository = LibraryRepository(
                database.categoryDao(),
                database.auditLogDao()
            )


            val viewModel: LibraryViewModel = viewModel(
                factory = LibraryViewModelFactory(repository)
            )

            CategoryScreen(viewModel)

            Remeducp2Theme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    CategoryScreen(viewModel)
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Remeducp2Theme {
        Greeting("Android")
    }
}