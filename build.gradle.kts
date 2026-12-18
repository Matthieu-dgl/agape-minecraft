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
    compileOnly("io.papermc.paper:paper-api:$mcVersion.build.+")
}

java {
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

    register<Copy>("deployPlugin") {
        group = "deployment"
        from(jar)
        into(providers.gradleProperty("pluginsDir"))
    }

    runServer {
        minecraftVersion(mcVersion)
    }
}
