package com.kam.mycalculatorapp

import net.objecthunter.exp4j.ExpressionBuilder
import android.graphics.Paint.Style
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun calculator() {
    val context = LocalContext.current
    val display = remember {
        mutableStateOf("")
    }
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "My Calculator",
            style = TextStyle(
                fontFamily = FontFamily.Cursive,
                fontSize = 32.sp
            ),
            modifier = Modifier.padding(16.dp)
        )
        OutlinedTextField(
            value = display.value,
            onValueChange = {},
            readOnly = true,
            modifier = Modifier.padding(16.dp)
        )

        Box(
            modifier = Modifier
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row {
                    Button(onClick = { display.value = "" }) {
                        Text(text = "C")
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Button(onClick = { display.value = display.value + "+" }) {
                        Text(text = "+")
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Button(onClick = { display.value = display.value + "-" }) {
                        Text(text = "-")
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Button(onClick = { display.value = display.value.dropLast(1) }) {
                        Text(text = "X")
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                Row {
                    Button(onClick = { display.value = display.value + "1" }) {
                        Text(text = "1")
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Button(onClick = { display.value = display.value + "2" }) {
                        Text(text = "2")
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Button(onClick = { display.value = display.value + "3" }) {
                        Text(text = "3")
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Button(onClick = { display.value = display.value + "*" }) {
                        Text(text = "*")
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                Row {
                    Button(onClick = { display.value = display.value + "4" }) {
                        Text(text = "4")
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Button(onClick = { display.value = display.value + "5" }) {
                        Text(text = "5")
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Button(onClick = { display.value = display.value + "6" }) {
                        Text(text = "6")
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Button(onClick = { display.value = display.value + "/" }) {
                        Text(text = "/")
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                Row {
                    Button(onClick = { display.value = display.value + "7" }) {
                        Text(text = "7")
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Button(onClick = { display.value = display.value + "8" }) {
                        Text(text = "8")
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Button(onClick = { display.value = display.value + "9" }) {
                        Text(text = "9")
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Button(onClick = { display.value = display.value + "." }) {
                        Text(text = ".")
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                Row {

                    Button(onClick = { display.value = display.value + "0" }) {
                        Text(text = "0")
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Button(onClick = {
                        try {
                            val result = ExpressionBuilder(display.value).build().evaluate()
                            display.value = result.toString()
                        } catch (e: IllegalArgumentException) {
                            Toast.makeText(context, e.message, Toast.LENGTH_SHORT).show()
                        }
                    }) {
                        Text(text = "=")
                    }

                }
            }
        }
    }

}

@Preview(showBackground = true)
@Composable
fun calculatorPreview() {
    calculator()
}