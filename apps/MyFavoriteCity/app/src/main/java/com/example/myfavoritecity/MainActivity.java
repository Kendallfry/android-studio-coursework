package com.example.myfavoritecity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
// I pretty much used the format and layout from the app we built in class. I just changed th name of necessary ids and URLs to make sure the verbiage is inline with
// what was asked from this app.
public class MainActivity extends AppCompatActivity {
    ListView list;
    String[] name={"Chicago","Los Angeles","New York","San Francisco"};
    String[] nickname={"Chi-Town","SoCal.", "The Big Apple", "Baghdad By the Bay"};
    Integer[] imageid={R.drawable.chicago, R.drawable.losangeles, R.drawable.newyork, R.drawable.sanfrancisco};


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ListAdapter ken = new ListAdapter(this, name,nickname,imageid);
        list=findViewById(R.id.list);
        list.setEmptyView(findViewById(R.id.empty));
        list.setAdapter(ken);
        list.setOnItemClickListener(new ClickEvent());
    }

    public class ClickEvent implements AdapterView.OnItemClickListener{

        @Override
        public void onItemClick(AdapterView<?> parent, View view, int position, long id)
        {
            switch (position)
            {
                case 0: {
                    Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.chicago.gov/"));
                    startActivity(i);
                    break;
                }
                // We were only given one case from this swtich statement in class. I added the otehr 3 cases to finish the app.
                case 1: {
                    Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.lacity.org/"));
                    startActivity(i);
                    break;
                }

                case 2: {
                    Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www1.nyc.gov/"));
                    startActivity(i);
                    break;
                }

                case 3: {
                    Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.sf.gov/"));
                    startActivity(i);
                    break;
                }

            }

        }
    }
}