package com.luck.picture.lib.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.style.PictureCropParameterStyle;
import defpackage.jv2;
import defpackage.ri1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class PictureWeChatPreviewGalleryAdapter extends RecyclerView.Adapter<b> {
    private List<LocalMedia> e;
    private PictureSelectionConfig f;
    private a g;

    public interface a {
        void a(int i, LocalMedia localMedia, View view);
    }

    static class b extends RecyclerView.ViewHolder {
        ImageView d;
        ImageView e;
        View f;

        public b(View view) {
            super(view);
            this.d = (ImageView) view.findViewById(R.id.ivImage);
            this.e = (ImageView) view.findViewById(R.id.ivPlay);
            this.f = view.findViewById(R.id.viewBorder);
            PictureCropParameterStyle pictureCropParameterStyle = PictureSelectionConfig.j1;
        }
    }

    public PictureWeChatPreviewGalleryAdapter(PictureSelectionConfig pictureSelectionConfig) {
        this.f = pictureSelectionConfig;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(b bVar, int i, View view) {
        if (this.g == null || bVar.getAdapterPosition() < 0) {
            return;
        }
        this.g.a(bVar.getAdapterPosition(), c(i), view);
    }

    public void b(LocalMedia localMedia) {
        List<LocalMedia> list = this.e;
        if (list != null) {
            list.clear();
            this.e.add(localMedia);
            notifyDataSetChanged();
        }
    }

    public LocalMedia c(int i) {
        List<LocalMedia> list = this.e;
        if (list == null || list.size() <= 0) {
            return null;
        }
        return this.e.get(i);
    }

    public boolean d() {
        List<LocalMedia> list = this.e;
        return list == null || list.size() == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull final b bVar, final int i) {
        ri1 ri1Var;
        LocalMedia localMediaC = c(i);
        if (localMediaC != null) {
            bVar.f.setVisibility(localMediaC.u() ? 0 : 8);
            if (this.f != null && (ri1Var = PictureSelectionConfig.f13109l1) != null) {
                ri1Var.b(bVar.itemView.getContext(), localMediaC.o(), bVar.d);
            }
            bVar.e.setVisibility(jv2.j(localMediaC.i()) ? 0 : 8);
            bVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.luck.picture.lib.adapter.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f13062a.e(bVar, i, view);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.picture_wechat_preview_gallery, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<LocalMedia> list = this.e;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public void h(LocalMedia localMedia) {
        List<LocalMedia> list = this.e;
        if (list == null || list.size() <= 0) {
            return;
        }
        this.e.remove(localMedia);
        notifyDataSetChanged();
    }

    public void i(a aVar) {
        this.g = aVar;
    }

    public void j(List<LocalMedia> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.e = list;
        notifyDataSetChanged();
    }
}
