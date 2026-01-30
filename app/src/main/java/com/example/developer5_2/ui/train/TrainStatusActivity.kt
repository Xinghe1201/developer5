package com.example.developer5_2.ui.train

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.viewpager.widget.PagerAdapter  //管理多个页面的适配管理器
import com.bumptech.glide.Glide
import com.example.developer5_2.R

class TrainStatusActivity : AppCompatActivity() {
    private lateinit var vpWound: androidx.viewpager.widget.ViewPager  //轮播图插件
    private lateinit var btnBack: Button

    // 模拟伤口照片使用系统内置的相册图标
    private val woundImages = listOf(
        android.R.drawable.ic_menu_gallery,
        android.R.drawable.ic_menu_camera,
        android.R.drawable.ic_menu_slideshow
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_train_status)
//三个初始化循序很重要
        initViews()
        setupViewPager()
        bindClickEvents()
    }

    private fun initViews() {
        vpWound = findViewById(R.id.vp_wound)
        btnBack = findViewById(R.id.btn_back)
    }

    // 用原生ViewPager实现轮播
    private fun setupViewPager() {
        vpWound.adapter = object : PagerAdapter() {
            override fun getCount(): Int = woundImages.size
            override fun isViewFromObject(view: android.view.View, `object`: Any): Boolean = view == `object`
            override fun instantiateItem(container: android.view.ViewGroup, position: Int): Any {
                val imageView = ImageView(this@TrainStatusActivity)
                imageView.scaleType = ImageView.ScaleType.CENTER_CROP
                Glide.with(this@TrainStatusActivity)
                    .load(woundImages[position])
                    .into(imageView)
                container.addView(imageView)
                return imageView
            }
            override fun destroyItem(container: android.view.ViewGroup, position: Int, `object`: Any) {
                container.removeView(`object` as android.view.View)
            }
        }
    }

    private fun bindClickEvents() {
        btnBack.setOnClickListener { finish() }
    }
}