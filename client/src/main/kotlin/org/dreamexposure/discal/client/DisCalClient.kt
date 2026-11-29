package org.dreamexposure.discal.client

import org.dreamexposure.discal.Application
import org.dreamexposure.discal.core.config.Config
import org.springframework.boot.runApplication

fun main(args: Array<String>) {
    Config.init()

    runApplication<Application>(*args)
}