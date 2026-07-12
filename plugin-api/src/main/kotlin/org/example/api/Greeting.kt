package org.example.api

import org.pf4j.ExtensionPoint

interface Greeting : ExtensionPoint {
    fun greet(name: String): String
}

