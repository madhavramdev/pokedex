package com.bcit.pokedex;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;


public class FavRecylerAdapter extends RecyclerView.Adapter<FavRecylerAdapter.ViewHolder> {

    private String[] dataName;
    private String[] dataImage;
    private String[] dataType;

    /**
     * Provide a reference to the type of views that you are using
     * This template comes with a TextView
     */
    public static class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView textView;
        private final TextView textViewType;
        private final ImageView imageView;
        private final LinearLayout linearLayout;

        public ViewHolder(View view) {
            super(view);

            textView = view.findViewById(R.id.textView_fav_name);
            imageView = view.findViewById(R.id.imageView_fav_layout);
            linearLayout = view.findViewById(R.id.linearLayout_fav);
            textViewType = view.findViewById(R.id.textView_fav_type);
        }

        public TextView getTextView() {
            return textView;
        }
        public TextView getTextViewType() { return textViewType; }
        public ImageView getImageView() {
            return imageView;
        }
        public LinearLayout getLayoutView() {
            return linearLayout;
        }
    }

    public FavRecylerAdapter(String[] dataName, String[] dataImage, String[] dataType) {
        this.dataName = dataName;
        this.dataImage = dataImage;
        this.dataType = dataType;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int viewType) {
        // Create a new view, which defines the UI of the list item
        View view = LayoutInflater.from(viewGroup.getContext())
                .inflate(R.layout.favourites_item, viewGroup, false);
        return new ViewHolder(view);
    }

    // Replace the contents of a view (invoked by the layout manager)
    @Override
    public void onBindViewHolder(ViewHolder viewHolder, final int position) {

        viewHolder.getTextView().setText(dataName[position]);
        viewHolder.getTextViewType().setText(dataType[position]);
        Picasso.get().load(dataImage[position]).into(viewHolder.getImageView());
        if(dataType[position].compareTo("electric") == 0) {
            viewHolder.getLayoutView().setBackgroundColor(Color.parseColor("#FFFF00"));
//            viewHolder.getLayoutView().(Color.parseColor("#FFFF00"));
        }
        if(dataType[position].compareTo("fire") == 0) {
            viewHolder.getLayoutView().setBackgroundColor(Color.parseColor("#fa020b"));
        }
        if(dataType[position].compareTo("poison") == 0) {
            viewHolder.getLayoutView().setBackgroundColor(Color.parseColor("#02fa1f"));
        }
        if(dataType[position].compareTo("earth") == 0) {
            viewHolder.getLayoutView().setBackgroundColor(Color.parseColor("#874903"));
        }
    }

    @Override
    public int getItemCount() {
        return dataName.length;
    }
}