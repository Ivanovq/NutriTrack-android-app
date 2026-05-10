package com.nutritrack.app.api

import com.nutritrack.app.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.*
import okhttp3.MediaType.Companion.toMediaType
import org.json.JSONObject

object OpenAIClient {
    private val API_KEY = BuildConfig.OPENAI_API_KEY
    private val client = OkHttpClient()
    private const val BASE_URL = "https://api.openai.com/v1/chat/completions"

    suspend fun estimateNutrition(description: String): Map<String, Double> =
        withContext(Dispatchers.IO) {
            val json = """
                {
                  "model": "gpt-4o-mini",
                  "messages": [
                    {
                      "role": "user",
                      "content": "Estimate nutrition for: $description. Return ONLY a valid JSON object with realistic numeric values (no text outside JSON). Keys: calories, protein, carbs, fat. Example: {\"calories\": 200, \"protein\": 12, \"carbs\": 1, \"fat\": 15}"
                    }
                  ]
                }
            """.trimIndent()

            val body = RequestBody.create("application/json".toMediaType(), json)
            val request = Request.Builder()
                .url(BASE_URL)
                .addHeader("Authorization", "Bearer $API_KEY")
                .post(body)
                .build()

            client.newCall(request).execute().use { response ->
                val responseBody = response.body?.string() ?: "{}"
                println("OpenAI raw response: $responseBody")

                val jsonObj = JSONObject(responseBody)
                if (!jsonObj.has("choices")) {
                    println("Unexpected response format, no 'choices' field")
                    return@withContext emptyMap()
                }

                val content = jsonObj
                    .getJSONArray("choices")
                    .getJSONObject(0)
                    .getJSONObject("message")
                    .getString("content")

                println("OpenAI content: $content")

                val result = JSONObject(content)
                return@withContext mapOf(
                    "calories" to result.optDouble("calories", -1.0),
                    "protein" to result.optDouble("protein", -1.0),
                    "carbs" to result.optDouble("carbs", -1.0),
                    "fat" to result.optDouble("fat", -1.0)
                )
            }
        }
}
