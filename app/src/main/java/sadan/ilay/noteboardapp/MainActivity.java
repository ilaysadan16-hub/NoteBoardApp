package sadan.ilay.noteboardapp;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private TextView noteTitle, noteContent;
    private LinearLayout noteLayout;
    private boolean isOriginalColor = true;
    private static final int EDIT_REQUEST_CODE = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        noteTitle = findViewById(R.id.noteTitle);
        noteContent = findViewById(R.id.noteContent);
        noteLayout = findViewById(R.id.noteLayout);

        noteTitle.setText("הפתק שלי");
        noteContent.setText("תוכן ראשוני של הפתק");

        // רישום לתפריט קונטקסט
        registerForContextMenu(noteContent);

        // לחיצה ארוכה על הפתק לפתיחת Popup
        noteContent.setOnLongClickListener(v -> {
            showPopupMenu(v);
            return true;
        });
    }

    // --- Options Menu ---
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.options_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case R.id.menu_settings:
                startActivity(new Intent(this, SettingsActivity.class));
                return true;
            case R.id.menu_help:
                startActivity(new Intent(this, HelpActivity.class));
                return true;
            case R.id.menu_exit:
                finishAffinity(); // סוגר את כל ה־Activities
                return true;
        }
        return super.onOptionsItemSelected(item);
    }

    // --- Context Menu ---
    @Override
    public void onCreateContextMenu(ContextMenu menu, View v,
                                    ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.context_menu, menu);
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case R.id.menu_edit:
                Intent editIntent = new Intent(this, EditNoteActivity.class);
                editIntent.putExtra("noteContent", noteContent.getText().toString());
                startActivityForResult(editIntent, EDIT_REQUEST_CODE);
                return true;
            case R.id.menu_delete:
                noteContent.setText("");
                return true;
            case R.id.menu_change_color:
                if (isOriginalColor) {
                    noteLayout.setBackgroundColor(Color.YELLOW);
                } else {
                    noteLayout.setBackgroundColor(Color.WHITE);
                }
                isOriginalColor = !isOriginalColor;
                return true;
        }
        return super.onContextItemSelected(item);
    }

    // --- Popup Menu ---
    private void showPopupMenu(View v) {
        PopupMenu popup = new PopupMenu(this, v);
        popup.getMenuInflater().inflate(R.menu.popup_menu, popup.getMenu());

        popup.setOnMenuItemClickListener(item -> {
            switch (item.getItemId()) {
                case R.id.menu_share:
                    Intent shareIntent = new Intent(Intent.ACTION_SEND);
                    shareIntent.setType("text/plain");
                    shareIntent.putExtra(Intent.EXTRA_TEXT, noteContent.getText().toString());
                    startActivity(Intent.createChooser(shareIntent, "שתף פתק"));
                    return true;

                case R.id.menu_copy:
                    ClipboardManager clipboard = (ClipboardManager)
                            getSystemService(Context.CLIPBOARD_SERVICE);
                    ClipData clip = ClipData.newPlainText("note", noteContent.getText().toString());
                    clipboard.setPrimaryClip(clip);
                    Toast.makeText(this, "הועתק: " + noteContent.getText().toString(),
                            Toast.LENGTH_SHORT).show();
                    return true;

                case R.id.menu_custom:
                    Toast.makeText(this, "פעולה מותאמת אישית!", Toast.LENGTH_SHORT).show();
                    return true;
            }
            return false;
        });

        popup.show();
    }

    // קבלת תוכן חדש מה־EditNoteActivity
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == EDIT_REQUEST_CODE && resultCode == RESULT_OK) {
            String newContent = data.getStringExtra("newContent");
            noteContent.setText(newContent);
        }
    }
}