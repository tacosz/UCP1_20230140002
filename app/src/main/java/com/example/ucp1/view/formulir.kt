package com.example.ucp1.view

import androidx.compose.foundation.background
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
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.time.ZoneId
import java.time.LocalDate
import java.time.temporal.TemporalAdjusters
import java.time.DayOfWeek
import androidx.compose.material3.SelectableDates
import java.time.Instant


private fun convertMillisToDate(millis: Long): String {
    val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    return formatter.format(Date(millis))
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormPage(
    onProfileBtnClick: () -> Unit,
){
    var txtMatkul by remember { mutableStateOf("") }
    var txtAngkatan by remember { mutableStateOf("") }
    var txtTgl by remember { mutableStateOf("") }
    var txtTime by remember { mutableStateOf("") }
    var txtDosen by remember { mutableStateOf("") }
    var txtMateri by remember { mutableStateOf("") }

    var kuliah by remember { mutableStateOf("") }
    var tahun by remember { mutableStateOf("") }
    var waktu by remember { mutableStateOf("") }

    var dosenError by remember { mutableStateOf(false) }
    var materiError by remember { mutableStateOf(false) }

    val matkul: List<String> = listOf("Pengembangan Aplikasi Mobile", "Technopreneurship", "Manajemen Proyek")
    val angkatan: List<String> = listOf("2022", "2023", "2024")
    var tgl by remember { mutableStateOf("") }
    val time: List<String> = listOf("08.50-11.30", "13.20-16.20")
    var dosen by remember { mutableStateOf("") }
    var materi by remember { mutableStateOf("") }
    var dropdown by remember { mutableStateOf(false) }
    var dropdown2 by remember { mutableStateOf(false) }
    var showDatePicker by remember { mutableStateOf(false) }
    var showDialog by remember { mutableStateOf(false) }

    val isAngkatanEnabled = txtMatkul.isNotEmpty()
    val isTglEnabled = txtAngkatan.isNotEmpty()
    val isTimeEnabled = txtTgl.isNotEmpty()
    val isDosenEnabled = txtTime.isNotEmpty()
    val isMateriEnabled = txtDosen.isNotEmpty()

    val zonaWaktu = ZoneId.of("Asia/Jakarta")
    val (awalMinggu, akhirMinggu) = remember {
        val today = LocalDate.now(zonaWaktu)
        val start = today.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
        val end = today.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY))
        Pair(start, end)
    }
    val zonaUTC = ZoneId.of("UTC")
    val selectableDates = remember (awalMinggu, akhirMinggu) {
        object : SelectableDates {
            override fun isSelectableDate(utcTimeMillis: Long): Boolean {
                val tanggalTerpilih = Instant.ofEpochMilli(utcTimeMillis)
                    .atZone(zonaWaktu)
                    .toLocalDate()
                return !tanggalTerpilih.isBefore(awalMinggu) && !tanggalTerpilih.isAfter(akhirMinggu)
            }
        }
    }
    val datePickerState = rememberDatePickerState(selectableDates = selectableDates)

    if (showDatePicker) {
        DatePickerDialog(
            onDismissRequest = {showDatePicker = false},
            confirmButton = {
                TextButton(onClick = {
                    showDatePicker = false
                    datePickerState.selectedDateMillis?.let {
                        txtTgl = convertMillisToDate(it)
                    }
                }) {
                    Text("Chose")
                }
            },
            dismissButton = {
                TextButton(onClick = {showDatePicker = false}) {
                    Text(text = "Cancel")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
    if (showDialog) {
        AlertDialog(
            onDismissRequest = {showDialog = false},
            icon = {Icon(Icons.Filled.CheckCircle,
                contentDescription = null,
                modifier = Modifier
                    .size(64.dp))},
            title = {
                Column(modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "Berhasil", fontWeight = FontWeight.Bold, fontSize = 24.sp)
                    Text(text = "Data Berhasil Disimpan", fontWeight = FontWeight.Normal, fontSize = 16.sp)
                }
            },
            text = {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(text = "Mata Kuliah", fontWeight = FontWeight.Bold, fontSize = 16.sp, )
                    Text(text = txtMatkul, fontWeight = FontWeight.Medium, fontSize = 16.sp, )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "Angkatan", fontWeight = FontWeight.Bold, fontSize = 16.sp, )
                    Text(text = txtAngkatan, fontWeight = FontWeight.Medium, fontSize = 16.sp, )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "Tanggal", fontWeight = FontWeight.Bold, fontSize = 16.sp, )
                    Text(text = txtTgl, fontWeight = FontWeight.Medium, fontSize = 16.sp, )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "Jam", fontWeight = FontWeight.Bold, fontSize = 16.sp, )
                    Text(text = txtTime, fontWeight = FontWeight.Medium, fontSize = 16.sp, )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "Dosen", fontWeight = FontWeight.Bold, fontSize = 16.sp, )
                    Text(text = txtDosen, fontWeight = FontWeight.Medium, fontSize = 16.sp, )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(text = "Materi", fontWeight = FontWeight.Bold, fontSize = 16.sp, )
                    Text(text = txtMateri, fontWeight = FontWeight.Medium, fontSize = 16.sp, )
                }
            },
            confirmButton = {
                Button(onClick = onProfileBtnClick,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.DarkGray,
                        contentColor = Color.White
                    )) {
                    Text("Ok",  fontWeight = FontWeight.ExtraBold, fontSize = 14.sp)
                }
            }
        )
    }
    Column(
        modifier = Modifier
            .padding(top = 60.dp, bottom = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Form Add Presence",
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color.DarkGray
        )
        Card(
            modifier = Modifier
                .padding(top = 12.dp, start = 24.dp, end = 24.dp, bottom = 80.dp)
                .align(Alignment.CenterHorizontally),
            colors = CardDefaults.cardColors(Color.LightGray)
        ) {
            Column(
                modifier = Modifier
                    .padding(20.dp),
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Nama Mata Kuliah",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    ExposedDropdownMenuBox(
                        expanded = dropdown,
                        onExpandedChange = {dropdown = it},
                        modifier = Modifier.fillMaxWidth()

                    ) {
                        TextField(
                            value = txtMatkul,
                            onValueChange = {},
                            readOnly = true,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .menuAnchor(),
                            label = {Text("Pilih Mata Kuliah")},
                            trailingIcon = {
                                Icon(Icons.Filled.KeyboardArrowDown,
                                    contentDescription = null)
                            }
                        )
                        ExposedDropdownMenu(
                            expanded = dropdown,
                            modifier = Modifier
                                .background(Color.LightGray),
                            onDismissRequest = {dropdown = false}
                        ) {
                            matkul.forEach { item ->
                                DropdownMenuItem(
                                    text = {Text(text = item)},
                                    onClick = {
                                        txtMatkul = item
                                        dropdown = false
                                    },
                                )
                            }
                        }
                    }
                }
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Angkatan",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 18.sp
                    )
                    ExposedDropdownMenuBox(
                        expanded = dropdown2,
                        onExpandedChange = {
                            if (isAngkatanEnabled) {
                                dropdown2 = it
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        TextField(
                            value = txtAngkatan,
                            enabled = isAngkatanEnabled,
                            onValueChange = {},
                            readOnly = true,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .menuAnchor(),
                            label = {Text("Pilih Angkatan")},
                            trailingIcon = {
                                Icon(Icons.Filled.KeyboardArrowDown,
                                    contentDescription = null)
                            },
                        )
                        ExposedDropdownMenu(
                            expanded = dropdown2,
                            modifier = Modifier
                                .background(Color.LightGray),
                            onDismissRequest = {dropdown2 = false}
                        ) {
                            angkatan.forEach { item ->
                                DropdownMenuItem(
                                    text = {Text(text = item)},
                                    onClick = {
                                        txtAngkatan = item
                                        dropdown2 = false
                                    }
                                )
                            }
                        }
                    }
                }
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Tanggal",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 18.sp
                    )
                    TextField(
                        value = txtTgl,
                        onValueChange = {txtTgl = it},
                        label = { Text("Pilih Tanggal") },
                        readOnly = true,
                        enabled = isTglEnabled,
                        shape = RoundedCornerShape(12.dp),
                        trailingIcon = {
                            IconButton(onClick = {if (isTglEnabled) showDatePicker = true}) {
                                Icon(
                                    Icons.Filled.DateRange, contentDescription = "Pilih Tanggal"
                                )
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Jam",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Column {
                        time.forEach {item ->
                            Row(modifier = Modifier
                                .selectable(
                                    selected = txtTime == item,
                                    onClick = {if (isTimeEnabled) txtTime = item}
                                ), verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(
                                    selected = txtTime == item,
                                    onClick = {if (isTimeEnabled) txtTime = item}
                                )
                                Text(
                                    text = item,
                                    fontWeight = FontWeight.Normal,
                                    fontSize = 16.sp
                                )
                            }
                        }
                    }
                }
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Dosen",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    TextField(
                        value = txtDosen,
                        enabled = isDosenEnabled,
                        singleLine = true,
                        onValueChange = {
                            txtDosen = it
                            dosenError = false
                        },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth(),
                        isError = dosenError
                    )
                    if (dosenError) {
                        Text(
                            "Tidak boleh diisi menggunakan Angka",
                            color = Color.Red,
                            fontSize = 12.sp
                        )
                    }
                }
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Materi",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    TextField(
                        value = txtMateri,
                        enabled = isMateriEnabled,
                        onValueChange = {
                            txtMateri = it
                            materiError = false
                        },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth(),
                        isError = materiError
                    )
                    if (materiError) {
                        Text(
                            "Tidak boleh diisi angka",
                            color = Color.Red,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }
        Row(
            modifier = Modifier
                .padding(top = 20.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedButton(
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.DarkGray,
                    contentColor = Color.White
                ),
                onClick = onProfileBtnClick,
                modifier = Modifier.width(160.dp),
            ) {
                Text(
                    "Kembali",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Button(
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.DarkGray,
                    contentColor = Color.White
                ),
                enabled = txtMatkul.isNotEmpty() &&
                        txtAngkatan.isNotEmpty() &&
                        txtTgl.isNotEmpty() &&
                        txtTime.isNotEmpty() &&
                        txtDosen.isNotEmpty(),
                onClick = {
                    val dosenNumeric = txtDosen.any { it.isDigit() }
                    val materiNumeric = txtMateri.any { it.isDigit() }

                    dosenError = dosenNumeric
                    materiError = materiNumeric

                    if (!dosenNumeric && !materiNumeric) {
                        showDialog = true
                    }
                },
                modifier = Modifier.width(160.dp),
            ) {
                Text(
                    "Tambah",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
