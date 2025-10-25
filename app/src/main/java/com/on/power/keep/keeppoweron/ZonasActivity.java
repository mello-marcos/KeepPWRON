package com.on.power.keep.keeppoweron;

import android.content.Intent;
import android.os.Parcelable;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;

import com.on.power.keep.obj.Bairro;

import java.util.ArrayList;
import java.util.List;

public class ZonasActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_zonas);
    }

    public void listaOeste(View view) {

        Bairro bairro = new Bairro(1, "Nova esperança");
        Bairro bairro2 = new Bairro(2, "Compensa");
        Bairro bairro3 = new Bairro(3, "Lírio do Vale");

        ArrayList<Bairro> bairros = new ArrayList<Bairro>();
        bairros.add(bairro);
        bairros.add(bairro2);
        bairros.add(bairro3);
        Intent intent = new Intent(this, ListaBairrosActivity.class);
        intent.putExtra("bairros", bairros);
        startActivity(intent);
    }

    public void listaLeste(View view) {
        Bairro bairro = new Bairro(1, "São José");
        Bairro bairro2 = new Bairro(2, "Nova Cidade");

        ArrayList<Bairro> bairros = new ArrayList<Bairro>();
        bairros.add(bairro);
        bairros.add(bairro2);
        Intent intent = new Intent(this, ListaBairrosActivity.class);
        intent.putExtra("bairros", bairros);
        startActivity(intent);
    }

    public void listaNorte(View view) {
        Bairro bairro = new Bairro(1, "Viver Melhor");
        Bairro bairro2 = new Bairro(2, "Lagoa Azul");
        Bairro bairro3 = new Bairro(3, "São Judas Tadeu");

        ArrayList<Bairro> bairros = new ArrayList<Bairro>();
        bairros.add(bairro);
        bairros.add(bairro2);
        bairros.add(bairro3);
        Intent intent = new Intent(this, ListaBairrosActivity.class);
        intent.putExtra("bairros", bairros);
        startActivity(intent);
    }

    public void listaSul(View view) {
        Bairro bairro = new Bairro(1, "São Lázaro");
        Bairro bairro2 = new Bairro(2, "Petrópolis");
        Bairro bairro3 = new Bairro(3, "Betânia");

        ArrayList<Bairro> bairros = new ArrayList<Bairro>();
        bairros.add(bairro);
        bairros.add(bairro2);
        bairros.add(bairro3);
        Intent intent = new Intent(this, ListaBairrosActivity.class);
        intent.putExtra("bairros", bairros);
        startActivity(intent);
    }
}
