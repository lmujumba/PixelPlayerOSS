package com.lostf1sh.pixelplayeross.data.preferences

/**
 * What tapping a song does while something else is already playing.
 * When nothing is playing, a tap always plays the song.
 */
enum class TapAction(val storageKey: String) {
    /** Original behaviour: replace the queue and play the song. */
    PLAY_NOW("play_now"),

    /** Insert the song right after the one playing. */
    PLAY_NEXT("play_next"),

    /** Append the song to the end of the queue. */
    ADD_TO_QUEUE("add_to_queue"),

    /** Show a small sheet asking which of the three to do. */
    ASK("ask");

    companion object {
        val DEFAULT = PLAY_NOW

        fun fromStorageKey(value: String?): TapAction =
            entries.firstOrNull { it.storageKey == value } ?: DEFAULT
    }
}
