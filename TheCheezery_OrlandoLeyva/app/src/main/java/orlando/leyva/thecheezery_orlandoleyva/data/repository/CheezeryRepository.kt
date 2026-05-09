package orlando.leyva.thecheezery_orlandoleyva.data.repository

import kotlinx.coroutines.flow.Flow
import orlando.leyva.thecheezery_orlandoleyva.data.database.AppDatabase
import orlando.leyva.thecheezery_orlandoleyva.data.database.entity.ProductEntity

class CheezeryRepository(private val database: AppDatabase) {

    private val productDao = database.productDao()
    private val comboDao = database.comboDao()
    private val productComboDao = database.productComboDao()

    suspend fun insertProduct(product: ProductEntity): Long {
        return productDao.insertProduct(product)
    }

    fun getAllProducts(): Flow<List<ProductEntity>> {
        return productDao.getAllProducts()
    }

    suspend fun getProductById(id: Int): ProductEntity? {
        return productDao.getProductById(productId = id)
    }
}
