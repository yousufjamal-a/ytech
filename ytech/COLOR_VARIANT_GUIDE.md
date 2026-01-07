# Color Variant Image Guide

## ✅ Feature Implemented

When users select a color (e.g., "Black" or "Blue") on the product detail page, the product image automatically changes to show that specific color variant.

## 🎯 How It Works

1. **Color Selection**: User clicks on a color button (Black, Blue, etc.)
2. **Image Mapping**: System looks up the correct image for that product + color combination
3. **Image Update**: Product image smoothly transitions to show the selected color variant

## 📁 Files Created/Modified

### 1. `src/utils/colorImageMap.js` (NEW)
- Maps product ID + color name to specific images
- Contains all color variant image imports
- Provides `getColorImage()` function to retrieve the correct image

### 2. `src/pages/ProductDetail.jsx` (MODIFIED)
- Imports `getColorImage` utility
- Uses `useMemo` to optimize image selection
- Updates image when `selectedColor` changes

### 3. `src/data/products.js` (MODIFIED)
- Added imports for color variant images

## 🖼️ Current Color Variants

### Galaxy S25 Edge (Product ID: 4)
- **Black**: 4 variant images (Black.jpg, Black2.jpg, Black3.jpg, Black4.jpg)
- **Blue**: 4 variant images (Blue.jpg, Blue2.jpg, Blue3.jpg, Blue4.jpg)
- **Default**: Galaxy S25 Edge.webp

## ➕ How to Add More Color Variants

### Step 1: Add Image Imports

In `src/utils/colorImageMap.js`, add imports for new color images:

```javascript
import ProductNameColor from "../assets/Fonts/img/Product Name Color.jpg";
import ProductNameColor2 from "../assets/Fonts/img/Product Name Color2.jpg";
```

### Step 2: Add to Color Image Map

Add the product ID and color mapping:

```javascript
export const colorImageMap = {
  4: { // Galaxy S25 Edge
    "Black": [GalaxyS25EdgeBlack, ...],
    "Blue": [GalaxyS25EdgeBlue, ...],
  },
  // Add new product
  10: { // New Product Name (id: 10)
    "Black": [ProductNameBlack, ProductNameBlack2],
    "White": [ProductNameWhite, ProductNameWhite2],
    "Red": [ProductNameRed],
  }
};
```

### Step 3: Ensure Product Has Color in Specifications

Make sure the product's `specifications.Color` includes the color names:

```javascript
{
  id: 10,
  name: "New Product",
  specifications: {
    "Color": "Black, White, Red" // Must match color names in map
  }
}
```

## 🎨 Color Name Matching

The system matches colors **case-insensitively** and trims whitespace:

- ✅ "Black" matches "black", "BLACK", " Black "
- ✅ "Blue" matches "blue", "BLUE", " Blue "
- ❌ "Black" does NOT match "Dark Black" (exact match required)

## 🔍 Example Usage

```javascript
// In ProductDetail.jsx
const productImage = useMemo(() => {
  if (!product) return '';
  if (selectedColor) {
    // Gets image for product ID 4, color "Black"
    return getColorImage(product.id, selectedColor, product.image);
  }
  return product.image;
}, [product, selectedColor]);
```

## 📝 Notes

1. **Default Image**: If no color variant is found, it uses the default product image
2. **Multiple Variants**: If a color has multiple images, it uses the first one by default
3. **Performance**: Uses `useMemo` to prevent unnecessary recalculations
4. **Smooth Transition**: Images fade smoothly when changing colors

## 🚀 Testing

1. Navigate to a product with color variants (e.g., Galaxy S25 Edge)
2. Click on different color buttons (Black, Blue)
3. Observe the product image changing to match the selected color

## 🎯 Future Enhancements

- Add image gallery for multiple variants of same color
- Add image zoom on hover
- Support for more products with color variants
- Add loading state when switching images

---

**Status**: ✅ Implemented and Working
**Last Updated**: 2025-12-23

