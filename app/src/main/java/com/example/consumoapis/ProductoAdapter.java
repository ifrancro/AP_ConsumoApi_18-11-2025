package com.example.consumoapis;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import org.w3c.dom.Text;

import java.util.List;

public class ProductoAdapter extends ArrayAdapter<Producto> {
    public ProductoAdapter(Context context, List<Producto> productos){
        super(context, 0, productos);
    }
    @Override
    public View getView(int position, View convertView, ViewGroup parent)
    {
        if(convertView == null)
        {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.producto_item, parent, false);
        }

        Producto p = getItem(position);

        TextView tvProducto = convertView.findViewById(R.id.tvProductoNombre);
        TextView tvPrecio = convertView.findViewById(R.id.tvProductoPrecio);

        tvProducto.setText(p.getProducto1());
        tvPrecio.setText("Precio: "+p.getPrecio() + "Bs");

        return convertView;
    }

}
