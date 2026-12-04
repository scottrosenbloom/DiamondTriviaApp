package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.example.ui.theme.FieldGreen
import com.example.ui.theme.SeamRed
import com.example.ui.theme.TrophyGold

@Composable
fun BaseballDiamondView(
    basesOccupied: List<Boolean>, // [1st, 2nd, 3rd]
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier.size(56.dp)) {
        Canvas(modifier = Modifier.size(56.dp)) {
            val w = size.width
            val h = size.height

            val home = Offset(w * 0.5f, h * 0.88f)
            val first = Offset(w * 0.85f, h * 0.5f)
            val second = Offset(w * 0.5f, h * 0.12f)
            val third = Offset(w * 0.15f, h * 0.5f)

            // Draw baseline diamond outline
            val path = Path().apply {
                moveTo(home.x, home.y)
                lineTo(first.x, first.y)
                lineTo(second.x, second.y)
                lineTo(third.x, third.y)
                close()
            }

            drawPath(
                path = path,
                color = Color.White.copy(alpha = 0.4f),
                style = Stroke(width = 2.5f)
            )

            // Draw Home Plate
            drawCircle(
                color = Color.White,
                radius = 3.5f,
                center = home
            )

            // Draw 1st base
            val firstOn = basesOccupied.getOrElse(0) { false }
            drawCircle(
                color = if (firstOn) TrophyGold else Color.White.copy(alpha = 0.5f),
                radius = if (firstOn) 6f else 4f,
                center = first
            )

            // Draw 2nd base
            val secondOn = basesOccupied.getOrElse(1) { false }
            drawCircle(
                color = if (secondOn) TrophyGold else Color.White.copy(alpha = 0.5f),
                radius = if (secondOn) 6f else 4f,
                center = second
            )

            // Draw 3rd base
            val thirdOn = basesOccupied.getOrElse(2) { false }
            drawCircle(
                color = if (thirdOn) TrophyGold else Color.White.copy(alpha = 0.5f),
                radius = if (thirdOn) 6f else 4f,
                center = third
            )
        }
    }
}
