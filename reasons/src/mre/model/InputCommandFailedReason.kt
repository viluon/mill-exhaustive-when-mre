package mre.model

data class FailureData(
    val label: String = "failure",
)

sealed interface InputCommandFailedReason {
    data class ChangeAlphaFailureWrapper(val failure: FailureData = FailureData()) : InputCommandFailedReason

    data class ChangeBetaFailureWrapper(val failure: FailureData = FailureData()) : InputCommandFailedReason

    data class CreateGammaFailureWrapper(val failure: FailureData = FailureData()) : InputCommandFailedReason

    data class CreateDeltaFailureWrapper(val failure: FailureData = FailureData()) : InputCommandFailedReason

    data class CreateEpsilonFailureWrapper(val failure: FailureData = FailureData()) : InputCommandFailedReason

    data class ModifyAlphaFailureWrapper(val failure: FailureData = FailureData()) : InputCommandFailedReason

    data class ModifyBetaFailureWrapper(val failure: FailureData = FailureData()) : InputCommandFailedReason

    data class ModifyGammaFailureWrapper(val failure: FailureData = FailureData()) : InputCommandFailedReason

    data class SetModeOneFailureWrapper(val failure: FailureData = FailureData()) : InputCommandFailedReason

    data class SetModeTwoFailureWrapper(val failure: FailureData = FailureData()) : InputCommandFailedReason

    data class ChangeOrderActiveFailure(val failure: FailureData = FailureData()) : InputCommandFailedReason

    data class ChangeOrderDormantFailure(val failure: FailureData = FailureData()) : InputCommandFailedReason

    data class CreateOrderFailure(val failure: FailureData = FailureData()) : InputCommandFailedReason

    data class ModifyOrderFailure(val failure: FailureData = FailureData()) : InputCommandFailedReason

    data class ChangeWidgetInactiveFailureWrapper(val failure: FailureData = FailureData()) : InputCommandFailedReason
}

data class FailureEnvelope(
    val reason: InputCommandFailedReason,
)
