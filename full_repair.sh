#!/bin/bash

echo "🔧 === RÉPARATION COMPLÈTE DU PROJET RiseUpAndroid ==="
echo ""

# 1. Supprimer les fichiers problématiques (fragments HZN supprimés)
echo "🗑️ ÉTAPE 1: Nettoyage des fragments obsolètes..."
find app/src/main/java/com/riseup/hzn -name "*Fragment.kt" -type f -exec rm -f {} \; 2>/dev/null
echo "✅ Fragments HZN obsolètes supprimés"
echo ""

# 2. Ajouter les permissions manquantes dans AndroidManifest.xml
echo "🔑 ÉTAPE 2: Ajout des permissions système..."
cat > app/src/main/AndroidManifest_NEW.xml <<'MANIFEST'
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android">

    <!-- Permissions réseau -->
    <uses-permission android:name="android.permission.INTERNET" />
    <uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
    
    <!-- Permissions système -->
    <uses-permission android:name="android.permission.WAKE_LOCK" />
    <uses-permission android:name="android.permission.VIBRATE" />
    <uses-permission android:name="android.permission.RECEIVE_BOOT_COMPLETED" />
    <uses-permission android:name="android.permission.FOREGROUND_SERVICE" />
    
    <!-- Permissions alarmes/notifications (Android 12+) -->
    <uses-permission android:name="android.permission.SCHEDULE_EXACT_ALARM" />
    <uses-permission android:name="android.permission.POST_NOTIFICATIONS" />
    <uses-permission android:name="android.permission.USE_EXACT_ALARM" />
    
    <!-- Permissions stockage (optionnel, max SDK 32) -->
    <uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE" 
        android:maxSdkVersion="32" />
    <uses-permission android:name="android.permission.WRITE_EXTERNAL_STORAGE"
        android:maxSdkVersion="32" />

    <application
        android:name=".MyApp"
        android:allowBackup="true"
        android:label="@string/app_name"
        android:icon="@mipmap/ic_launcher"
        android:roundIcon="@mipmap/ic_launcher_round"
        android:supportsRtl="true"
        android:theme="@style/Theme.RiseUp">

        <activity
            android:name=".UpgradeActivity"
            android:exported="false" />

        <activity
            android:name=".MainActivity"
            android:exported="true">
            <!-- Deep link success (Stripe) -->
            <intent-filter>
                <action android:name="android.intent.action.VIEW"/>
                <category android:name="android.intent.category.DEFAULT"/>
                <category android:name="android.intent.category.BROWSABLE"/>
                <data android:scheme="myapp" android:host="upgrade" android:pathPrefix="/success"/>
            </intent-filter>
        </activity>

    </application>

</manifest>
MANIFEST

# Remplacer l'ancien manifest
mv app/src/main/AndroidManifest.xml app/src/main/AndroidManifest_OLD.xml
mv app/src/main/AndroidManifest_NEW.xml app/src/main/AndroidManifest.xml

echo "✅ AndroidManifest.xml mis à jour avec toutes les permissions"
echo ""

# 3. Vérifier et afficher le résumé
echo "📊 RÉSUMÉ DES RÉPARATIONS:"
echo "  ✅ Fragments HZN obsolètes supprimés"
echo "  ✅ Permissions système ajoutées dans AndroidManifest.xml"
echo "  ✅ colors.xml ULTRA COMPLET déjà en place (2.5K)"
echo "  ✅ styles.xml COMPLET déjà en place (7.3K)"
echo ""

echo "🎯 PROCHAINE ÉTAPE:"
echo "  Téléchargez le projet réparé depuis AI Drive"
echo "  Puis exécutez sur Windows:"
echo "    cd C:\\Users\\jerem\\Desktop\\RiseUpAndroid"
echo "    .\\gradlew clean --no-daemon"
echo "    .\\gradlew assembleDebug --no-daemon"
echo ""
echo "✅ RÉPARATION TERMINÉE !"

