package com.example.dicegameapp.ui.theme
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.dicegameapp.R
import kotlin.random.Random

@Composable
fun GameScreen(navController: NavController) {
    val gradient = Brush.linearGradient(
        colors = listOf(
            Color(0xFF263238),
            Color(0xFF212121),
            Color(0xFF37474F),
            Color(0xFF455A64)
        )
    )
    val buttonGradient = Brush.linearGradient(
        colors = listOf(
            Color(0xFF3F51B5), // Indigo
            Color(0xFFE91E63)  // Pink
        )
    )
    val button1Gradient = Brush.linearGradient(
        colors = listOf(
            Color(0xFF3F51B5), // Indigo
            Color(0xFFE91E63)  // Pink
        )
    )

    var humanDice by remember { mutableStateOf(List(5) { Random.nextInt(1, 7) }) }
    var computerDice by remember { mutableStateOf(List(5) { Random.nextInt(1, 7) }) }
    var humanScore by remember { mutableIntStateOf(0) }
    var computerScore by remember { mutableIntStateOf(0) }
    var humanThrowScore by remember { mutableIntStateOf(0) }
    var computerThrowScore by remember { mutableIntStateOf(0) }
    var humanWins by remember { mutableIntStateOf(0) }
    var computerWins by remember { mutableIntStateOf(0) }
    var message by remember { mutableStateOf("") }
    var targetScore by remember { mutableIntStateOf(101) }
    var gameOver by remember { mutableStateOf(false) }
    var selectedDice by remember { mutableStateOf(List(5) { false }) }
    var rerollsLeft by remember { mutableIntStateOf(3) }
    var humanRolls by remember { mutableIntStateOf(0) }

    // Dialog visibility state
    var showDialog by remember { mutableStateOf(false) }

    LaunchedEffect(message) {
        gameOver = message.isNotEmpty()
        if (gameOver) {
            showDialog = true
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(gradient)
            .padding(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Title: Dice Game
        Text(
            text = "Dice Game",
            fontSize = 30.sp,
            color = Color.Yellow,
            modifier = Modifier.padding(top = 50.dp, bottom = 5.dp) // Title padding
        )

        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 10.dp, bottom = 5.dp)
        ) {
            Column(horizontalAlignment = Alignment.Start,
                modifier = Modifier
                    .padding(top = 15.dp)) {
                Text("Wins", fontSize = 25.sp, color = Color.Cyan)
                Text("Human: $humanWins", fontSize = 20.sp, color = Color.Cyan)
                Text("Computer: $computerWins", fontSize = 20.sp, color = Color.Cyan)
            }

            Column(horizontalAlignment = Alignment.End,
                modifier = Modifier
                    .padding(top = 15.dp)) {
                Text("Score", fontSize = 25.sp, color = Color.Magenta)
                Text("Human: $humanScore", fontSize = 20.sp, color = Color.Magenta)
                Text("Computer: $computerScore", fontSize = 20.sp, color = Color.Magenta)
            }
        }
        OutlinedTextField(
            value = if (targetScore == 101) "" else targetScore.toString(),
            onValueChange = { value ->
                targetScore = if (value.isEmpty()) {
                    101
                } else {
                    value.toIntOrNull() ?: 101
                }
            },
            label = { Text("Target Score (Default: 101)", color = Color.White) },
            placeholder = { Text("Enter a target score (Default: 101)", color = Color.Gray) },
            textStyle = TextStyle(color = Color.White, fontSize = 18.sp),
            singleLine = true,
            keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Number),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 0.1.dp)
                .padding(top = 10.dp)
                .padding(16.dp)
                .background(Color(0xFF424242)) // Dark background for the input field
        )
        Spacer(modifier = Modifier.height(20.dp))
        DiceRow(diceValues = humanDice, title = "Your Dice", selectedDice = selectedDice) { index ->
            selectedDice = List(5) { it == index }
        }
        Text("Current Throw: $humanThrowScore", fontSize = 20.sp, color = Color.Yellow)
        Spacer(modifier = Modifier.height(30.dp))

        if (!gameOver) {
            Row(
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier.fillMaxWidth()
                    .padding(bottom = 20.dp)
                    .padding(top = 3.dp)
            ) {
                Button(
                    modifier = Modifier
                        .background(button1Gradient, shape = RoundedCornerShape(20.dp)),
                    onClick = {
                        if (humanRolls < 3) {
                            humanDice = humanDice.mapIndexed { index, value ->
                                if (selectedDice[index]) value else Random.nextInt(1, 7)
                            }
                            computerDice = List(5) { Random.nextInt(1, 7) }
                            humanThrowScore = humanDice.sum()
                            computerThrowScore = computerDice.sum()
                            rerollsLeft = if (rerollsLeft > 0) rerollsLeft - 1 else 0
                            humanRolls++
                            message = ""
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                    enabled = humanRolls < 3
                ) {
                    Text("Throw", fontSize = 18.sp, color = Color.White)
                }

                Button(
                    modifier = Modifier
                        .background(buttonGradient, shape = RoundedCornerShape(20.dp)),
                    onClick = {
                        humanScore += humanThrowScore
                        computerScore += computerThrowScore
                        selectedDice = List(5) { false }
                        checkGameOver(
                            humanScore, computerScore, targetScore,
                            onResult = { result ->
                                message = result
                                updateWins(result, onHumanWin = { humanWins++ }, onComputerWin = { computerWins++ })
                            }
                        )
                        humanRolls = 0
                        humanThrowScore = 0
                        computerThrowScore = 0
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent)
                ) {
                    Text("Score", fontSize = 18.sp, color = Color.White)
                }
            }
        }

        DiceRow(diceValues = computerDice, title = "Computer's Dice", selectedDice = List(5) { false }, onDiceSelected = {})
        Text("Current Throw: $computerThrowScore", fontSize = 20.sp, color = Color.Cyan)
        Spacer(modifier = Modifier.height(30.dp))

        Spacer(modifier = Modifier.height(5.dp))

        // Dialog for showing the game over message
        if (showDialog) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
                title = {
                    Text(text = "Game Over", fontSize = 24.sp, color = Color.White)
                },
                text = {
                    Text(
                        text = message,
                        fontSize = 20.sp,
                        color = if (message == "You Win!") Color.Green else Color.Red
                    )
                },
                confirmButton = {
                    Button(
                        onClick = {
                            showDialog = false
                            // Restart game logic
                            humanScore = 0
                            computerScore = 0
                            humanThrowScore = 0
                            computerThrowScore = 0
                            message = ""
                            gameOver = false
                            rerollsLeft = 3
                            selectedDice = List(5) { false }
                        }
                    ) {
                        Text("OK", color = Color.White)
                    }
                }
            )
        }

        Spacer(modifier = Modifier.height(5.dp))
        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 95.dp, top = 2.dp)
        ) {
            Button(
                onClick = { navController.popBackStack() },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                modifier = Modifier
                    .width(180.dp)  // Set the width of the button
                    .height(60.dp)
            ) {
                Text("Back", fontSize = 18.sp, color = Color.White)
            }

            Spacer(modifier = Modifier.width(20.dp))

            Button(
                onClick = {
                    humanScore = 0
                    computerScore = 0
                    humanThrowScore = 0
                    computerThrowScore = 0
                    message = ""
                    gameOver = false
                    rerollsLeft = 3
                    selectedDice = List(5) { false }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF9C27B0)),
                modifier = Modifier
                    .width(170.dp)
                    .height(50.dp)
            ) {
                Text("Restart", fontSize = 18.sp, color = Color.White)
            }
        }

    }
}

@Composable
fun DiceRow(
    diceValues: List<Int>,
    title: String,
    selectedDice: List<Boolean>,
    onDiceSelected: (Int) -> Unit = {}
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(title, fontSize = 20.sp, color = Color.White, modifier = Modifier.padding(5.dp))
        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.padding(vertical = 8.dp)
        ) {
            diceValues.forEachIndexed { index, value ->
                Box(
                    contentAlignment = Alignment.TopEnd, // Align the checkbox to top-right corner
                    modifier = Modifier
                        .padding(4.dp)
                        .size(60.dp) // Set the size to match the dice image size
                ) {
                    // Dice image
                    Image(
                        painter = painterResource(id = getDiceImage(value)),
                        contentDescription = "Dice",
                        modifier = Modifier.size(60.dp).padding(1.dp)
                    )

                    if (title == "Your Dice") {
                        Checkbox(
                            checked = selectedDice[index],
                            onCheckedChange = {
                                onDiceSelected(index)
                            },
                            colors = CheckboxDefaults.colors(checkedColor = Color.Green),
                            modifier = Modifier.padding(8.dp)
                        )
                    }
                }
            }
        }
    }
}


fun getDiceImage(value: Int): Int {
    return when (value) {
        1 -> R.drawable.dice_1
        2 -> R.drawable.dice_2
        3 -> R.drawable.dice_3
        4 -> R.drawable.dice_4
        5 -> R.drawable.dice_5
        else -> R.drawable.dice_6
    }
}

fun checkGameOver(
    humanScore: Int,
    computerScore: Int,
    targetScore: Int,
    onResult: (String) -> Unit
) {
    when {
        humanScore >= targetScore && computerScore >= targetScore -> {
            when {
                humanScore > computerScore -> onResult("You Win!")
                computerScore > humanScore -> onResult("You Lose!")
                else -> onResult("It's a Tie!")
            }
        }
        humanScore >= targetScore -> onResult("You Win!")
        computerScore >= targetScore -> onResult("You Lose!")
        else -> onResult("")
    }
}

fun updateWins(result: String, onHumanWin: () -> Unit, onComputerWin: () -> Unit) {
    when (result) {
        "You Win!" -> onHumanWin()
        "You Lose!" -> onComputerWin()
    }
}
