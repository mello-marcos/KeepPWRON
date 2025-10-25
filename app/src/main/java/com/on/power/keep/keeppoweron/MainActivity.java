package com.on.power.keep.keeppoweron;

import android.content.Intent;
import android.support.v7.app.AlertDialog;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void validarConta(View view) {
        EditText conta = (EditText) findViewById(R.id.editTextConta);
        if(!conta.getText().toString().trim().equals("")){
            Intent intent = new Intent(this, ZonasActivity.class);
            startActivity(intent);
        }else{
            Toast.makeText(this, "Informe o número da conta", Toast.LENGTH_LONG).show();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater menuInflater = getMenuInflater();
        menuInflater.inflate(R.menu.mainmenu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        switch (item.getItemId()) {
            case R.id.menuSobre:
                AlertDialog.Builder alert = new AlertDialog.Builder(this);
                alert.setMessage("Desenvolvido por Marcos Mello v1.0")
                        .setNeutralButton("Ok", null).show();
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }
}
