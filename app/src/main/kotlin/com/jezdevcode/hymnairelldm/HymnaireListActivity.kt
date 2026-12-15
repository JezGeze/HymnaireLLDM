package com.jezdevcode.hymnairelldm

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView
import com.jezdevcode.hymnairelldm.JsonManager
import com.jezdevcode.hymnairelldm.database.DatabaseProvider
import com.jezdevcode.hymnairelldm.database.HymnRepository
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import androidx.core.text.HtmlCompat
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.LinearLayoutManager
import com.jezdevcode.hymnairelldm.recyclerView.HymnaireListAdapter
import android.content.Intent
import android.content.Context

class HymnaireListActivity : AppCompatActivity(), HymnaireListContract.HLView {
    //private lateinit var txtFrenchTitle: TextView
    
    private lateinit var recyclerView: RecyclerView
    
    private lateinit var presenterHL: HymnaireListContract.HLPresenter
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hymnaire_list)
        
        presenterInit()
        getViews()
        insertInitialHymns()
        presenterHL.getAllFrenchTitle()
        
    }
    
    //Start Metodos propios de la activity *********************************************************************************
    
    fun presenterInit(){
        presenterHL = HymnaireListPresenter(this,Cantos(this))
    }
    
    fun getViews(){
        //txtFrenchTitle = findViewById(R.id.txt_french_title)
        recyclerView = findViewById(R.id.rv_hymnaire_list_titles)
    }
    
    //Start metodos Room ******************************************************************************************************
    
    override fun insertInitialHymns(){
        presenterHL.getInitialHymns()
    }
    
    override fun showFrenchTitles(
                                    hymnNumberList: List<String>,
                                    frenchTitlesList: List<String>,
                                    spanishTitlesList: List<String>,
                                    hymnsTematicsList: List<String>,
                                    hymnsFirstVersesList: List<String>,
                                    hymnsChorusesList: List<String>,
                                    hymnsVersesList: List<String>
                                    ){
        //val textToFormater = frenchTitlesList.joinToString("<br>")
        //textFrenchTitle.text = HtmlCompat.fromHtml(textToFormater, HtmlCompat.FROM_HTML_MODE_LEGACY)
        adaptersInfo(hymnNumberList, frenchTitlesList, spanishTitlesList, hymnsTematicsList, hymnsFirstVersesList, hymnsChorusesList, hymnsVersesList)
    }
    
    fun adaptersInfo(
                    hymnNumbersList: List<String>,
                    titlesList: List<String>,
                    spanishTitlesList: List<String>,
                    hymnsTematicsList: List<String>,
                    hymnsFirstVersesList: List<String>,
                    hymnsChorusesList: List<String>,
                    hymnsVersesList: List<String>
                    ){
        val adapter = HymnaireListAdapter(this, hymnNumbersList, titlesList) {index -> changeActivity(this,index,hymnNumbersList,titlesList, spanishTitlesList, hymnsTematicsList, hymnsFirstVersesList, hymnsChorusesList, hymnsVersesList)}
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }
    
    companion object{
        var hymnNumber = "0"
        var hymnTitle = ""
        var hymnSpanishTitle = ""
        var hymnTematic = ""
        var hymnFirstVerse = ""
        var hymnChorus = ""
        var hymnVerses = ""
        
        fun changeActivity(
                            context: Context,
                            currentIndex: Int,
                            hymnNumbersList: List<String>,
                            titlesList: List<String>,
                            spanishTitlesList: List<String>,
                            hymnsTematicsList: List<String>,
                            hymnsFirstVersesList: List<String>,
                            hymnsChorusesList: List<String>,
                            hymnsVersesList: List<String>
            ){
            
            hymnNumber = hymnNumbersList[currentIndex]
            hymnTitle = titlesList[currentIndex]
            hymnSpanishTitle = spanishTitlesList[currentIndex]
            hymnTematic = hymnsTematicsList[currentIndex]
            hymnFirstVerse = hymnsFirstVersesList[currentIndex]
            hymnChorus = hymnsChorusesList[currentIndex]
            hymnVerses = hymnsVersesList[currentIndex]
            
            val intent = Intent(context,HymnPageActivity::class.java)
            context.startActivity(intent)
        }
    }
    
    
    //Metodos de prueba, para borrar ******************************************************************************************
    
    //Este mètodo es de prueba
    // pruebaJson() carga del JsonManager la lista de himnos del Json a través de Gson y se lo pasa al text view
    /*
    fun pruebaJson(){
        val hymn = JsonManager.loadHymns(this)
        txtFrenchTitle.text = hymn.toString()
    }*/
    
}