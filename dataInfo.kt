data class ThirdDataInfo(val code: String, val displayName: String,val url: String)

data class PairDataInfo(
    val destination:List<ThirdDataInfo>,
    val destinationCity:String,
    val origin:List<ThirdDataInfo>,
    val originCity:String
)


data class SegmentsInfo(
    val id: String,
    val originAndDestinationPair:PairDataInfo
)

/**
 * 返回的基本数据信息
 */
@Serializable
data class DataInfo(
    val shipReference: String,
    val shipToken: String,
    val canIssueTicketChecking: String,
    val expiryTime: String,
    val duration:Integer = 0,
    val segments:List<SegmentsInfo>
)


/**
 * 缓存实体
 */
data class DataEntry(
    val data: DataInfo,
    val cacheTime: Long = System.currentTimeMillis(),
    val expireDuration: Long = AppConstants.DATA_DURATION // 默认10分钟过期
) {
    /** 缓存是否过期 */
    val isExpired: Boolean
        get() = System.currentTimeMillis() - cacheTime > expireDuration
}


/**
 * 缓存结果密封类
 */
sealed class DataResult<out T> {
    data object Loading : DataResult<Nothing>()
    data class Success<T>(val data: T) : DataResult<T>()
    data class Error(val exception: Throwable) : DataResult<Nothing>()
}
