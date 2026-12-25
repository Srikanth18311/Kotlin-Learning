sealed class StringResult {

//    class Success(): StringResult() {
//        companion object {
//            fun getSuccessTitle(title: String): String {
//                return title
//            }
//        }
//    }
//
//    class Error(): StringResult() {
//        companion object {
//            fun getErrorCode(code: Int): Int {
//                return code
//            }
//        }
//    }

    data class Success(val value: String): StringResult()

    data class Error(val error: Throwable): StringResult()
}