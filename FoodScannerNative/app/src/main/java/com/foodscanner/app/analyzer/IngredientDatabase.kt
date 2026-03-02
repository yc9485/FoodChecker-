package com.foodscanner.app.analyzer

object IngredientDatabase {
    
    val ALLERGENS = mapOf(
        "peanuts" to listOf(
            "peanut", "groundnut", "arachis",
            "arachide", "cacahuète", "cacahuete", "maní",
            "erdnuss", "jordnöt", "jordnötter",
            "فول سوداني", "فستق", "花生"
        ),
        "milk" to listOf(
            "milk", "dairy", "lactose", "whey", "casein", "cream",
            "lait", "lactose", "crème", "lactosérum",
            "leche", "lactosa", "crema", "suero",
            "milch", "laktose", "sahne", "molke",
            "mjölk", "laktos", "grädde", "vassle", "kasein",
            "حليب", "لاكتوز", "牛奶", "乳糖", "奶油"
        ),
        "eggs" to listOf(
            "egg", "albumin", "ovalbumin",
            "œuf", "oeuf", "albumine",
            "huevo", "albúmina",
            "ei", "eier", "albumin",
            "ägg", "albumin",
            "بيض", "鸡蛋", "蛋"
        ),
        "wheat" to listOf(
            "wheat", "gluten", "flour",
            "blé", "gluten", "farine",
            "trigo", "gluten", "harina",
            "weizen", "gluten", "mehl",
            "vete", "gluten", "mjöl",
            "قمح", "غلوتين", "دقيق",
            "小麦", "面筋", "面粉"
        ),
        "soy" to listOf(
            "soy", "soya", "soybean", "lecithin",
            "soja", "lécithine",
            "soja", "soya", "lecitina",
            "soja", "lecithin",
            "soja", "sojaböna", "lecitin",
            "صويا", "فول الصويا",
            "大豆", "黄豆", "卵磷脂"
        ),
        "treenuts" to listOf(
            "almond", "cashew", "walnut", "hazelnut", "pecan", "pistachio",
            "amande", "noix de cajou", "noix", "noisette",
            "almendra", "anacardo", "nuez", "avellana",
            "mandel", "cashew", "walnuss", "haselnuss",
            "mandel", "cashewnöt", "valnöt", "hasselnöt"
        ),
        "fish" to listOf(
            "fish", "cod", "salmon", "tuna",
            "poisson", "morue", "saumon", "thon",
            "pescado", "bacalao", "salmón", "atún",
            "fisch", "kabeljau", "lachs", "thunfisch",
            "fisk", "torsk", "lax", "tonfisk"
        ),
        "shellfish" to listOf(
            "shellfish", "shrimp", "crab", "lobster", "prawn",
            "crustacés", "crevette", "crabe", "homard",
            "marisco", "camarón", "cangrejo", "langosta",
            "schalentiere", "garnele", "krabbe", "hummer",
            "skaldjur", "räka", "krabba", "hummer"
        ),
        "sesame" to listOf(
            "sesame", "tahini",
            "sésame", "tahini",
            "sésamo", "ajonjolí", "tahini",
            "sesam", "tahini",
            "sesam", "tahini"
        )
    )
    
    val ADDITIVES = mapOf(
        "E621" to AdditiveInfo(
            "MSG (Monosodium Glutamate)",
            listOf("e621", "msg", "monosodium glutamate", "glutamate",
                   "glutamate monosodique", "glutamato monosódico",
                   "mononatriumglutamat", "natriumglutamat",
                   "غلوتامات أحادي الصوديوم", "谷氨酸钠", "味精")
        ),
        "E102" to AdditiveInfo(
            "Tartrazine",
            listOf("e102", "tartrazine", "yellow 5", "tartrazine",
                   "tartrazina", "tartrazin", "tartrazin",
                   "تارترازين", "柠檬黄")
        ),
        "E211" to AdditiveInfo(
            "Sodium Benzoate",
            listOf("e211", "sodium benzoate", "benzoate",
                   "benzoate de sodium", "benzoato de sodio",
                   "natriumbenzoat", "natriumbensoat",
                   "بنزوات الصوديوم", "苯甲酸钠")
        ),
        "E110" to AdditiveInfo(
            "Sunset Yellow",
            listOf("e110", "sunset yellow", "yellow 6",
                   "jaune orangé", "amarillo ocaso",
                   "gelborange", "solnedgångsgult")
        ),
        "E951" to AdditiveInfo(
            "Aspartame",
            listOf("e951", "aspartame", "aspartame",
                   "aspartamo", "aspartam", "aspartam")
        )
    )
    
    data class AdditiveInfo(val name: String, val keywords: List<String>)
}
