package com.trabajopractico.productos;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.trabajopractico.productos.databinding.ItemProductoBinding;
import com.trabajopractico.productos.modelo.Producto;

import java.util.List;

// Adapter de RecyclerView con ViewHolder anidado.
// Usa ViewBinding para acceder a las vistas del item
public class ProductoAdapter
        extends RecyclerView.Adapter<ProductoAdapter.ViewHolderProducto> {

    private List<Producto> listado;
    private Context context;
    private LayoutInflater li;

    public ProductoAdapter(List<Producto> listado, Context context, LayoutInflater li) {
        this.listado = listado;
        this.context = context;
        this.li = li;
    }

    @NonNull
    @Override
    public ViewHolderProducto onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflamos con ViewBinding: la clase ItemProductoBinding la genera el
        // compilador a partir de item_producto.xml.
        ItemProductoBinding binding = ItemProductoBinding.inflate(li, parent, false);
        return new ViewHolderProducto(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderProducto holder, int position) {
        Producto p = listado.get(position);
        holder.binding.tvCodigo.setText("Código: " + p.getCodigo());
        holder.binding.tvDescripcion.setText(p.getDescripcion());
        holder.binding.tvPrecio.setText(String.format("Precio: $%.2f", p.getPrecio()));
    }

    @Override
    public int getItemCount() {
        return listado.size();
    }

    // ViewHolder: guarda el binding del item para acceder a las vistas
        public class ViewHolderProducto extends RecyclerView.ViewHolder {

        ItemProductoBinding binding;

        public ViewHolderProducto(@NonNull ItemProductoBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
