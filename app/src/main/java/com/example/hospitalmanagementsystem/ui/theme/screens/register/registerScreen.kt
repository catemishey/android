package com.example.hospitalmanagementsystem.ui.theme.screens.register

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Icon

import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.hospitalmanagementsystem.R
import com.example.hospitalmanagementsystem.data.AuthViewModel

@Composable
fun RegisterScreen(navController: NavController){
    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmpassword by remember { mutableStateOf("") }
    val authViewModel: AuthViewModel= viewModel()
    val context = LocalContext.current
    Column(modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center){
        Image(
            painter= painterResource(id=R.drawable.jeep),
            contentDescription = "Logo",
            modifier = Modifier
                .size(140.dp)
                .clip(CircleShape)
                .border(2.dp, Color.White,CircleShape)
                .shadow(4.dp,CircleShape))
        Text(text="Register Here",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color=Color.Red)
        OutlinedTextField(
            value = username,
            onValueChange = {username=it},
            label={Text(text="Enter Username")},
            placeholder ={Text(text = "please enter Username")},
            leadingIcon = { Icon(Icons.Default.Username,contentDescription = null) }
        )

        OutlinedTextField(
            value = email,
            onValueChange = {email = it},
            label = {Text(text = "Enter email")},
            placeholder = {Text(text = "please enter email")},
            leadingIcon = {Icon(Icons.Default.Email,contentDescription = null)})
        OutlinedTextField(
            value = password,
            onValueChange = {password = it},
            label={Text(text="Enter password")},
            placeholder = {Text(text = "please enter password")},
            leadingIcon = {Icon(Icons.Default.Lock,contentDescription = null)})

        OutlinedTextField(
            value = password,
            onValueChange = {password=it},
            label={Text(text = "Confirm password")},
            placeholder = {Text(text ="please confirm password" )},
            leadingIcon = {Icon(Icons.Default.Check,contentDescription = null)})


        Button(onClick = {authViewModel.signup(
            username=username,
             password = password,
            confirmpassword=confirmpassword,
             navController=navController,
             context = context)}) {Text(text = "Register") }
        Row{
            Text(text = "Already Registered?", color = Color.Red)
            Spacer(modifier = Modifier.width(5.dp))
            Text(text = "Login here",color=Color.Blue)






        }
    }}
@Preview(showBackground=true, showSystemUi =true)
@Composable
fun RegisterScreenPreview(){
    RegisterScreen(rememberNavController())
}