package orlando.leyva.thecheezery_orlandoleyva.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import orlando.leyva.thecheezery_orlandoleyva.R
import orlando.leyva.thecheezery_orlandoleyva.domain.Product
import orlando.leyva.thecheezery_orlandoleyva.ui.theme.Pinky
import orlando.leyva.thecheezery_orlandoleyva.viewmodel.ProductViewModel

@Composable
fun AddProductScreen(innerPadding: PaddingValues, viewModel: ProductViewModel = viewModel()) {
    var name by remember { mutableStateOf("") }
    var priceField by remember { mutableStateOf("") }
    var image by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxWidth()
            .padding(innerPadding)
    ) {
        Text(
            text = "Add a new product",
            color = Pinky,
            fontSize = 30.sp,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(30.dp))
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text(text = "Name") }
        )
        OutlinedTextField(
            value = priceField,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            onValueChange = { priceField = it },
            label = { Text(text = "Price") },
            trailingIcon = {
                Image(
                    painter = painterResource(id = R.drawable.dolar),
                    contentDescription = "Dolar icon"
                )
            }
        )
        OutlinedTextField(
            value = image,
            onValueChange = { image = it },
            label = { Text(text = "Image") }
        )
        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text(text = "Description") }
        )
        Spacer(Modifier.height(15.dp))
        Button(onClick = {
            val product = Product(
                name = name,
                price = priceField.toFloatOrNull() ?: 0f,
                image = image,
                description = description
            )
            viewModel.saveProduct(product)
            // Optionally clear fields
            name = ""
            priceField = ""
            image = ""
            description = ""
        }) {
            Text("Save product")
        }
    }
}
