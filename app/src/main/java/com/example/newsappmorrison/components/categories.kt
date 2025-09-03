package com.example.newsappmorrison.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Categories(selected: String){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 5.dp)
            .padding(top = 15.dp)
            .padding(bottom = 5.dp)
    )
    {
        Text(
            text = "Noticias",
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            color = if (selected == "noticias") Color.Black else Color.Gray,
            modifier = Modifier
                .weight(1f),
            textAlign = TextAlign.Center
        )
        Text(
            text = "Eventos",
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            color = if (selected == "eventos") Color.Black else Color.Gray,
            modifier = Modifier
                .weight(1f),
            textAlign = TextAlign.Center
        )
        Text(
            text = "Clima",
            fontWeight = FontWeight.Bold,
            fontSize = 24.sp,
            color = if (selected == "clima") Color.Black else Color.Gray,
            modifier = Modifier
                .weight(1f),
            textAlign = TextAlign.Center
        )
    }
    Row (modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 5.dp)
        .padding()
    ){
        Box(
            modifier = Modifier
                .padding(horizontal = 35.dp)
                .background(if (selected == "noticias")
                    Color.Blue else Color.White,
                    shape = RoundedCornerShape(16.dp))
                .width(40.dp)
                .height(5.dp)
                .weight(1f)

        ) {

        }
        Box(
            modifier = Modifier
                .padding(horizontal = 35.dp)
                .background(if (selected == "eventos")
                    Color.Blue else Color.White,
                    shape = RoundedCornerShape(16.dp))
                .width(40.dp)
                .height(5.dp)
                .weight(1f)

        ) {

        }
        Box(
            modifier = Modifier
                .padding(horizontal = 35.dp)
                .background(if (selected == "clima")
                    Color.Blue else Color.White,
                    shape = RoundedCornerShape(16.dp))
                .width(40.dp)
                .height(5.dp)
                .weight(1f)

        ) {

        }
    }
}