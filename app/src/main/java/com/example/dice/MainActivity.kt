package com.example.dice

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.dice.ui.theme.DiceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DiceTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ){
                    DiceRollerApp()
                }
            }
        }
    }
}

//@Preview(showBackground = true, showSystemUi = true)
@Composable
fun DiceRollerApp() {
    DiceWithButtonAndImage(modifier = Modifier
        .fillMaxSize()
        .wrapContentSize(Alignment.Center)
    )
}
//wrapContentSize(Alignment.Center) use:
//Content Sizing: Ensures a composable only consumes as much space as its content requires.
//Alignment within Parent: Positions the composable content within its parent using the specified
//alignment, such as centering or aligning to edges.

//Composables are stateless by default, which means that they don't hold a value and can be
//recomposed any time by the system, which results in the value being reset. However, Compose
//provides a convenient way to avoid this. Composable functions can store an object in memory
//using the remember composable.
//
//Make the result variable a remember composable.
//The remember composable requires a function to be passed.
//
//In the remember composable body, pass in a mutableStateOf() function and then pass the function a
// 1 argument.
//The mutableStateOf() function returns an observable. You learn more about observables later,
//but for now this basically means that when the value of the result variable changes, a
//recomposition is triggered, the value of the result is reflected, and the UI refreshes.
//@Composable
//fun DiceWithButtonAndImage(modifier: Modifier = Modifier) {
//    println("Passed second breakpoint")
//    Column(
//        modifier = modifier,
//        horizontalAlignment = Alignment.CenterHorizontally
//    ) {
//        var result by remember { mutableIntStateOf(1) }
//        val imageResource = when(result){
//            1-> R.drawable.dice_1
//            2-> R.drawable.dice_2
//            3-> R.drawable.dice_3
//            4-> R.drawable.dice_4
//            5-> R.drawable.dice_5
//            else -> R.drawable.dice_1
//        }
//        Image(
//            painter = painterResource(imageResource),
//            contentDescription = "$result"
//        )
//        Spacer(Modifier.height(16.dp))
//        Button(onClick = {result = (1..6).random()}) {
//            Text(
//                text = stringResource( R.string.roll)
//            )
//        }
//    }
//}

@Composable
fun DiceWithButtonAndImage(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        var result by remember { mutableIntStateOf(1) }
        var shouldAnimate by remember { mutableStateOf(false) }

        // Animation values
        val rotation = remember { Animatable(0f) }

        // Animation effect
        LaunchedEffect(shouldAnimate) {
            if (shouldAnimate) {
                // Reset rotation first
                rotation.snapTo(0f)

                // Animate rotation with bouncy spring effect
                rotation.animateTo(
                    targetValue = 720f, // Two full rotations
                    animationSpec = spring(
                        dampingRatio = 0.3f,
                        stiffness = 600f
                    )
                )
                shouldAnimate = false
            }
        }

        val imageResource = when(result) {
            1-> R.drawable.dice_1
            2-> R.drawable.dice_2
            3-> R.drawable.dice_3
            4-> R.drawable.dice_4
            5-> R.drawable.dice_5
            else -> R.drawable.dice_6
        }

        Image(
            painter = painterResource(imageResource),
            contentDescription = "$result",
            modifier = Modifier
                .rotate(rotation.value)
                .graphicsLayer {
                    // Add a scaling bounce effect
                    val scale = 1f + (1 - (rotation.value / 720f).coerceIn(0f, 1f)) * 0.2f
                    scaleX = scale
                    scaleY = scale
                }
        )

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = {
                // Generate new random number
                result = (1..6).random()
                // Trigger animation
                shouldAnimate = true
            }
        ) {
            Text(text = stringResource(R.string.roll))
        }
    }
}