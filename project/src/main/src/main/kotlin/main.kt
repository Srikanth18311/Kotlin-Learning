
fun render(state: UiState) = when (state) {
    is UiState.Loaded -> println("Loaded: ${state.title}")
    is UiState.Error -> println("Error")
    is UiState.Loading -> println("Loading")
}

fun main() {
    var state: UiState = UiState.Loading
    render(state)

    state = UiState.Loaded("Kotlin","Is cool!")
    render(state)
    state = UiState.Error(IllegalStateException())
    render(state)
}