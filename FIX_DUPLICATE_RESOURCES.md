# 🔧 FIX : Erreurs "Duplicate resources"

## Problème
Android Studio affiche plusieurs erreurs "Duplicate resources" pour :
- Ask_Xenist
- Ask_Hemini
- Ask_Copilot
- Ask_Quploi

Ces erreurs sont causées par des fichiers de ressources en double.

## Solution Rapide (2 minutes)

### Étape 1 : Supprimer les doublons

Dans Android Studio :

1. Ouvrir `app/src/main/res/values/`
2. **SUPPRIMER** ces fichiers s'ils existent :
   - ❌ `colors_premium.xml` (garder `colors.xml`)
   - ❌ `styles_premium.xml` (garder `styles.xml`)

OU via ligne de commande :
```bash
cd RiseUpAndroid
rm app/src/main/res/values/colors_premium.xml
rm app/src/main/res/values/styles_premium.xml
```

### Étape 2 : Fusionner le contenu dans colors.xml

Remplacer TOUT le contenu de `app/src/main/res/values/colors.xml` par :

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>

    <!-- ============================================ -->
    <!-- PALETTE RISEUP PREMIUM                       -->
    <!-- ============================================ -->

    <!-- Couleurs Principales -->
    <color name="ru_primary">#7C4DFF</color>        <!-- Violet Primary -->
    <color name="ru_primary_dark">#5E35B1</color>  <!-- Violet Dark -->
    <color name="ru_rose">#FF4081</color>          <!-- Rose Accent -->
    <color name="ru_gold">#FFD700</color>          <!-- Or Premium -->

    <!-- Backgrounds -->
    <color name="ru_background">#0F1115</color>    <!-- Background principal -->
    <color name="ru_surface">#1A1D24</color>       <!-- Surface cards -->
    <color name="ru_card">#171D28</color>          <!-- Cards secondaires -->

    <!-- Textes -->
    <color name="ru_text">#FFFFFF</color>          <!-- Texte principal -->
    <color name="ru_text_dim">#B8C0CC</color>      <!-- Texte secondaire -->
    <color name="ru_on_surface">#FFFFFF</color>    <!-- Texte sur surfaces -->

    <!-- Strokes & Dividers -->
    <color name="ru_stroke">#2A3242</color>        <!-- Bordures -->

    <!-- ============================================ -->
    <!-- ALIASES LEGACY (rétrocompatibilité)          -->
    <!-- ============================================ -->

    <color name="hzn_bg">@color/ru_background</color>
    <color name="hzn_card">@color/ru_card</color>
    <color name="hzn_text">@color/ru_text</color>
    <color name="hzn_text_dim">@color/ru_text_dim</color>
    <color name="hzn_stroke">@color/ru_stroke</color>
    <color name="hzn_primary">@color/ru_primary</color>
    <color name="hzn_primary_dark">@color/ru_primary_dark</color>
    <color name="hzn_surface">@color/ru_surface</color>
    <color name="hzn_gold">#FFD700</color>
    <color name="han_gold">#FFD700</color>

    <!-- ============================================ -->
    <!-- AUTRES COULEURS                              -->
    <!-- ============================================ -->

    <color name="ic_launcher_background">#0F1115</color>

</resources>
```

### Étape 3 : Fusionner le contenu dans styles.xml

Remplacer TOUT le contenu de `app/src/main/res/values/styles.xml` par :

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>

    <!-- ============================================ -->
    <!-- THEME PRINCIPAL RISEUP                       -->
    <!-- ============================================ -->

    <style name="Theme.RiseUp" parent="Theme.Material3.Dark.NoActionBar">
        <item name="colorPrimary">@color/ru_primary</item>
        <item name="colorPrimaryDark">@color/ru_primary_dark</item>
        <item name="colorAccent">@color/ru_rose</item>
        <item name="android:windowBackground">@color/ru_background</item>
        <item name="android:statusBarColor">@color/ru_background</item>
        <item name="android:navigationBarColor">@color/ru_background</item>
        <item name="colorSurface">@color/ru_surface</item>
        <item name="colorOnSurface">@color/ru_text</item>
    </style>

    <!-- ============================================ -->
    <!-- BOUTONS PREMIUM                              -->
    <!-- ============================================ -->

    <style name="RU.Button.Primary" parent="Widget.Material3.Button">
        <item name="backgroundTint">@color/ru_primary</item>
        <item name="android:textColor">@color/ru_text</item>
        <item name="cornerRadius">28dp</item>
        <item name="android:minHeight">56dp</item>
        <item name="android:textSize">16sp</item>
        <item name="android:textAllCaps">false</item>
        <item name="elevation">0dp</item>
    </style>

    <style name="RU.Button.Secondary" parent="Widget.Material3.Button.OutlinedButton">
        <item name="backgroundTint">@color/ru_surface</item>
        <item name="android:textColor">@color/ru_text</item>
        <item name="strokeColor">@color/ru_stroke</item>
        <item name="strokeWidth">1dp</item>
        <item name="cornerRadius">28dp</item>
        <item name="android:minHeight">56dp</item>
        <item name="android:textSize">16sp</item>
        <item name="android:textAllCaps">false</item>
    </style>

    <style name="RU.Button.Pill" parent="Widget.Material3.Button.OutlinedButton">
        <item name="backgroundTint">@color/ru_surface</item>
        <item name="android:textColor">@color/ru_text</item>
        <item name="strokeColor">@color/ru_stroke</item>
        <item name="strokeWidth">1dp</item>
        <item name="cornerRadius">28dp</item>
        <item name="android:paddingStart">20dp</item>
        <item name="android:paddingEnd">20dp</item>
        <item name="android:textSize">14sp</item>
        <item name="android:textAllCaps">false</item>
    </style>

    <!-- ============================================ -->
    <!-- CARDS PREMIUM                                -->
    <!-- ============================================ -->

    <style name="RU.Card.Glass">
        <item name="cardBackgroundColor">#33FFFFFF</item>
        <item name="cardCornerRadius">16dp</item>
        <item name="cardElevation">0dp</item>
        <item name="strokeColor">@color/ru_stroke</item>
        <item name="strokeWidth">1dp</item>
    </style>

    <style name="RU.Card.Premium">
        <item name="cardBackgroundColor">@color/ru_surface</item>
        <item name="cardCornerRadius">16dp</item>
        <item name="cardElevation">0dp</item>
        <item name="strokeColor">@color/ru_gold</item>
        <item name="strokeWidth">2dp</item>
    </style>

    <!-- ============================================ -->
    <!-- TEXTES PREMIUM                               -->
    <!-- ============================================ -->

    <style name="RU.Text.H1">
        <item name="android:textSize">28sp</item>
        <item name="android:textColor">@color/ru_text</item>
        <item name="android:fontFamily">sans-serif-medium</item>
        <item name="android:textStyle">bold</item>
    </style>

    <style name="RU.Text.H2">
        <item name="android:textSize">22sp</item>
        <item name="android:textColor">@color/ru_text</item>
        <item name="android:fontFamily">sans-serif-medium</item>
    </style>

    <style name="RU.Text.H3">
        <item name="android:textSize">18sp</item>
        <item name="android:textColor">@color/ru_text</item>
        <item name="android:fontFamily">sans-serif-medium</item>
    </style>

    <style name="RU.Text.Body">
        <item name="android:textSize">16sp</item>
        <item name="android:textColor">@color/ru_text</item>
        <item name="android:fontFamily">sans-serif</item>
    </style>

    <style name="RU.Text.Caption">
        <item name="android:textSize">14sp</item>
        <item name="android:textColor">@color/ru_text_dim</item>
        <item name="android:fontFamily">sans-serif</item>
    </style>

    <!-- ============================================ -->
    <!-- BADGES PREMIUM                               -->
    <!-- ============================================ -->

    <style name="RU.Badge.Premium">
        <item name="android:background">@color/ru_gold</item>
        <item name="android:textColor">#000000</item>
        <item name="android:textSize">12sp</item>
        <item name="android:textStyle">bold</item>
        <item name="android:paddingStart">12dp</item>
        <item name="android:paddingEnd">12dp</item>
        <item name="android:paddingTop">4dp</item>
        <item name="android:paddingBottom">4dp</item>
    </style>

    <!-- ============================================ -->
    <!-- STYLES LEGACY (rétrocompatibilité)           -->
    <!-- ============================================ -->

    <style name="Theme.RiseUp.Horizon" parent="Theme.RiseUp">
        <item name="colorPrimary">@color/hzn_primary</item>
        <item name="colorSecondary">@color/hzn_primary_dark</item>
        <item name="colorSurface">@color/hzn_surface</item>
        <item name="android:windowBackground">@color/hzn_bg</item>
        <item name="android:statusBarColor">@color/hzn_bg</item>
        <item name="android:navigationBarColor">@color/hzn_bg</item>
    </style>

    <style name="Hzn.Headline">
        <item name="android:textSize">24sp</item>
        <item name="android:textColor">@color/hzn_text</item>
        <item name="android:fontFamily">sans-serif-medium</item>
        <item name="android:textStyle">bold</item>
    </style>

    <style name="Hzn.Title">
        <item name="android:textSize">18sp</item>
        <item name="android:textColor">@color/hzn_text</item>
        <item name="android:fontFamily">sans-serif-medium</item>
    </style>

    <style name="Hzn.Body">
        <item name="android:textSize">16sp</item>
        <item name="android:textColor">@color/hzn_text_dim</item>
        <item name="android:fontFamily">sans-serif</item>
    </style>

</resources>
```

### Étape 4 : Clean & Rebuild

Dans Android Studio :
```
1. Build → Clean Project
2. File → Invalidate Caches / Restart... → Invalidate and Restart
3. (Attendre le redémarrage)
4. Build → Rebuild Project
```

### Étape 5 : Vérifier

Si tout est OK, vous devriez voir :
```
BUILD SUCCESSFUL in Xs
```

## ✅ Résultat

- ✅ Plus d'erreurs "Duplicate resources"
- ✅ Toutes les couleurs premium disponibles
- ✅ Tous les styles premium disponibles
- ✅ Rétrocompatibilité maintenue

## 🆘 Si ça ne marche toujours pas

1. Supprimer manuellement :
   ```bash
   rm -rf app/build
   rm -rf build
   rm -rf .gradle
   ```

2. Dans Android Studio :
   ```
   File → Sync Project with Gradle Files
   ```

3. Rebuild

---

**Durée totale** : 2-3 minutes ⏱️
