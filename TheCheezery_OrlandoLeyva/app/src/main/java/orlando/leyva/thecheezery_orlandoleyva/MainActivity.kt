package orlando.leyva.thecheezery_orlandoleyva

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import orlando.leyva.thecheezery_orlandoleyva.data.DatabaseHelper
import orlando.leyva.thecheezery_orlandoleyva.data.ProductDAO
import orlando.leyva.thecheezery_orlandoleyva.screens.AddProductScreen
import orlando.leyva.thecheezery_orlandoleyva.screens.ShowProducts
import orlando.leyva.thecheezery_orlandoleyva.screens.WelcomeScreen
import orlando.leyva.thecheezery_orlandoleyva.ui.theme.TheCheezery_OrlandoLeyvaTheme
import orlando.leyva.thecheezery_orlandoleyva.viewmodel.ProductViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Configurar la factory del ViewModel para inyectar dao y context
        val factory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                val dbHelper = DatabaseHelper(this@MainActivity)
                val dao = ProductDAO(dbHelper)
                return ProductViewModel(dao, this@MainActivity) as T
            }
        }

        enableEdgeToEdge()
        setContent {
            TheCheezery_OrlandoLeyvaTheme {
                AppNavigation(factory)
            }
        }
    }
}

@Composable
fun AppNavigation(factory: ViewModelProvider.Factory) {
    var currentScreen by remember { mutableStateOf("Welcome") }
    val productViewModel: ProductViewModel = viewModel(factory = factory)

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            if (currentScreen != "Welcome") {
                NavigationBar {
                    NavigationBarItem(
                        selected = currentScreen == "ShowProducts",
                        onClick = { currentScreen = "ShowProducts" },
                        icon = { Icon(Icons.Default.List, contentDescription = "Products") },
                        label = { Text("Products") }
                    )
                    NavigationBarItem(
                        selected = currentScreen == "AddProduct",
                        onClick = { currentScreen = "AddProduct" },
                        icon = { Icon(Icons.Default.Add, contentDescription = "Add Product") },
                        label = { Text("Add") }
                    )
                }
            }
        }
    ) { innerPadding ->
        when (currentScreen) {
            "Welcome" -> WelcomeScreen(innerPadding = innerPadding) {
                currentScreen = "ShowProducts"
            }
            "ShowProducts" -> ShowProducts(innerPadding = innerPadding, viewModel = productViewModel)
            "AddProduct" -> AddProductScreen(innerPadding = innerPadding, viewModel = productViewModel)
        }
    }
}