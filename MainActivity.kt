package com.example.myproject

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myproject.ui.theme.MyProjectTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyProjectTheme {
                MinhaTela()
            }
        }
    }
}

data class Message(val author: String, val body: String)

@Composable
fun MessageCard(msg: Message) {
    Row {

        Image(
            painter = painterResource(id = R.drawable.mapoa),
            contentDescription = "Foto de perfil",
            modifier = Modifier
                .size(45.dp)
                .clip(CircleShape)
        )

        Spacer(modifier = Modifier.width(12.dp))

        Column {
            Text(text = msg.author)
            Text(text = msg.body)
        }
    }
}

@Composable
fun MinhaTela() {
    Column {
        MessageCard(Message("Mapoa", "Olá,tudo bem meninos?"))
        MessageCard(Message("Mapoa", "Fazendo varios corres"))
        MessageCard(Message("Mapoa", "Bem ligeira tlgda"))
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewTela() {
    MyProjectTheme {
        MinhaTela()
    }
}