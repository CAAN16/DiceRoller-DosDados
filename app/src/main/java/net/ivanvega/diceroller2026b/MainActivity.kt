package net.ivanvega.diceroller2026b

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import net.ivanvega.diceroller2026b.ui.theme.DiceRoller2026BTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DiceRoller2026BTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    DiceRollerApp(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

/**
 * Obtiene una imagen de dado aleatoria.
 * Genera un número del 1 al 6 y devuelve el Id del recurso Drawable
 * que le corresponde (R.drawable.dice_1 ... R.drawable.dice_6).
 */
@DrawableRes
private fun getRandomDiceImage(): Int {
    return when ((1..6).random()) {
        1 -> R.drawable.dice_1
        2 -> R.drawable.dice_2
        3 -> R.drawable.dice_3
        4 -> R.drawable.dice_4
        5 -> R.drawable.dice_5
        else -> R.drawable.dice_6
    }
}

/**
 * Devuelve el valor (1 a 6) que representa un recurso drawable de dado.
 * Se usa para la descripción de accesibilidad y para mostrar la suma.
 */
private fun diceValueOf(@DrawableRes imageRes: Int): Int = when (imageRes) {
    R.drawable.dice_1 -> 1
    R.drawable.dice_2 -> 2
    R.drawable.dice_3 -> 3
    R.drawable.dice_4 -> 4
    R.drawable.dice_5 -> 5
    else -> 6
}

@Composable
fun DiceWithButtonAndImage(
    modifier: Modifier = Modifier
) {
    // Cada dado guarda su propio estado, por lo que sus valores son independientes.
    var firstDiceImage by remember { mutableIntStateOf(R.drawable.dice_1) }
    var secondDiceImage by remember { mutableIntStateOf(R.drawable.dice_1) }

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = firstDiceImage),
                contentDescription = diceValueOf(firstDiceImage).toString(),
                modifier = Modifier.size(150.dp)
            )
            Image(
                painter = painterResource(id = secondDiceImage),
                contentDescription = diceValueOf(secondDiceImage).toString(),
                modifier = Modifier.size(150.dp)
            )
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = stringResource(
                R.string.total,
                diceValueOf(firstDiceImage) + diceValueOf(secondDiceImage)
            ),
            style = MaterialTheme.typography.titleMedium
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            // Se llama a la función una vez por dado: cada uno obtiene un valor independiente.
            firstDiceImage = getRandomDiceImage()
            secondDiceImage = getRandomDiceImage()
            Log.d(
                "XXXMainActivity",
                "Dado 1: ${diceValueOf(firstDiceImage)}, Dado 2: ${diceValueOf(secondDiceImage)}"
            )
        }) {
            Text(text = stringResource(R.string.roll))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DiceRollerApp(modifier: Modifier = Modifier) {
    DiceWithButtonAndImage(
        modifier = modifier
            .fillMaxSize()
            .wrapContentSize(Alignment.Center)
    )
}
