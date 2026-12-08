package com.example.guestcontacts;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
public class CustomListAdapter extends ArrayAdapter<String> {
    private final Activity context;
    private ArrayList<String> itemname = new ArrayList<>();
    private ArrayList<String> phone = new ArrayList<>();
    private ArrayList<Integer> imgid = new ArrayList<>();
    public CustomListAdapter(Activity context, ArrayList itemname, ArrayList phone, ArrayList imgid){
        super(context, R.layout.mylist, itemname);
        this.context = context;
        this.itemname = itemname;
        this.phone = phone;
        this.imgid = imgid;
    }
    public View getView(int position, View view, ViewGroup parent){
        LayoutInflater inflater = context.getLayoutInflater();
        View rowView = inflater.inflate(R.layout.mylist, null, true);

        TextView Contactname =  rowView.findViewById(R.id.name);
        ImageView ContactIcon = rowView.findViewById(R.id.icon);
        TextView phoneTextView = rowView.findViewById(R.id.phone);

        Contactname.setText(itemname.get(position));
        ContactIcon.setImageResource(imgid.get(position));
        phoneTextView.setText(phone.get(position));
        return rowView;
    }
}
