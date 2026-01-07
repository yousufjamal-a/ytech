# Color Variants Setup for New Products

## 📸 Images You've Added

Based on the images you shared, I've prepared the system for:

1. **Xiaomi 13 Ultra** (ID: 9) - Silver/Grey & Bronze/Gold variants
2. **Xiaomi 15 Ultra** (ID: 16) - Silver/Grey & Bronze/Gold variants  
3. **Poco Pad X1** (ID: 24) - Dark Gray & Blue variants

## ✅ What I've Done

1. ✅ Updated color specifications in `products.js` to include the new colors
2. ✅ Created placeholder structure in `colorImageMap.js` (commented out, ready to activate)
3. ✅ System is ready - just needs image files

## 📋 Next Steps: Add Your Images

### Step 1: Add Images to Assets Folder

Place your color variant images in `src/assets/Fonts/img/` with these exact names:

**For Xiaomi 13 Ultra:**
- `Xiaomi 13 Ultra Silver.jpg` (or .webp)
- `Xiaomi 13 Ultra Bronze.jpg` (or .webp)
- `Xiaomi 13 Ultra Gold.jpg` (or .webp) (if you have it)

**For Xiaomi 15 Ultra:**
- `xiaomi 15 ultra Silver.jpg` (or .webp)
- `xiaomi 15 ultra Bronze.jpg` (or .webp)
- `xiaomi 15 ultra Gold.jpg` (or .webp) (if you have it)

**For Poco Pad X1:**
- `Poco Pad X1 Gray.jpg` (or .webp) - for the dark gray variant
- `Poco Pad X1 Blue.jpg` (or .webp) - for the blue variant

### Step 2: Uncomment and Update colorImageMap.js

Once images are added, open `src/utils/colorImageMap.js` and:

1. **Uncomment the import statements** for the images you added
2. **Uncomment the product entries** in `colorImageMap`
3. **Update file extensions** if needed (.jpg vs .webp)

**Example for Xiaomi 13 Ultra:**
```javascript
// Change from:
// import Xiaomi13UltraSilver from "../assets/Fonts/img/Xiaomi 13 Ultra Silver.jpg";

// To:
import Xiaomi13UltraSilver from "../assets/Fonts/img/Xiaomi 13 Ultra Silver.jpg";
```

**Then uncomment the map entry:**
```javascript
// Change from:
// 9: {
//   "Silver": [Xiaomi13UltraSilver],
//   "Bronze": [Xiaomi13UltraBronze],
//   "Gold": [Xiaomi13UltraGold],
// },

// To:
9: {
  "Silver": [Xiaomi13UltraSilver],
  "Bronze": [Xiaomi13UltraBronze],
  "Gold": [Xiaomi13UltraGold],
},
```

### Step 3: Test

1. Navigate to the product page (e.g., Xiaomi 13 Ultra)
2. Click on color buttons (Silver, Bronze, Gold)
3. Verify images change correctly

## 🎨 Color Name Matching

**Important:** The color names in `colorImageMap` must match the colors in `products.js`:

**Xiaomi 13 Ultra:**
- ✅ "Silver" matches "Silver" in Color specification
- ✅ "Bronze" matches "Bronze" in Color specification
- ✅ "Gold" matches "Gold" in Color specification

**Poco Pad X1:**
- ✅ "Black" matches "Black" (Gray image will show for Black selection)
- ✅ "Blue" matches "Blue"

## 📝 Quick Reference

| Product | ID | Colors to Add | Image Names |
|---------|-----|---------------|-------------|
| Xiaomi 13 Ultra | 9 | Silver, Bronze, Gold | `Xiaomi 13 Ultra [Color].jpg` |
| Xiaomi 15 Ultra | 16 | Silver, Bronze, Gold | `xiaomi 15 ultra [Color].jpg` |
| Poco Pad X1 | 24 | Gray (for Black), Blue | `Poco Pad X1 [Color].jpg` |

## ⚠️ Notes

1. **File Names**: Must match exactly (including spaces and capitalization)
2. **File Extensions**: Can be `.jpg`, `.webp`, `.png` - just update imports accordingly
3. **Gray vs Black**: For Poco Pad X1, the dark gray image will show when "Black" is selected (you can rename the color in products.js if needed)

## 🚀 After Adding Images

Once you've:
1. ✅ Added images to `src/assets/Fonts/img/`
2. ✅ Uncommented imports in `colorImageMap.js`
3. ✅ Uncommented map entries

The color variant feature will automatically work! Users will see different product images when they select different colors.

---

**Need Help?** If you share the exact image file names, I can update the code for you automatically!

