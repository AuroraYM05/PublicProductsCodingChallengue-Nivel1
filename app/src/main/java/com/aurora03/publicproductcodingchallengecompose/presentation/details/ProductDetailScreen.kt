package com.aurora03.publicproductcodingchallengecompose.presentation.details

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ImageNotSupported
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.aurora03.publicproductcodingchallengecompose.R
import com.aurora03.publicproductcodingchallengecompose.domain.model.Category
import com.aurora03.publicproductcodingchallengecompose.domain.model.Product
import com.aurora03.publicproductcodingchallengecompose.ui.theme.Inter
import com.aurora03.publicproductcodingchallengecompose.ui.theme.PublicProductCodingChallengeComposeTheme
@Composable
fun ProductDetailScreen(
    productId: String,
    onNavigateBack: () -> Unit,
    viewModel: ProductDetailViewModel = hiltViewModel()
){
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(productId) {
        viewModel.onAction(ProductDetailAction.LoadProduct(productId))
    }

    ProductDetailContent(
        state = uiState,
        onAction = { action ->
            when(action){
                is ProductDetailAction.NavigateBack -> onNavigateBack()
                else -> viewModel.onAction(action)
            }
        }
    )

}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun ProductDetailContent(
    state: ProductDetailState,
    onAction: (ProductDetailAction) -> Unit
){
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.txt_titleDetails),
                        fontSize = 20.sp,
                        fontFamily = Inter,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onBackground
                    ) },
                navigationIcon = {
                    IconButton(onClick = {
                        onAction(ProductDetailAction.NavigateBack)
                    }
                    ) {
                        Icon(
                            painter = painterResource(R.drawable.back_img),
                            contentDescription =
                                stringResource(R.string.icon_back)
                        )

                    }
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ){
            when {
                state.isLoading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                state.hasError && !state.errorMessage.isNullOrBlank() -> {
                    Text(
                        text = state.errorMessage,
                        modifier = Modifier.align(Alignment.Center),
                    )
                }

                state.product != null -> {
                    val product = state.product
                    val originalPrice = product.price
                    /**
                     * Indica que se aplica un formato.
                     * .2: Indica las dos cifras de decimal
                     * f: Indica que el valor es numero decimal
                     * .format(): funcion que recibe y aplica el formato anterior
                     */
                    val decimalPrice = "%.2f".format(originalPrice/100.0)

                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {

                        if(product.images.isNotEmpty()){

                            val imageProduct = product.images.first()

                            AsyncImage(
                                model = imageProduct,
                                contentDescription = product.name,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(290.dp)
                            )
                        }else{
                            Icon(
                                imageVector = Icons.Outlined.ImageNotSupported,
                                contentDescription = stringResource(
                                    R.string.description_image_empty
                                )
                            )

                        }

                        Text(
                            modifier = Modifier.fillMaxWidth(),
                            text = product.name,
                            fontFamily = Inter,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground,
                            fontSize = 20.sp,
                            textAlign = TextAlign.Start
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
                                fontSize = 24.sp
                            )
                            Text(
                                text = product.currency,
                                fontFamily = Inter,
                                fontWeight = FontWeight.Normal,
                                fontSize = 15.sp
                            )
                        }
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(
                                width = 1.dp,
                                color = MaterialTheme.colorScheme.outline
                            )

                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Text(
                                    text = stringResource(R.string.description_product),
                                    fontFamily = Inter,
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 16.sp,
                                    color = MaterialTheme.colorScheme.onBackground
                                )
                                Text(
                                    text = product.description,
                                    fontFamily = Inter,
                                    fontWeight = FontWeight.Normal,
                                    fontSize = 16.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )

                                HorizontalDivider(
                                    modifier = Modifier.padding(vertical = 12.dp),
                                    thickness = 1.dp,
                                    color = MaterialTheme.colorScheme.outline
                                )

                                Spacer(modifier = Modifier.height(4.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Icon(
                                        painter = painterResource(R.drawable.stock_img),
                                        contentDescription = stringResource(R.string.stock_product),
                                        modifier = Modifier.size(25.dp),
                                        tint = MaterialTheme.colorScheme.primary
                                    )

                                    Row(
                                        modifier = Modifier
                                            .weight(1f),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween) {
                                        Text(
                                            text = stringResource(R.string.stock_product),
                                            fontFamily = Inter,
                                            fontWeight = FontWeight.Medium,
                                            fontSize = 14.sp,
                                            color = MaterialTheme.colorScheme.onBackground
                                        )

                                        Text(
                                            text = "${product.stock}",
                                            fontFamily = Inter,
                                            fontWeight = FontWeight.Normal,
                                            fontSize = 14.sp,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant

                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(4.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Icon(
                                        painter = painterResource(R.drawable.status_img),
                                        contentDescription = stringResource(R.string.status_product),
                                        modifier = Modifier.size(25.dp),
                                        tint = MaterialTheme.colorScheme.primary

                                    )

                                    Row(
                                        modifier = Modifier
                                            .weight(1f),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {

                                        Text(
                                            text = stringResource(R.string.status_product),
                                            fontFamily = Inter,
                                            fontWeight = FontWeight.Medium,
                                            fontSize = 14.sp,
                                            color = MaterialTheme.colorScheme.onBackground
                                        )

                                        Text(
                                            text = product.status,
                                            fontFamily = Inter,
                                            fontWeight = FontWeight.Normal,
                                            fontSize = 14.sp,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(4.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Icon(
                                        painter = painterResource(R.drawable.category_img),
                                        contentDescription = stringResource(R.string.category_product),
                                        modifier = Modifier.size(25.dp),
                                        tint = MaterialTheme.colorScheme.primary
                                    )

                                    Row(
                                        modifier = Modifier
                                            .weight(1f),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {

                                        Text(
                                            text = stringResource(R.string.category_product),
                                            fontFamily = Inter,
                                            fontWeight = FontWeight.Medium,
                                            fontSize = 14.sp,
                                            color = MaterialTheme.colorScheme.onBackground
                                        )

                                        Text(
                                            product.category.name,
                                            fontFamily = Inter,
                                            fontWeight = FontWeight.Normal,
                                            fontSize = 14.sp,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

val product = Product(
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
)

@Preview(showBackground = true, name = "Content")
@Composable
fun ProductDetailScreenContentDarkPreview(){
    PublicProductCodingChallengeComposeTheme(darkTheme = true) {
        ProductDetailContent(
            state = ProductDetailState(
                product = product,
                isLoading = false,
                hasError = false,
                errorMessage = "Error"
            ),
            onAction = {}
        )
    }
}

@Preview(showBackground = true, name = "Content")
@Composable
fun ProductDetailScreenContentLightPreview(){
    PublicProductCodingChallengeComposeTheme(darkTheme = false) {
        ProductDetailContent(
            state = ProductDetailState(
                product = product,
                isLoading = false,
                hasError = false,
                errorMessage = "Error"
            ),
            onAction = {}
        )
    }
}