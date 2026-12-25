

sealed class UiState {
    // loading
    object Loading: UiState()

    // loaded
    data class Loaded(
        val title: String,
        val subTitle: String
    ): UiState()

    // error
    class Error(val error: Throwable): UiState()
}
