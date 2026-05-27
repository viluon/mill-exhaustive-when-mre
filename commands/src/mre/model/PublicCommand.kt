package mre.model

sealed interface PublicCommand {
    data class CreateAlpha(
        val id: Int,
    ) : PublicCommand

    data class CreateBeta(
        val id: Int,
    ) : PublicCommand

    data class ChangeWidgetInactive(
        val id: Int,
    ) : PublicCommand
}

sealed interface ClientPayload {
    data class Login(
        val user: String,
    ) : ClientPayload

    data class Command(
        val id: Int,
    ) : ClientPayload
}
