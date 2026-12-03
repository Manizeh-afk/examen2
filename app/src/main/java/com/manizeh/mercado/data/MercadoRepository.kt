package com.manizeh.mercado.data
import com.manizeh.mercado.data.local.AppDatabase
import com.manizeh.mercado.data.local.ExchangeRateEntity
import com.manizeh.mercado.data.local.PostEntity
import com.manizeh.mercado.data.local.ProductEntity
import com.manizeh.mercado.data.remote.ApiRepository
import kotlinx.coroutines.flow.Flow

class MercadoRepository(private val database: AppDatabase, private val api: ApiRepository = ApiRepository()) {
 fun products(): Flow<List<ProductEntity>> = database.productDao().observeAll()
 fun posts(): Flow<List<PostEntity>> = database.postDao().observeAll()
 fun rates(): Flow<List<ExchangeRateEntity>> = database.exchangeRateDao().observeAll()
 suspend fun refreshAll() {
  val products = api.getProducts().map { ProductEntity(it.id, it.title, it.description, it.price, it.category, it.thumbnail, it.rating?.rate ?: 0.0) }
  database.productDao().upsertAll(products)
  val posts = api.getPosts().map { PostEntity(it.id, it.userId, it.title, it.body) }
  database.postDao().upsertAll(posts)
  val rates = api.getRates().map { ExchangeRateEntity(it.quote, it.rate, it.base, it.date) }
  database.exchangeRateDao().upsertAll(rates)
 }
}
