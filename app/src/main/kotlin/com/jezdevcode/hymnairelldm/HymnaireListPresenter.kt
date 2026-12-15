package com.jezdevcode.hymnairelldm

import com.jezdevcode.hymnairelldm.HymnaireListContract.HLPresenter
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class HymnaireListPresenter (private val viewHL: HymnaireListContract.HLView, private val modelHL: HymnaireListContract.Cantos ) : HymnaireListContract.HLPresenter{

    override fun getInitialHymns() {
        CoroutineScope(Dispatchers.IO).launch {
            modelHL.loadInitialHymns()
        }
    }
    
    override fun getAllFrenchTitle() {
        
        CoroutineScope(Dispatchers.IO).launch {
            val frenchTitles = modelHL.getAndSendAllHymnsFrenchsTitles()
            val hymnsNumbers = modelHL.getAndSendAllHymnsNumbers()
            val spanishTitle = modelHL.getAndSendAllSpanishTitle()
            val hymnsTematics = modelHL.getAndSendAllHymnsTematics()
            val hymnsFirstVerses = modelHL.getAndSendAllHymnsFirstVerse()
            val hymnsChoruses = modelHL.getAndSendAllHymnsChorus()
            val hymnsVerses = modelHL.getAndSendAllHymnsVerses()
            withContext(Dispatchers.Main){
                viewHL.showFrenchTitles(hymnsNumbers,frenchTitles,spanishTitle,hymnsTematics,hymnsFirstVerses,hymnsChoruses,hymnsVerses)
            }
        }
        
    }
    
}
