package com.aurora03.publicproductcodingchallengecompose.presentation.details

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aurora03.publicproductcodingchallengecompose.core.util.Resource
import com.aurora03.publicproductcodingchallengecompose.domain.usecase.GetProductByIdUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductDetailViewModel @Inject constructor(
    private val getProductByIdUseCase: GetProductByIdUseCase
): ViewModel(){

    private val _uiState = MutableStateFlow(ProductDetailState())

    val uiState : StateFlow<ProductDetailState> = _uiState.asStateFlow()

    fun onAction(action: ProductDetailAction){
        when(action){
            is ProductDetailAction.LoadProduct -> loadProduct(action.productId)
            is ProductDetailAction.NavigateBack -> {

            }
            is ProductDetailAction.ClearError -> clearError()
        }
    }

    private fun loadProduct(productId: String){
        viewModelScope.launch {
            getProductByIdUseCase(productId).collect { resource ->
                when(resource){
                    is Resource.Loading -> {
                        _uiState.update { currentState ->
                            currentState.copy(
                                isLoading = true,
                                hasError = false,
                                errorMessage = null
                            )
                        }
                    }

                    is Resource.Success -> {
                        _uiState.update { currentState ->
                            currentState.copy(
                                product = resource.data,
                                isLoading = false,
                                hasError = false,
                                errorMessage = null
                            )
                        }
                    }

                    is Resource.Error -> {
                        _uiState.update { currentState ->
                            currentState.copy(
                                isLoading = false,
                                hasError = true,
                                errorMessage = resource.message
                            )
                        }
                    }
                }
            }
        }
    }
    private fun clearError(){
        _uiState.update { currentState ->
            currentState.copy(
                product = null,
                hasError = false,
                errorMessage = null
            )
        }
    }
}