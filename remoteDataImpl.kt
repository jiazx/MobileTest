/**
 * 模拟服务端获取数据
 */
class RemoteDataSourceImpl : RemoteDataSource {
    override suspend fun fetch(): DataEntry {
        //mock 从数据库获取数据
	val datainfo:DataInfo
	
	val destination1 = ThirdDataInfo("BBB","BBB DisplayName","www.ship.com")
	val origin1 = ThirdDataInfo("AAA","AAA DisplayName","www.ship.com")
	
	val destination2 = ThirdDataInfo("CCC","CCC DisplayName","www.ship.com")
	val origin2 = ThirdDataInfo("BBB","BBB DisplayName","www.ship.com")
	
	val pair1 = PairDataInfo(destination1,"BBB City",origin1,"AAA City")
	val pair2 = PairDataInfo(destination2,"CCC City",origin2,"BBB City")
	
	val segment1 = SegmentsInfo("1",pair1)
	val segment2 = SegmentsInfo("2",pair2)
	
	datainfo = DataInfo("ABCDEF","AAAABBBCCCCDDD",false,"1722409261",2430,listOf(segment1, segment2))
	
	val resultData:DataEntry
	resultData.data = datainfo
	return resultData
    }
}
