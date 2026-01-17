plugins {
    java
    war
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.postgresql:postgresql:42.6.0")
    implementation("javax.servlet:jstl:1.2")
    providedCompile("javax.servlet:javax.servlet-api:4.0.1")
}

tasks.named<War>("war") {
    archiveFileName.set("movieapp.war")
}

tasks.test {
    useJUnitPlatform()
}
