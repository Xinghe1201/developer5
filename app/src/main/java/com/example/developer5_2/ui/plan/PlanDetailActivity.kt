package com.example.developer5_2.ui.plan

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.content.Intent  //实现跳转意图
import android.widget.Button  //出发后续操作的按钮
import com.example.developer5_2.R  // 自动生成的资源ID文件，类似Python中导入图片、文本等资源
import com.example.developer5_2.ui.train.TrainDetailActivity  //跳转到详情页面
//下面是第三方图表库的导入，用于绘制折线图
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import com.github.mikephil.charting.utils.ColorTemplate

class PlanDetailActivity : AppCompatActivity() {
    private lateinit var lineChart: LineChart
    private lateinit var btnTrain1Detail: Button
    private lateinit var btnTrain2Detail: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_plan_detail)

        initViews()
        initChart()
        bindClickEvents()
    }

    private fun initViews() {
        lineChart = findViewById(R.id.line_chart)
        btnTrain1Detail = findViewById(R.id.btn_train1_detail)
        btnTrain2Detail = findViewById(R.id.btn_train2_detail)
    }

    private fun initChart() {
        // 模拟折线图数据
        val totalScoreEntries = listOf(Entry(1f, 85f), Entry(2f, 90f))
        val completionEntries = listOf(Entry(1f, 90f), Entry(2f, 95f))
        val complianceEntries = listOf(Entry(1f, 80f), Entry(2f, 88f))

        // 设置数据集样式
        val totalScoreSet = LineDataSet(totalScoreEntries, "总分").apply {
            color = ColorTemplate.rgb("#FF5555")
            lineWidth = 2f
        }
        val completionSet = LineDataSet(completionEntries, "完成度(%)").apply {
            color = ColorTemplate.rgb("#00AA00")
            lineWidth = 2f
        }
        val complianceSet = LineDataSet(complianceEntries, "达标率(%)").apply {
            color = ColorTemplate.rgb("#6200EE")
            lineWidth = 2f
        }

        // 绑定数据到图表
        lineChart.data = LineData(totalScoreSet, completionSet, complianceSet)
        lineChart.invalidate()
        lineChart.description.isEnabled = false // 隐藏图表描述
    }

    private fun bindClickEvents() {
        // 第一次训练跳转
        btnTrain1Detail.setOnClickListener {
            startActivity(Intent(this, TrainDetailActivity::class.java).apply {
                putExtra("train_type", "train1")
            })
        }
        // 第二次训练跳转
        btnTrain2Detail.setOnClickListener {
            startActivity(Intent(this, TrainDetailActivity::class.java).apply {
                putExtra("train_type", "train2")
            })
        }
    }
}