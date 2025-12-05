import org.gradle.kotlin.dsl.compileOnly

plugins {
    kotlin("jvm") version "2.2.21"
}

dependencies {
    implementation("com.github.jonpeterson:kotlin-range-sets:1.0.0")
}

sourceSets {
    main {
        kotlin.srcDir("src")
    }
}

tasks {
    wrapper {
        gradleVersion = "9.2.1"
    }
}
