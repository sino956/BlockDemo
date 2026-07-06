package com.example.blockdemo
import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import android.util.Log
import android.widget.Toast

// C mon tout premier projet,

// annotations pour mémoriser le langage et expliquer le raisonnement
class BlockerService : AccessibilityService() {
    private var dernierBlocage: Long = 0
    // class = créer un objet, ici blocker service + variable dernierblocage
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        val ecran = rootInActiveWindow
        if (ecran == null) return
        //scannerEcranPourTrouverID(ecran)

val prefs = getSharedPreferences("brochachoPrefs", MODE_PRIVATE)
        val desactiveYTB = prefs.getBoolean("bloquerYTB",false)
        val desactiveInsta = prefs.getBoolean("bloquerInsta", false)


        // on va récupérer tout ce qui est affiché à la valeur écran

        val listeReels = ecran.findAccessibilityNodeInfosByViewId("com.instagram.android:id/clips_viewer_view_pager")
        val ongletAccueil = ecran.findAccessibilityNodeInfosByViewId("com.instagram.android:id/feed_tab")
        val ongletMessages = ecran.findAccessibilityNodeInfosByViewId("com.instagram.android:id/direct_tab")
        val listeShortsYoutube = ecran.findAccessibilityNodeInfosByViewId("com.google.android.youtube:id/reel_recycler")
        val ongletStory = ecran.findAccessibilityNodeInfosByViewId("com.instagram.android:id/reel_viewer_header")

//de base je voulais fonctionner en récupérant seulement du texte et agir en fonction de.
// Mais ça ne marchait pas en fonction des differentes langues.
// Donc il a fallu repérer dans les logscats qu est ce qui correspondait à des ID qu'il faut ban ou pas

        var dangerInsta = false
        if (listeReels.isNotEmpty()) {
            dangerInsta = true
            if (ongletStory.isNotEmpty()) {
                dangerInsta = false
            }
                if (ongletAccueil.isNotEmpty() && (ongletAccueil[0].isSelected || ongletAccueil[0].parent?.isSelected == true)) {
                    dangerInsta = false
                }
                if (ongletMessages.isNotEmpty() && (ongletMessages[0].isSelected || ongletMessages[0].parent?.isSelected == true)) {
                    dangerInsta = false
                }
            }
//Si un reel est à l'écran on part du principe qu'il est dangereux sauf si c'est dans la colonne accueil ou message ou story


        if ((listeShortsYoutube.isNotEmpty() && desactiveYTB) || (dangerInsta && desactiveInsta)) {

            val tempsActuel = System.currentTimeMillis()
            if (tempsActuel - dernierBlocage < 2000) return
            Log.d("BlockerService", "Consanguin qui consomme des vidéos courtes")
            performGlobalAction(GLOBAL_ACTION_BACK)
            dernierBlocage = tempsActuel
        }
    }
    //Scanner pour logcat, désactivé
    private fun scannerEcranPourTrouverID(noeud: AccessibilityNodeInfo?) {
        if (noeud == null) return

        // Si l'élément a un ID caché, on l'affiche dans le Logcat !
        if (noeud.viewIdResourceName != null) {
            Log.d("ScannerID", "J'ai trouvé un ID : ${noeud.viewIdResourceName}")
        }

        for (i in 0 until noeud.childCount) {
            scannerEcranPourTrouverID(noeud.getChild(i))
        }
    }
    override fun onInterrupt() {
    }
}