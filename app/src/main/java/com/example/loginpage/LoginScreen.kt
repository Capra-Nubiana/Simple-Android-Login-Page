package com.example.loginpage

import android.util.Log
import android.widget.Button
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.magnifier
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LoginScreen(){

    var FullName by remember {
        mutableStateOf("")
    }
    var email by remember {
        mutableStateOf("")
    }
    var NewPassword by remember {
        mutableStateOf("")
    }
    var ConfirmPassword by remember {
        mutableStateOf("")
    }


    Column (
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Image(
            painter = painterResource(id = R.drawable.agencify),
            contentDescription = "Agencify Logo",
            modifier = Modifier.size(100.dp)

        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(text = "Sign Up", fontSize = 20.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(4.dp))

        Text(text ="Please fill in your details")

        Spacer(modifier = Modifier.height(15.dp))

        OutlinedTextField(value = FullName, onValueChange = { FullName = it }, label = {
            Text(text = "Full name")
        })

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(value = email, onValueChange = {email = it}, label = {
            Text(text = "Email address")
        })

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(value = NewPassword, onValueChange = {NewPassword = it}, label = {
            Text(text = "New Password")
        })

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedTextField(value = ConfirmPassword, onValueChange = {ConfirmPassword = it}, label = {
            Text(text = "Confirm Password")
        })


        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            Log.i("Credentials", "Full Name : $FullName, Email : $email, New Password : $NewPassword, ConfirmPassword : $ConfirmPassword")
        }) {
            Text(text = "Sign Up",)
        }

        Spacer(modifier = Modifier.height(15.dp))

       Row (
           horizontalArrangement = Arrangement.Center,
           verticalAlignment =  Alignment.CenterVertically
       ){
           Text(text = "Already have an account?")

           TextButton(onClick = {}) {
               Text(text = "Sign in here")
           }
       }
    }
}