package com.example.gamesapp.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun  BoardPractise() {
    Column(modifier = Modifier.fillMaxSize().padding(5.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally)
    {
        for (row in 0..14) {
            Row {


                for (col in 0..14) {
                    Box(modifier= Modifier.size(24.dp)
                        .border(1.dp,color = Color.Black)
                        .background(getColorForCell(row,col)))



                }
            }
        }


    }


}
fun getColorForCell(row: Int, col: Int): Color {
    if(row>=0 && row<=6 && col>=0 &&col <=6)
    {
        return Color.Red
    }
    else if (row>=0 && row<= 6 && col>=10 && col<=15)
        return Color.Green
    else if (row>=10 && row<=15 && col>=0 && col<=6)
                    return Color.Blue
    else if(row>=10 && row<=15 && col>=10 && col<=15)
        return Color.Yellow
    else if (row>=7 && row<=9 && col>=0 &&col<=6 || col>=10 && col<=15)
        return Color.Cyan
    else if(row>=0 && row<=6 && col>=7 && col<=9 || row>=10 && row<=15)
        return Color.Cyan
    else if(row>=7 && row<=9 && col>=7&& col<=9)
        return Color.Gray
    else{
        return Color.White
    }



}