package io.cuttlefish

import dev.kord.core.*
import dev.kord.rest.builder.interaction.*
import java.io.*


object ApplicationsStartup {
    suspend fun init(): Kord {
        val kord = Kord(File(".env").readText())

        kord.createGlobalChatInputCommand(
            name = "boop",
            description = "Im sorry I just really wanna boop",
        ) {
            string(
                name = "message",
                description = "A message for daddy of course",
            ) {
                required = false
            }

        }

        return kord
    }
}