package org.example.example101

import org.example.api.Greeting
import org.pf4j.Extension
import org.pf4j.Plugin
import org.pf4j.PluginWrapper

class ExamplePlugin(wrapper: PluginWrapper) : Plugin(wrapper)

@Extension
class ExampleGreeting : Greeting {
    override fun greet(name: String): String = "Hello, $name!"
}

