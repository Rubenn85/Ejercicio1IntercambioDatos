package rubengarcia.ejercicio1intercambiodatos;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText txtFrase;

    private Button btnCaracteres;

    private Button btnPalabras;

    private boolean boton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inicializarVistas();

        btnCaracteres.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                enviar(true);
            }
        });

        btnPalabras.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                enviar(false);

            }
        });



    }

    private void enviar(boolean boton) {
        String frase = txtFrase.getText().toString();
        
        Intent intent = new Intent(MainActivity.this, ResolverActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("FRASE", frase);
        bundle.putBoolean("BOTON", boton);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    private void inicializarVistas() {
        txtFrase = findViewById(R.id.txtFraseMain);
        btnCaracteres = findViewById(R.id.btnCaracteresMain);
        btnPalabras = findViewById(R.id.btnPalabrasMain);
    }
}