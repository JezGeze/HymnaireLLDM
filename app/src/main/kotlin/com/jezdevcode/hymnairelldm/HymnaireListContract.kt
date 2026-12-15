package com.jezdevcode.hymnairelldm

interface HymnaireListContract {
    
    interface HLView{
        fun insertInitialHymns()
        fun showFrenchTitles(
                            hymnNumberList: List<String>,
                            frenchTitlesList: List<String>,
                            spanishTitlesList: List<String>,
                            hymnTematicsList: List<String>,
                            hymnsFirstVersesList: List<String>,
                            hymnsChorusesList: List<String>,
                            hymnsVersesList: List<String>
                            )
    }
    interface HLPresenter{
        fun getInitialHymns()
        fun getAllFrenchTitle()
    }
    
    interface Cantos{
        suspend fun loadInitialHymns()
        suspend fun getAndSendAllHymnsFrenchsTitles(): List<String>
        suspend fun getAndSendAllHymnsNumbers(): List<String>
        suspend fun getAndSendAllSpanishTitle(): List<String>
        suspend fun getAndSendAllHymnsTematics(): List<String>
        suspend fun getAndSendAllHymnsFirstVerse(): List<String>
        suspend fun getAndSendAllHymnsChorus(): List<String>
        suspend fun getAndSendAllHymnsVerses(): List<String>
    }
}
