    package com.aurora03.publicproductcodingchallengecompose.presentation.home

    import androidx.compose.foundation.layout.Box
    import androidx.compose.foundation.layout.Column
    import androidx.compose.foundation.layout.Row
    import androidx.compose.foundation.layout.Spacer
    import androidx.compose.foundation.layout.fillMaxSize
    import androidx.compose.foundation.layout.height
    import androidx.compose.foundation.layout.padding
    import androidx.compose.foundation.lazy.LazyColumn
    import androidx.compose.foundation.lazy.items
    import androidx.compose.foundation.lazy.rememberLazyListState
    import androidx.compose.material3.Button
    import androidx.compose.material3.CircularProgressIndicator
    import androidx.compose.material3.ExperimentalMaterial3Api
    import androidx.compose.material3.MaterialTheme
    import androidx.compose.material3.Scaffold
    import androidx.compose.material3.Text
    import androidx.compose.material3.TopAppBar
    import androidx.compose.runtime.Composable
    import androidx.compose.runtime.LaunchedEffect
    import androidx.compose.runtime.getValue
    import androidx.compose.runtime.mutableStateOf
    import androidx.compose.runtime.remember
    import androidx.compose.runtime.setValue
    import androidx.compose.runtime.snapshotFlow
    import androidx.compose.ui.Alignment
    import androidx.compose.ui.Modifier
    import androidx.compose.ui.res.stringResource
    import androidx.compose.ui.text.font.FontWeight
    import androidx.compose.ui.text.style.TextAlign
    import androidx.compose.ui.tooling.preview.Preview
    import androidx.compose.ui.unit.dp
    import androidx.compose.ui.unit.sp
    import androidx.hilt.navigation.compose.hiltViewModel
    import androidx.lifecycle.compose.collectAsStateWithLifecycle
    import com.aurora03.publicproductcodingchallengecompose.R
    import com.aurora03.publicproductcodingchallengecompose.domain.model.Categories
    import com.aurora03.publicproductcodingchallengecompose.domain.model.Category
    import com.aurora03.publicproductcodingchallengecompose.domain.model.Product
    import com.aurora03.publicproductcodingchallengecompose.presentation.home.components.ProductCategoriesSelector
    import com.aurora03.publicproductcodingchallengecompose.presentation.home.components.ProductLisItem
    import com.aurora03.publicproductcodingchallengecompose.presentation.home.components.ProductSearchField
    import com.aurora03.publicproductcodingchallengecompose.presentation.home.components.ProductSortSelector
    import com.aurora03.publicproductcodingchallengecompose.presentation.home.components.ProductSourceSelector
    import com.aurora03.publicproductcodingchallengecompose.presentation.home.components.ProductStatusSelector
    import com.aurora03.publicproductcodingchallengecompose.ui.theme.Inter
    import com.aurora03.publicproductcodingchallengecompose.ui.theme.PublicProductCodingChallengeComposeTheme

    @Composable
    fun ProductListScreen(
        onNavigateToDetail: (String) -> Unit,
        viewModel: AppViewModel = hiltViewModel(),
    ){
        val uiState by viewModel.uiProductState.collectAsStateWithLifecycle()
        //Observa el orden seleccionado en el ViewModel
        val selectedOrder by viewModel.selectedOrder.collectAsStateWithLifecycle()
        //Observa el status seleccionado en el ViewModel
        val selectedStatus by viewModel.selectedStatus.collectAsStateWithLifecycle()
        //Contiene la lista de categorias
        val categoriesState by viewModel.uiCategoriesState.collectAsStateWithLifecycle()
        //Contiene el id de la categoria seleccionada
        val selectedCategoryId by viewModel.selectedCategoryId.collectAsStateWithLifecycle()

        val selectedSource by viewModel.selectedSource.collectAsStateWithLifecycle()

        ProductListContent(
            state = uiState,
            //Envia el orden seleccionado

            selectedSource = selectedSource,
            onSourceSelected = {source ->
                viewModel.onSourceSelected(source)
            },
            selectedOrder = selectedOrder,
            //Pasa la función del viewModel que recibe los cambios.
            onOrderSelected = {order ->
                viewModel.onSortOrderSelected(order)
            },
            selectedStatus = selectedStatus,
            onStatusSelected = {orderStatus ->
                viewModel.onStatusSelected(orderStatus)
            },
            categories = categoriesState.categories,
            selectedCategoryId = selectedCategoryId,
            //Una función que llama al viewModel cuando cambia la seleccion
            onCategorySelected = { categoryId ->
                viewModel.onCategorySelected(categoryId)
            },
            onAction = { action ->
                when(action){
                    is ProductListAction.OnProductClicked -> onNavigateToDetail(action.productId)
                    else -> viewModel.onAction(action)
                }
            }
        )
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    private fun ProductListContent(
        state: ProductListState,
        selectedSource: String,
        onSourceSelected: (String) -> Unit,
        selectedOrder: String?,
        onOrderSelected: (String?) -> Unit,
        selectedStatus: String?,
        onStatusSelected: (String?) -> Unit,
        categories: List<Categories>,
        selectedCategoryId: String?,
        onCategorySelected: (String?) -> Unit,
        onAction:(ProductListAction) -> Unit
    ) {
        val listState = rememberLazyListState()
        //Guarda el texto que se escribe en el buscador
        var searchQuery by remember {
            mutableStateOf("")
        }

        LaunchedEffect(listState) {
            snapshotFlow {
                val lastVisibleItemIndex = listState.layoutInfo.visibleItemsInfo
                    .lastOrNull()?.index ?: 0

                val totalItemsCount = listState.layoutInfo.totalItemsCount
                lastVisibleItemIndex to totalItemsCount
            }.collect { (lastVisibleItemIndex, totalItemsCount) ->
                onAction(
                    ProductListAction.onScrollNearEnd(
                        lastVisibleItemIndex = lastVisibleItemIndex,
                        totalItemsCount = totalItemsCount
                    )
                )
            }
        }
        Scaffold(
            modifier = Modifier,
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = stringResource(R.string.text_products),
                            fontSize = 20.sp,
                            fontFamily = Inter,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                )
            }
        ) { paddingValues ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                Spacer(modifier = Modifier.height(8.dp))

                ProductSearchField(
                    searchQuery = searchQuery,
                    onSearchQueryChange = { newQuery ->
                        searchQuery = newQuery
                    },
                    onSearch = {
                        onAction(
                            ProductListAction.SearchProducts(
                                query = searchQuery
                            )
                        )
                    }
                )

                ProductSourceSelector(
                    selectedSource = selectedSource,
                    onSourceSelected = onSourceSelected
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row() {

                    if (selectedSource == "public") {

                        ProductCategoriesSelector(
                            categories = categories,
                            selectedCategoryId = selectedCategoryId,
                            onCategorySelected = onCategorySelected
                        )

                        ProductStatusSelector(
                            selectedStatus = selectedStatus,
                            onStatusSelected = onStatusSelected
                        )

                        ProductSortSelector(
                            //Muestra el orden seleccionado
                            selectedOrder = selectedOrder,

                            //Comunica al ViewModel los cambios de selección
                            onOrderSelected = onOrderSelected
                        )
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .weight(1f)
                ) {
                    when {
                        //Estado: Esta cargando y no hay productos
                        //Se muestra el indicador de carga
                        state.isLoading && state.products.isEmpty() -> {
                            CircularProgressIndicator(
                                modifier = Modifier.align(Alignment.Center)
                            )
                        }
                        //Si existe productos se muestra
                        state.products.isNotEmpty() -> {
                            LazyColumn(
                                modifier = Modifier.fillMaxSize(),
                                state = listState
                            ) {
                                items(
                                    items = state.products,
                                    key = { product -> product.id }
                                ) { product ->
                                    ProductLisItem(
                                        product = product,
                                        onClick = {
                                            if (selectedSource == "public") {
                                            onAction(ProductListAction.OnProductClicked(product.id))
                                        }
                                        }
                                    )
                                }
                            }
                        }

                        //Error en la carga y no hay productos disponibles
                        //Se muestra el mensaje de error y un bootn para recargar
                        state.hasError && state.products.isEmpty() -> {
                            Column(
                                modifier = Modifier.align(Alignment.Center),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = state.errorMessage
                                        ?: stringResource(R.string.errorMessage),
                                    textAlign = TextAlign.Center
                                )
                                Button(onClick = {
                                    onAction(ProductListAction.LoadProducts)
                                }) { Text(stringResource(R.string.txt_btn_error)) }
                            }
                            //Cuando se realiaza la carga sin errores pero no hay publicaciones,
                            //se muestra un mensaje
                        }
                        state.products.isEmpty() -> {
                            Text(
                                text = "Aún no hay productos",
                                modifier = Modifier.align(Alignment.Center),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }

            }
        }
    }

        val products = listOf(
            Product(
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
                category = Category(
                    "d0000000-0000-4000-8000-00000000000c",
                    "Accesorios", "Accesorios"
                )

            ),
            Product(
                id = "d0000000-0000-4000-8000-000000000110",
                spaceId = "d0000000-0000-4000-8000-000000000000",
                ownerId = null,
                name = "Mesa ajustable con botones para ajustes",
                description = "Soporte de aluminio plegable con 6 niveles de altura.",
                price = 51480,
                currency = "MXN",
                stock = 20,
                status = "ACTIVE",
                categoryId = "d0000000-0000-4000-8000-00000000000c",
                images = emptyList(),
                version = 1,
                createdAt = "2026-11-24T17:53:05.720Z",
                updatedAt = "2026-11-29T23:14:00.436Z",
                category = Category(
                    "d0000000-0000-4000-8000-00000000000c",
                    "Accesorios", "Accesorios"
                )
            )
        )

        @Preview(showBackground = true)
        @Composable
        fun ProductListScreenPreview() {
            PublicProductCodingChallengeComposeTheme {
                ProductListContent(
                    state = ProductListState(
                        products = products,
                    ),
                    selectedSource = "public",
                    onSourceSelected = {},
                    onAction = {},
                    onOrderSelected = {},
                    selectedOrder = null,
                    onStatusSelected = {},
                    selectedStatus = null,
                    categories = emptyList(),
                    selectedCategoryId = null,
                    onCategorySelected = {}

                )
            }
        }

        @Preview(showBackground = true)
        @Composable
        fun ProductListScreenDarkPreview() {
            PublicProductCodingChallengeComposeTheme(darkTheme = true) {
                ProductListContent(
                    state = ProductListState(
                        products = products,
                    ),
                    selectedSource = "public",
                    onSourceSelected = {},
                    onAction = {},
                    onOrderSelected = {},
                    selectedOrder = null,
                    onStatusSelected = {},
                    selectedStatus = null,
                    categories = emptyList(),
                    selectedCategoryId = null,
                    onCategorySelected = {}
                )
            }
        }
