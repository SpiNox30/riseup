HORIZON → ANDROID (drop-in patch)

1) Copie tout le contenu de ce zip à la racine du projet **RiseUpAndroid** en respectant les chemins.
2) Dans **AndroidManifest.xml**, ajoute dans <application>:
   <activity
       android:name="com.riseup.hzn.HorizonMainActivity"
       android:theme="@style/Theme.RiseUp.Horizon"
       android:exported="true" />
3) Dans **app/build.gradle(.kts)** ajoute ces deps dans dependencies { } (si absentes):
   implementation("androidx.appcompat:appcompat:1.7.0")
   implementation("com.google.android.material:material:1.12.0")
   implementation("androidx.core:core-ktx:1.13.1")
   implementation("androidx.recyclerview:recyclerview:1.3.2")
   implementation("androidx.navigation:navigation-fragment-ktx:2.7.7")
   implementation("androidx.navigation:navigation-ui-ktx:2.7.7")

4) Sync Gradle → Build → Run en lançant **HorizonMainActivity**.
   Tu obtiendras: Accueil (greeting + humeurs + citation), Communauté (post + feed), Routine & Plus placeholders.

Tu veux que je branche Supabase, la vraie navbar icônes, et ta police ? Dis-moi et je patch.
