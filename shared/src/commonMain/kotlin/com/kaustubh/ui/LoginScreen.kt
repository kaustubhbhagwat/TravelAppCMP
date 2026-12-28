package com.kaustubh.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kaustubh.widgets.TravenorCirCleImageButton
import com.kaustubh.widgets.TravenorSpacer
import com.kaustubh.widgets.TravenorTextField

@Composable
fun LoginScreen() {

    Scaffold {
        Column(modifier = Modifier.fillMaxSize().padding(it)) {
            TravenorSpacer(16.dp)
            TravenorCirCleImageButton(
                imageVector = Icons.Default.ArrowBack,
                contentDescription = "Back Arrow",
                modifier = Modifier,
                onClick = {},
            )
            TravenorSpacer(20.dp)
            Text(
                "Sign In Now", modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                textAlign = TextAlign.Center,
                fontSize = 32.sp
            )
            Text(
                "Please Sign In to continue with our app ",
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                textAlign = TextAlign.Center,
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
            )
            TravenorSpacer(26.dp)

            TravenorTextField(
                value = "", onValueChange = {},
                modifier = Modifier,
                placeholder = {
                    Text(
                        "Email Address",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onBackground.copy(0.7f)
                    )
                }
            )

            TravenorSpacer(20.dp)

            TravenorTextField(
                value = "" , onValueChange = {},
                modifier = Modifier,
                placeholder = {
                    Text(
                        "Password",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onBackground.copy(0.7f)
                    )
                },
                visualTransformation = PasswordVisualTransformation(),

                trailingIcon ={
                    Image(
                        imageVector = Icons.Default.Visibility,
                        contentDescription = "Password"
                    )
                }
            )
        }
    }
}

@Composable()
@Preview(showBackground = true)
fun LoginScreenPreview() {
    LoginScreen()
}