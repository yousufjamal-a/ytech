# Adding Color Variants for Other Products

## 📋 Current Status

**Currently Implemented:**
- ✅ Galaxy S25 Edge (ID: 4) - Black & Blue variants

**Products with Color Options (but no variant images yet):**
- Galaxy S25 (ID: 1) - Black, White, Blue, Purple, Green
- Galaxy S25+ (ID: 2) - Black, White, Blue, Silver, Purple
- Galaxy S25 Ultra (ID: 3) - Black, White, Blue, Green, Orange
- Galaxy S25 FE (ID: 5) - Black, White, Blue, Purple, Green
- Galaxy Z Flip7 (ID: 6) - Black, White, Blue, Purple, Mint
- Galaxy Z Fold7 (ID: 7) - Black, White, Blue, Gray
- And many more...

## 🎯 How to Add Color Variants for Other Products

### Step 1: Add Images to Assets Folder

Place your color variant images in `src/assets/Fonts/img/` with this naming pattern:
```
Product Name Color.jpg
Product Name Color2.jpg
Product Name Color3.jpg
```

**Example:**
- `Galaxy S25 Black.jpg`
- `Galaxy S25 Black2.jpg`
- `Galaxy S25 Blue.jpg`
- `Galaxy S25 Blue2.jpg`

### Step 2: Import Images in colorImageMap.js

Add imports at the top of `src/utils/colorImageMap.js`:

```javascript
// Galaxy S25 color variants
import GalaxyS25Black from "../assets/Fonts/img/Galaxy S25 Black.jpg";
import GalaxyS25Black2 from "../assets/Fonts/img/Galaxy S25 Black2.jpg";
import GalaxyS25Blue from "../assets/Fonts/img/Galaxy S25 Blue.jpg";
import GalaxyS25Blue2 from "../assets/Fonts/img/Galaxy S25 Blue2.jpg";
import GalaxyS25White from "../assets/Fonts/img/Galaxy S25 White.jpg";
```

### Step 3: Add to colorImageMap

Add the product to the `colorImageMap` object:

```javascript
export const colorImageMap = {
  4: { // Galaxy S25 Edge
    "Black": [GalaxyS25EdgeBlack, ...],
    "Blue": [GalaxyS25EdgeBlue, ...],
  },
  1: { // Galaxy S25 (NEW)
    "Black": [GalaxyS25Black, GalaxyS25Black2],
    "Blue": [GalaxyS25Blue, GalaxyS25Blue2],
    "White": [GalaxyS25White],
  },
  // Add more products...
};
```

### Step 4: Verify Color Names Match

Make sure the color names in `colorImageMap` match exactly with the colors in the product's `specifications.Color`:

**In products.js:**
```javascript
specifications: {
  "Color": "Black, White, Blue, Purple, Green" // Must match!
}
```

**In colorImageMap.js:**
```javascript
1: {
  "Black": [...],  // ✅ Matches
  "White": [...],  // ✅ Matches
  "Blue": [...],   // ✅ Matches
}
```

## 🚀 Quick Template

Here's a template you can copy for any product:

```javascript
// 1. Import images
import ProductNameBlack from "../assets/Fonts/img/Product Name Black.jpg";
import ProductNameBlue from "../assets/Fonts/img/Product Name Blue.jpg";

// 2. Add to colorImageMap
PRODUCT_ID: { // Product Name
  "Black": [ProductNameBlack],
  "Blue": [ProductNameBlue],
  // Add more colors...
},
```

## 📝 Example: Adding Galaxy S25

If you have images like:
- `Galaxy S25 Black.jpg`
- `Galaxy S25 Blue.jpg`
- `Galaxy S25 White.jpg`

**1. Add imports:**
```javascript
import GalaxyS25Black from "../assets/Fonts/img/Galaxy S25 Black.jpg";
import GalaxyS25Blue from "../assets/Fonts/img/Galaxy S25 Blue.jpg";
import GalaxyS25White from "../assets/Fonts/img/Galaxy S25 White.jpg";
```

**2. Add to map:**
```javascript
1: { // Galaxy S25 (id: 1)
  "Black": [GalaxyS25Black],
  "Blue": [GalaxyS25Blue],
  "White": [GalaxyS25White],
},
```

That's it! The system will automatically work for that product.

## ⚠️ Important Notes

1. **Color Name Matching**: Colors are matched case-insensitively, but must be exact (e.g., "Black" not "Dark Black")
2. **Product ID**: Use the exact product ID from `products.js`
3. **Image Paths**: Make sure image file names match exactly (including spaces and capitalization)
4. **Default Image**: If no color variant is found, it uses the default product image

## 🎨 Color Name Variations

The system handles these variations:
- ✅ "Black" = "black" = "BLACK" = " Black " (trimmed)
- ❌ "Black" ≠ "Dark Black" (must be exact match)

## 🔍 Testing

After adding color variants:
1. Navigate to the product page
2. Click on different color buttons
3. Verify the image changes correctly
4. Check browser console for any import errors

---

**Need Help?** Check `COLOR_VARIANT_GUIDE.md` for more details.

