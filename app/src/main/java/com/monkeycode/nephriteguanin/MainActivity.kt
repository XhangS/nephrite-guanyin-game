package com.monkeycode.nephriteguanin

import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {
    
    private lateinit var scrollView: ScrollView
    private lateinit var container: LinearLayout
    private lateinit var chapterTitle: TextView
    private lateinit var storyContent: TextView
    private lateinit var choicesContainer: LinearLayout
    private lateinit var endingTitle: TextView
    
    private var currentNodeId: String = "opening"
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        scrollView = findViewById(R.id.scrollView)
        container = findViewById(R.id.container)
        chapterTitle = findViewById(R.id.chapterTitle)
        storyContent = findViewById(R.id.storyContent)
        choicesContainer = findViewById(R.id.choicesContainer)
        endingTitle = findViewById(R.id.endingTitle)
        
        loadNode(currentNodeId)
    }
    
    private fun loadNode(nodeId: String) {
        val node = StoryData.getNode(nodeId) ?: return
        
        currentNodeId = nodeId
        
        chapterTitle.text = node.chapterTitle
        
        if (node.isEnding) {
            chapterTitle.text = getString(R.string.ending)
            endingTitle.visibility = View.VISIBLE
            endingTitle.text = getString(R.string.ending_title, node.endingTitle ?: "")
        } else {
            endingTitle.visibility = View.GONE
        }
        
        storyContent.text = node.content.trimMargin()
        
        choicesContainer.removeAllViews()
        
        node.choices.forEach { choice ->
            val button = Button(this).apply {
                text = choice.text
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    topMargin = resources.getDimensionPixelSize(R.dimen.button_margin_top)
                }
                setPadding(
                    resources.getDimensionPixelSize(R.dimen.button_padding_horizontal),
                    resources.getDimensionPixelSize(R.dimen.button_padding_vertical),
                    resources.getDimensionPixelSize(R.dimen.button_padding_horizontal),
                    resources.getDimensionPixelSize(R.dimen.button_padding_vertical)
                )
                textSize = 15f
                setTextColor(ContextCompat.getColor(this@MainActivity, android.R.color.white))
                setBackgroundResource(R.drawable/button_background)
                setOnClickListener {
                    loadNode(choice.nextNodeId)
                }
            }
            choicesContainer.addView(button)
        }
        
        scrollView.smoothScrollTo(0, 0)
    }
}
