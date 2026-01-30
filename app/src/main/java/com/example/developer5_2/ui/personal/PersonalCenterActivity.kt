package com.example.developer5_2.ui.personal

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.content.Intent
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import com.example.developer5_2.R
import com.example.developer5_2.ui.plan.PlanDetailActivity // 二级界面

class PersonalCenterActivity : AppCompatActivity() {
    private lateinit var ivAvatar: ImageView
    private lateinit var tvUserId: TextView
    private lateinit var tvSurgeryName: TextView
    private lateinit var tvRehabStage: TextView
    private lateinit var tvLoginState: TextView
    private lateinit var btnPlanDetail: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_personal_center)

        // 1. 先初始化控件（必须第一步！）
        initViews()
        // 2. 填充用户信息（无需登录）
        initUserInfo()
        // 3. 绑定点击事件
        bindClickEvents()
    }

    private fun initViews() {
        ivAvatar = findViewById(R.id.iv_avatar)
        tvUserId = findViewById(R.id.tv_user_id)
        tvSurgeryName = findViewById(R.id.tv_surgery_name)
        tvRehabStage = findViewById(R.id.tv_rehab_stage)
        tvLoginState = findViewById(R.id.tv_login_state)
        btnPlanDetail = findViewById(R.id.btn_plan_detail)
    }

    private fun initUserInfo() {
        // 填充用户基本信息（无登录逻辑）
        tvUserId.text = getString(R.string.user_id_format, "10001")
        tvSurgeryName.text = getString(R.string.surgery_name_format, "膝关节置换术")
        tvRehabStage.text = getString(R.string.rehab_stage_format, "中期（4-6周）")

        // 固定显示已登录
        tvLoginState.text = getString(R.string.login_state_logged_in)
        tvLoginState.setTextColor(resources.getColor(R.color.green, theme))

        // 详情按钮默认启用
        btnPlanDetail.isEnabled = true
    }

    private fun bindClickEvents() {
        // 详情按钮跳转二级界面
        btnPlanDetail.setOnClickListener {
            startActivity(Intent(this, PlanDetailActivity::class.java))
        }
    }
}