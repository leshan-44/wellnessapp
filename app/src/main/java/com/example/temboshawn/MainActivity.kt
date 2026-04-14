package com.example.temboshawn

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.LoadAdError
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

class MainActivity : AppCompatActivity() {
    var mInterstitialAd: InterstitialAd?=null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        Banner ad
        MobileAds.initialize(this)
        val adView=findViewById<AdView>(R.id.adview)
        val adRequest= AdRequest.Builder().build()
        adView.loadAd(adRequest)

        loadInterstitialAd()





        val healthy_recipe = findViewById<Button>(R.id.healthy_recipes)

        healthy_recipe.setOnClickListener {
            val intent = Intent(this, HealthyRecipes::class.java)
            startActivity(intent)
            showInterstitialAd()
        }

        val nutrititon_advice = findViewById<Button>(R.id.nutrition_advice)

        nutrititon_advice.setOnClickListener {
            val intent = Intent(this, Nutrititon::class.java)
            startActivity(intent)
        }

        val meditation = findViewById<Button>(R.id.meditation)

        meditation.setOnClickListener {
            val intent = Intent(this, Meditation::class.java)
            startActivity(intent)
        }

        val hydrationAlert = findViewById<Button>(R.id.hydration_alert)

        hydrationAlert.setOnClickListener {
            val intent = Intent(this, HydrationAlert::class.java)
            startActivity(intent)
        }

        val startExercise = findViewById<Button>(R.id.start_exercise)

        startExercise.setOnClickListener {
            val intent = Intent(this, StartExercise::class.java)
            startActivity(intent)
        }

        val dailyMotivation = findViewById<Button>(R.id.daily_motivation)

        dailyMotivation.setOnClickListener {
            val intent = Intent(this, DailyMotivation::class.java)
            startActivity(intent)
        }

        val dailyGoals = findViewById<Button>(R.id.daily_goals)

        dailyGoals.setOnClickListener {
            val intent = Intent(this, DailyGoals::class.java)
            startActivity(intent)
        }

        val checkProgress = findViewById<Button>(R.id.check_progress)

        checkProgress.setOnClickListener {
            val intent = Intent(this, CheckProgress::class.java)
            startActivity(intent)
        }
    }

//    function to load interstitial ad
fun loadInterstitialAd(){
    val adRequest= AdRequest.Builder().build()

    InterstitialAd.load(this,
        "ca-app-pub-3940256099942544/1033173712",
        adRequest,
        object : InterstitialAdLoadCallback(){
            override fun onAdLoaded(ad: InterstitialAd) {
                mInterstitialAd=ad
            }

            override fun onAdFailedToLoad(p0: LoadAdError) {
                mInterstitialAd=null
            }
        }
    )
}
//    create the show interstitial function
fun showInterstitialAd(){
    if (mInterstitialAd!=null){
        mInterstitialAd?.show(this)
    }
}

}