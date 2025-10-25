package com.on.power.keep.keeppoweron;

import android.app.ListActivity;
import android.content.Intent;
import android.database.MatrixCursor;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import android.widget.TextView;
import android.widget.Toast;

import com.on.power.keep.obj.Bairro;

import java.util.ArrayList;
import java.util.List;

public class ListaBairrosActivity extends ListActivity {

    private SimpleCursorAdapter cursorAdapter = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Intent intent = getIntent();
        ArrayList<Bairro> bairros = (ArrayList<Bairro>) intent.getSerializableExtra("bairros");

        MatrixCursor cursor = new MatrixCursor(new String[]{"_id", "bairro"});

        for (Bairro bairro : bairros) {
            cursor.newRow()
                    .add("_id", bairro.getId())
                    .add("bairro", bairro.getNome());
        }

        this.cursorAdapter = new SimpleCursorAdapter(this, R.layout.activity_lista_bairros, cursor,
                new String[]{"bairro"},
                new int[]{R.id.textViewBairro}, 0);

        setListAdapter(this.cursorAdapter);
    }

    @Override
    protected void onListItemClick(ListView l, View v, int position, long id) {
        TextView textBairro = (TextView) v.findViewById(R.id.textViewBairro);

        if (textBairro.getText().toString().equals("Viver Melhor")){
            Intent intent = new Intent(this, ListaTranformadorActivity.class);

            startActivity(intent);
        }

    }
}
