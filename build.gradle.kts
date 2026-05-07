plugins {
    id("java")
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    // Бібліотека Dagger
    implementation("com.google.dagger:dagger:2.51.1")

    // Процесор анотацій (генерує код під час збірки)
    annotationProcessor("com.google.dagger:dagger-compiler:2.51.1")

    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}