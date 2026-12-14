package hr.ferit.cheers_v1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.TextButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import hr.ferit.cheers_v1.ui.theme.AppTheme

data class Cocktail(
    val id: Int,
    val name: String,
    val category: String,
    val emoji: String
)

val categories = listOf("Voćni", "Klasični", "Osvježavajući", "Bezalkoholni")

val cocktails = listOf(
    Cocktail(1, "Mojito", "Osvježavajući", "🌿"),
    Cocktail(2, "Aperol Spritz", "Osvježavajući", "🍊"),
    Cocktail(3, "Old Fashioned", "Klasični", "🥃"),
    Cocktail(4, "Margarita", "Klasični", "🍋"),
    Cocktail(5, "Piña Colada", "Voćni", "🍍"),
    Cocktail(6, "Strawberry Daiquiri", "Voćni", "🍓"),
    Cocktail(7, "Virgin Mojito", "Bezalkoholni", "🍃"),
    Cocktail(8, "Shirley Temple", "Bezalkoholni", "🍒")
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    CatalogScreen()
                }
            }
        }
    }
}

//katalog

@Composable
fun CatalogScreen() {
    var query by remember { mutableStateOf("") }
    var selected by remember { mutableStateOf("Sve") }

    val visible = cocktails.filter { cocktail ->
        (selected == "Sve" || cocktail.category == selected) &&
                cocktail.name.contains(query.trim(), ignoreCase = true)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(text = "Cheers", style = MaterialTheme.typography.headlineMedium)


        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            placeholder = { Text("Pretraži koktele") },
            trailingIcon = {
                if (query.isNotEmpty()) {
                    TextButton(onClick = { query = "" }) {
                        Text("Očisti")
                    }
                }
            },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        )


        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(listOf("Sve") + categories) { category ->
                FilterChip(
                    selected = selected == category,
                    onClick = { selected = category },
                    label = { Text(category) }
                )
            }
        }


        LazyColumn(
            modifier = Modifier.padding(top = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(visible, key = { it.id }) { cocktail ->
                CocktailCard(cocktail)
            }
        }
    }
}

@Composable
fun CocktailCard(cocktail: Cocktail) {
    Card(modifier = Modifier.fillMaxWidth()) {

        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = cocktail.name, style = MaterialTheme.typography.titleLarge)
            Text(
                text = cocktail.category,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}