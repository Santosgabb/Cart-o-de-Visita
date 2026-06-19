package com.example.businesscard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.businesscard.ui.theme.BusinessCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            //BusinessCardTheme é o estilo visual
            BusinessCardTheme {
                // Surface tela de fundo
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    GreetingCard()// é o conteudo do que foi desenvolvido o resultado
                }
            }
        }
    }
}

@Composable
fun GreetingCard(modifier: Modifier = Modifier) {
    // 1. COLUNA PRINCIPAL: Controla a tela inteira.
    // Usamos verticalArrangement para distribuir o bloco do topo e o de contatos.
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.SpaceBetween, // Empurra os blocos para as extremidades
        horizontalAlignment = Alignment.CenterHorizontally // Centraliza tudo na horizontal
    ) {

        // Espaçador invisível apenas para dar um respiro no topo da tela
        Spacer(modifier = Modifier.height(50.dp))

        // 2. SUB-COLUNA DO TOPO: PERFIL Foto, Nome e Cargo
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {
            Image(
                painter = painterResource(R.drawable.ic_launcher_foreground),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(120.dp) // Defini um tamanho quadrado para o logo
            )

            Text(
                text = "Gabriel Ryan dos Santos Marques",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold, // Deixando seu nome em destaque
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
            )

            Text(
                text = "Android developer / Back-end",
                fontSize = 16.sp,
                color = Color.Gray, // Uma cor diferente para o cargo
                textAlign = TextAlign.Center
            )
        }

        // 3. SUB-COLUNA DE BAIXO: Bloco de Contatos
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 30.dp), // Margemzinha do fundo da tela
            horizontalAlignment = Alignment.Start // Deixa os contatos alinhados à esquerda do bloco
        ) {

            // Linha do Telefone
            Row(
                verticalAlignment = Alignment.CenterVertically, // Alinha ícone e texto na mesma linha
                modifier = Modifier.padding(start = 20.dp, bottom = 12.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.baseline_phone_24),
                    contentDescription = null,
                    tint = Color(0xFF3DDC84), // Verde do Android no ícone
                    modifier = Modifier.size(24.dp)
                )

                Spacer(modifier = Modifier.width(16.dp)) // Espaço entre ícone e texto

                Text(
                    text = "+00 44 99287-8977",
                    fontSize = 16.sp
                )
            }

            // Email
            Row(
                verticalAlignment = Alignment.CenterVertically, // Alinha ícone e texto na mesma linha
                modifier = Modifier.padding(start = 20.dp, bottom = 12.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.outline_alternate_email_24),
                    contentDescription = null,
                    tint = Color(0xFF3DDC84), // Verde do Android no ícone
                    modifier = Modifier.size(24.dp)
                )

                Spacer(modifier = Modifier.width(16.dp)) // Espaço entre ícone e texto

                Text(
                    text = "RyanGabriel.gr77@Gmail.com",
                    fontSize = 16.sp
                )
            }
            // Linkedin
            Row(
                verticalAlignment = Alignment.CenterVertically, // Alinha ícone e texto na mesma linha
                modifier = Modifier.padding(start = 20.dp, bottom = 12.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.sharp_account_circle_24),
                    contentDescription = null,
                    tint = Color(0xFF3DDC84), // Verde do Android no ícone
                    modifier = Modifier.size(24.dp)
                )

                Spacer(modifier = Modifier.width(16.dp)) // Espaço entre ícone e texto

                Text(
                    text = "Linkedin: gabriel-ryan-santos",
                    fontSize = 16.sp
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingCardPreview() {
    BusinessCardTheme {
        GreetingCard()
    }
}