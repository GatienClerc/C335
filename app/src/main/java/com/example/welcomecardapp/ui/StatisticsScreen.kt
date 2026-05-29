package com.example.welcomecardapp.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.welcomecardapp.data.AppDatabase

@Composable
fun StatisticsScreen(
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val dao = remember {
        AppDatabase.getDatabase(context).expenseDao()
    }
    val foodCount by dao.countByCategory(ExpenseCategories.FOOD).collectAsState(initial = 0)
    val foodTotal by dao.getTotalByCategory(ExpenseCategories.FOOD).collectAsState(initial = 0.0)

    val transportCount by dao.countByCategory(ExpenseCategories.TRANSPORT).collectAsState(initial = 0)
    val transportTotal by dao.getTotalByCategory(ExpenseCategories.TRANSPORT).collectAsState(initial = 0.0)

    val leisureCount by dao.countByCategory(ExpenseCategories.LEISURE).collectAsState(initial = 0)
    val leisureTotal by dao.getTotalByCategory(ExpenseCategories.LEISURE).collectAsState(initial = 0.0)

    val healthCount by dao.countByCategory(ExpenseCategories.HEALTH).collectAsState(initial = 0)
    val healthTotal by dao.getTotalByCategory(ExpenseCategories.HEALTH).collectAsState(initial = 0.0)

    val otherCount by dao.countByCategory(ExpenseCategories.OTHER).collectAsState(initial = 0)
    val otherTotal by dao.getTotalByCategory(ExpenseCategories.OTHER).collectAsState(initial = 0.0)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Statistiques",
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier = Modifier.height(16.dp))

        CategoryStatItem(
            title = ExpenseCategories.FOOD,
            count = foodCount,
            total = foodTotal
        )
        Spacer(modifier = Modifier.height(8.dp))

        CategoryStatItem(
            title = ExpenseCategories.TRANSPORT,
            count = transportCount,
            total = transportTotal
        )
        Spacer(modifier = Modifier.height(8.dp))

        CategoryStatItem(
            title = ExpenseCategories.LEISURE,
            count = leisureCount,
            total = leisureTotal
        )
        Spacer(modifier = Modifier.height(8.dp))

        CategoryStatItem(
            title = ExpenseCategories.HEALTH,
            count = healthCount,
            total = healthTotal
        )
        Spacer(modifier = Modifier.height(8.dp))

        CategoryStatItem(
            title = ExpenseCategories.OTHER,
            count = otherCount,
            total = otherTotal
        )

        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Retour")
        }
    }
}

@Composable
fun CategoryStatItem(
    title: String,
    count: Int,
    total: Double?
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(title)
            Text("Nombre : $count")
            Text("Total : %.2f CHF".format(total ?: 0.0))
        }
    }
}