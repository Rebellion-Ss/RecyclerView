package com.example.recyclerview;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

public class ViewHolderName extends RecyclerView.ViewHolder {
    private ImageView imageAvatar;
    private TextView avatarText;
    public ViewHolderName(View itemView) {
        super(itemView);
        imageAvatar = itemView.findViewById(R.id.imageAvatar);
        avatarText = itemView.findViewById(R.id.avatarText);
    }
    public void setItems(String name, int imageId) {
        avatarText.setText(name);
        imageAvatar.setImageResource(imageId);
        imageAvatar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(v.getContext(), name, Toast.LENGTH_SHORT).show();
            }
        });
    }
}
