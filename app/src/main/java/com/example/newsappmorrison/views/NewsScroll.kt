package com.example.newsappmorrison.views

import New
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import news

@Composable
fun NewsScroll(){
    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 15.dp)
    ) {
        items(news){ new: New ->
            Box(
                modifier = Modifier
                    .padding(7.dp)
                    .background(Color.Blue, shape = RoundedCornerShape(16.dp))
                    .width(240.dp)
                    .height(180.dp)
            ) {
                Column(modifier = Modifier.padding(28.dp)) {
                    Text(
                        new.title,
                        fontSize = 19.sp,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        new.date,
                        color = Color.White,

                        fontSize = 11.sp,

                        )
                }
            }
        }
    }
}