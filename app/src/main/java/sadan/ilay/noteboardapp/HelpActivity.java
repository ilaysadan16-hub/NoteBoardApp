package sadan.ilay.noteboardapp;



import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class HelpActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_help);

        TextView tv = findViewById(R.id.helpText);
        tv.setText("זו אפליקציית לוח פתקים.\nכאן אפשר לערוך, למחוק, לשתף ולשנות פתק.");
    }
}
