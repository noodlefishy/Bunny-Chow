plugins {
    kotlin("jvm") version "2.2.21"
}

group = "io.cuttlefish"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
    maven("https://snapshots.kord.dev")

}

dependencies {
    testImplementation(kotlin("test"))
    implementation("dev.kord:kord-core:0.18.1")
    implementation("org.slf4j:slf4j-nop:2.0.17")
}

kotlin {
    jvmToolchain(17)
}

tasks.test {
    useJUnitPlatform()
}