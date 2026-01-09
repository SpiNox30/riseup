🚀 PATCH GLOBAL — FAIS EXACTEMENT ÇA (3 minutes chrono)

1) Dépose / remplace aux chemins EXACTS :
   • app/src/main/res/layout/activity_offers.xml                 ✅ (layout correct)
   • app/src/main/res/values/activity_offers.xml                 ✅ (neutralise la mauvaise version dans values/)
   • app/src/main/java/com/riseup/app/OffersActivity.kt          ✅ (imports OK)
   • app/src/main/java/com/riseup/app/billing/BillingManager.kt  ✅ (optionnel tant que tu ne testes pas Billing)
   • app/build.gradle.add                                         ℹ️ (ouvre et COPIE le contenu dans app/build.gradle)

2) Supprime si présent : app/src/main/res/values/strings_patch.xml (doublons de clés).

3) Dans AndroidManifest.xml, vérifie que l’activité est déclarée :
   (copie depuis AndroidManifest.add)
   <activity android:name=".OffersActivity" android:exported="false" />

4) Dans app/build.gradle (module app) → ajoute tout ce qu’il y a dans build.gradle.add
   puis "Sync Now".

5) Build propre :
   • Build > Clean Project
   • Build > Rebuild Project
   • Run sur ton device.

👉 Objectif de ce patch : faire BUILDER et LANCER l’app maintenant, SANS Billing obligatoire.
Quand tu voudras tester Billing via Play Console, remplace les SKUs dans BillingManager + installe l’app via Play (compte testeur).

Si ça coince encore : File > Invalidate Caches / Restart, puis relance les étapes 4 et 5.
