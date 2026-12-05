@Composable
private fun TrackMetadata(title: String, artist: String, album: String) {
    Text(
        title,
        color = Crate.Text,
        fontSize = 21.sp,
        fontWeight = FontWeight.Bold,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis,
        textAlign = TextAlign.Center
    )

    Spacer(Modifier.height(3.dp))

    Text(
        listOf(artist, album)
            .filter { it.isNotBlank() }
            .joinToString(" · ")
            .ifBlank { "Unknown artist" },
        color = Crate.Muted,
        fontSize = 13.sp,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        textAlign = TextAlign.Center
    )
}

@Composable
private fun InfoLine(label: String, value: String) {
    Row(Modifier.fillMaxWidth()) {
        Text(
            label,
            color = Crate.Muted,
            fontSize = 12.sp,
            modifier = Modifier.width(82.dp)
        )

        Text(
            value,
            color = Crate.Text,
            fontSize = 12.sp,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun SeekBar(player: PlayerState) {
    var dragging by remember { mutableStateOf<Float?>(null) }

    val duration = player.durationMs.coerceAtLeast(1L)
    val fraction = (
        player.positionMs.toFloat() / duration
    ).coerceIn(0f, 1f)

    Column(Modifier.fillMaxWidth()) {
        Slider(
            value = dragging ?: fraction,
            onValueChange = { dragging = it },
            onValueChangeFinished = {
                dragging?.let {
                    AudioEngine.seekTo((it * duration).toLong())
                }
                dragging = null
            },
            colors = SliderDefaults.colors(
                thumbColor = Crate.Amber,
                activeTrackColor = Crate.Amber,
                inactiveTrackColor = Crate.Line
            )
        )

        Row(
            Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp)
        ) {
            val shown = ((dragging ?: fraction) * duration).toLong()

            Text(
                formatTime(shown),
                color = Crate.Muted,
                fontSize = 12.sp,
                modifier = Modifier.weight(1f)
            )

            Text(
                formatTime(player.durationMs),
                color = Crate.Muted,
                fontSize = 12.sp
            )
        }
    }
}

@Composable
private fun Transport(player: PlayerState) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        GlyphButton(
            Glyph.PREV_CATEGORY,
            18.dp,
            Crate.Muted,
            onClick = { AudioEngine.previousCategory() },
            box = 42.dp
        )

        GlyphButton(
            Glyph.PREV,
            24.dp,
            Crate.Text,
            onClick = { AudioEngine.previous() },
            box = 52.dp
        )

        GlyphButton(
            if (player.isPlaying) Glyph.PAUSE else Glyph.PLAY,
            30.dp,
            Crate.Ink,
            onClick = { AudioEngine.togglePlay() },
            background = Crate.Amber,
            box = 66.dp
        )

        GlyphButton(
            Glyph.NEXT,
            24.dp,
            Crate.Text,
            onClick = { AudioEngine.next() },
            box = 52.dp
        )

        GlyphButton(
            Glyph.NEXT_CATEGORY,
            18.dp,
            Crate.Muted,
            onClick = { AudioEngine.nextCategory() },
            box = 42.dp
        )
    }
}

@Composable
private fun QueueRow(
    track: Track,
    index: Int,
    current: Boolean,
    onClick: () -> Unit,
    onRemove: () -> Unit,
    onMove: (Int) -> Unit
) {
    var dragDistance by remember(track.id) {
        mutableStateOf(0f)
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(
                if (current) Crate.SurfaceHigh else Color.Transparent
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 7.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            "⠿",
            color = Crate.Muted,
            fontSize = 17.sp,
            modifier = Modifier
                .pointerInput(track.id, index) {
                    detectDragGestures(
                        onDragEnd = {
                            if (dragDistance > 55f) {
                                onMove(1)
                            } else if (dragDistance < -55f) {
                                onMove(-1)
                            }
                            dragDistance = 0f
                        },
                        onDragCancel = {
                            dragDistance = 0f
                        },
                        onDrag = { change, amount ->
                            dragDistance += amount.y
                            change.consume()
                        }
                    )
                }
                .padding(horizontal = 6.dp)
        )

        TrackArt(
            track,
            40.dp,
            corner = 7.dp,
            px = 96
        )

        Spacer(Modifier.size(10.dp))

        Column(Modifier.weight(1f)) {
            Text(
                track.title,
                color = if (current) Crate.Amber else Crate.Text,
                fontSize = 13.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                track.artist.ifBlank { "Unknown artist" },
                color = Crate.Muted,
                fontSize = 11.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        Text(
            formatTime(track.durationMs),
            color = Crate.Muted,
            fontSize = 11.sp
        )

        if (!current) {
            GlyphButton(
                Glyph.CLOSE,
                13.dp,
                Crate.Muted,
                onClick = onRemove,
                box = 34.dp
            )
        }
    }
}

