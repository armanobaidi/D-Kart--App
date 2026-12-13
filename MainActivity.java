package com.diwanji.dkart;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import org.json.JSONArray;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ProductAdapter adapter;
    private List<Product> productList = new ArrayList<>();

    // Live hone par yahan apna domain daalein (e.g. https://dkart.in/api/products.php)
    private static final String API_URL = "http://10.0.2.2/dkart/api/products.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerProducts);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ProductAdapter(this, productList);
        recyclerView.setAdapter(adapter);

        loadProducts();
    }

    private void loadProducts() {
        RequestQueue queue = Volley.newRequestQueue(this);
        JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET, API_URL, null,
            response -> {
                try {
                    if (response.getString("status").equals("success")) {
                        JSONArray data = response.getJSONArray("data");
                        productList.clear();
                        for (int i = 0; i < data.length(); i++) {
                            JSONObject obj = data.getJSONObject(i);
                            productList.add(new Product(
                                obj.getInt("id"),
                                obj.getString("title"),
                                obj.getString("price"),
                                obj.getString("commission_percent"),
                                obj.getString("image")
                            ));
                        }
                        adapter.notifyDataSetChanged();
                    }
                } catch (Exception e) {
                    loadDemoProducts();
                }
            },
            error -> {
                Toast.makeText(this, "Demo Mode: Server connect hone par live products dikhenge", Toast.LENGTH_SHORT).show();
                loadDemoProducts();
            }
        );
        queue.add(request);
    }

    private void loadDemoProducts() {
        productList.clear();
        productList.add(new Product(1, "Wireless Bluetooth Earbuds", "999", "8", ""));
        productList.add(new Product(2, "Men's Cotton Casual Shirt", "599", "10", ""));
        productList.add(new Product(3, "Smart Fitness Watch", "1499", "7", ""));
        adapter.notifyDataSetChanged();
    }
}
