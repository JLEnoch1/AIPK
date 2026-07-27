package com.luck.picture.lib.adapter;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.style.PictureCropParameterStyle;
import defpackage.c90;
import defpackage.jq3;
import defpackage.jv2;
import defpackage.q62;
import defpackage.ri1;
import defpackage.sm2;
import defpackage.tu2;
import defpackage.yg;
import defpackage.zx3;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class PictureImageGridAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private Context e;
    private boolean f;
    private sm2 g;
    private List<LocalMedia> h = new ArrayList();
    private List<LocalMedia> i = new ArrayList();
    private PictureSelectionConfig j;

    public class CameraViewHolder extends RecyclerView.ViewHolder {
        TextView d;

        public CameraViewHolder(View view) {
            super(view);
            TextView textView = (TextView) view.findViewById(R.id.tvCamera);
            this.d = textView;
            PictureCropParameterStyle pictureCropParameterStyle = PictureSelectionConfig.j1;
            textView.setText(PictureImageGridAdapter.this.j.f13110a == jv2.o() ? PictureImageGridAdapter.this.e.getString(R.string.picture_tape) : PictureImageGridAdapter.this.e.getString(R.string.picture_take_picture));
        }
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView d;
        TextView e;
        TextView f;
        TextView g;
        TextView h;
        View i;
        View j;

        public ViewHolder(View view) {
            super(view);
            this.i = view;
            this.d = (ImageView) view.findViewById(R.id.ivPicture);
            this.e = (TextView) view.findViewById(R.id.tvCheck);
            this.j = view.findViewById(R.id.btnCheck);
            this.f = (TextView) view.findViewById(R.id.tv_duration);
            this.g = (TextView) view.findViewById(R.id.tv_isGif);
            this.h = (TextView) view.findViewById(R.id.tv_long_chart);
            PictureCropParameterStyle pictureCropParameterStyle = PictureSelectionConfig.j1;
            this.e.setBackground(yg.d(view.getContext(), R.attr.picture_checked_style, R.drawable.picture_checkbox_selector));
        }
    }

    public PictureImageGridAdapter(Context context, PictureSelectionConfig pictureSelectionConfig) {
        this.e = context;
        this.j = pictureSelectionConfig;
        this.f = pictureSelectionConfig.P;
    }

    private void B(String str) {
        final tu2 tu2Var = new tu2(this.e, R.layout.picture_prompt_dialog);
        TextView textView = (TextView) tu2Var.findViewById(R.id.btnOk);
        ((TextView) tu2Var.findViewById(R.id.tv_content)).setText(str);
        textView.setOnClickListener(new View.OnClickListener() { // from class: gv2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                tu2Var.dismiss();
            }
        });
        tu2Var.show();
    }

    private void C() {
        List<LocalMedia> list = this.i;
        if (list == null || list.size() <= 0) {
            return;
        }
        notifyItemChanged(this.i.get(0).k);
        this.i.clear();
    }

    private void D() {
        if (this.j.W) {
            int size = this.i.size();
            int i = 0;
            while (i < size) {
                LocalMedia localMedia = this.i.get(i);
                i++;
                localMedia.L(i);
                notifyItemChanged(localMedia.k);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:175:0x038c  */
    @android.annotation.SuppressLint({"StringFormatMatches"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void i(com.luck.picture.lib.adapter.PictureImageGridAdapter.ViewHolder r12, com.luck.picture.lib.entity.LocalMedia r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 937
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.adapter.PictureImageGridAdapter.i(com.luck.picture.lib.adapter.PictureImageGridAdapter$ViewHolder, com.luck.picture.lib.entity.LocalMedia):void");
    }

    private void k(ViewHolder viewHolder, LocalMedia localMedia) {
        PictureSelectionConfig pictureSelectionConfig = this.j;
        if (pictureSelectionConfig.A0 && pictureSelectionConfig.r > 0) {
            if (o() < this.j.p) {
                localMedia.J(false);
                return;
            }
            boolean zIsSelected = viewHolder.e.isSelected();
            viewHolder.d.setColorFilter(ContextCompat.getColor(this.e, zIsSelected ? R.color.picture_color_80 : R.color.picture_color_half_white), PorterDuff.Mode.SRC_ATOP);
            localMedia.J(!zIsSelected);
            return;
        }
        LocalMedia localMedia2 = this.i.size() > 0 ? this.i.get(0) : null;
        if (localMedia2 != null) {
            boolean zIsSelected2 = viewHolder.e.isSelected();
            if (this.j.f13110a != jv2.n()) {
                if (this.j.f13110a != jv2.s() || this.j.r <= 0) {
                    if (!zIsSelected2 && o() == this.j.p) {
                        viewHolder.d.setColorFilter(ContextCompat.getColor(this.e, R.color.picture_color_half_white), PorterDuff.Mode.SRC_ATOP);
                    }
                    localMedia.J(!zIsSelected2 && o() == this.j.p);
                    return;
                }
                if (!zIsSelected2 && o() == this.j.r) {
                    viewHolder.d.setColorFilter(ContextCompat.getColor(this.e, R.color.picture_color_half_white), PorterDuff.Mode.SRC_ATOP);
                }
                localMedia.J(!zIsSelected2 && o() == this.j.r);
                return;
            }
            if (jv2.i(localMedia2.i())) {
                if (!zIsSelected2 && !jv2.i(localMedia.i())) {
                    viewHolder.d.setColorFilter(ContextCompat.getColor(this.e, jv2.j(localMedia.i()) ? R.color.picture_color_half_white : R.color.picture_color_20), PorterDuff.Mode.SRC_ATOP);
                }
                localMedia.J(jv2.j(localMedia.i()));
                return;
            }
            if (jv2.j(localMedia2.i())) {
                if (!zIsSelected2 && !jv2.j(localMedia.i())) {
                    viewHolder.d.setColorFilter(ContextCompat.getColor(this.e, jv2.i(localMedia.i()) ? R.color.picture_color_half_white : R.color.picture_color_20), PorterDuff.Mode.SRC_ATOP);
                }
                localMedia.J(jv2.i(localMedia.i()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(View view) {
        sm2 sm2Var = this.g;
        if (sm2Var != null) {
            sm2Var.i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(LocalMedia localMedia, ViewHolder viewHolder, String str, View view) throws Throwable {
        String strB;
        PictureSelectionConfig pictureSelectionConfig = this.j;
        if (pictureSelectionConfig.Z0) {
            if (pictureSelectionConfig.A0) {
                int iO = o();
                boolean z = false;
                int i = 0;
                for (int i2 = 0; i2 < iO; i2++) {
                    if (jv2.j(this.i.get(i2).i())) {
                        i++;
                    }
                }
                if (jv2.j(localMedia.i())) {
                    if (!viewHolder.e.isSelected() && i >= this.j.r) {
                        z = true;
                    }
                    strB = jq3.b(this.e, localMedia.i(), this.j.r);
                } else {
                    if (!viewHolder.e.isSelected() && iO >= this.j.p) {
                        z = true;
                    }
                    strB = jq3.b(this.e, localMedia.i(), this.j.p);
                }
                if (z) {
                    B(strB);
                    return;
                }
            } else if (!viewHolder.e.isSelected() && o() >= this.j.p) {
                B(jq3.b(this.e, localMedia.i(), this.j.p));
                return;
            }
        }
        String strQ = localMedia.q();
        if (TextUtils.isEmpty(strQ) || new File(strQ).exists()) {
            Context context = this.e;
            PictureSelectionConfig pictureSelectionConfig2 = this.j;
            q62.u(context, localMedia, pictureSelectionConfig2.d1, pictureSelectionConfig2.e1, null);
            i(viewHolder, localMedia);
        } else {
            Context context2 = this.e;
            zx3.b(context2, jv2.u(context2, str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ void v(com.luck.picture.lib.entity.LocalMedia r6, java.lang.String r7, int r8, com.luck.picture.lib.adapter.PictureImageGridAdapter.ViewHolder r9, android.view.View r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.adapter.PictureImageGridAdapter.v(com.luck.picture.lib.entity.LocalMedia, java.lang.String, int, com.luck.picture.lib.adapter.PictureImageGridAdapter$ViewHolder, android.view.View):void");
    }

    private void x(ViewHolder viewHolder, LocalMedia localMedia) {
        viewHolder.e.setText("");
        int size = this.i.size();
        for (int i = 0; i < size; i++) {
            LocalMedia localMedia2 = this.i.get(i);
            if (localMedia2.o().equals(localMedia.o()) || localMedia2.h() == localMedia.h()) {
                localMedia.L(localMedia2.k());
                localMedia2.T(localMedia.p());
                viewHolder.e.setText(String.valueOf(localMedia.k()));
            }
        }
    }

    public void A(boolean z) {
        this.f = z;
    }

    public void g(List<LocalMedia> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.h = list;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f ? this.h.size() + 1 : this.h.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return (this.f && i == 0) ? 1 : 2;
    }

    public void h(List<LocalMedia> list) {
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(list.get(i));
        }
        this.i = arrayList;
        if (this.j.f13112c) {
            return;
        }
        D();
        sm2 sm2Var = this.g;
        if (sm2Var != null) {
            sm2Var.h(this.i);
        }
    }

    public void j() {
        if (p() > 0) {
            this.h.clear();
        }
    }

    public List<LocalMedia> l() {
        List<LocalMedia> list = this.h;
        return list == null ? new ArrayList() : list;
    }

    public LocalMedia m(int i) {
        if (p() > 0) {
            return this.h.get(i);
        }
        return null;
    }

    public List<LocalMedia> n() {
        List<LocalMedia> list = this.i;
        return list == null ? new ArrayList() : list;
    }

    public int o() {
        List<LocalMedia> list = this.i;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        if (getItemViewType(i) == 1) {
            ((CameraViewHolder) viewHolder).itemView.setOnClickListener(new View.OnClickListener() { // from class: dv2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f20281a.t(view);
                }
            });
            return;
        }
        final ViewHolder viewHolder2 = (ViewHolder) viewHolder;
        final LocalMedia localMedia = this.h.get(this.f ? i - 1 : i);
        localMedia.k = viewHolder2.getAdapterPosition();
        String strO = localMedia.o();
        final String strI = localMedia.i();
        if (this.j.W) {
            x(viewHolder2, localMedia);
        }
        if (this.j.f13112c) {
            viewHolder2.e.setVisibility(8);
            viewHolder2.j.setVisibility(8);
        } else {
            y(viewHolder2, r(localMedia));
            viewHolder2.e.setVisibility(0);
            viewHolder2.j.setVisibility(0);
            if (this.j.Z0) {
                k(viewHolder2, localMedia);
            }
        }
        viewHolder2.g.setVisibility(jv2.f(strI) ? 0 : 8);
        if (jv2.i(localMedia.i())) {
            if (localMedia.w == -1) {
                localMedia.x = q62.s(localMedia);
                localMedia.w = 0;
            }
            viewHolder2.h.setVisibility(localMedia.x ? 0 : 8);
        } else {
            localMedia.w = -1;
            viewHolder2.h.setVisibility(8);
        }
        boolean zJ = jv2.j(strI);
        if (zJ || jv2.g(strI)) {
            viewHolder2.f.setVisibility(0);
            viewHolder2.f.setText(c90.b(localMedia.e()));
            PictureCropParameterStyle pictureCropParameterStyle = PictureSelectionConfig.j1;
            viewHolder2.f.setCompoundDrawablesRelativeWithIntrinsicBounds(zJ ? R.drawable.picture_icon_video : R.drawable.picture_icon_audio, 0, 0, 0);
        } else {
            viewHolder2.f.setVisibility(8);
        }
        if (this.j.f13110a == jv2.o()) {
            viewHolder2.d.setImageResource(R.drawable.picture_audio_placeholder);
        } else {
            ri1 ri1Var = PictureSelectionConfig.f13109l1;
            if (ri1Var != null) {
                ri1Var.c(this.e, strO, viewHolder2.d);
            }
        }
        PictureSelectionConfig pictureSelectionConfig = this.j;
        if (pictureSelectionConfig.T || pictureSelectionConfig.U || pictureSelectionConfig.V) {
            viewHolder2.j.setOnClickListener(new View.OnClickListener() { // from class: ev2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws Throwable {
                    this.f20609a.u(localMedia, viewHolder2, strI, view);
                }
            });
        }
        viewHolder2.i.setOnClickListener(new View.OnClickListener() { // from class: fv2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Throwable {
                this.f21373a.v(localMedia, strI, i, viewHolder2, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return i == 1 ? new CameraViewHolder(LayoutInflater.from(this.e).inflate(R.layout.picture_item_camera, viewGroup, false)) : new ViewHolder(LayoutInflater.from(this.e).inflate(R.layout.picture_image_grid_item, viewGroup, false));
    }

    public int p() {
        List<LocalMedia> list = this.h;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public boolean q() {
        List<LocalMedia> list = this.h;
        return list == null || list.size() == 0;
    }

    public boolean r(LocalMedia localMedia) {
        int size = this.i.size();
        for (int i = 0; i < size; i++) {
            LocalMedia localMedia2 = this.i.get(i);
            if (localMedia2 != null && !TextUtils.isEmpty(localMedia2.o()) && (localMedia2.o().equals(localMedia.o()) || localMedia2.h() == localMedia.h())) {
                return true;
            }
        }
        return false;
    }

    public boolean s() {
        return this.f;
    }

    public void y(ViewHolder viewHolder, boolean z) {
        viewHolder.e.setSelected(z);
        if (z) {
            viewHolder.d.setColorFilter(ContextCompat.getColor(this.e, R.color.picture_color_80), PorterDuff.Mode.SRC_ATOP);
        } else {
            viewHolder.d.setColorFilter(ContextCompat.getColor(this.e, R.color.picture_color_20), PorterDuff.Mode.SRC_ATOP);
        }
    }

    public void z(sm2 sm2Var) {
        this.g = sm2Var;
    }
}
