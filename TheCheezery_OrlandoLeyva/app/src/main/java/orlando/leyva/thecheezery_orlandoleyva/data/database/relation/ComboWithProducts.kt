package orlando.leyva.thecheezery_orlandoleyva.data.database.relation

import androidx.room.Embedded
import androidx.room.Junction
import androidx.room.Relation
import orlando.leyva.thecheezery_orlandoleyva.data.database.entity.ComboEntity
import orlando.leyva.thecheezery_orlandoleyva.data.database.entity.ProductComboEntity
import orlando.leyva.thecheezery_orlandoleyva.data.database.entity.ProductEntity

data class ComboWithProducts(
    @Embedded
    val combo: ComboEntity,

    @Relation(
        parentColumn = "idCombo",
        entityColumn = "idProduct",
        associateBy = Junction(
            value = ProductComboEntity::class,
            parentColumn = "idCombo",
            entityColumn = "idProduct"
        )
    )
    val products: List<ProductEntity>
)
