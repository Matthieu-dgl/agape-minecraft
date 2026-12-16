plugins {
    java
    id("xyz.jpenilla.run-paper") version "3.1.0"
}

val mcVersion: String by project

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/") {
        name = "papermc"
    }
}

dependencies {
    // Depuis 26.1, Paper publie ses builds sous la forme "<version>.build.<n>-<canal>".
    // Remplacer "+" par un build précis (ex. 26.4.build.12-stable) pour figer la version.
    compileOnly("io.papermc.paper:paper-api:$mcVersion.build.+")
}

java {
    // Paper 26.x requiert Java 25 minimum.
    sourceCompatibility = JavaVersion.VERSION_25
    targetCompatibility = JavaVersion.VERSION_25
}

tasks {
    compileJava {
        options.encoding = Charsets.UTF_8.name()
        options.release = 25
    }

    processResources {
        val props = mapOf(
            "version" to project.version,
            "mcVersion" to mcVersion,
        )
        inputs.properties(props)
        filteringCharset = Charsets.UTF_8.name()
        filesMatching("plugin.yml") {
            expand(props)
        }
    }

    runServer {
        // Télécharge et lance un serveur Paper de test avec le plugin : ./gradlew runServer
        minecraftVersion(mcVersion)
    }
}
