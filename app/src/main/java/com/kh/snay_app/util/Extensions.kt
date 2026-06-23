package com.kh.snay_app.util

import android.content.Context
import android.view.View
import android.widget.ImageView
import android.widget.Toast
import androidx.annotation.DrawableRes
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.google.android.material.snackbar.Snackbar
import java.text.DecimalFormat
import java.text.SimpleDateFormat
import java.util.*

// ===== View 扩展 =====

fun View.show() {
    visibility = View.VISIBLE
}

fun View.hide() {
    visibility = View.GONE
}

fun View.invisible() {
    visibility = View.INVISIBLE
}

fun View.showSnackbar(message: String, duration: Int = Snackbar.LENGTH_SHORT) {
    Snackbar.make(this, message, duration).show()
}

fun View.dpToPx(dp: Int): Int {
    return (dp * context.resources.displayMetrics.density).toInt()
}

// ===== ImageView 扩展 =====

fun ImageView.loadImage(url: String?) {
    Glide.with(context)
        .load(url)
        .transition(DrawableTransitionOptions.withCrossFade())
        .into(this)
}

fun ImageView.loadImage(url: String?, @DrawableRes placeholder: Int) {
    Glide.with(context)
        .load(url)
        .placeholder(placeholder)
        .transition(DrawableTransitionOptions.withCrossFade())
        .into(this)
}

fun ImageView.loadCircleImage(url: String?, @DrawableRes placeholder: Int) {
    Glide.with(context)
        .load(url)
        .placeholder(placeholder)
        .circleCrop()
        .transition(DrawableTransitionOptions.withCrossFade())
        .into(this)
}

// ===== Context 扩展 =====

fun Context.showToast(message: String) {
    Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
}

// ===== 格式化扩展 =====

fun Double.formatPrice(): String {
    val df = DecimalFormat("0.00")
    return "¥${df.format(this)}"
}

fun Long.formatPrice(): String = this.toDouble().formatPrice()

fun Date.formatDate(pattern: String = "yyyy-MM-dd HH:mm"): String {
    return SimpleDateFormat(pattern, Locale.getDefault()).format(this)
}

fun String?.orEmpty(): String = this ?: ""
