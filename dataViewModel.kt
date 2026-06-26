class DataViewModel(
    private val dataRepository: DataRepository
) : ViewModel() {
    private val _dataState = MutableStateFlow<DataResult<DataInfo>>()
    val dataState: StateFlow<DataResult<DataInfo>> = _dataState.asStateFlow()

    fun loadData() {
        viewModelScope.launch {
            dataRepository.getDataInfo()
                .collect { result ->
                    _dataState.value = result
		    // 将对象转换为 JSON 字符串打印
                   val jsonString = Json.encodeToString(result) 
                   println("加载数据:" + jsonString) 
                }
        }
    }
}