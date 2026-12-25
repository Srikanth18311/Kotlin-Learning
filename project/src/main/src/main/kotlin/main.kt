fun main() {
    println(NetworkConfig.baseUrl)

    println(NetworkConfig.getNetworkDetails())

    val provider: NetworkInfoProvider = object : NetworkInfoProvider {
        override fun getNetworkDetails(): String {
            return "This object will be alive only during lifecycle of provider variables"
        }
    }

    println(provider.getNetworkDetails())
}