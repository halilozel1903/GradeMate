package com.halil.ozel.grademate

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.halil.ozel.grademate.ui.theme.GradeMateTheme
import kotlin.math.roundToInt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            GradeMateTheme {
                GradeCalculatorScreen()
            }
        }
    }
}

@Composable
fun GradeCalculatorScreen() {
    var midtermInput by rememberSaveable { mutableStateOf("") }
    var finalInput by rememberSaveable { mutableStateOf("") }
    var midtermWeight by rememberSaveable { mutableIntStateOf(40) }

    // Any change to the input clears the result, so it never belongs to older numbers.
    var result by rememberSaveable { mutableStateOf<Int?>(null) }

    val midterm = midtermInput.toGradeOrNull()
    val final = finalInput.toGradeOrNull()
    val focus = LocalFocusManager.current

    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(stringResource(R.string.title), style = MaterialTheme.typography.headlineMedium)

            GradeField(
                label = stringResource(R.string.midterm_grade),
                value = midtermInput,
                imeAction = ImeAction.Next,
                onValueChange = {
                    midtermInput = it
                    result = null
                },
            )
            GradeField(
                label = stringResource(R.string.final_grade),
                value = finalInput,
                imeAction = ImeAction.Done,
                onValueChange = {
                    finalInput = it
                    result = null
                },
            )

            Text(stringResource(R.string.weights, midtermWeight, 100 - midtermWeight))
            Slider(
                value = midtermWeight.toFloat(),
                onValueChange = {
                    midtermWeight = it.roundToInt()
                    result = null
                },
                valueRange = 0f..100f,
            )

            Button(
                onClick = {
                    if (midterm != null && final != null) {
                        result = calculateGrade(midterm, final, midtermWeight).hundredths
                        focus.clearFocus()
                    }
                },
                enabled = midterm != null && final != null,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text(stringResource(R.string.calculate))
            }

            result?.let { ResultCard(Grade(it)) }
        }
    }
}

@Composable
private fun GradeField(
    label: String,
    value: String,
    imeAction: ImeAction,
    onValueChange: (String) -> Unit,
) {
    val isError = value.isNotEmpty() && value.toGradeOrNull() == null
    OutlinedTextField(
        value = value,
        onValueChange = { input -> onValueChange(input.filter { it in '0'..'9' }.take(3)) },
        label = { Text(label) },
        isError = isError,
        supportingText = { if (isError) Text(stringResource(R.string.grade_error)) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = imeAction),
        modifier = Modifier.fillMaxWidth(),
    )
}

@Composable
private fun ResultCard(grade: Grade) {
    Card(
        colors = CardDefaults.cardColors(containerColor = grade.letter.color, contentColor = Color.White),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = grade.letter.name,
                style = MaterialTheme.typography.displayMedium,
                fontWeight = FontWeight.Bold,
            )
            Text(stringResource(R.string.average, grade.average))
        }
    }
}

/** Dark enough for white text on top. */
private val LetterGrade.color: Color
    get() = when (this) {
        LetterGrade.AA, LetterGrade.BA, LetterGrade.BB -> Color(0xFF2E7D32)
        LetterGrade.CB, LetterGrade.CC -> Color(0xFF8D6E00)
        LetterGrade.DC, LetterGrade.DD -> Color(0xFFB75000)
        LetterGrade.FF -> Color(0xFFC62828)
    }

private fun String.toGradeOrNull(): Int? = toIntOrNull()?.takeIf { it in 0..100 }

@Preview(showBackground = true)
@Composable
private fun GradeCalculatorPreview() {
    GradeMateTheme {
        GradeCalculatorScreen()
    }
}
