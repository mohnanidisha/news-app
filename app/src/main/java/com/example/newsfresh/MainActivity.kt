//package com.example.newsfresh
//
//import NewsListAdapter
//import android.net.Uri
//import androidx.recyclerview.widget.RecyclerView
//import androidx.recyclerview.widget.LinearLayoutManager
//import android.os.Bundle
//import android.widget.Toast
//import androidx.activity.enableEdgeToEdge
//import androidx.appcompat.app.AppCompatActivity
//import androidx.browser.customtabs.CustomTabsIntent
//import androidx.core.view.ViewCompat
//import androidx.core.view.WindowInsetsCompat
//import com.android.volley.Request
//import com.android.volley.Response
//import com.android.volley.toolbox.JsonObjectRequest
//import org.json.JSONObject
//
//@Suppress("UNREACHABLE_CODE")
//class MainActivity : AppCompatActivity() {
//
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        setContentView(R.layout.activity_main)
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }
//        val recyclerView =findViewById<RecyclerView>(R.id.recyclerView)
//        recyclerView.layoutManager= LinearLayoutManager (this)
//        val items = fetchData()
//        val adapter = NewsListAdapter(
//            items,
//            listener = { item ->
//                // Handle item click here
//                Toast.makeText(this, "Clicked: $item", Toast.LENGTH_SHORT).show()
//            }
//        )
//
//recyclerView.adapter =adapter
//    }
//    private fun fetchData(){
//      val url="https://newsapi.org/v2/everything?q=Apple&from=2026-01-21&sortBy=popularity&apiKey=a36ac688b99b48ec9646403375d93204"
//        val jsonObjectRequest = JsonObjectRequest(
//            Request.Method.GET,
//            url,
//            jsonRequest=null,
//            Response.Listener { _: JSONObject ->
//            val newsJSONArray = getJSONArray("articles")
//                              val newsArray = ArrayList<News>()
//                              for(i in 0 until newsJSONArray.length()){
//                                  val newsJsonObject = newsJSONArray.getJSONObject(i)
//                                  val news = News(
//                                      newsJsonObject.getString("title"),
//                                      newsJsonObject.getString("author"),
//                                      newsJsonObject.getString("url"),
//                                      newsJsonObject.getString("urlToImage"),
//
//                                  )
//                                  newsArray.add(news)
//                              }},
//            Response.ErrorListener{ error ->
//                error.printStackTrace()
//            }
//        )
//        }
//
//    private fun News(string: Any, string1: Any, string2: Any, string3: Any): News {
//
//    }
//    MySingleton.getInstance(this).addToRequestQueue(jsonObjectRequest)
//    }
// fun OnItemClicked(item:News){
//    val builder = CustomTabsIntent.Builder()
//    val customTabsIntent = builder.build()
//    customTabsIntent.launchUrl(this, Uri.parse(item.url))
//
//}
//interface NewsItemClicked {
//    fun onItemClicked(item: News)
//}
//
//}
package com.example.newsfresh
import NewsListAdapter
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.browser.customtabs.CustomTabsIntent
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.toolbox.JsonObjectRequest
import org.json.JSONObject
class MainActivity : AppCompatActivity(), NewsItemClicked {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: NewsListAdapter
    private val newsArray = ArrayList<News>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = NewsListAdapter(newsArray, this)
        recyclerView.adapter = adapter

        fetchData()
    }
    private fun fetchData() {
        val url = "https://newsapi.org/v2/top-headlines?country=us&pageSize=100&apiKey=a36ac688b99b48ec9646403375d93204"

        val jsonObjectRequest = object : JsonObjectRequest(
            Request.Method.GET,
            url,
            null,
            { response: JSONObject ->

                val newsJSONArray = response.getJSONArray("articles")
                newsArray.clear()

                for (i in 0 until newsJSONArray.length()) {
                    val newsJsonObject = newsJSONArray.getJSONObject(i)
                    val news = News(
                        newsJsonObject.optString("title"),
                        newsJsonObject.optString("author"),
                        newsJsonObject.optString("url"),
                        newsJsonObject.optString("urlToImage")
                    )
                    newsArray.add(news)
                }

                adapter.notifyDataSetChanged()
            },
            { error ->
                Toast.makeText(this, "Error fetching news", Toast.LENGTH_SHORT).show()
                error.printStackTrace()
            }
        ) {
            override fun getHeaders(): MutableMap<String, String> {
                val headers = HashMap<String, String>()
                headers["User-Agent"] = "NewsFresh/1.0"
                headers["Accept"] = "application/json"
                return headers
            }
        }

        MySingleton.getInstance(this).addToRequestQueue(jsonObjectRequest)
    }
//    private fun fetchData() {
//        val url = "https://newsapi.org/v2/top-headlines?country=us&apiKey=a36ac688b99b48ec9646403375d93204"
//
//        val jsonObjectRequest = JsonObjectRequest(
//            Request.Method.GET,
//            url,
//            null,
//            { response: JSONObject ->
//
//                val newsJSONArray = response.getJSONArray("articles")
//                newsArray.clear()
//
//                for (i in 0 until newsJSONArray.length()) {
//                    val newsJsonObject = newsJSONArray.getJSONObject(i)
//                    val news = News(
//                        newsJsonObject.optString("title"),
//                        newsJsonObject.optString("author"),
//                        newsJsonObject.optString("url"),
//                        newsJsonObject.optString("urlToImage")
//                    )
//                    newsArray.add(news)
//                }
//
//                adapter.notifyDataSetChanged()
//            },
//            { error ->
//                Toast.makeText(this, "Error fetching news", Toast.LENGTH_SHORT).show()
//                error.printStackTrace()
//            }
//        )
//
//        MySingleton.getInstance(this).addToRequestQueue(jsonObjectRequest)
//    }

   fun onItemClicked(item: String) {
        val builder = CustomTabsIntent.Builder()
        val customTabsIntent = builder.build()
        customTabsIntent.launchUrl(this, Uri.parse(item))

    }
    override fun onItemClicked(item: News) {
        val customTabsIntent = CustomTabsIntent.Builder().build()
        customTabsIntent.launchUrl(this, Uri.parse(item.url))
    }
//
//         fun getHeaders(): MutableMap<String, String> {
//            val headers = HashMap<String, String>()
//           headers["User-Agent"] = "Mozilla/5.0"
//           return headers
//        }
    }



