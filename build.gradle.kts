// Top-level build file
// AGP 9.0 内置 Kotlin，使用 KSP 做注解处理
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.ksp) apply false
}
