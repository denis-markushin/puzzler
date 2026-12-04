plugins {
    alias(libs.plugins.dema.kotlin)
    alias(libs.plugins.dema.spotless)
    application
}

dependencies {
    implementation(libs.clikt)
    implementation(libs.jackson.yaml)
    implementation(libs.jackson.kotlin)
    implementation(libs.kotlin.logging)
    runtimeOnly(libs.slf4j.simple)
    testImplementation(libs.assertk)
    testImplementation(libs.junit.jupiter)
    testImplementation(libs.wiremock)
    testRuntimeOnly(libs.junit.launcher)
}

application {
    applicationName = "puzzler"
    mainClass = "io.github.denismarkushin.puzzler.PuzzlerCliKt"
    applicationDefaultJvmArgs = listOf("--enable-native-access=ALL-UNNAMED")
}

tasks.jar {
    manifest.attributes("Implementation-Version" to project.version)
}

tasks.withType<Test> {
    useJUnitPlatform()
}

tasks.wrapper {
    gradleVersion = libs.versions.gradle.get()
    distributionType = Wrapper.DistributionType.BIN
}
