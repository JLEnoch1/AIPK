package com.luck.picture.lib.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.style.PictureCropParameterStyle;
import defpackage.dm2;
import defpackage.jv2;
import defpackage.ri1;
import defpackage.yg;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class PictureAlbumDirectoryAdapter extends RecyclerView.Adapter<a> {
    private List<LocalMediaFolder> e = new ArrayList();
    private int f;
    private dm2 g;

    static class a extends RecyclerView.ViewHolder {
        ImageView d;
        TextView e;
        TextView f;

        public a(View view) {
            super(view);
            this.d = (ImageView) view.findViewById(R.id.first_image);
            this.e = (TextView) view.findViewById(R.id.tv_folder_name);
            this.f = (TextView) view.findViewById(R.id.tv_sign);
            PictureCropParameterStyle pictureCropParameterStyle = PictureSelectionConfig.j1;
            this.f.setBackground(yg.d(view.getContext(), R.attr.picture_folder_checked_dot, R.drawable.picture_orange_oval));
            int iB = yg.b(view.getContext(), R.attr.picture_folder_textColor);
            if (iB != 0) {
                this.e.setTextColor(iB);
            }
            float fE = yg.e(view.getContext(), R.attr.picture_folder_textSize);
            if (fE > 0.0f) {
                this.e.setTextSize(0, fE);
            }
        }
    }

    public PictureAlbumDirectoryAdapter(PictureSelectionConfig pictureSelectionConfig) {
        this.f = pictureSelectionConfig.f13110a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(LocalMediaFolder localMediaFolder, int i, View view) {
        if (this.g != null) {
            int size = this.e.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.e.get(i2).q(false);
            }
            localMediaFolder.q(true);
            notifyDataSetChanged();
            this.g.m(i, localMediaFolder.k(), localMediaFolder.a(), localMediaFolder.h(), localMediaFolder.d());
        }
    }

    public void b(List<LocalMediaFolder> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.e = list;
        notifyDataSetChanged();
    }

    public List<LocalMediaFolder> c() {
        List<LocalMediaFolder> list = this.e;
        return list == null ? new ArrayList() : list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, final int i) {
        final LocalMediaFolder localMediaFolder = this.e.get(i);
        String strH = localMediaFolder.h();
        int iF = localMediaFolder.f();
        String strE = localMediaFolder.e();
        boolean zL = localMediaFolder.l();
        aVar.f.setVisibility(localMediaFolder.b() > 0 ? 0 : 4);
        aVar.itemView.setSelected(zL);
        PictureCropParameterStyle pictureCropParameterStyle = PictureSelectionConfig.j1;
        if (this.f == jv2.o()) {
            aVar.d.setImageResource(R.drawable.picture_audio_placeholder);
        } else {
            ri1 ri1Var = PictureSelectionConfig.f13109l1;
            if (ri1Var != null) {
                ri1Var.a(aVar.itemView.getContext(), strE, aVar.d);
            }
        }
        Context context = aVar.itemView.getContext();
        if (localMediaFolder.i() != -1) {
            strH = localMediaFolder.i() == jv2.o() ? context.getString(R.string.picture_all_audio) : context.getString(R.string.picture_camera_roll);
        }
        aVar.e.setText(context.getString(R.string.picture_camera_roll_num, strH, Integer.valueOf(iF)));
        aVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: ju2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f23165a.d(localMediaFolder, i, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.picture_album_folder_item, viewGroup, false));
    }

    public void g(int i) {
        this.f = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.e.size();
    }

    public void h(dm2 dm2Var) {
        this.g = dm2Var;
    }
}
