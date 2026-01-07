package com.example.fruits;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class custom_adapter extends ArrayAdapter<Fruits> {
    private ArrayList<Fruits> fruits;
    Context context;

    public custom_adapter(ArrayList<Fruits> fruits, Context context) {
        super(context, R.layout.list_item_layout, fruits);
        this.fruits = fruits;
        this.context = context;
    }

    private static class myViewHolder{
        ImageView imageView;
        TextView textView;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        Fruits fruit = getItem(position);
        myViewHolder viewHolder;
        if (convertView == null){
            viewHolder = new myViewHolder();
            convertView = LayoutInflater.from(context).inflate(
                    R.layout.list_item_layout,
                    parent,
                    false
            );
            viewHolder.textView = (TextView) convertView.findViewById(R.id.fruit_name);
            viewHolder.imageView = (ImageView) convertView.findViewById(R.id.fruit_image);

            convertView.setTag(viewHolder);
        }else{
            viewHolder = (myViewHolder) convertView.getTag();
        }
        viewHolder.textView.setText(fruit.getFruit_name());
        viewHolder.imageView.setImageResource(fruit.getFruit_image());
        return convertView;
    }
}
