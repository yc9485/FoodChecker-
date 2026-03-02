// This service analyzes food package images
// For now using mock data - integrate with Google Cloud Vision API for real OCR
import { ALLERGENS, ADDITIVES, searchInMultipleLanguages } from './ingredientDatabase';

// NOTE: For real OCR, you need to integrate Google Cloud Vision API
// This is the simplest and most reliable option for React Native
// Free tier: 1,000 requests/month
// See AI_SETUP_GUIDE.md for setup instructions

export async function analyzeImage(imageData, preferences) {
  try {
    // First, extract text from image using OCR or image captioning
    const extractedText = await extractTextFromImage(imageData);
    
    // Then analyze the text against user preferences
    const analysis = analyzeIngredients(extractedText, preferences);
    
    return analysis;
  } catch (error) {
    console.error('Analysis error:', error);
    throw error;
  }
}

async function extractTextFromImage(imageData) {
  console.log('📸 Image received for OCR');
  console.log('Image URI:', imageData.uri);
  
  // TODO: Integrate real OCR here
  // For production, use Google Cloud Vision API:
  /*
  try {
    const response = await fetch(
      `https://vision.googleapis.com/v1/images:annotate?key=YOUR_API_KEY`,
      {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({
          requests: [{
            image: { content: imageData.base64 },
            features: [{ type: 'TEXT_DETECTION' }]
          }]
        })
      }
    );
    
    const result = await response.json();
    if (result.responses[0].textAnnotations) {
      const text = result.responses[0].textAnnotations[0].description;
      console.log('✅ Real OCR text extracted:', text);
      return text;
    }
  } catch (error) {
    console.error('OCR API error:', error);
  }
  */
  
  // DEMO MODE: Using mock data
  console.log('⚠️ Using MOCK DATA - integrate Google Cloud Vision API for real OCR');
  console.log('See AI_SETUP_GUIDE.md for setup instructions');
  
  return 'wheat flour, sugar, milk powder, eggs, soy lecithin (E322), artificial colors (E102, E110), monosodium glutamate (E621), preservatives (E211)';
}

function analyzeIngredients(text, preferences) {
  const textLower = text.toLowerCase();
  const warnings = [];
  const ingredients = [];
  const additives = [];
  
  // Check for gluten (multilingual)
  if (preferences.glutenFree) {
    if (ALLERGENS.wheat && searchInMultipleLanguages(text, ALLERGENS.wheat)) {
      warnings.push('Contains gluten');
    }
  }
  
  // Check for lactose (multilingual)
  if (preferences.lactoseFree) {
    if (ALLERGENS.milk && searchInMultipleLanguages(text, ALLERGENS.milk)) {
      warnings.push('Contains lactose/dairy');
    }
  }
  
  // Check for vegan (multilingual)
  if (preferences.vegan) {
    ['milk', 'eggs'].forEach(allergenKey => {
      if (ALLERGENS[allergenKey] && searchInMultipleLanguages(text, ALLERGENS[allergenKey])) {
        warnings.push(`Contains animal product: ${allergenKey}`);
      }
    });
  }
  
  // Check allergens (multilingual)
  preferences.allergens.forEach(allergen => {
    const allergenKey = allergen.toLowerCase().replace(/\s+/g, '');
    if (ALLERGENS[allergenKey] && searchInMultipleLanguages(text, ALLERGENS[allergenKey])) {
      warnings.push(`Contains allergen: ${allergen}`);
    }
  });
  
  // Check additives (multilingual)
  Object.entries(ADDITIVES).forEach(([code, additive]) => {
    if (searchInMultipleLanguages(text, additive.keywords)) {
      additives.push(additive.name);
      if (preferences.avoidAdditives.some(avoid => additive.name.includes(avoid))) {
        warnings.push(`Contains additive you want to avoid: ${additive.name}`);
      }
    }
  });
  
  // Extract basic ingredients
  const ingredientMatches = text.match(/[a-zA-Z\s]+/g) || [];
  ingredients.push(...ingredientMatches.slice(0, 10));
  
  return {
    warnings,
    safe: warnings.length === 0,
    ingredients: [...new Set(ingredients)],
    additives
  };
}
