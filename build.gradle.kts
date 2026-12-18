plugins {
    base
}

allprojects {
    group = "com.nebula"
    version = "0.1.0-SNAPSHOT"

    repositories {
        mavenCentral()
    }
}

subprojects {
    apply(plugin = "java-library")

    extensions.configure<org.gradle.api.plugins.JavaPluginExtension> {
        toolchain {
            languageVersion.set(
                org.gradle.jvm.toolchain.JavaLanguageVersion.of(25)
            )
        }
    }

    dependencies {
        add("testImplementation", "org.junit.jupiter:junit-jupiter:5.12.2")
    }

    tasks.withType<org.gradle.api.tasks.testing.Test>().configureEach {
        useJUnitPlatform()
    }

    tasks.withType<org.gradle.api.tasks.compile.JavaCompile>().configureEach {
        options.encoding = "UTF-8"
    }
}