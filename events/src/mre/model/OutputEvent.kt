package mre.model

data class EntityData(
    val id: Int = 0,
)

sealed interface OutputEvent {
    data class MetadataModified(
        val data: EntityData = EntityData(),
    ) : OutputEvent

    sealed interface Widget : OutputEvent {
        data class DayActiveChangedToInactive(
            val entity: EntityData = EntityData(),
        ) : Widget

        data class DayActiveCreated(
            val entity: EntityData = EntityData(),
        ) : Widget

        data class DayActiveModified(
            val entity: EntityData = EntityData(),
        ) : Widget

        data class HourlyActiveChangedToInactive(
            val entity: EntityData = EntityData(),
        ) : Widget

        data class HourlyActiveCreated(
            val entity: EntityData = EntityData(),
        ) : Widget

        data class HourlyActiveModified(
            val entity: EntityData = EntityData(),
        ) : Widget

        data class WeekendActiveChangedToInactive(
            val entity: EntityData = EntityData(),
        ) : Widget

        data class WithinDayActiveChangedToInactive(
            val entity: EntityData = EntityData(),
        ) : Widget
    }
}

sealed interface NewOutputEvent<out T> {
    val payload: T

    data class RoutedEvent<T>(
        override val payload: T,
    ) : NewOutputEvent<T>
}
