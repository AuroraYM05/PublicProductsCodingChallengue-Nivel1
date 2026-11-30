package com.aurora03.publicproductcodingchallengecompose.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurora03.publicproductcodingchallengecompose.core.util.Resource
import com.aurora03.publicproductcodingchallengecompose.domain.usecase.GetCategoriesUseCase
import com.aurora03.publicproductcodingchallengecompose.domain.usecase.GetProductsUseCase
import com.aurora03.publicproductcodingchallengecompose.presentation.products.CategoriesListAction
import com.aurora03.publicproductcodingchallengecompose.presentation.products.CategoriesListState
import com.aurora03.publicproductcodingchallengecompose.presentation.products.ProductListAction
import com.aurora03.publicproductcodingchallengecompose.presentation.products.ProductListState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AppViewModel @Inject constructor(
    private val getProductsUseCase: GetProductsUseCase,
    private val getCategoriesUseCase: GetCategoriesUseCase
): ViewModel(){

    companion object{
        private val TAG = "ViewModel"
    }

    private val _uiProductsState = MutableStateFlow(ProductListState())
    val uiProductState: StateFlow<ProductListState> = _uiProductsState.asStateFlow()

    private val _uiCategoriesState = MutableStateFlow(CategoriesListState())
    val uiCategoriesState: StateFlow<CategoriesListState> = _uiCategoriesState.asStateFlow()

    // Acciones de productos
    fun onAction(action: ProductListAction) {
        when (action) {
            ProductListAction.LoadProducts -> loadProducts()
            ProductListAction.ClearError -> clearProductsError()
        }
    }

    // Acciones de categorías
    fun onCategoriesAction(action: CategoriesListAction) {
        when (action) {
            CategoriesListAction.LoadCategories -> loadCategories()
            CategoriesListAction.ClearError -> clearCategoriesError()
        }
    }

    // Consultar productos
    private fun loadProducts() {
        viewModelScope.launch {
            getProductsUseCase().collect { result ->

                when (result) {

                    is Resource.Loading -> {
                        _uiProductsState.update { currentState ->
                            currentState.copy(
                                isLoading = true,
                                hasError = false,
                                errorMessage = null
                            )
                        }

                        Log.d(TAG, "Cargando productos...")
                    }

                    is Resource.Success -> {
                        _uiProductsState.update { currentState ->
                            currentState.copy(
                                products = result.data.products,
                                isLoading = false,
                                hasError = false,
                                errorMessage = null
                            )
                        }

                        Log.d(TAG, "Productos recibidos: ${result.data.products}")
                    }

                    is Resource.Error -> {
                        _uiProductsState.update { currentState ->
                            currentState.copy(
                                isLoading = false,
                                hasError = true,
                                errorMessage = result.message
                            )
                        }

                        Log.e(TAG, "Error al cargar productos: ${result.message}")
                    }
                }
            }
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

                        Log.d(TAG, "Cargando categorías...")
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

                        Log.d(TAG, "Categorías recibidas: ${result.data.categories}")
                    }

                    is Resource.Error -> {
                        _uiCategoriesState.update { currentState ->
                            currentState.copy(
                                isLoading = false,
                                hasError = true,
                                errorMessage = result.message
                            )
                        }

                        Log.e(TAG, "Error al cargar categorías: ${result.message}")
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

        Log.d("PRUEBA_VIEWMODEL", "AppViewModel se creó")
        loadProducts()
        loadCategories()
    }
}