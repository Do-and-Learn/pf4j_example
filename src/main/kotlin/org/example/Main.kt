package org.example

import io.minio.GetObjectArgs
import io.minio.MinioClient
import org.example.api.Greeting
import org.pf4j.DefaultPluginManager
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.StandardCopyOption

private data class AppConfig(
    val endpoint: String,
    val accessKey: String,
    val secretKey: String,
    val bucket: String,
    val objectName: String,
)

fun main() {
    val config = AppConfig(
        endpoint = "http://localhost:9000",
        accessKey = "minioadmin",
        secretKey = "minioadmin",
        bucket = "pf4j-plugins",
        objectName = "example-1.0.1.jar",
    )

    val pluginsDir = Files.createTempDirectory("pf4j-plugins-")
    val pluginJar = pluginsDir.resolve(config.objectName)

    System.setProperty("pf4j.pluginsDir", pluginsDir.toString())

    downloadFromMinio(config, pluginJar)

    val pluginManager = DefaultPluginManager()
    try {
        pluginManager.loadPlugins()
        pluginManager.startPlugins()

        val greeting = pluginManager.getExtensions(Greeting::class.java).firstOrNull()
            ?: error("No Greeting extension was loaded from ${config.objectName}")

        println(greeting.greet("Teddy"))
    } finally {
        pluginManager.stopPlugins()
    }
}

private fun downloadFromMinio(config: AppConfig, target: Path) {
    Files.createDirectories(target.parent)

    val client = MinioClient.builder()
        .endpoint(config.endpoint)
        .credentials(config.accessKey, config.secretKey)
        .build()

    client.use { client ->
        client.getObject(
            GetObjectArgs.builder()
                .bucket(config.bucket)
                .`object`(config.objectName)
                .build()
        ).use { input ->
            Files.copy(input, target, StandardCopyOption.REPLACE_EXISTING)
        }
    }
}
