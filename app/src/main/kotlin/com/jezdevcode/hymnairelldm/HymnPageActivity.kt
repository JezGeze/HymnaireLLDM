package com.jezdevcode.hymnairelldm

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
import androidx.core.text.HtmlCompat

class HymnPageActivity : AppCompatActivity() {

    private lateinit var tvTitle: TextView
    private lateinit var tvSpanishTitle: TextView
    private lateinit var tvHymnTematic: TextView
    private lateinit var tvHymnFirstVerse: TextView
    private lateinit var tvHymnChorus: TextView
    private lateinit var tvHymnVerses: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hymn_page)
        
        getViews()
        showHymn()
    }
    
    private fun getViews(){
        tvTitle = findViewById(R.id.tv_title)
        tvSpanishTitle = findViewById(R.id.tv_spanish_title)
        tvHymnTematic = findViewById(R.id.tv_hymn_tematic)
        tvHymnFirstVerse = findViewById(R.id.tv_hymn_first_verse)
        tvHymnChorus = findViewById(R.id.tv_hymn_chorus)
        tvHymnVerses = findViewById(R.id.tv_hymn_verses)
    }
    
    private fun showHymn(){
        val number = HtmlCompat.fromHtml(HymnaireListActivity.hymnNumber, HtmlCompat.FROM_HTML_MODE_LEGACY)
        val title = HtmlCompat.fromHtml(HymnaireListActivity.hymnTitle, HtmlCompat.FROM_HTML_MODE_LEGACY)
        val spanishTitle = HtmlCompat.fromHtml(HymnaireListActivity.hymnSpanishTitle, HtmlCompat.FROM_HTML_MODE_LEGACY)
        val hymnTematic = HtmlCompat.fromHtml(HymnaireListActivity.hymnTematic, HtmlCompat.FROM_HTML_MODE_LEGACY)
        val firstVerse = HtmlCompat.fromHtml(HymnaireListActivity.hymnFirstVerse, HtmlCompat.FROM_HTML_MODE_LEGACY)
        val chorus = HtmlCompat.fromHtml(HymnaireListActivity.hymnChorus, HtmlCompat.FROM_HTML_MODE_LEGACY)
        val verses = HtmlCompat.fromHtml(HymnaireListActivity.hymnVerses, HtmlCompat.FROM_HTML_MODE_LEGACY)
        
        tvTitle.text = "$number. $title"
        tvSpanishTitle.text = "$spanishTitle"
        tvHymnTematic.text = "$hymnTematic"
        tvHymnFirstVerse.text = "$firstVerse"
        tvHymnChorus.text = "$chorus"
        tvHymnVerses.text = "$verses"
        
    }
    
}
