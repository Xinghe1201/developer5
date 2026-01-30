package com.example.developer5_2.ui.train

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.content.Intent // 必须导入Intent
import android.widget.Button
import android.widget.TextView
import com.example.developer5_2.R
import com.example.developer5_2.ui.train.TrainStatusActivity // 导入训练状态页面

class TrainDetailActivity : AppCompatActivity() {
    private lateinit var tvTrainTitle: TextView
    private lateinit var tvTotalScore: TextView
    private lateinit var tvCompletion: TextView
    private lateinit var tvCompliance: TextView
    private lateinit var btnTrainStatus: Button // 训练状态按钮
    private lateinit var btnTrainSnapshot: Button // 训练快照按钮

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_train_detail)

        initViews()
        updateUIByTrainType()
        bindClickEvents() // 绑定点击事件
    }

    private fun initViews() {
        // 初始化所有控件（必须包含按钮）
        tvTrainTitle = findViewById(R.id.tv_train_title)
        tvTotalScore = findViewById(R.id.tv_total_score)
        tvCompletion = findViewById(R.id.tv_completion)
        tvCompliance = findViewById(R.id.tv_compliance)
        btnTrainStatus = findViewById(R.id.btn_train_status) // 找到训练状态按钮
        btnTrainSnapshot = findViewById(R.id.btn_train_snapshot) // 找到训练快照按钮
    }

    private fun updateUIByTrainType() {
        // 原有逻辑：根据train_type显示不同数据
        val trainType = intent.getStringExtra("train_type") ?: "train1"
        if (trainType == "train1") {
            tvTrainTitle.text = "第一次训练详情"
            tvTotalScore.text = "总分：85分"
            tvCompletion.text = "完成度：90%"
            tvCompliance.text = "达标率：80%"
        } else {
            tvTrainTitle.text = "第二次训练详情"
            tvTotalScore.text = "总分：90分"
            tvCompletion.text = "完成度：95%"
            tvCompliance.text = "达标率：88%"
        }
    }

    private fun bindClickEvents() {
        // 训练状态按钮：跳转到训练状态页面
        btnTrainStatus.setOnClickListener {
            startActivity(Intent(this, TrainStatusActivity::class.java))
        }

        // 训练快照按钮：跳转到训练快照页面（新增）
        btnTrainSnapshot.setOnClickListener {
            startActivity(Intent(this, TrainSnapshotActivity::class.java))
        }
    }
}