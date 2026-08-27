package com.example.badminton_midterm

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.badminton_midterm.data.TrainingDay
import com.example.badminton_midterm.data.trainingDays
import com.example.badminton_midterm.ui.theme.Badminton_MidtermTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Badminton_MidtermTheme() { // Fixed Theme Name
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    BadmintonApp()
                }
            }
        }
    }
}

@Composable
fun BadmintonApp() {
    var expandedCardIndex by remember { mutableStateOf<Int?>(null) }
    var completedDays by remember { mutableStateOf(setOf<Int>()) }
    var selectedFilter by remember { mutableStateOf("All") }

    // 👉 1. สร้าง State สำหรับเก็บข้อความที่พิมพ์ค้นหา
    var searchQuery by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            BadmintonTopAppBar()
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            val completedCount = completedDays.size
            val totalCount = trainingDays.size

            ProgressHeader(
                completedCount = completedCount,
                totalCount = totalCount,
                modifier = Modifier.fillMaxWidth()
            )

            // 👉 2. เพิ่มช่อง Search Bar ตรงนี้
            androidx.compose.material3.OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Search training days...") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                singleLine = true
            )

            // แถบปุ่มกด Filter (All, Completed, Incomplete)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterButton(
                    text = "All",
                    isSelected = selectedFilter == "All",
                    onClick = { selectedFilter = "All" }
                )
                FilterButton(
                    text = "Completed",
                    isSelected = selectedFilter == "Completed",
                    onClick = { selectedFilter = "Completed" }
                )
                FilterButton(
                    text = "Incomplete",
                    isSelected = selectedFilter == "Incomplete",
                    onClick = { selectedFilter = "Incomplete" }
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            // 👉 3. อัปเดต .filter() ให้กรองทั้งสถานะ (Filter) และข้อความค้นหา (Search) พร้อมกัน
            val filteredDays = trainingDays.filter { day ->
                val isCompleted = completedDays.contains(day.dayNumber)

                // เช็คสถานะปุ่ม Filter
                val matchesFilter = when (selectedFilter) {
                    "Completed" -> isCompleted
                    "Incomplete" -> !isCompleted
                    else -> true
                }

                // ดึงชื่อหัวข้อมาเทียบกับคำค้นหา (รองรับทั้งพิมพ์เล็ก/ใหญ่)
                val titleText = stringResource(day.titleResourceId)
                val dayString = "Day ${day.dayNumber}"

                val matchesSearch = searchQuery.isBlank() ||
                        titleText.contains(searchQuery, ignoreCase = true) ||
                        dayString.contains(searchQuery, ignoreCase = true)

                matchesFilter && matchesSearch
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                itemsIndexed(filteredDays) { index, day ->
                    val isExpanded = expandedCardIndex == index
                    val isCompleted = completedDays.contains(day.dayNumber)

                    TrainingDayItem(
                        trainingDay = day,
                        isExpanded = isExpanded,
                        isCompleted = isCompleted,
                        onCardClick = {
                            expandedCardIndex = if (isExpanded) null else index
                        },
                        onCheckedChange = { checked ->
                            completedDays = if (checked) {
                                completedDays + day.dayNumber
                            } else {
                                completedDays - day.dayNumber
                            }
                        },
                        modifier = Modifier
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                            .fillMaxWidth()
                    )
                }
            }
        }
    }
}


@Composable
fun TrainingDayItem(
    trainingDay: TrainingDay,
    isExpanded: Boolean,
    isCompleted: Boolean,
    onCardClick: () -> Unit,
    onCheckedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        onClick = onCardClick
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
            ) {
                Text(
                    text = "Day ${trainingDay.dayNumber}",
                    style = MaterialTheme.typography.titleMedium
                )

                // Checkbox และ ลูกศร
                Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                    Checkbox(
                        checked = isCompleted,
                        onCheckedChange = onCheckedChange
                    )

                    Icon(
                        imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                        contentDescription = null
                    )
                }
            }

            Text(
                text = stringResource(trainingDay.titleResourceId),
                style = MaterialTheme.typography.headlineSmall
            )

            if (isExpanded) {
                Spacer(modifier = Modifier.height(8.dp))

                Image(
                    painter = painterResource(id = trainingDay.imageResourceId),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = stringResource(trainingDay.descriptionResourceId),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}
@Composable
private fun BadmintonItemButton(
    expanded: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    IconButton(
        onClick = onClick,
        modifier = modifier
    ) {
        Icon(
            // Changed icons to the built-in ones so they don't show up red
            imageVector = if (expanded) Icons.Filled.ExpandMore else Icons.Filled.ExpandLess,
            contentDescription = "Expand to see details",
            tint = MaterialTheme.colorScheme.secondary
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BadmintonTopAppBar(modifier: Modifier = Modifier) {
    CenterAlignedTopAppBar(
        title = {
            Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.headlineMedium            )
        },
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun BadmintonPreview() {
    Badminton_MidtermTheme (darkTheme = false) { // Fixed Theme Name
        BadmintonApp()
    }
}

@Preview(showBackground = true)
@Composable
fun BadmintonDarkThemePreview() {
    Badminton_MidtermTheme(darkTheme = true) { // Fixed Theme Name
        BadmintonApp()
    }
}
@Composable
fun ProgressHeader(completedCount: Int, totalCount: Int, modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(16.dp)) {
        Text(
            text = "Progress: $completedCount / $totalCount Completed",
            style = MaterialTheme.typography.titleMedium
        )
        Spacer(modifier = Modifier.height(8.dp))
        LinearProgressIndicator(
            progress = { completedCount.toFloat() / totalCount.toFloat() },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
        )
    }
}
@Composable
fun FilterButton(text: String, isSelected: Boolean, onClick: () -> Unit) {
    androidx.compose.material3.FilterChip(
        selected = isSelected,
        onClick = onClick,
        label = { Text(text) }
    )
}