package com.example.travelplanner.ui.components

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Place
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.IconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImagePainter
import coil.compose.rememberAsyncImagePainter
import coil.request.ImageRequest
import com.example.travelplanner.domain.model.PlaceCard
import com.example.travelplanner.domain.model.Tag
import com.example.travelplanner.util.mapsQueryForPlaceCard
import com.example.travelplanner.util.normalizeImageUrl
import com.example.travelplanner.util.openInMaps
import com.example.travelplanner.util.placeLocationLabel

private const val PLACE_CARD_IMAGE_TAG = "PlaceCardImage"

private fun notesPreview(notes: String?, maxChars: Int = 100): String {
    val n = notes?.trim().orEmpty()
    if (n.isEmpty()) return ""
    return if (n.length <= maxChars) n else n.take(maxChars).trimEnd() + "…"
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PlaceCardRow(
    card: PlaceCard,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    tags: List<Tag> = emptyList(),
    assignmentLabel: String? = null,
    onRemoveFromTrip: (() -> Unit)? = null
) {
    val context = LocalContext.current
    val mapsQuery = remember(card.id, card.address, card.cityName, card.stateOrRegion, card.country) {
        mapsQueryForPlaceCard(card)
    }
    val location = placeLocationLabel(card)
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            PlaceCardThumbnail(
                imageUrl = card.imageUrl,
                websiteUrl = card.websiteUrl,
                modifier = Modifier
                    .width(108.dp)
                    .height(108.dp)
            )
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = card.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f, fill = false)
                    )
                    VisitedBadge(card.isVisited)
                }
                if (assignmentLabel != null) {
                    Text(
                        text = assignmentLabel,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.tertiary
                    )
                }
                if (!card.category.isNullOrBlank() || tags.isNotEmpty()) {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        if (!card.category.isNullOrBlank()) {
                            Surface(
                                shape = MaterialTheme.shapes.small,
                                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f)
                            ) {
                                Text(
                                    text = card.category!!.trim(),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                        tags.forEach { tag ->
                            Surface(
                                shape = MaterialTheme.shapes.small,
                                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f)
                            ) {
                                Text(
                                    text = tag.name,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                }
                val preview = notesPreview(card.notes)
                if (preview.isNotEmpty()) {
                    Text(
                        text = preview,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                PlaceCardLocationOrMapsLine(
                    mapsQuery = mapsQuery,
                    locationLabel = location.takeIf { mapsQuery == null },
                    style = PlaceCardLocationStyle.Row,
                    onOpenMaps = { openInMaps(context, it) }
                )
            }
            if (onRemoveFromTrip != null) {
                IconButton(onClick = onRemoveFromTrip) {
                    Icon(
                        Icons.Outlined.Close,
                        contentDescription = "Remove from trip"
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PlaceCardGridTile(
    card: PlaceCard,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    tags: List<Tag> = emptyList(),
    assignmentLabel: String? = null
) {
    val context = LocalContext.current
    val mapsQuery = remember(card.id, card.address, card.cityName, card.stateOrRegion, card.country) {
        mapsQueryForPlaceCard(card)
    }
    val location = placeLocationLabel(card)
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            PlaceCardThumbnail(
                imageUrl = card.imageUrl,
                websiteUrl = card.websiteUrl,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1.2f)
            )
            Column(
                modifier = Modifier.padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = card.title,
                        style = MaterialTheme.typography.titleSmall,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    VisitedBadge(card.isVisited)
                }
                if (assignmentLabel != null) {
                    Text(
                        text = assignmentLabel,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.tertiary
                    )
                }
                if (!card.category.isNullOrBlank() || tags.isNotEmpty()) {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        if (!card.category.isNullOrBlank()) {
                            Text(
                                text = card.category!!.trim(),
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        tags.forEach { tag ->
                            Surface(
                                shape = MaterialTheme.shapes.extraSmall,
                                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)
                            ) {
                                Text(
                                    text = tag.name,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }
                }
                val preview = notesPreview(card.notes, 60)
                if (preview.isNotEmpty()) {
                    Text(
                        text = preview,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                PlaceCardLocationOrMapsLine(
                    mapsQuery = mapsQuery,
                    locationLabel = location.takeIf { mapsQuery == null },
                    style = PlaceCardLocationStyle.Grid,
                    onOpenMaps = { openInMaps(context, it) }
                )
            }
        }
    }
}

private enum class PlaceCardLocationStyle { Row, Grid }

@Composable
private fun PlaceCardLocationOrMapsLine(
    mapsQuery: String?,
    locationLabel: String?,
    style: PlaceCardLocationStyle,
    onOpenMaps: (String) -> Unit
) {
    val typography = when (style) {
        PlaceCardLocationStyle.Row -> MaterialTheme.typography.labelMedium
        PlaceCardLocationStyle.Grid -> MaterialTheme.typography.labelSmall
    }
    when {
        mapsQuery != null -> {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onOpenMaps(mapsQuery) }
                    .semantics {
                        contentDescription = "Open address in maps: $mapsQuery"
                    },
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.LocationOn,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = mapsQuery,
                    style = typography,
                    color = MaterialTheme.colorScheme.primary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f, fill = false)
                )
            }
        }
        locationLabel != null -> {
            Text(
                text = locationLabel,
                style = typography,
                color = MaterialTheme.colorScheme.secondary
            )
        }
    }
}

@Composable
private fun PlaceCardThumbnail(
    imageUrl: String?,
    websiteUrl: String?,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val shape = MaterialTheme.shapes.medium
    val normalized = remember(imageUrl, websiteUrl) {
        val n = normalizeImageUrl(imageUrl, websiteUrl)
        if (!imageUrl.isNullOrBlank() && n == null) {
            Log.d(
                PLACE_CARD_IMAGE_TAG,
                "normalize failed original=$imageUrl website=$websiteUrl"
            )
        }
        n
    }

    if (normalized.isNullOrBlank()) {
        PlaceCardImageFallback(modifier = modifier, shape = shape)
    } else {
        val request = remember(normalized) {
            ImageRequest.Builder(context)
                .data(normalized)
                .crossfade(true)
                .listener(
                    onError = { _, result ->
                        Log.w(
                            PLACE_CARD_IMAGE_TAG,
                            "Coil error url=$normalized original=$imageUrl website=$websiteUrl",
                            result.throwable
                        )
                    },
                    onSuccess = { _, _ ->
                        Log.d(
                            PLACE_CARD_IMAGE_TAG,
                            "Coil success url=$normalized (original=$imageUrl)"
                        )
                    }
                )
                .build()
        }
        val painter = rememberAsyncImagePainter(model = request)
        // Coil must draw the painter (via Image) while loading; if Image is only composed on
        // Success, the request never finishes and the state stays Loading forever.
        when (val state = painter.state) {
            is AsyncImagePainter.State.Error -> {
                PlaceCardImageFallback(modifier = modifier, shape = shape)
            }
            else -> {
                Box(
                    modifier = modifier.clip(shape)
                ) {
                    Image(
                        painter = painter,
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                    if (state !is AsyncImagePainter.State.Success) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(MaterialTheme.colorScheme.surfaceVariant),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(28.dp),
                                strokeWidth = 2.dp
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PlaceCardImageFallback(
    modifier: Modifier = Modifier,
    shape: Shape
) {
    Box(
        modifier = modifier
            .clip(shape)
            .background(MaterialTheme.colorScheme.surfaceVariant),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(12.dp)
        ) {
            Icon(
                imageVector = Icons.Outlined.Image,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.55f),
                modifier = Modifier.size(36.dp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "No image",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.85f)
            )
        }
    }
}

@Composable
private fun VisitedBadge(visited: Boolean) {
    val bg = if (visited) {
        MaterialTheme.colorScheme.primaryContainer
    } else {
        MaterialTheme.colorScheme.surfaceVariant
    }
    val fg = if (visited) {
        MaterialTheme.colorScheme.onPrimaryContainer
    } else {
        MaterialTheme.colorScheme.onSurfaceVariant
    }
    Surface(shape = MaterialTheme.shapes.extraSmall, color = bg) {
        Row(
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = Icons.Outlined.Place,
                contentDescription = null,
                modifier = Modifier.height(14.dp),
                tint = fg.copy(alpha = 0.85f)
            )
            Text(
                text = if (visited) "Visited" else "To visit",
                style = MaterialTheme.typography.labelSmall,
                color = fg
            )
        }
    }
}
