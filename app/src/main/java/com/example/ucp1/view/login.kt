package com.example.ucp1.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainPage(
    onLoginBtnClick : () -> Unit,

){
    var txtUname by remember { mutableStateOf(value = "") }
    var txtPass by remember { mutableStateOf(value = "") }

    var uname by remember { mutableStateOf(value = "") }
    var pass by remember { mutableStateOf(value = "") }
    var check by remember { mutableStateOf(false) }
    var showDialog by remember { mutableStateOf(false) }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = {showDialog = false},
            containerColor = Color.LightGray,
            icon = { Icon(Icons.Filled.Star,
                contentDescription = null,
                modifier = Modifier
                    .size(60.dp)) },
            title = {
                Column(modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "Attention!",
                        fontWeight = FontWeight.Bold,
                        fontSize = 24.sp
                    )
                    Text(text = "Apakah anda Menyetujui Syarat & Ketentuan?",
                        fontWeight = FontWeight.Medium,
                        fontSize = 16.sp
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        showDialog = false
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.DarkGray,
                        contentColor = Color.White
                    )
                ) {
                    Text(text = "Setuju", fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                }
            },
            dismissButton = {
                Button(
                    onClick = {
                        showDialog = false
                        check = false
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(size = 16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        contentColor = Color.DarkGray
                    )
                ) { Text(text = "Kembali", fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                }
            }
        )
    }
    Scaffold (modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(text = "Welcome to Our Page",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold)
                        },
                colors = TopAppBarDefaults.mediumTopAppBarColors(
                    containerColor = Color.DarkGray
                )
            )
        }) { isiRuang ->
        Column (modifier = Modifier.padding(paddingValues = isiRuang),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally) {
            OutlinedTextField(
                value = txtUname,
                singleLine = true,
                modifier = Modifier
                    .padding(top = 20.dp, start = 20.dp, end = 20.dp)
                    .fillMaxWidth(),
                label = { Text(text = "Username")},
                onValueChange = {txtUname = it},
                shape = RoundedCornerShape(12.dp)
            )

            OutlinedTextField(
                value = txtPass,
                singleLine = true,
                modifier = Modifier
                    .padding(top = 10.dp, start = 20.dp, end = 20.dp)
                    .fillMaxWidth(),
                label = { Text(text = "Password")},
                onValueChange = {txtPass = it},
                shape = RoundedCornerShape(12.dp)
            )
            Row(modifier = Modifier.padding(top = 10.dp, start = 60.dp).fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically)
            {
                Checkbox(checked = check,
                    onCheckedChange = { check = it
                        showDialog = true})
                Text(
                    text = "Menyetujui syarat & Ketentuan",
                    fontSize = 15.sp,
                    color = Color.DarkGray
                )
            }
            Spacer(modifier = Modifier.height(240.dp))
            Button(
                enabled = check,
                colors = ButtonDefaults.buttonColors(
                    contentColor = Color.White,
                    containerColor = Color.DarkGray
                ),
                onClick = onLoginBtnClick,
                modifier = Modifier.width(240.dp)
            ) {
                Text(text = "LOGIN",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold)
            }
        }
    }
}