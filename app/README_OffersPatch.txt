README — Offers layout (chemins EXACTS du module `app`)

Extraction au RACINE du projet Android (là où se trouve le dossier `app/`).

Fichiers inclus (déjà au bon chemin) :
- app/src/main/res/layout/activity_offers.xml
- app/src/main/res/values/strings_patch.xml
- app/build.gradle.add
- app/README_OffersPatch.txt (ce fichier)

Intégration :
1) Les fichiers de res tombent direct au bon endroit. 
   - Ouvre `app/src/main/res/values/strings.xml` et COPIE les clés de `strings_patch.xml` dedans (évite les doublons), puis tu peux supprimer `strings_patch.xml` si tu veux.

2) Ouvre `app/build.gradle` (module app) et ajoute dans `dependencies { }` :
   implementation "androidx.cardview:cardview:1.0.0"
   implementation "com.google.android.material:material:1.12.0"

3) Sync Gradle → Build > Clean Project → Rebuild.
   Si l’Aperçu Android Studio grince, lance l’appli sur device : runtime OK.

Astuce : si tu utilises Material3, remplace `androidx.cardview.widget.CardView`
par `com.google.android.material.card.MaterialCardView` (et adapte attrs).
