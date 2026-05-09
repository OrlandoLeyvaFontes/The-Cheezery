package orlando.leyva.thecheezery_orlandoleyva.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import orlando.leyva.thecheezery_orlandoleyva.data.database.dao.ComboDao
import orlando.leyva.thecheezery_orlandoleyva.data.database.dao.ProductComboDao
import orlando.leyva.thecheezery_orlandoleyva.data.database.dao.ProductDao
import orlando.leyva.thecheezery_orlandoleyva.data.database.entity.ComboEntity
import orlando.leyva.thecheezery_orlandoleyva.data.database.entity.ProductComboEntity
import orlando.leyva.thecheezery_orlandoleyva.data.database.entity.ProductEntity

@Database(
    entities = [
        ProductEntity::class,
        ComboEntity::class,
        ProductComboEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao
    abstract fun comboDao(): ComboDao
    abstract fun productComboDao(): ProductComboDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "cheezery.db"
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
