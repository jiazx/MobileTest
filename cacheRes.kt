/**
 * 模拟资源处理
 */
class CacheRepository<T>(
    private val localDataSource: LocalDataSource,
    private val remoteDataSource: RemoteDataSource,
    private val defaultCacheKey: String = "default_cache_key",
    private val defaultExpireDuration: Long = AppConstants.DATA_DURATION
) {
    fun getData(
        cacheKey: String = defaultCacheKey,
        expireDuration: Long = defaultExpireDuration
    ): Flow<DataResult<T>> = flow {
    
       val localEntry = localDataSource.get(cacheKey)
       // 本地有缓存且没过期，直接返回
       if (localEntry != null && !localEntry.isExpired) {
           emit(DataResult.Success(localEntry.data))
           return@flow
       }
       else
        {//如果没有缓存或者是过期，则重新从服务端取数据
	   try {
             val remoteData = remoteDataSource.fetch()
             // 写入本地缓存
             localDataSource.put(cacheKey, DataEntry(remoteData, expireDuration = expireDuration))
             emit(DataResult.Success(remoteData))
           } catch (e: Exception) {
             // 远程失败，有过期缓存也返回
             if (localEntry != null) {
                 emit(DataResult.Success(localEntry.data))
             } else {
                 emit(DataResult.Error(e))
             }
          }     
       }

    }.flowOn(Dispatchers.IO)
}