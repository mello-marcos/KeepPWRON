package com.on.power.keep.keeppoweron;

import android.app.ListActivity;
import android.content.Intent;
import android.database.MatrixCursor;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.SimpleCursorAdapter;

import com.on.power.keep.obj.Bairro;
import com.on.power.keep.obj.Transformador;

import java.util.ArrayList;

public class ListaTranformadorActivity extends ListActivity {

    private SimpleCursorAdapter cursorAdapter = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Intent intent = getIntent();

        MatrixCursor cursor = new MatrixCursor(new String[]{"_id", "nome"});

        for (Transformador transformador : Transformador.getLista()) {
            cursor.newRow()
                    .add("_id", transformador.getId())
                    .add("nome", transformador.getNome());
        }

        this.cursorAdapter = new SimpleCursorAdapter(this, R.layout.activity_lista_tranformador, cursor,
                new String[]{"nome"},
                new int[]{R.id.textViewTransformador}, 0);

        setListAdapter(this.cursorAdapter);
    }
}
