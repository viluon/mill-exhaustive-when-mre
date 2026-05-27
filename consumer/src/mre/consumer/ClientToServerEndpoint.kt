package mre.consumer

import mre.model.ClientPayload
import mre.model.PublicCommand

fun parsePayload(payload: ClientPayload): PublicCommand? = when (payload) {
    is ClientPayload.Login -> null
    is ClientPayload.Command -> PublicCommand.CreateAlpha(payload.id)
}

fun describeCommand(command: PublicCommand): String = command.toString()
