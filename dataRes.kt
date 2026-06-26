class DataRepository(
    localDataCache: LocalDataSourceImpl,
    remoteDataSource: RemoteDataSourceImpl
) {
    private val cacheRepository = CacheRepository(
        localDataSource = localDataCache, 
        remoteDataSource = remoteDataSource,
        defaultCacheKey = "data_info",
        defaultExpireDuration = AppConstants.DATA_DURATION
    )

   
    fun getDataInfo(): Flow<DataResult<DataInfo>> {
        return cacheRepository.getData()
    }
}