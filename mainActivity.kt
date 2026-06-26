class MainActivity : AppCompatActivity() {
    //private val viewModel: DataViewModel by viewModels()
    private val viewModel: DataViewModel by lazy {
        ViewModelProvider(this)[DataViewModel::class.java]
    }
    //定义显示字段，这里只涉及部分字段
    private lateinit var shipReference: TextView
    private lateinit var shipToken: TextView
    

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_data)

        // 初始化View
        initViews()
        // 观察ViewModel的状态
        observeViewModel()
        //加载数据
        viewModel.loadData()
    }

    private fun initViews() {
        txtReference = findViewById(R.id.ship_reference)
        txtToken = findViewById(R.id.ship_token)
	//。。。其他属性字段
    }

    private fun observeViewModel() {
        // 观察UI状态，自动感知生命周期，页面销毁自动取消
        viewModel.dataState.observe(this) { state ->
            when (state) {
                is DataResult.Success -> {
                    val datainfo = state.data
                    txtReference.text = datainfo.shipReference
		    txtToken.text = datainfo.shipToken

                }
                is DataResult.Error -> {
		    txt_error.text = state.exception.message ?: "加载失败"
                }
            }
        }
    }
    
    // 页面重新可见时执行
    override fun onResume() {
        super.onResume()
        viewModel.loadData()
    }
    
    // 页面销毁
    override fun onDestroy() {
        super.onDestroy()
    }  
}