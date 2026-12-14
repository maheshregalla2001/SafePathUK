package uk.ac.tees.mad.s3654526.ui.saved

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.launch
import uk.ac.tees.mad.s3654526.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SavedPlacesScreen(
    onBack: () -> Unit,
    onOpenPlace: (Long) -> Unit,
    vm: SavedPlacesViewModel = viewModel()
) {
    val ctx = LocalContext.current
    val activity = ctx as FragmentActivity
    val scope = rememberCoroutineScope()

    var unlocked by rememberSaveable { mutableStateOf(false) }
    var message by remember { mutableStateOf<String?>(null) }
    var newName by remember { mutableStateOf("") }

    val places by vm.places.collectAsState()

    val locationPermission = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            scope.launch { addFromGps(ctx, newName, vm) { message = it } }
        } else {
            message = ctx.getString(R.string.saved_need_location)
        }
    }

    LaunchedEffect(Unit) {
        if (!unlocked) {
            showFingerprint(
                activity,
                onOk = { unlocked = true; message = null },
                onError = { message = it }
            )
        }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(stringResource(R.string.saved_title)) },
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
            if (!unlocked) {
                Text(
                    text = message ?: stringResource(R.string.saved_locked),
                    style = MaterialTheme.typography.bodyLarge
                )
                Button(onClick = {
                    showFingerprint(
                        activity,
                        onOk = { unlocked = true; message = null },
                        onError = { message = it }
                    )
                }) {
                    Text(stringResource(R.string.saved_try_again))
                }
                return@Column
            }

            OutlinedTextField(
                value = newName,
                onValueChange = { newName = it },
                label = { Text(stringResource(R.string.saved_name_hint)) },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    val perm = Manifest.permission.ACCESS_FINE_LOCATION
                    val granted = ContextCompat.checkSelfPermission(ctx, perm) ==
                        PackageManager.PERMISSION_GRANTED
                    if (granted) {
                        scope.launch { addFromGps(ctx, newName, vm) { message = it } }
                    } else {
                        locationPermission.launch(perm)
                    }
                },
                modifier = Modifier.fillMaxWidth().height(52.dp)
            ) {
                Icon(Icons.Filled.MyLocation, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text(stringResource(R.string.saved_add_here))
            }

            message?.let {
                Text(it, style = MaterialTheme.typography.bodyMedium)
            }

            if (places.isEmpty()) {
                Text(
                    text = stringResource(R.string.saved_empty),
                    style = MaterialTheme.typography.bodyMedium
                )
            } else {
                Text(
                    text = stringResource(R.string.saved_tap_hint),
                    style = MaterialTheme.typography.bodySmall
                )
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(items = places, key = { it.id }) { place ->
                        Card(
                            onClick = { onOpenPlace(place.id) },
                            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        place.name,
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                    Text(
                                        "%.4f, %.4f".format(place.lat, place.lng),
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                                IconButton(onClick = { vm.remove(place.id) }) {
                                    Icon(
                                        Icons.Filled.Delete,
                                        contentDescription = stringResource(R.string.saved_delete)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

private suspend fun addFromGps(
    ctx: android.content.Context,
    typedName: String,
    vm: SavedPlacesViewModel,
    onMessage: (String) -> Unit
) {
    val location = getCurrentLocation(ctx)
    if (location == null) {
        onMessage(ctx.getString(R.string.saved_no_gps))
        return
    }
    val name = typedName.ifBlank { ctx.getString(R.string.saved_default_name) }
    vm.add(name, location.latitude, location.longitude)
    onMessage(ctx.getString(R.string.saved_added))
}
