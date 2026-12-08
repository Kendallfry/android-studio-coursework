package com.example.myfavoriteplaces;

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

public class MainActivity extends AppCompatActivity {
    ListView list;
    String[] name={"The Art Institute","The Field Museum","Lollapalooza","Museum of Science and Industry"};
    String[] nickname={"#1 Art Museum in the US!","History. Brilliance. Dinosaurs.", "You havent partied until you've Lolla'd", "Science for everyone!"};
    Integer[] imageid={R.drawable.ai, R.drawable.fm, R.drawable.lolla, R.drawable.msi};


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        CustomerListAdapter ken = new CustomerListAdapter(this, name,nickname,imageid);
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
                    Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.artic.edu/"));
                    startActivity(i);
                    break;
                }

                case 1: {
                    Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.fieldmuseum.org/page/history?gad_source=1&gad_campaignid=23664132195&gbraid=0AAAAADjCup3DvytafbfTJ_NRWxUT9KGsM&gclid=CjwKCAjw_pzWBhAkEiwAwDCi1Zmn3ssp144Dr8bXpsBqLCzfgfWdvVaDK-GgoiGFO9g35fezafnYbBoCCt4QAvD_BwE"));
                    startActivity(i);
                    break;
                }

                case 2: {
                    Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.lollapalooza.com/"));
                    startActivity(i);
                    break;
                }

                case 3: {
                    Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.griffinmsi.org/"));
                    startActivity(i);
                    break;
                }

            }

        }
    }
}