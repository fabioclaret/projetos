package android.fabioclaret.modularpamiappplaymusicfabioclaret;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    ImageView play, pause, stop;
    MediaPlayer player;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        initComponents();
        player = MediaPlayer.create(this, R.raw.nothing );

        play.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if( player != null){
                    player.start();
                }
            }
        });

        pause.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if( player .isPlaying() ){
                    player.pause();
                }
            }
        });

        stop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if( player.isPlaying() ){
                    player.stop();
                    player = MediaPlayer.create(getApplicationContext(), R.raw.nothing);
                }
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    protected void onStop() {
        super.onStop();
        if( player.isPlaying()){
            player.pause();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        player.stop();
        player.release();
    }

    @Override
    protected void onStart() {
        super.onStart();
        if( player != null){
            player.start();
        }
    };

    private void initComponents() {
        play  = findViewById(R.id.play);
        pause = findViewById(R.id.pause);
        stop  = findViewById(R.id.stop);
    }
}