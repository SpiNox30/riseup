#!/bin/bash

echo "=== ANALYSE COMPLÈTE DU PROJET RiseUpAndroid ==="
echo ""

# 1. Structure du projet
echo "📁 STRUCTURE DU PROJET:"
ls -la app/src/main/
echo ""

# 2. Vérifier les ressources values
echo "📦 RESSOURCES VALUES:"
ls -lh app/src/main/res/values/*.xml 2>/dev/null | tail -20
echo ""

# 3. Vérifier les fragments Kotlin
echo "🔍 FRAGMENTS KOTLIN:"
find app/src/main/java -name "*Fragment.kt" 2>/dev/null
echo ""

# 4. Vérifier les layouts
echo "📱 LAYOUTS:"
ls app/src/main/res/layout/*.xml 2>/dev/null | wc -l
echo "Nombre total de layouts"
echo ""

# 5. Vérifier AndroidManifest.xml
echo "📋 ANDROIDMANIFEST.XML (premières lignes):"
head -30 app/src/main/AndroidManifest.xml
echo ""

# 6. Vérifier gradle
echo "🔧 BUILD.GRADLE (app):"
head -50 app/build.gradle 2>/dev/null || head -50 app/build.gradle.kts 2>/dev/null
echo ""

# 7. Rechercher les erreurs potentielles
echo "⚠️ FICHIERS DUPLIQUÉS:"
find app/src/main/res/values -name "*premium*.xml" 2>/dev/null
find app/src/main/res/values -name "*themes*.xml" 2>/dev/null
echo ""

