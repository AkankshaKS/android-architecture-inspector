plugins {
    kotlin("jvm") version "2.3.0" apply false
}

allprojects {
    repositories {
        mavenCentral()
    }
}

subprojects {
    group = "dev.akankshaks.architecture"
    version = "0.1.0"
}
