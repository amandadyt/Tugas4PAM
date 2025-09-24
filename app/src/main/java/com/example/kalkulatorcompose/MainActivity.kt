package com.example.kalkulatorcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.kalkulatorcompose.ui.theme.KalkulatorComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            KalkulatorComposeTheme {
                Kalkulator()
            }
        }
    }
}

val LightPink = Color(0xFFDAABB5)
val MediumPink = Color(0xFFC98895)
val Pink = Color(0xFFB66878)

@Composable
fun Kalkulator() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalArrangement = Arrangement.Bottom
        ) {
            KalkulatorDisplay()
            Spacer(modifier = Modifier.height(16.dp))
            KalkulatorKeys()
        }
    }
}

@Composable
fun KalkulatorDisplay() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 24.dp),
        contentAlignment = Alignment.BottomEnd
    ) {
        Text(
            text = "0",
            color = Color.White,
            fontSize = 80.sp,
            fontWeight = FontWeight.Light,
            textAlign = TextAlign.End,
            maxLines = 1
        )
    }
}

@Composable
fun KalkulatorKeys() {
    val buttonSpacing = 8.dp

    Column(verticalArrangement = Arrangement.spacedBy(buttonSpacing)) {
        Row(horizontalArrangement = Arrangement.spacedBy(buttonSpacing)) {
            CalculatorButton(symbol = "AC", color = MediumPink, modifier = Modifier.weight(1f))
            CalculatorButton(symbol = "C", color = MediumPink, modifier = Modifier.weight(1f))
            CalculatorButton(symbol = "%", color = MediumPink, modifier = Modifier.weight(1f))
            CalculatorButton(symbol = "/", color = MediumPink, modifier = Modifier.weight(1f))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(buttonSpacing)) {
            CalculatorButton(symbol = "7", color = LightPink, modifier = Modifier.weight(1f))
            CalculatorButton(symbol = "8", color = LightPink, modifier = Modifier.weight(1f))
            CalculatorButton(symbol = "9", color = LightPink, modifier = Modifier.weight(1f))
            CalculatorButton(symbol = "x", color = MediumPink, modifier = Modifier.weight(1f))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(buttonSpacing)) {
            CalculatorButton(symbol = "4", color = LightPink, modifier = Modifier.weight(1f))
            CalculatorButton(symbol = "5", color = LightPink, modifier = Modifier.weight(1f))
            CalculatorButton(symbol = "6", color = LightPink, modifier = Modifier.weight(1f))
            CalculatorButton(symbol = "-", color = MediumPink, modifier = Modifier.weight(1f))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(buttonSpacing)) {
            CalculatorButton(symbol = "1", color = LightPink, modifier = Modifier.weight(1f))
            CalculatorButton(symbol = "2", color = LightPink, modifier = Modifier.weight(1f))
            CalculatorButton(symbol = "3", color = LightPink, modifier = Modifier.weight(1f))
            CalculatorButton(symbol = "+", color = MediumPink, modifier = Modifier.weight(1f))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(buttonSpacing)) {
            CalculatorButton(symbol = "0", color = LightPink, modifier = Modifier.weight(2f))
            CalculatorButton(symbol = ".", color = LightPink, modifier = Modifier.weight(1f))
            CalculatorButton(symbol = "=", color = Pink, modifier = Modifier.weight(1f))
        }
    }
}

@Composable
fun CalculatorButton(
    symbol: String,
    color: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .clip(CircleShape)
            .background(color)
            .clickable { onClick() }
            .aspectRatio(
                if (symbol == "0") 2f else 1f,
                matchHeightConstraintsFirst = symbol == "0"
            )
            .padding(16.dp)

    ) {
        Text(
            text = symbol,
            fontSize = 32.sp,
            color = Color.White
        )
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    KalkulatorComposeTheme {
        Kalkulator()
    }
}