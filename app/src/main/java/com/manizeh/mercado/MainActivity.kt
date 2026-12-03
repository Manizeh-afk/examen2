package com.manizeh.mercado

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.room.Room
import coil.compose.AsyncImage
import com.manizeh.mercado.data.MercadoRepository
import com.manizeh.mercado.data.local.AppDatabase
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState)
  val database = Room.databaseBuilder(applicationContext, AppDatabase::class.java, "mercado_explorer.db").build()
  val repository = MercadoRepository(database)
  setContent {
   MaterialTheme {
    val products by repository.products().collectAsState(initial = emptyList())
    val posts by repository.posts().collectAsState(initial = emptyList())
    val rates by repository.rates().collectAsState(initial = emptyList())
    val scope = rememberCoroutineScope()
    var loading by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf("Los datos se guardan localmente para consultarlos sin repetir la descarga.") }
    LaunchedEffect(Unit) {
     loading = true
     try { repository.refreshAll(); message = "Datos actualizados correctamente." }
     catch (error: Exception) { message = "No se pudo actualizar. Se muestran los datos guardados, si existen." }
     finally { loading = false }
    }
    Scaffold { padding ->
     LazyColumn(
      modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
      verticalArrangement = Arrangement.spacedBy(12.dp)
     ) {
      item {
       Text("Mercado Explorer", style = MaterialTheme.typography.headlineMedium)
       Text("Productos, publicaciones y tipo de cambio")
       Spacer(Modifier.height(8.dp))
       Button(onClick = {
        scope.launch {
         loading = true
         try { repository.refreshAll(); message = "Datos actualizados correctamente." }
         catch (error: Exception) { message = "Error de conexión. Se conservan los datos locales." }
         finally { loading = false }
        }
       }, enabled = !loading) { Text("Actualizar información") }
       if (loading) CircularProgressIndicator()
       Text(message, style = MaterialTheme.typography.bodySmall)
      }
      item { Text("Productos", style = MaterialTheme.typography.titleLarge) }
      if (products.isEmpty()) item { Text("Todavía no hay productos guardados.") }
      items(products, key = { "product-${it.id}" }) { product ->
       Card(Modifier.fillMaxWidth()) {
        Row(Modifier.padding(12.dp)) {
         AsyncImage(model = product.thumbnail, contentDescription = product.title, modifier = Modifier.height(88.dp).fillMaxWidth(0.28f))
         Column(Modifier.padding(start = 12.dp)) {
          Text(product.title, style = MaterialTheme.typography.titleMedium)
          Text(product.category)
          Text("$ ${product.price}")
          Text("Calificación: ${product.rating}")
         }
        }
       }
      }
      item { Text("Tipo de cambio (USD)", style = MaterialTheme.typography.titleLarge) }
      if (rates.isEmpty()) item { Text("No hay tipos de cambio guardados.") }
      items(rates, key = { "rate-${it.currency}" }) { Text("1 USD = ${it.rate} ${it.currency}  ·  ${it.date}") }
      item { Text("Publicaciones", style = MaterialTheme.typography.titleLarge) }
      if (posts.isEmpty()) item { Text("No hay publicaciones guardadas.") }
      items(posts.take(20), key = { "post-${it.id}" }) { post ->
       Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(12.dp)) {
         Text(post.title, style = MaterialTheme.typography.titleMedium)
         Text(post.body)
         Text("Usuario ${post.userId}", style = MaterialTheme.typography.labelSmall)
        }
       }
      }
     }
    }
   }
  }
 }
}
