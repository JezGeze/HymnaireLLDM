package com.jezdevcode.hymnairelldm

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
import androidx.core.text.HtmlCompat

class HymnPageActivity : AppCompatActivity() {

    private lateinit var tvTitle: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hymn_page)
        
        getViews()
        showHymn()
    }
    
    private fun getViews(){
        tvTitle = findViewById(R.id.tv_title)
    }
    
    private fun showHymn(){
        val number = HtmlCompat.fromHtml(HymnaireListActivity.hymnNumber, HtmlCompat.FROM_HTML_MODE_LEGACY)
        val title = HtmlCompat.fromHtml(HymnaireListActivity.hymnTitle, HtmlCompat.FROM_HTML_MODE_LEGACY)
        tvTitle.text = "$number. $title"
    }
    
}
