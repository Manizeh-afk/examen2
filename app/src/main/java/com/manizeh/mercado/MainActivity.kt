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
import androidx.compose.material3.OutlinedButton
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
import java.util.Locale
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
    var selectedCurrency by remember { mutableStateOf("USD") }
    var message by remember { mutableStateOf("Los datos se guardan localmente para consultarlos sin repetir la descarga.") }

    val isFrench = selectedCurrency == "EUR"
    val language = if (isFrench) Locale.FRENCH else Locale("es")
    val labels = if (isFrench) mapOf(
     "subtitle" to "Produits, publications et taux de change",
     "refresh" to "Actualiser les données",
     "updated" to "Données mises à jour avec succès.",
     "saved" to "Impossible d'actualiser. Les données enregistrées sont affichées, si disponibles.",
     "connectionError" to "Erreur de connexion. Les données locales sont conservées.",
     "currencyTitle" to "Devise des prix",
     "currencyHint" to "Choisissez la devise dans laquelle afficher les prix.",
     "missingRate" to "Taux de change indisponible. Actualisez les données.",
     "products" to "Produits",
     "emptyProducts" to "Aucun produit enregistré pour le moment.",
     "rating" to "Note",
     "exchange" to "Taux de change (base USD)",
     "emptyRates" to "Aucun taux de change enregistré.",
     "posts" to "Publications",
     "emptyPosts" to "Aucune publication enregistrée.",
     "user" to "Utilisateur"
    ) else mapOf(
     "subtitle" to "Productos, publicaciones y tipo de cambio",
     "refresh" to "Actualizar información",
     "updated" to "Datos actualizados correctamente.",
     "saved" to "No se pudo actualizar. Se muestran los datos guardados, si existen.",
     "connectionError" to "Error de conexión. Se conservan los datos locales.",
     "currencyTitle" to "Moneda de los precios",
     "currencyHint" to "Selecciona cómo quieres ver los precios de los productos.",
     "missingRate" to "Tipo de cambio no disponible. Actualiza la información.",
     "products" to "Productos",
     "emptyProducts" to "Todavía no hay productos guardados.",
     "rating" to "Calificación",
     "exchange" to "Tipo de cambio (base USD)",
     "emptyRates" to "No hay tipos de cambio guardados.",
     "posts" to "Publicaciones",
     "emptyPosts" to "No hay publicaciones guardadas.",
     "user" to "Usuario"
    )

    fun formatPrice(usdPrice: Double): String {
     val rate = rates.firstOrNull { it.currency == selectedCurrency }?.rate
     val converted = if (selectedCurrency == "USD") usdPrice else rate?.let { usdPrice * it }
     val symbol = when (selectedCurrency) {
      "EUR" -> "€"
      "BOB" -> "Bs"
      else -> "$"
     }
     return if (converted == null) labels.getValue("missingRate") else "$symbol ${String.format(Locale.US, "%.2f", converted)}"
    }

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
       Text(labels.getValue("subtitle"))
       Spacer(Modifier.height(8.dp))
       Button(onClick = {
        scope.launch {
         loading = true
         try { repository.refreshAll(); message = if (isFrench) "Données mises à jour avec succès." else "Datos actualizados correctamente." }
         catch (error: Exception) { message = if (isFrench) "Erreur de connexion. Les données locales sont conservées." else "Error de conexión. Se conservan los datos locales." }
         finally { loading = false }
        }
       }, enabled = !loading) { Text(labels.getValue("refresh")) }
       if (loading) CircularProgressIndicator()
       Text(
        if (message == "Datos actualizados correctamente.") labels.getValue("updated")
        else if (message.startsWith("No se pudo actualizar")) labels.getValue("saved")
        else if (message.startsWith("Error de conexión")) labels.getValue("connectionError")
        else message,
        style = MaterialTheme.typography.bodySmall
       )
      }
      item {
       Text(labels.getValue("currencyTitle"), style = MaterialTheme.typography.titleLarge)
       Text(labels.getValue("currencyHint"))
       Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
        listOf("USD", "EUR", "BOB").forEach { currency ->
         if (selectedCurrency == currency) {
          Button(onClick = { selectedCurrency = currency }, modifier = Modifier.weight(1f)) { Text(currency) }
         } else {
          OutlinedButton(onClick = { selectedCurrency = currency }, modifier = Modifier.weight(1f)) { Text(currency) }
         }
        }
       }
       if (selectedCurrency != "USD" && rates.none { it.currency == selectedCurrency }) {
        Text(labels.getValue("missingRate"))
       }
      }
      item { Text(labels.getValue("products"), style = MaterialTheme.typography.titleLarge) }
      if (products.isEmpty()) item { Text(labels.getValue("emptyProducts")) }
      items(products, key = { "product-${it.id}" }) { product ->
       Card(Modifier.fillMaxWidth()) {
        Row(Modifier.padding(12.dp)) {
         AsyncImage(model = product.thumbnail, contentDescription = product.title, modifier = Modifier.height(88.dp).fillMaxWidth(0.28f))
         Column(Modifier.padding(start = 12.dp)) {
          Text(product.title, style = MaterialTheme.typography.titleMedium)
          Text(product.category)
          Text(formatPrice(product.price))
          Text("${labels.getValue("rating")}: ${product.rating}")
         }
        }
       }
      }
      item { Text(labels.getValue("exchange"), style = MaterialTheme.typography.titleLarge) }
      if (rates.isEmpty()) item { Text(labels.getValue("emptyRates")) }
      items(rates, key = { "rate-${it.currency}" }) { Text("1 USD = ${it.rate} ${it.currency}  ·  ${it.date}") }
      item { Text(labels.getValue("posts"), style = MaterialTheme.typography.titleLarge) }
      if (posts.isEmpty()) item { Text(labels.getValue("emptyPosts")) }
      items(posts.take(20), key = { "post-${it.id}" }) { post ->
       Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(12.dp)) {
         Text(post.title, style = MaterialTheme.typography.titleMedium)
         Text(post.body)
         Text("${labels.getValue("user")} ${post.userId}", style = MaterialTheme.typography.labelSmall)
        }
       }
      }
     }
    }
   }
  }
 }
}
