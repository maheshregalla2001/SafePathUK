package uk.ac.tees.mad.sxxxxxxxx.ui.areadetail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import uk.ac.tees.mad.sxxxxxxxx.R
import uk.ac.tees.mad.sxxxxxxxx.data.CachedCrime
import uk.ac.tees.mad.sxxxxxxxx.ui.theme.SafePathTheme

@Composable
fun AreaDetailScreen(onBack: () -> Unit, vm: AreaViewModel = viewModel()) {
    val state by vm.state.collectAsState()
    AreaDetailContent(state = state, onSearch = vm::search, onBack = onBack)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AreaDetailContent(state: AreaState, onSearch: (String) -> Unit, onBack: () -> Unit) {
    var postcode by rememberSaveable { mutableStateOf("") }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(stringResource(R.string.area_title)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.back)
                        )
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = postcode,
                onValueChange = { postcode = it },
                label = { Text(stringResource(R.string.area_postcode_hint)) },
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = { onSearch(postcode) }),
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = { onSearch(postcode) },
                enabled = !state.loading,
                modifier = Modifier.fillMaxWidth().height(52.dp)
            ) {
                Text(stringResource(R.string.area_search))
            }

            if (state.loading) {
                CircularProgressIndicator()
            }

            state.message?.let {
                Text(stringResource(it), color = MaterialTheme.colorScheme.error)
            }

            if (state.offline) {
                Text(
                    stringResource(R.string.area_offline),
                    color = MaterialTheme.colorScheme.error
                )
            }

            if (state.crimes.isNotEmpty()) {
                Text(
                    text = stringResource(
                        R.string.area_summary,
                        state.crimes.size,
                        state.postcode,
                        state.crimes.first().month
                    ),
                    style = MaterialTheme.typography.titleMedium
                )

                val counts = state.crimes.groupingBy { it.category }.eachCount()
                    .toList().sortedByDescending { it.second }

                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(counts) { (category, count) ->
                        Card {
                            Row(modifier = Modifier.fillMaxWidth().padding(12.dp)) {
                                Text(
                                    text = category.replace("-", " ")
                                        .replaceFirstChar { it.uppercase() },
                                    modifier = Modifier.weight(1f)
                                )
                                Text(count.toString(), style = MaterialTheme.typography.titleMedium)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun AreaDetailPreview() {
    val sample = listOf(
        CachedCrime(postcode = "TS13BA", category = "anti-social-behaviour", street = "On or near Albert Road", month = "2026-10"),
        CachedCrime(postcode = "TS13BA", category = "anti-social-behaviour", street = "On or near Linthorpe Road", month = "2026-10"),
        CachedCrime(postcode = "TS13BA", category = "bicycle-theft", street = "On or near Southfield Road", month = "2026-10")
    )
    SafePathTheme {
        AreaDetailContent(
            state = AreaState(postcode = "TS13BA", crimes = sample),
            onSearch = {},
            onBack = {}
        )
    }
}
