package com.example.apriltrendana.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.apriltrendana.R
import com.example.apriltrendana.ui.theme.AprilTrendAnaTheme

@Composable
fun TrendAnaLogoRow(
    modifier: Modifier = Modifier,
) {
    Image(
        painter = painterResource(R.drawable.trendana),
        contentDescription = "TrendAna logo",
        modifier = modifier
            .height(56.dp)
            .wrapContentWidth(),
        contentScale = ContentScale.Fit,
    )
}

@Preview(showBackground = true)
@Composable
private fun TrendAnaLogoPreview() {
    AprilTrendAnaTheme {
        TrendAnaLogoRow()
    }
}
