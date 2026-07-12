plugins {
    kotlin("jvm")
}

version = "1.0.0"

dependencies {
    implementation(project(":plugin-api"))
    implementation("org.pf4j:pf4j:3.12.0")
}

tasks.jar {
    archiveBaseName.set("example")
    archiveVersion.set(project.version.toString())
    manifest {
        attributes(
            "Plugin-Id" to "example-100",
            "Plugin-Version" to project.version.toString(),
            "Plugin-Class" to "org.example.example100.ExamplePlugin",
            "Plugin-Provider" to "pfj4_example",
        )
    }
}

