plugins {
    kotlin("jvm") version "2.4.21"
    id("org.openjfx.javafxplugin") version "0.1.0"
}
repositories {
    mavenCentral()
}
sourceSets {
    main {
        kotlin.srcDir("src")
    }
}
javafx {
    version = "21"
    modules = listOf("javafx.controls", "javafx.web")
}

tasks {
    wrapper {
        gradleVersion = "9.9.3"
    }
}
