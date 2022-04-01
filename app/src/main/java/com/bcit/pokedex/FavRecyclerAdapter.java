package com.bcit.pokedex;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;


public class FavRecyclerAdapter extends RecyclerView.Adapter<FavRecyclerAdapter.ViewHolder> {

    private String[] dataName;
    private String[] dataImage;
    private String[] dataType;

    public static class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView textView;
        private final TextView textViewType;
        private final ImageView imageView;

        public ViewHolder(View view) {
            super(view);

            textView = view.findViewById(R.id.textView_fav_name);
            imageView = view.findViewById(R.id.imageView_fav_layout);
            textViewType = view.findViewById(R.id.textView_fav_type);
        }

        public TextView getTextView() {
            return textView;
        }
        public TextView getTextViewType() { return textViewType; }
        public ImageView getImageView() {
            return imageView;
        }

    }

    public FavRecyclerAdapter(String[] dataName, String[] dataImage, String[] dataType) {
        this.dataName = dataName;
        this.dataImage = dataImage;
        this.dataType = dataType;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int viewType) {
        View view = LayoutInflater.from(viewGroup.getContext())
                .inflate(R.layout.favourites_item, viewGroup, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder viewHolder, final int position) {

        viewHolder.getTextView().setText(dataName[position]);
        viewHolder.getTextViewType().setText(dataType[position]);
        Picasso.get().load(dataImage[position]).into(viewHolder.getImageView());

    }

    @Override
    public int getItemCount() {
        return dataName.length;
    }
}