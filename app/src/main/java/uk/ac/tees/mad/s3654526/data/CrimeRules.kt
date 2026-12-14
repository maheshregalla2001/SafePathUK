package uk.ac.tees.mad.s3654526.data

private val postcodeShape = Regex("^[A-Z]{1,2}[0-9][A-Z0-9]?[0-9][A-Z]{2}$")

fun cleanPostcode(typed: String) = typed.uppercase().replace(" ", "")

fun isPostcode(code: String) = postcodeShape.matches(code)

fun countByType(crimes: List<CachedCrime>): List<Pair<String, Int>> =
    crimes.groupingBy { it.category }.eachCount().toList().sortedByDescending { it.second }

fun niceName(category: String) =
    category.replace("-", " ").replaceFirstChar { it.uppercase() }
