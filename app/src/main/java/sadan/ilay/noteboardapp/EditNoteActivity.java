package sadan.ilay.noteboardapp;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

public class EditNoteActivity extends AppCompatActivity {

    private EditText editText;
    private Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_note);

        editText = findViewById(R.id.editTextNote);
        btnSave = findViewById(R.id.btnSave);

        String content = getIntent().getStringExtra("noteContent");
        editText.setText(content);

        btnSave.setOnClickListener(v -> {
            Intent resultIntent = new Intent();
            resultIntent.putExtra("newContent", editText.getText().toString());
            setResult(RESULT_OK, resultIntent);
            finish();
        });
    }
}