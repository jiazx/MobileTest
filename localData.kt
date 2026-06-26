/**
 * 本地缓存接口
 */
interface LocalDataSource {
    /** 根据key获取缓存，没有返回null */
    suspend fun get(key: String): DataEntry?

    /** 写入缓存 */
    suspend fun put(key: String, entry: DataEntry)

}

