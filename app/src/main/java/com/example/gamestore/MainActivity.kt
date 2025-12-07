package com.example.gamestore

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.gamestore.model.ItemLoja
import com.example.gamestore.model.Jogos
import com.example.gamestore.ui.theme.GamestoreTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GamestoreTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ListaJogosScreen(jogos = jogosFicticios)
                }
            }
        }
    }
}

@Composable
fun ListaJogosScreen(jogos: List<Jogos>) {
    val context = LocalContext.current

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                "Bento Mega Store",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold
            )
            Spacer(Modifier.height(8.dp))
        }

        items(jogos) { jogo ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        val intent = Intent(context, DetalhesJogos::class.java)
                        intent.putExtra("jogo", jogo) // agora envia Serializable
                        context.startActivity(intent)
                    },
                elevation = CardDefaults.cardElevation(6.dp)
            ) {
                Row(modifier = Modifier.padding(12.dp)) {

                    Image(
                        painter = painterResource(id = jogo.capaRes),
                        contentDescription = null,
                        modifier = Modifier
                            .size(100.dp)
                            .clip(MaterialTheme.shapes.medium),
                        contentScale = ContentScale.Crop
                    )

                    Spacer(Modifier.width(16.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            jogo.nome,
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.titleLarge
                        )
                        Text(
                            jogo.descricao,
                            maxLines = 2,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            "${jogo.itens.size} itens na loja",
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}

val jogosFicticios = listOf(
    Jogos(
        "1",
        "Clash Royale",
        "Jogo de Tabuleiro de Estrategia",
        R.drawable.clashroyale_logo,
        itens = listOf(
            ItemLoja(
                "m1",
                "Evolução do MegaCavaleiro",
                "Evolução da carta do MegaCavaleiro",
                15.95,
                R.drawable.megacavaleiro
            ),
            ItemLoja(
                id = "m2",
                nome = "6500 Gemas",
                descricao = "Carrinho de Gemas",
                preco = 35.99,
                imagemRes = R.drawable.carinhodegemas
            ),
            ItemLoja(
                "m3",
                "Passe de Batalha",
                "Muitas Recompensas para receber ao longo da temporada",
                11.49,
                R.drawable.passedebatalha
            )
        )
    ),

    Jogos(
        "2",
        "EA FC 26",
        "Jogo de Futebol Realista",
        R.drawable.eafc_loogo,
        itens = listOf(
            ItemLoja(
                "g1",
                "5900 FC Points",
                "5900 Fifa points para gastar no modo online",
                49.00,
                R.drawable.fppoints
            ),
            ItemLoja(
                "g2",
                "EAFC Pass",
                "EA FC Season Pass, passe para completar ao longo da temporada",
                9.99,
                R.drawable.fcpass
            ),
            ItemLoja(
                "g3",
                "Equipamento Especial do Benfica",
                "Equipamento exclusivo do SL Benfica",
                39.90,
                R.drawable.benfica
            )
        )
    )
)

@Preview(showBackground = true)
@Composable
fun PreviewListaJogos() {
    GamestoreTheme {
        ListaJogosScreen(jogos = jogosFicticios)
    }
}
