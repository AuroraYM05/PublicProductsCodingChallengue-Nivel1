package com.aurora03.publicproductcodingchallengecompose.data.repository

import android.util.Log
import com.aurora03.publicproductcodingchallengecompose.core.util.Resource
import com.aurora03.publicproductcodingchallengecompose.data.mapper.CategoriesMapper
import com.aurora03.publicproductcodingchallengecompose.data.mapper.ProductMapper
import com.aurora03.publicproductcodingchallengecompose.data.model.ApiErrorResponseDto
import com.aurora03.publicproductcodingchallengecompose.data.service.ApiService
import com.aurora03.publicproductcodingchallengecompose.domain.model.PageCategories
import com.aurora03.publicproductcodingchallengecompose.domain.model.Product
import com.aurora03.publicproductcodingchallengecompose.domain.model.ProductPage
import com.aurora03.publicproductcodingchallengecompose.domain.repository.AppRepository
import com.squareup.moshi.Moshi
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class AppRepositoryImpl @Inject constructor(
    private val apiService: ApiService,
    private val productMapper : ProductMapper,
    private val categoriesMapper: CategoriesMapper,
    private val moshi: Moshi
): AppRepository{
    //Crea un adaptador para convertir el Json en un objeto Kotlin
    private val errorAdapter = moshi.adapter(ApiErrorResponseDto::class.java)

    companion object{
        private const val TAG = "AppRepositoryImpl"
    }

    override fun getProducts(
        page: Int,
        limit: Int,
        search: String?,
        status: String?,
        categoryId: String?,
        sort: String?,
        order: String?
    ): Flow<Resource<ProductPage>>  = flow{
        emit(Resource.Loading) //Estado inicial

        try {
            Log.d(TAG, "Iniciando la petición de productos.")
            //Guarda la respuesta a la peticion HTTP
            val responseProducts = apiService.getProducts(
                page = page,
                limit = limit,
                search = search,
                status = status,
                categoryId = categoryId,
                sort = sort,
                order = order)
            //Comprobamos que la respuesta HTTP sea exitosa
            if (responseProducts.isSuccessful){
                //Guarda el cuerpo de la respuesta
                val dto = responseProducts.body()
                //Se comprueba si el cuerpo de la respuesta no sea nulo.
                if (dto != null){
                    //Convierte el DTO recibido de la API en un modelo de dominio ProductPage
                    val productPage = productMapper.mapToPage(dto)
                    emit(Resource.Success(productPage))
                }else{
                    emit(Resource.Error(responseProducts.message()?:
                    "No se logro cargar los productos"))
                }
            }else{
                //Se obtiene el cuerpo del error y la convierte en texto
                val errorJson = responseProducts.errorBody()?.string()
                //Convertimos el json en un objeto kotlin
                val apiError = errorJson?.let { json ->
                    errorAdapter.fromJson(json)
                }
                //Se obtiene el error del parametro fields
                val errorFields = apiError?.error?.fields
                //Se comprueba si existen errores
                val errorMessage = if (!errorFields.isNullOrEmpty()){
                    /**
                     * Se recorre las entradas del map
                     * field = contiene el nombre del parametro
                     * messages = contiene la lista de mensajes de error
                     * joinToString() une los errores y los separa
                     */
                    errorFields.entries.joinToString("\n"){
                        (field, messages) ->
                        "$field: ${messages.joinToString(" , ")}"
                    }
                }else{
                    //si no existe mensajes en field se manda un mensaje general
                    apiError?.error?.message?: responseProducts.message()
                }

                //Emite el error
                emit(Resource.Error(
                    "Error HTTP ${responseProducts.code()}: $errorMessage"
                ))
            }
        }catch (e: CancellationException){
            throw e
        }
        catch (e: Exception){
            emit(Resource.Error(message = "No fue posible cargar los productos. " +
                    "Verifica tu conexión a internet e inténtalo nuevamente.", e))
        }
    }

    override fun getPersonalProducts(
        page: Int,
        limit: Int
    ): Flow<Resource<ProductPage>> = flow {
        emit(Resource.Loading) //Estado inicial

        try {
            Log.d(TAG, "Iniciando la petición de productos.")
            //Guarda la respuesta a la peticion HTTP
            val responsePersonalProducts = apiService.getPersonalProducts(
                page = page,
                limit = limit)
            //Comprobamos que la respuesta HTTP sea exitosa
            if (responsePersonalProducts.isSuccessful){
                //Guarda el cuerpo de la respuesta
                val dto = responsePersonalProducts.body()
                //Se comprueba si el cuerpo de la respuesta no sea nulo.
                if (dto != null){
                    //Convierte el DTO recibido de la API en un modelo de dominio ProductPage
                    val productPage = productMapper.mapToPage(dto)
                    emit(Resource.Success(productPage))
                }else{
                    emit(Resource.Error(responsePersonalProducts.message()?:
                    "No se logro cargar los productos"))
                }
            }else{
                //Se obtiene el cuerpo del error y la convierte en texto
                val errorJson = responsePersonalProducts.errorBody()?.string()
                //Convertimos el json en un objeto kotlin
                val apiError = errorJson?.let { json ->
                    errorAdapter.fromJson(json)
                }
                //Se obtiene el error del parametro fields
                val errorFields = apiError?.error?.fields
                //Se comprueba si existen errores
                val errorMessage = if (!errorFields.isNullOrEmpty()){
                    /**
                     * Se recorre las entradas del map
                     * field = contiene el nombre del parametro
                     * messages = contiene la lista de mensajes de error
                     * joinToString() une los errores y los separa
                     */
                    errorFields.entries.joinToString("\n"){
                            (field, messages) ->
                        "$field: ${messages.joinToString(" , ")}"
                    }
                }else{
                    //si no existe mensajes en field se manda un mensaje general
                    apiError?.error?.message?: responsePersonalProducts.message()
                }

                //Emite el error
                emit(Resource.Error(
                    "Error HTTP ${responsePersonalProducts.code()}: $errorMessage"
                ))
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
                val errorJson = response.errorBody()?.string()

                val apiError = errorJson?.let { json ->
                    errorAdapter.fromJson(json)
                }
                apiError?.requestId?.let { requestId ->
                    Log.e(TAG, "Error en la petición, requestId : $requestId")
                }

                val errorMessage = when(response.code()) {
                    404 -> "El producto no fue encontrado"
                    422 -> "El identificador del producto no es valido"
                    403 -> "No tienes permiso para consultar este producto"
                    else -> "No fue posible cargar el detalle del producto"
                }

                emit(Resource.Error(errorMessage))
            }
        }catch (e: CancellationException){
            throw e
        }catch (e: Exception){
            emit(Resource.Error( message = "No fue posible cargar el detalle del producto. " +
                    "Verifica tu conexión a internet e inténtelo nuevamente", e))
        }
    }
}