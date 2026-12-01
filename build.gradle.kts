dependencies {
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.11.0")
    implementation("com.google.ortools:ortools-java:9.15.6755")
}

plugins {
    kotlin("jvm") version "2.4.21"
}

sourceSets {
    main {
        kotlin.srcDir("src")
    }
}

tasks {
    wrapper {
        gradleVersion = "9.7.0"
    }
}
