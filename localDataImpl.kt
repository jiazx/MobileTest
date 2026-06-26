import java.util.concurrent.ConcurrentHashMap

/**
 * 模拟本地缓存实现
 */
class LocalDataSourceImpl : LocalDataSource {
    private val cache = ConcurrentHashMap<String, DataEntry>()

    //从本地缓存获取数据
    override suspend fun get(key: String): DataEntry? = cache[key]

    //设置数据到缓存
    override suspend fun put(key: String, entry: DataEntry) {
        cache[key] = entry
    }

}