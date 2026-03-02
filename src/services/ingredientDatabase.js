// Multilingual ingredient and additive database

export const ALLERGENS = {
  peanuts: {
    en: ['peanut', 'groundnut', 'arachis'],
    fr: ['arachide', 'cacahuète'],
    es: ['cacahuete', 'maní'],
    de: ['erdnuss'],
    sv: ['jordnöt', 'jordnötter'],
    ar: ['فول سوداني', 'فستق'],
    zh: ['花生']
  },
  milk: {
    en: ['milk', 'dairy', 'lactose', 'whey', 'casein', 'cream'],
    fr: ['lait', 'lactose', 'crème', 'lactosérum'],
    es: ['leche', 'lactosa', 'crema', 'suero'],
    de: ['milch', 'laktose', 'sahne', 'molke'],
    sv: ['mjölk', 'laktos', 'grädde', 'vassle', 'kasein'],
    ar: ['حليب', 'لاكتوز'],
    zh: ['牛奶', '乳糖', '奶油']
  },
  eggs: {
    en: ['egg', 'albumin', 'ovalbumin'],
    fr: ['œuf', 'oeuf', 'albumine'],
    es: ['huevo', 'albúmina'],
    de: ['ei', 'eier', 'albumin'],
    sv: ['ägg', 'albumin'],
    ar: ['بيض'],
    zh: ['鸡蛋', '蛋']
  },
  wheat: {
    en: ['wheat', 'gluten', 'flour'],
    fr: ['blé', 'gluten', 'farine'],
    es: ['trigo', 'gluten', 'harina'],
    de: ['weizen', 'gluten', 'mehl'],
    sv: ['vete', 'gluten', 'mjöl'],
    ar: ['قمح', 'غلوتين', 'دقيق'],
    zh: ['小麦', '面筋', '面粉']
  },
  soy: {
    en: ['soy', 'soya', 'soybean', 'lecithin'],
    fr: ['soja', 'lécithine'],
    es: ['soja', 'soya', 'lecitina'],
    de: ['soja', 'lecithin'],
    sv: ['soja', 'sojaböna', 'lecitin'],
    ar: ['صويا', 'فول الصويا'],
    zh: ['大豆', '黄豆', '卵磷脂']
  },
  treenuts: {
    en: ['almond', 'cashew', 'walnut', 'hazelnut', 'pecan', 'pistachio'],
    fr: ['amande', 'noix de cajou', 'noix', 'noisette'],
    es: ['almendra', 'anacardo', 'nuez', 'avellana'],
    de: ['mandel', 'cashew', 'walnuss', 'haselnuss'],
    sv: ['mandel', 'cashewnöt', 'valnöt', 'hasselnöt']
  },
  fish: {
    en: ['fish', 'cod', 'salmon', 'tuna'],
    fr: ['poisson', 'morue', 'saumon', 'thon'],
    es: ['pescado', 'bacalao', 'salmón', 'atún'],
    de: ['fisch', 'kabeljau', 'lachs', 'thunfisch'],
    sv: ['fisk', 'torsk', 'lax', 'tonfisk']
  },
  shellfish: {
    en: ['shellfish', 'shrimp', 'crab', 'lobster', 'prawn'],
    fr: ['crustacés', 'crevette', 'crabe', 'homard'],
    es: ['marisco', 'camarón', 'cangrejo', 'langosta'],
    de: ['schalentiere', 'garnele', 'krabbe', 'hummer'],
    sv: ['skaldjur', 'räka', 'krabba', 'hummer']
  },
  sesame: {
    en: ['sesame', 'tahini'],
    fr: ['sésame', 'tahini'],
    es: ['sésamo', 'ajonjolí', 'tahini'],
    de: ['sesam', 'tahini'],
    sv: ['sesam', 'tahini']
  }
};

export const ADDITIVES = {
  'E621': {
    name: 'MSG (Monosodium Glutamate)',
    keywords: {
      en: ['e621', 'msg', 'monosodium glutamate', 'glutamate'],
      fr: ['e621', 'glutamate monosodique'],
      es: ['e621', 'glutamato monosódico'],
      de: ['e621', 'mononatriumglutamat'],
      sv: ['e621', 'natriumglutamat'],
      ar: ['غلوتامات أحادي الصوديوم'],
      zh: ['谷氨酸钠', '味精', 'E621']
    }
  },
  'E102': {
    name: 'Tartrazine',
    keywords: {
      en: ['e102', 'tartrazine', 'yellow 5'],
      fr: ['e102', 'tartrazine'],
      es: ['e102', 'tartrazina'],
      de: ['e102', 'tartrazin'],
      sv: ['e102', 'tartrazin'],
      ar: ['تارترازين'],
      zh: ['柠檬黄', 'E102']
    }
  },
  'E211': {
    name: 'Sodium Benzoate',
    keywords: {
      en: ['e211', 'sodium benzoate', 'benzoate'],
      fr: ['e211', 'benzoate de sodium'],
      es: ['e211', 'benzoato de sodio'],
      de: ['e211', 'natriumbenzoat'],
      sv: ['e211', 'natriumbensoat'],
      ar: ['بنزوات الصوديوم'],
      zh: ['苯甲酸钠', 'E211']
    }
  },
  'E110': {
    name: 'Sunset Yellow',
    keywords: {
      en: ['e110', 'sunset yellow', 'yellow 6'],
      fr: ['e110', 'jaune orangé'],
      es: ['e110', 'amarillo ocaso'],
      de: ['e110', 'gelborange'],
      sv: ['e110', 'solnedgångsgult']
    }
  },
  'E951': {
    name: 'Aspartame',
    keywords: {
      en: ['e951', 'aspartame'],
      fr: ['e951', 'aspartame'],
      es: ['e951', 'aspartamo'],
      de: ['e951', 'aspartam'],
      sv: ['e951', 'aspartam']
    }
  }
};

export function searchInMultipleLanguages(text, keywords) {
  const textLower = text.toLowerCase();
  
  for (const lang in keywords) {
    for (const keyword of keywords[lang]) {
      if (textLower.includes(keyword.toLowerCase())) {
        return true;
      }
    }
  }
  
  return false;
}
