package com.example.developer5_2.ui.train

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.ExpandableListView // 可折叠列表控件
import android.widget.ImageView
import android.widget.BaseExpandableListAdapter //可折叠列表的适配器
import android.widget.TextView
import android.widget.Toast //短消息提示框（类似Python的弹窗）
import com.bumptech.glide.Glide
import com.example.developer5_2.R

class TrainSnapshotActivity : AppCompatActivity() {
    private lateinit var expandableSnapshot: ExpandableListView
    private lateinit var btnBack: Button

    private val actionTitles = listOf(
        "膝关节屈曲训练",
        "膝关节伸直训练",
        "腿部肌肉放松训练",
        "平衡稳定性训练"
    )
//二维的动作列表，类似于Python的嵌套列表
    private val actionImages = listOf(
        listOf(android.R.drawable.ic_menu_gallery, android.R.drawable.ic_menu_camera, android.R.drawable.ic_menu_slideshow),
        listOf(android.R.drawable.ic_menu_rotate, android.R.drawable.ic_menu_share),
        listOf(android.R.drawable.ic_menu_send, android.R.drawable.ic_menu_edit),
        listOf(android.R.drawable.ic_menu_call, android.R.drawable.ic_menu_mylocation)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_train_snapshot)
        initViews()
        setupExpandableList()
        bindClickEvents()
    }

    private fun initViews() {
        expandableSnapshot = findViewById(R.id.expandable_snapshot)
        btnBack = findViewById(R.id.btn_back)
    }

    private fun setupExpandableList() {
        expandableSnapshot.setAdapter(object : BaseExpandableListAdapter() {
            override fun getGroupCount(): Int = actionTitles.size //返回动作数量
            override fun getChildrenCount(groupPosition: Int): Int = actionImages[groupPosition].size // 返回照片数量
            override fun getGroup(groupPosition: Int): Any = actionTitles[groupPosition] //返回动作名称
            override fun getChild(groupPosition: Int, childPosition: Int): Any = actionImages[groupPosition][childPosition] //返回图片ID
            override fun getGroupId(groupPosition: Int): Long = groupPosition.toLong() //返回组位置ID（长整型）
            override fun getChildId(groupPosition: Int, childPosition: Int): Long = childPosition.toLong() //返回子项位置ID（长整型）
            override fun hasStableIds(): Boolean = true //ID是否稳定

            override fun getGroupView(groupPosition: Int, isExpanded: Boolean, convertView: android.view.View?, parent: android.view.ViewGroup?): android.view.View {
                val view = convertView ?: layoutInflater.inflate(android.R.layout.simple_expandable_list_item_1, parent, false)
                val tvTitle = view.findViewById<TextView>(android.R.id.text1)
                tvTitle.text = actionTitles[groupPosition]
                tvTitle.textSize = 18f
                tvTitle.setPadding(20, 10, 0, 10)
                return view
            }

            override fun getChildView(groupPosition: Int, childPosition: Int, isLastChild: Boolean, convertView: android.view.View?, parent: android.view.ViewGroup?): android.view.View {
                val imageView = ImageView(this@TrainSnapshotActivity)
                // ✅ 修复：使用完整路径的LayoutParams
                imageView.layoutParams = android.widget.AbsListView.LayoutParams(
                    android.widget.AbsListView.LayoutParams.MATCH_PARENT,
                    200
                )
                imageView.scaleType = ImageView.ScaleType.CENTER_CROP
                Glide.with(this@TrainSnapshotActivity)
                    .load(actionImages[groupPosition][childPosition])
                    .into(imageView)
                return imageView
            }

            override fun isChildSelectable(groupPosition: Int, childPosition: Int): Boolean = true
        })

        expandableSnapshot.setOnChildClickListener { _, _, groupPosition, childPosition, _ ->
            Toast.makeText(
                this,
                "查看【${actionTitles[groupPosition]}】的第${childPosition + 1}张快照",
                Toast.LENGTH_SHORT
            ).show()
            true
        }
        expandableSnapshot.expandGroup(0)
    }

    private fun bindClickEvents() {
        btnBack.setOnClickListener { finish() }
    }
}