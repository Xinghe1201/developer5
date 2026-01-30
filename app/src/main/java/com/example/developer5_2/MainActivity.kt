package com.example.developer5_2

import androidx.appcompat.app.AppCompatActivity  //基础activity类
import android.os.Bundle  //保存activity状态的数据结构
import android.content.Intent  //启动其他页面的组件
import com.example.developer5_2.util.SPUtils  //用来数据存储，方便本地测试调用
import com.example.developer5_2.ui.personal.PersonalCenterActivity  //个人中心页面


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. 初始化SPUtils（全局唯一一次，传this即可）
        SPUtils.init(this)

        // 2. 跳转到个人中心页面（后续直接进入核心页面，不用看MainActivity的默认布局）
        startActivity(Intent(this, PersonalCenterActivity::class.java))

        // 3. 关闭MainActivity，避免返回键回到空页面
        finish()
    }
}