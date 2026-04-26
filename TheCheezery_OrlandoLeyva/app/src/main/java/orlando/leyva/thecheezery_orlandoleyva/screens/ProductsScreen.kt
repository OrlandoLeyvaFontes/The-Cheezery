package orlando.leyva.thecheezery_orlandoleyva.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import orlando.leyva.thecheezery_orlandoleyva.domain.Product
import orlando.leyva.thecheezery_orlandoleyva.utils.getDrawableIdForImage
import orlando.leyva.thecheezery_orlandoleyva.viewmodel.ProductViewModel

@Composable
fun ShowProducts(innerPadding: PaddingValues, viewModel: ProductViewModel) {
    Column(modifier = Modifier.padding(innerPadding)) {
        Text(
            text = "Products",
            fontSize = 30.sp,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(items = viewModel.productsListState) { product ->
                ProductItem(product)
            }
        }
    }
}

@Composable
fun ProductItem(product: Product) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(id = getDrawableIdForImage(product.image ?: "")),
            contentDescription = product.name,
            modifier = Modifier.size(64.dp)
        )
        Column(modifier = Modifier.fillMaxWidth(fraction = 0.7f)) {
            Text(text = product.name)
            Text(text = product.description ?: "")
        }
        Text(text = "$${product.price}")
    }
}
