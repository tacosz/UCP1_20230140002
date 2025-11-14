package com.example.ucp1.view

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.ui.res.painterResource
import com.example.ucp1.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.Button
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard

data class DataMK(
    val matkul: String,
    val angkatan: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfilePage (
    onLogoutButtonClick: () -> Unit,
    onAddButtonClick: () -> Unit
){
    val items = listOf(
        DataMK(
            matkul = "Techno Preneurship",
            angkatan = "2023_A"
        ),
        DataMK(
            matkul = "Tata Kelola Teknologi Informasi",
            angkatan = "2023_A"
        ),
        DataMK(
            matkul = "Manajemen Proyek",
            angkatan = "2023_A"
        ),
        DataMK(
            matkul = "Pengembangan Aplikasi Mobile",
            angkatan = "2023_A"
        ),
        DataMK(
            matkul = "Pengambangan Aplikasi Website",
            angkatan = "2023_A"
        ),
        DataMK(
            matkul = "Pengembangan Web Service",
            angkatan = "2023_A"
        ),
        DataMK(
            matkul = "Magang",
            angkatan = "2023_A"
        ),
        DataMK(
            matkul = "KKN",
            angkatan = "2023_A"
        )
    )

    Box(modifier = Modifier.fillMaxSize())
    {
        Scaffold(
            contentColor = Color.DarkGray,
            topBar = {
                TopAppBar(
                    title = {
                        Row (horizontalArrangement = Arrangement.End) {
                            Image(painterResource(R.drawable.nbl),
                                contentDescription = null,
                                contentScale = ContentScale.Fit,
                                modifier = Modifier
                                    .size(56.dp)
                                    .clip(CircleShape)
                            )
                            Column(verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.Start) {
                                Text(
                                    text = "Nabil Nasruddin Al Mutawakkil",
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color.DarkGray
                                )
                                Text(
                                    text = "20230140002",
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color.DarkGray
                                )
                            }
                        }
                    }
                )
            },
            bottomBar = {
                BottomAppBar {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedButton(
                            colors = ButtonDefaults.buttonColors(
                                contentColor = Color.White,
                                containerColor = Color.DarkGray
                            ),
                            onClick = onLogoutButtonClick,
                            modifier = Modifier.width(160.dp)
                        ) {
                            Text(
                                text = "Logout",
                                fontSize = 20.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        Button(colors = ButtonDefaults.buttonColors(
                            contentColor = Color.White,
                            containerColor = Color.DarkGray
                        ),
                            onClick = onAddButtonClick,
                            modifier = Modifier.width(160.dp)
                        )
                        {
                            Text(
                                text = "Add",
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 20.sp
                            )
                        }
                    }
                }
            }
        ) {
            isiRuang ->
            Box(modifier = Modifier
                .padding(isiRuang)
                .fillMaxSize())
            {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Presensi Kuliah",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.SemiBold,
                        textAlign = TextAlign.Center
                    )
                }
                LazyColumn(modifier = Modifier
                    .fillMaxSize()
                    .padding(start = 16.dp, end = 16.dp, top = 44.dp, bottom = 12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    items(items) { item ->
                        ElevatedCard(modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                            colors = CardDefaults.cardColors(Color.LightGray)
                        ) {
                            Column(modifier = Modifier.padding(start = 8.dp)) {
                                Text(
                                    text = "Mata Kuliah",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color.DarkGray
                                )
                                Text(
                                    text = item.matkul,
                                    fontSize = 16.sp,
                                    color = Color.Black
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Column(modifier = Modifier.padding(start = 8.dp)) {
                                Text(
                                    text = "Angkatan & Kelas",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = Color.DarkGray
                                )
                                Text(
                                    text = item.angkatan,
                                    fontSize = 16.sp,
                                    color = Color.Black
                                )
                            }
                        }

                    }
                }
            }
        }
    }
}