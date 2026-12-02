package com.aurora03.publicproductcodingchallengecompose.data.repository

import android.util.Log
import com.aurora03.publicproductcodingchallengecompose.core.util.Resource
import com.aurora03.publicproductcodingchallengecompose.data.mapper.CategoriesMapper
import com.aurora03.publicproductcodingchallengecompose.data.mapper.ProductMapper
import com.aurora03.publicproductcodingchallengecompose.data.service.ApiService
import com.aurora03.publicproductcodingchallengecompose.domain.model.PageCategories
import com.aurora03.publicproductcodingchallengecompose.domain.model.Product
import com.aurora03.publicproductcodingchallengecompose.domain.model.ProductPage
import com.aurora03.publicproductcodingchallengecompose.domain.repository.AppRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class AppRepositoryImpl @Inject constructor(
    private val apiService: ApiService,
    private val productMapper : ProductMapper,
    private val categoriesMapper: CategoriesMapper
): AppRepository{

    companion object{
        private const val TAG = "AppRepositoryImpl"
    }

    override fun getProducts(): Flow<Resource<ProductPage>>  = flow{
        emit(Resource.Loading) //Estado inicial

        try {
            Log.d(TAG, "Iniciando la petición de productos.")
            //Guarda la respuesta a la peticion HTTP
            val responseProducts = apiService.getProducts(1, 10)
            //Comprobamos que la respuesta HTTP sea exitosa
            if (responseProducts.isSuccessful){
                //Guarda el cuerpo de la respuesta
                val dto = responseProducts.body()
                //Se comprueba si el cuerpo de la respuesta no sea nulo.
                if (dto != null){
                    //Convierte el DTO recibido de la API en un modelo de dominio ProductPage
                    val page = productMapper.mapToPage(dto)
                    emit(Resource.Success(page))
                }else{
                    emit(Resource.Error(responseProducts.message()?:
                    "No se logro cargar los productos"))
                }
            }else{
                emit(Resource.Error("Error HTTP ${responseProducts.code()} : " +
                        "${responseProducts.message()}"))
            }
        }catch (e: CancellationException){
            throw e
        }
        catch (e: Exception){
            emit(Resource.Error(message = "No fue posible cargar los productos. " +
                    "Verifica tu conexión a internet e inténtalo nuevamente.", e))
        }
    }

    override fun getCategories(): Flow<Resource<PageCategories>> = flow{

        emit(Resource.Loading)
        try {
            Log.d(TAG, "Iniciando petición de categorias")
            val responseCategories =apiService.getCategories(1, 10)
            if (responseCategories.isSuccessful){
                val dto = responseCategories.body()
                if (dto != null){
                    val page = categoriesMapper.mapToPage(dto)
                    emit(Resource.Success(page))
                }else{
                    emit(Resource.Error(responseCategories.message()?:
                    "No se logro cargar las categorias"))
                }
            }else{
                emit(Resource.Error("Error HTTP ${responseCategories.code()} :" +
                        "${responseCategories.message()}"))
            }
        }catch (e: CancellationException){
            throw e
        }catch (e: Exception){
            emit(Resource.Error(message = e.localizedMessage?: "Error desconocido", e))
        }
    }

    override fun getProductById(id: String): Flow<Resource<Product>> = flow {
        emit(Resource.Loading)
        try {
            val response = apiService.getProductById(id)
            if (response.isSuccessful){
                val dto = response.body()?.data
                if (dto != null){
                    val product = productMapper.mapToDomain(dto)
                    emit(Resource.Success(data = product))
                }else{
                    emit(Resource.Error(response.message() ?: "Error desconocido"))
                }
            }else{
                emit(Resource.Error("Error HTTP: ${response.code()} - ${response.message()}"))
            }
        }catch (e: CancellationException){
            throw e
        }catch (e: Exception){
            emit(Resource.Error( message = "No fue posible cargar el detalle del producto. " +
                    "Verifica tu conexión a internet e inténtelo nuevamente", e))
        }
    }
}