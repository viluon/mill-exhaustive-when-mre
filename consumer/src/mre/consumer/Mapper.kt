package mre.consumer

import mre.model.FailureEnvelope
import mre.model.InputCommandFailedReason
import mre.model.NewOutputEvent
import mre.model.OutputEvent

fun mapFailure(envelope: FailureEnvelope): String? = when (val reason = envelope.reason) {
    is InputCommandFailedReason.ChangeAlphaFailureWrapper -> null
    is InputCommandFailedReason.ChangeBetaFailureWrapper -> null
    is InputCommandFailedReason.CreateGammaFailureWrapper -> null
    is InputCommandFailedReason.CreateDeltaFailureWrapper -> null
    is InputCommandFailedReason.CreateEpsilonFailureWrapper -> null
    is InputCommandFailedReason.ModifyAlphaFailureWrapper -> null
    is InputCommandFailedReason.ModifyBetaFailureWrapper -> null
    is InputCommandFailedReason.ModifyGammaFailureWrapper -> null
    is InputCommandFailedReason.SetModeOneFailureWrapper -> null
    is InputCommandFailedReason.SetModeTwoFailureWrapper -> null
    is InputCommandFailedReason.ChangeOrderActiveFailure -> "change-order-active:${reason.failure.label}"
    is InputCommandFailedReason.ChangeOrderDormantFailure -> "change-order-dormant:${reason.failure.label}"
    is InputCommandFailedReason.CreateOrderFailure -> "create-order:${reason.failure.label}"
    is InputCommandFailedReason.ModifyOrderFailure -> "modify-order:${reason.failure.label}"
}

fun mapEvents(events: List<NewOutputEvent<OutputEvent>>): List<String> = events.mapNotNull { routedEvent ->
    when (val event = routedEvent.payload) {
        is OutputEvent.MetadataModified -> "metadata:${event.data.id}"
        is OutputEvent.Widget.DayActiveChangedToInactive -> "day-inactive:${event.entity.id}"
        is OutputEvent.Widget.DayActiveCreated -> "day-created:${event.entity.id}"
        is OutputEvent.Widget.DayActiveModified -> "day-modified:${event.entity.id}"
        is OutputEvent.Widget.HourlyActiveChangedToInactive -> "hour-inactive:${event.entity.id}"
        is OutputEvent.Widget.HourlyActiveCreated -> "hour-created:${event.entity.id}"
        is OutputEvent.Widget.HourlyActiveModified -> "hour-modified:${event.entity.id}"
    }
}
