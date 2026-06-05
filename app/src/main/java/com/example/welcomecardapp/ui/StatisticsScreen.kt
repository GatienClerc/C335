package com.example.welcomecardapp.ui

import android.R.attr.category
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import com.example.minidepenses.ui.CategoryBarChart
import com.example.minidepenses.ui.CategoryDonutChart
import com.example.minidepenses.ui.colorForCategory
import com.example.welcomecardapp.data.AppDatabase
import com.example.welcomecardapp.data.CategoryStat

@Composable
fun StatisticsScreen(
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val dao = remember {
        AppDatabase.getDatabase(context).expenseDao()
    }
    val totalCount by dao.countExpenses().collectAsState(initial = 0)
    val totalAmount by dao.getTotalAmount().collectAsState(initial = 0.0)
    val averageAmount by dao.getAverageAmount().collectAsState(initial = 0.0)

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

    val stats = listOf(
        CategoryStat(ExpenseCategories.FOOD, foodTotal ?: 0.0, foodCount),
        CategoryStat(ExpenseCategories.TRANSPORT, transportTotal ?: 0.0, transportCount),
        CategoryStat(ExpenseCategories.LEISURE, leisureTotal ?: 0.0, leisureCount),
        CategoryStat(ExpenseCategories.HEALTH, healthTotal ?: 0.0, healthCount),
        CategoryStat(ExpenseCategories.OTHER, otherTotal ?: 0.0, otherCount),
    )

    if (totalCount == 0) {
        Column {
            Text("Aucune dépense enregistrée.")
            Button(onClick = onBack) {
                Text("Retour")
            }
        }
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Spacer(modifier = Modifier.height(42.dp))

        Row {
            StatSummaryCard(
                title = "Total",
                value = "%.2f CHF".format(totalAmount),
                modifier = Modifier.weight(1f)
            )

            StatSummaryCard(
                title = "Nombre",
                value = totalCount.toString(),
                modifier = Modifier.weight(1f)
            )

            StatSummaryCard(
                title = "Moyenne",
                value = "%.2f CHF".format(averageAmount ?: 0.0),
                modifier = Modifier.weight(1f)
            )
        }

        Text(
            text = "Statistiques",
            style = MaterialTheme.typography.headlineMedium
        )

        CategoryDonutChart(stats=stats)
        CategoryBarChart(stats=stats)

        Spacer(modifier = Modifier.height(16.dp))

        stats.forEach {
            CategoryStatItem(stat = it)
            Spacer(modifier = Modifier.height(8.dp))
        }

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
    stat: CategoryStat
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(stat.category)
            Text("Nombre : ${stat.count}")
            Text("Total : %.2f CHF".format(stat.total))
        }
    }
}


@Composable
fun StatSummaryCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .padding(4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(text = title)
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}