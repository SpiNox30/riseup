# RiseUp — Android (Kotlin, XML, Navigation)

Projet prêt à ouvrir dans Android Studio. Fonctions incluses :
- Splash screen natif (Android 12+)
- Auth simplifiée (fake) avec `SharedPreferences`
- 3 écrans : Connexion → Accueil → Paramètres (déconnexion)
- Material Design 3 (MDC 1.12), ViewBinding, Navigation Component

## Ouvrir & Lancer
1. Ouvre **Android Studio** → *Open* → sélectionne ce dossier.
2. Laisse Android Studio installer les SDK/Gradle s’il le propose.
3. Clique ▶️ **Run** sur un émulateur ou un téléphone.

## Générer un AAB signé (Play Console)
1. `Build` → `Generate Signed App Bundle / APK…` → `App Bundle`.
2. Crée un **Key Store** si tu n’en as pas (garde le mot de passe).
3. Sélectionne *release*, renseigne les mots de passe, **Finish**.
4. Le fichier `.aab` est dans `app/release/`. Monte-le sur la Play Console.
5. Si la Console dit *“Le code de version X est déjà utilisé”* → dans `app/build.gradle.kts` augmente `versionCode` (ex: 2) et `versionName` (ex: 1.0.1), rebuild.

## Personnaliser
- Nom du package : `applicationId` dans `app/build.gradle.kts`.
- Icône : remplace `res/mipmap-anydpi-v26/ic_launcher.xml` + `drawable/ic_launcher_foreground.xml` (ou utilise *Image Asset*).
- Thème : `res/values/themes.xml`.
- Accès protégé : remplace la “fake login” par ta vraie logique.

Bon dev 🚀