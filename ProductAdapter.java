package com.diwanji.dkart;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import java.util.List;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ViewHolder> {

    private Context context;
    private List<Product> productList;
    private String baseImageUrl = "http://10.0.2.2/dkart/assets/";
    private String userRefCode = "DK101";

    public ProductAdapter(Context context, List<Product> productList) {
        this.context = context;
        this.productList = productList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_product, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Product p = productList.get(position);
        holder.txtTitle.setText(p.title);
        holder.txtPrice.setText("₹" + p.price);
        holder.txtCommission.setText("Earn " + p.commission + "%");

        if (p.image != null && p.image.startsWith("http")) {
            Glide.with(context).load(p.image).into(holder.imgProduct);
        } else if (p.image != null && !p.image.isEmpty()) {
            Glide.with(context).load(baseImageUrl + p.image).into(holder.imgProduct);
        }

        holder.btnBuy.setOnClickListener(v ->
            Toast.makeText(context, p.title + " Cart mein add ho gaya!", Toast.LENGTH_SHORT).show()
        );

        holder.btnShareEarn.setOnClickListener(v -> {
            String shareText = "Check out " + p.title + " only at ₹" + p.price +
                    " on D-Kart! Order here: https://dkart.in/product.php?id=" + p.id + "&ref=" + userRefCode;
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);
            context.startActivity(Intent.createChooser(shareIntent, "Share Affiliate Link via"));
        });
    }

    @Override
    public int getItemCount() {
        return productList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgProduct;
        TextView txtTitle, txtPrice, txtCommission;
        Button btnBuy, btnShareEarn;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgProduct = itemView.findViewById(R.id.imgProduct);
            txtTitle = itemView.findViewById(R.id.txtTitle);
            txtPrice = itemView.findViewById(R.id.txtPrice);
            txtCommission = itemView.findViewById(R.id.txtCommission);
            btnBuy = itemView.findViewById(R.id.btnBuy);
            btnShareEarn = itemView.findViewById(R.id.btnShareEarn);
        }
    }
}
