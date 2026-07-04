@file:Suppress("RemoveExplicitTypeArguments")

package io.cuttlefish

import dev.kord.common.entity.*
import dev.kord.core.*
import dev.kord.core.behavior.interaction.response.*
import dev.kord.core.event.interaction.*
import dev.kord.core.event.message.*
import dev.kord.core.gateway.*
import dev.kord.gateway.*
import dev.kord.gateway.builder.*

suspend fun main() {

    val kord = ApplicationsStartup.init()

    kord.on<MessageCreateEvent> {
        if (message.author?.isBot == true) return@on
        if (message.content != "!ping") return@on

        message.channel.createMessage("Pong!")
    }


    kord.on<GuildChatInputCommandInteractionCreateEvent> {
        val response = interaction.deferPublicResponse()
        val command = interaction.command
        val second = command.strings["message"]!!
        response.respond { content = "Aww, I'll note your boop ${interaction.user.mention}" }
        println(second)

    }


    login(kord)
}

@OptIn(PrivilegedIntent::class)
suspend inline fun login(kord: Kord, builder: LoginBuilder.() -> Unit = {}) {
    val loginBuilder: LoginBuilder = LoginBuilder().apply<LoginBuilder>(builder)
    println("[LOGIN] ${kord.resources.token}]")
    kord.gateway.start(token = kord.resources.token) {
        DiscordShard(index = 0, count = kord.resources.shards.totalShards).also { shard = it }
        loginBuilder.presence.also { presence = it }
        Intents.ALL.also { intents = it }
        loginBuilder.name.also { name = it }
    }

}