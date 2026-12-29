package com.kaustubh.ui.signin

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.kaustubh.widgets.TravenorCirCleImageButton
import com.kaustubh.widgets.TravenorSpacer
import com.kaustubh.widgets.TravenorTextField

@Composable
fun LoginScreen() {

    var passwordVisibility by remember { mutableStateOf(false) }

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
                value = "", onValueChange = {},
                modifier = Modifier,
                placeholder = {
                    Text(
                        "Password",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onBackground.copy(0.7f)
                    )
                },
                visualTransformation = if (passwordVisibility) VisualTransformation.None else PasswordVisualTransformation(),
                trailingIcon = {
                    Image(
                        imageVector = if (!passwordVisibility) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                        contentDescription = "Password Icon",
                        modifier = Modifier.size(48.dp).padding(12.dp).clickable {
                            passwordVisibility = !passwordVisibility
                        }
                    )
                }
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
            ) {
                Spacer(modifier = Modifier.weight(1f))
                TextButton(onClick = {}, modifier = Modifier.padding(16.dp)) {
                    Text(
                        "Forgot Password",
                        modifier = Modifier,
                        textAlign = TextAlign.End,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Button(
                onClick = {},
                modifier = Modifier.fillMaxWidth().padding(12.dp),
                shape = RoundedCornerShape(12.dp),
            ) {
                Text("Sign In", modifier = Modifier.padding(vertical = 8.dp))
            }

            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Don't Have an account",
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )

                TextButton(onClick = {}) {
                    Text("Sign Up", color = MaterialTheme.colorScheme.primary)
                }
            }
        }
    }
}

@Composable()
@Preview(showBackground = true)
fun LoginScreenPreview() {
    LoginScreen()
}