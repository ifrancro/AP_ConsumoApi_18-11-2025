package com.example.consumoapis;

import android.os.Bundle;
import android.os.StrictMode;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

public class ApisFormActivity extends AppCompatActivity {
    ListView listView;
    ArrayList<Producto> listaProductos = new ArrayList<>();
    String apiUrl = "http://demoapi.somee.com/api/productos";
    EditText txtProducto, txtPrecio, txtUnidad, txtCategoria;
    Button btnAgregar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_apis_form);

        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().permitAll().build());
        listView = findViewById(R.id.lvProductos);

        cargarProductos();

        txtProducto =findViewById(R.id.edtProducto);
        txtPrecio = findViewById(R.id.edtPrecio);
        txtUnidad = findViewById(R.id.edtUnidadMedida);
        txtCategoria = findViewById(R.id.edtCategoria);

        btnAgregar = findViewById(R.id.btnGuardarRol);

        btnAgregar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                agregarProducto();
            }
        });


    }
    private void agregarProducto() {
        try {
            URL url = new URL(apiUrl);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("POST");
            con.setRequestProperty("Content-Type", "application/json; charset=utf-8");
            con.setDoOutput(true);

            JSONObject nuevo = new JSONObject();
            nuevo.put("idEmpresa", 1);
            nuevo.put("producto1", txtProducto.getText().toString());
            nuevo.put("precio", Double.parseDouble(txtPrecio.getText().toString()));
            nuevo.put("unidadMedida", txtUnidad.getText().toString());
            nuevo.put("categoria", txtCategoria.getText().toString());

            con.getOutputStream().write(nuevo.toString().getBytes());

            int respuesta = con.getResponseCode();
            if (respuesta == HttpURLConnection.HTTP_OK || respuesta == HttpURLConnection.HTTP_CREATED) {
                Toast.makeText(this, "Producto agregado", Toast.LENGTH_SHORT).show();

                txtProducto.setText("");
                txtPrecio.setText("");
                txtUnidad.setText("");
                txtCategoria.setText("");

                listaProductos.clear();
                cargarProductos();

            } else {
                Toast.makeText(this, "Error al agregar: " + respuesta, Toast.LENGTH_LONG).show();
            }
        } catch (Exception e) {
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
            e.printStackTrace();
        }
    }
    private void cargarProductos() {
        try{
            URL url = new URL(apiUrl);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(new InputStreamReader(con.getInputStream()));
            StringBuilder respuesta = new StringBuilder();
            String linea;

            while((linea = reader.readLine()) != null){
                respuesta.append(linea);
            }
            JSONArray array = new JSONArray(respuesta.toString());

            for(int i = 0; i < array.length(); i++){
                JSONObject obj = array.getJSONObject(i);

                Producto p = new Producto();

                p.setIdProducto(obj.optInt("idProducto", 0));
                p.setProducto1(obj.optString("producto1", "Sin nombre"));
                p.setPrecio(obj.optDouble("precio", 0.0));
                p.setUnidadMedida(obj.optString("unidadMedida", "ND"));
                p.setCategoria(obj.optString("categoria", "ND"));

                listaProductos.add(p);
            }
            ProductoAdapter adapter = new ProductoAdapter(this, listaProductos);
            listView.setAdapter(adapter);
        }catch (Exception e){
            Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
            e.printStackTrace();

        }
    }
}