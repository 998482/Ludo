package com.example.gamesapp.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun RowTravel () {

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp))
        {
            repeat(5){
                Box(modifier = Modifier.size(40.dp)
                    .background(Color.Red).padding(4.dp)
                    )
            }



    }
}