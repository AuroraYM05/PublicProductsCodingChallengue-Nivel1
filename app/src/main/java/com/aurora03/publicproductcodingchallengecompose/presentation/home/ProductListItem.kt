package com.aurora03.publicproductcodingchallengecompose.presentation.home

import android.graphics.drawable.shapes.Shape
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.aurora03.publicproductcodingchallengecompose.domain.model.Category
import com.aurora03.publicproductcodingchallengecompose.domain.model.Product
import com.aurora03.publicproductcodingchallengecompose.ui.theme.Inter
import com.aurora03.publicproductcodingchallengecompose.ui.theme.PublicProductCodingChallengeComposeTheme

@Composable
fun ProductLisItem(
    product: Product,
    onClick: () -> Unit
){
    val originalPrice = product.price
    /**
     * Indica que se aplica un formato.
     * .2: Indica las dos cifras de decimal
     * f: Indica que el valor es numero decimal
     * .format(): funcion que recibe y aplica el formato anterior
     */
    val decimalPrice = "%.2f".format(originalPrice/100.0)
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp )
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.outline,
                RoundedCornerShape(16.dp)
            ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = product.name,
                fontFamily = Inter,
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "$${decimalPrice}",
                    fontFamily = Inter,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp
                )
                Text(
                    text = product.currency,
                    fontFamily = Inter,
                    fontWeight = FontWeight.Normal,
                    fontSize = 12.sp
                )
            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun ProductListItemDarkPreview(){
    PublicProductCodingChallengeComposeTheme(darkTheme = true) {
        ProductLisItem(
            product = Product(
                id = "d0000000-0000-4000-8000-000000000108",
                spaceId = "d0000000-0000-4000-8000-000000000000",
                ownerId = null,
                name = "Soporte ajustable para laptop",
                description = "Soporte de aluminio plegable con 6 niveles de altura.",
                price = 34900,
                currency = "MXN",
                stock = 20,
                status = "ACTIVE",
                categoryId = "d0000000-0000-4000-8000-00000000000c",
                images = emptyList(),
                version = 1,
                createdAt = "2026-11-24T17:53:05.720Z",
                updatedAt = "2026-11-29T23:14:00.436Z",
                category = Category("d0000000-0000-4000-8000-00000000000c",
                    "Accesorios", "Accesorios")
            ), onClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ProductListItemLightPreview(){
    PublicProductCodingChallengeComposeTheme(darkTheme = false) {
        ProductLisItem(
            product = Product(
                id = "d0000000-0000-4000-8000-000000000108",
                spaceId = "d0000000-0000-4000-8000-000000000000",
                ownerId = null,
                name = "Soporte ajustable para laptop",
                description = "Soporte de aluminio plegable con 6 niveles de altura.",
                price = 34900,
                currency = "MXN",
                stock = 20,
                status = "ACTIVE",
                categoryId = "d0000000-0000-4000-8000-00000000000c",
                images = emptyList(),
                version = 1,
                createdAt = "2026-11-24T17:53:05.720Z",
                updatedAt = "2026-11-29T23:14:00.436Z",
                category = Category("d0000000-0000-4000-8000-00000000000c",
                    "Accesorios", "Accesorios")
            ), onClick = {}
        )
    }
}