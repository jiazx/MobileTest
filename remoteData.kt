/**
 * 服务器数据接口
 */
interface RemoteDataSource {
    /** 从远程拉取数据*/
    suspend fun fetch(): DataEntry
}