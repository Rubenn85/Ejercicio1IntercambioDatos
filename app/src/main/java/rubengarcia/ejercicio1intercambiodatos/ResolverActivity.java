package rubengarcia.ejercicio1intercambiodatos;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ResolverActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resolver);

        Intent intent = getIntent();
        Bundle bundle = intent.getExtras();


        if (bundle != null){

             String frase = bundle.getString("FRASE");
             boolean boton = bundle.getBoolean("BOTON");

             if (boton){
                 frase = frase.replaceAll(" ", "");
                 int numeroCaracteres= frase.length();
                 Toast.makeText(this, String.valueOf(numeroCaracteres), Toast.LENGTH_LONG).show();

             }else {
                 String[] trocitos = frase.split(" ");
                 int numeroPalabras = trocitos.length;
                 Toast.makeText(this, String.valueOf(numeroPalabras), Toast.LENGTH_LONG).show();


             }

        }





    }
}