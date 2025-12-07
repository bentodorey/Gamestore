package com.example.gamestore

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.gamestore.model.ItemLoja
import com.example.gamestore.model.Jogos
import com.example.gamestore.ui.theme.GamestoreTheme

class DetalhesJogos : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        val jogo = intent.getSerializableExtra("jogo") as? Jogos

        setContent {
            GamestoreTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    if (jogo != null) {
                        DetalhesJogosScreen(
                            jogo = jogo,
                            onBuyItem = { item ->
                                Toast.makeText(
                                    this@DetalhesJogos,
                                    "Acabou de comprar o item ${item.nome} por $${"%.2f".format(item.preco)}",
                                    Toast.LENGTH_LONG
                                ).show()
                            },
                            onVoltar = { finish() }
                        )
                    } else {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("Erro: jogo não encontrado", color = MaterialTheme.colorScheme.error)
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalhesJogosScreen(
    jogo: Jogos,
    onBuyItem: (ItemLoja) -> Unit,
    onVoltar: () -> Unit
) {
    var favorito by remember { mutableStateOf(false) }
    var itemSelecionado by remember { mutableStateOf<ItemLoja?>(null) }
    val sheetState = rememberModalBottomSheetState()
    var mostrarSheet by remember { mutableStateOf(false) }

    // Botão
    if (mostrarSheet && itemSelecionado != null) {
        ModalBottomSheet(
            onDismissRequest = { mostrarSheet = false },
            sheetState = sheetState
        ) {
            Column(Modifier.padding(16.dp)) {
                Text(itemSelecionado!!.nome, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Text(itemSelecionado!!.descricao)
                Spacer(Modifier.height(8.dp))
                Text("Preço: $${"%.2f".format(itemSelecionado!!.preco)}", fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(16.dp))
                Button(
                    onClick = {
                        onBuyItem(itemSelecionado!!)
                        mostrarSheet = false
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Comprar")
                }
                Spacer(Modifier.height(16.dp))
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            IconButton(onClick = onVoltar) {
                Icon(Icons.Filled.ArrowBack, contentDescription = "Voltar")
            }

            Text(
                text = jogo.nome,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f)
            )

            IconButton(onClick = { favorito = !favorito }) {
                Icon(
                    imageVector = if (favorito) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                    contentDescription = "Favorito",
                    tint = if (favorito) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
                )
            }
        }

        Spacer(Modifier.height(20.dp))

        // Card do jogos
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Row(
                modifier = Modifier.padding(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                       painter = painterResource(id = jogo.capaRes),
                    contentDescription = null,
                    modifier = Modifier
                        .size(90.dp)
                        .clip(MaterialTheme.shapes.medium),
                    contentScale = ContentScale.Crop
                )

                Spacer(Modifier.width(16.dp))

                Column {
                    Text(
                        text = jogo.nome,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = jogo.descricao,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }

        Spacer(Modifier.height(24.dp))

        Text(
            "Itens disponíveis na loja",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(8.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(jogo.itens) { item ->
                ItemLojaCard(
                    item = item,
                    onClick = {
                        itemSelecionado = item
                        mostrarSheet = true
                    }
                )
            }
        }
    }
}

@Composable
fun ItemLojaCard(
    item: ItemLoja,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = item.imagemRes),
                contentDescription = item.nome,
                modifier = Modifier
                    .size(72.dp)
                    .clip(MaterialTheme.shapes.medium),
                contentScale = ContentScale.Crop
            )

            Spacer(Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(item.nome, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                Text(item.descricao, maxLines = 2, style = MaterialTheme.typography.bodyMedium)
            }

            Spacer(Modifier.width(8.dp))

            Text(
                "$${"%.2f".format(item.preco)}",
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewDetalhesJogos() {
    GamestoreTheme {
        DetalhesJogosScreen(
            jogo = jogosFicticios.first(),
            onBuyItem = {},
            onVoltar = {}
        )
    }
}
