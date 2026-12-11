package com.aurora03.publicproductcodingchallengecompose.presentation.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurora03.publicproductcodingchallengecompose.core.util.Resource
import com.aurora03.publicproductcodingchallengecompose.domain.model.ProductPage
import com.aurora03.publicproductcodingchallengecompose.domain.usecase.GetCategoriesUseCase
import com.aurora03.publicproductcodingchallengecompose.domain.usecase.GetPersonalProductsUseCase
import com.aurora03.publicproductcodingchallengecompose.domain.usecase.GetProductsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AppViewModel @Inject constructor(
    private val getProductsUseCase: GetProductsUseCase,
    private val getCategoriesUseCase: GetCategoriesUseCase,
    private val getPersonalProductsUseCase: GetPersonalProductsUseCase
): ViewModel() {

    companion object {
        private const val TAG = "ViewModel"
    }

    private val _uiProductsState = MutableStateFlow(ProductListState())
    val uiProductState: StateFlow<ProductListState> = _uiProductsState.asStateFlow()

    private val _uiCategoriesState = MutableStateFlow(CategoriesListState())
    val uiCategoriesState: StateFlow<CategoriesListState> = _uiCategoriesState.asStateFlow()

    /**
     * Variables para el ordenamiento de los productos
     * Estado privado que almacena el orden seleccionado
     */
    private val _selectedOrder = MutableStateFlow<String?>(null)
    val selectedOrder: StateFlow<String?> = _selectedOrder.asStateFlow()

    /**
     * Variables para el ordenamiento segun el Status
     */
    private val _selectedStatus = MutableStateFlow<String?>(null)
    val selectedStatus: StateFlow<String?> = _selectedStatus.asStateFlow()

    /**
     * Variables para el selector de categorias
     */
    private val _selectedCategoryId = MutableStateFlow<String?>(null)
    val selectedCategoryId: StateFlow<String?> = _selectedCategoryId.asStateFlow()

    /**
     * Variables para el selector de la fuente de datos
     */

    private val _selectedSource = MutableStateFlow("public")
    val selectedSource: StateFlow<String> = _selectedSource.asStateFlow()

    //Variables para la paginación
    private var currentPage = 0
    private var totalPage = 1
    private val pageSize = 5
    private var currentSearch: String? = null

    // Acciones de productos
    fun onAction(action: ProductListAction) {
        when (action) {
            is ProductListAction.LoadProducts -> loadProducts()
            is ProductListAction.LoadMoreProducts -> loadMore()
            is ProductListAction.onScrollNearEnd -> handleScrollNearEnd(action)
            is ProductListAction.ClearError -> clearProductsError()
            is ProductListAction.OnProductClicked ->{
            }
            is ProductListAction.SearchProducts ->{
                if (_selectedSource.value == "public") {
                    loadProducts(
                        search = action.query.takeIf { it.isNotBlank() }
                    )
                }
            }
        }
    }

    //Decide que consulta ejecutar segun la fuente
    private fun requestProducts(page: Int): Flow<Resource<ProductPage>>{
        return if (_selectedSource.value == "personal"){
            getPersonalProductsUseCase(
                page = page,
                limit = 10)
        }else{
            getProductsUseCase(
                page = page,
                limit = pageSize,
                search = currentSearch,
                //Si existe seleccionado un orden, ordena por el campo precio,
                //sino sera nulo.
                sort = if (_selectedOrder.value != null) "price" else null,
                //Guarda el orden seleccionado.
                order = _selectedOrder.value,
                status = _selectedStatus.value,
                categoryId = _selectedCategoryId.value
            )
        }
    }

    //Recibe la opcion de la fuente de datos seleccionada
    fun onSourceSelected(source: String){
        if (_selectedSource.value == source)
            return

        _selectedSource.value = source

        _selectedOrder.value = null
        _selectedStatus.value = null
        _selectedCategoryId.value = null

        currentSearch = null

        loadProducts(search = null)
    }

    //Recibe la opcion seleccionada desde la vista
    fun onSortOrderSelected(order: String?){

        if (_selectedSource.value != "public")
            return
        //Actualiza el estado con la seleccion del usuario
        _selectedOrder.value = order
        //Vuelve a cargar los productos aplicando el nuevo orden.
        loadProducts()
    }

    //Recibe la opción seleccionada de Status
    fun onStatusSelected(status: String?){
        if (_selectedSource.value != "public")
            return
        _selectedStatus.value = status
        loadProducts()
    }

    //Recibe la categoria seleccionada desde la vista
    fun onCategorySelected(categoryId: String?){
        if (_selectedSource.value != "public")
            return
        _selectedCategoryId.value = categoryId
        loadProducts()
    }

    // Acciones de categorías
    fun onCategoriesAction(action: CategoriesListAction) {
        when (action) {
            is CategoriesListAction.LoadCategories -> loadCategories()
            is CategoriesListAction.ClearError -> clearCategoriesError()
        }
    }

    // Consultar productos
    private fun loadProducts(search: String? = currentSearch) {
        //Guarda el texto que se usa para buscar
        currentSearch = search

        //Reiniciamos la paginación porque se comienza una busqueda nueva.
        currentPage = 0
        totalPage = 1
        viewModelScope.launch {
            requestProducts(page = 1)
            .collect { result ->
                when (result) {
                    is Resource.Loading -> {
                        _uiProductsState.update { currentState ->
                            currentState.copy(
                                products= emptyList(),
                                isLoading = true,
                                isLoadingMore = false,
                                hasError = false,
                                errorMessage = null
                            )
                        }

                       // Log.d(TAG, "Cargando productos...")
                    }

                    is Resource.Success -> {
                        currentPage = result.data.pagination.page
                        totalPage = result.data.pagination.totalPages

                        _uiProductsState.update { currentState ->
                            currentState.copy(
                                products = result.data.products,
                                isLoading = false,
                                hasError = false,
                                errorMessage = null
                            )
                        }

                        //Log.d(TAG, "Productos recibidos: ${result.data.products}")
                    }

                    is Resource.Error -> {
                        _uiProductsState.update { currentState ->
                            currentState.copy(
                                products = emptyList(),
                                isLoading = false,
                                hasError = true,
                                errorMessage = result.message
                            )
                        }

                        //Log.e(TAG, "Error al cargar productos: ${result.message}")
                    }
                }
            }
        }
    }

    private fun loadMore(){

        //Esto evita las peticiones simultaneassi esta cargando o cargando mas productos.
        if(_uiProductsState.value.isLoading || _uiProductsState.value.isLoadingMore){
            return
        }
        /**
         * Si currentPage es igual o mayor a totalPage, ya no existen más
         * páginas para consultar.
         */
        if (currentPage >= totalPage)
            return

        val nextPage = currentPage +1

        viewModelScope.launch {
            requestProducts(page = nextPage)
            .collect { result ->
                when(result){
                    is Resource.Loading -> {
                        _uiProductsState.update { currentState ->
                            currentState.copy(
                                isLoadingMore = true,
                                hasError = false,
                                errorMessage = null
                            )
                        }
                    }
                    is Resource.Success -> {
                        currentPage = result.data.pagination.page
                        totalPage = result.data.pagination.totalPages
                        val currentProducts = _uiProductsState.value.products
                        val newProducts = result.data.products
                        val mergedProducts = (currentProducts + newProducts).distinctBy {it.id}

                        _uiProductsState.update { currenState ->
                            currenState.copy(
                                products = mergedProducts,
                                isLoadingMore = false,
                                hasError = false,
                                errorMessage = null
                            )
                        }
                        Log.d(TAG, "Productos recibidos: ${result.data.products}")
                    }
                    is Resource.Error -> {
                        _uiProductsState.update { currentState ->
                            currentState.copy(
                                isLoadingMore = false,
                                hasError = true,
                                errorMessage = result.message
                            )
                        }
                        //Log.d(TAG, "Error al cargar más prodcutos: ${result.message}")
                    }
                }
            }
        }
    }

    /**
     * Maneja la deteccion de scroll cerca del final para activar la paginación infinita
     */
    private fun handleScrollNearEnd(action: ProductListAction.onScrollNearEnd){
        if (action.totalItemsCount > 0 && action.lastVisibleItemIndex >= action.totalItemsCount - 3
            ){
            loadMore()
        }

    }

    // Consultar categorías
    private fun loadCategories() {
        viewModelScope.launch {
            getCategoriesUseCase().collect { result ->

                when (result) {

                    is Resource.Loading -> {
                        _uiCategoriesState.update { currentState ->
                            currentState.copy(
                                isLoading = true,
                                hasError = false,
                                errorMessage = null
                            )
                        }

                       // Log.d(TAG, "Cargando categorías...")
                    }

                    is Resource.Success -> {
                        _uiCategoriesState.update { currentState ->
                            currentState.copy(
                                categories = result.data.categories,
                                isLoading = false,
                                hasError = false,
                                errorMessage = null
                            )
                        }

                       // Log.d(TAG, "Categorías recibidas: ${result.data.categories}")
                    }

                    is Resource.Error -> {
                        _uiCategoriesState.update { currentState ->
                            currentState.copy(
                                isLoading = false,
                                hasError = true,
                                errorMessage = result.message
                            )
                        }

                       // Log.e(TAG, "Error al cargar categorías: ${result.message}")
                    }
                }
            }
        }
    }

    // Limpiar error de productos
    private fun clearProductsError() {
        _uiProductsState.update { currentState ->
            currentState.copy(
                hasError = false,
                errorMessage = null
            )
        }
    }

    // Limpiar error de categorías
    private fun clearCategoriesError() {
        _uiCategoriesState.update { currentState ->
            currentState.copy(
                hasError = false,
                errorMessage = null
            )
        }
    }


    // Ejecución temporal para probar las consultas
    init {

       // Log.d("PRUEBA_VIEWMODEL", "AppViewModel se creó")
        loadProducts()
        loadCategories()
    }
}