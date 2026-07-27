package com.luck.picture.lib.adapter;

import android.content.Intent;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;
import com.luck.picture.lib.R;
import com.luck.picture.lib.adapter.PictureSimpleFragmentAdapter;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.photoview.PhotoView;
import com.luck.picture.lib.style.PictureCropParameterStyle;
import com.luck.picture.lib.widget.longimage.ImageViewState;
import com.luck.picture.lib.widget.longimage.SubsamplingScaleImageView;
import defpackage.en2;
import defpackage.jv2;
import defpackage.q62;
import defpackage.ri1;
import defpackage.yr1;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class PictureSimpleFragmentAdapter extends PagerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<LocalMedia> f13059a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f13060b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PictureSelectionConfig f13061c;
    private SparseArray<View> d = new SparseArray<>();

    public interface a {
        void f();
    }

    public PictureSimpleFragmentAdapter(PictureSelectionConfig pictureSelectionConfig, a aVar) {
        this.f13061c = pictureSelectionConfig;
        this.f13060b = aVar;
    }

    private void f(Uri uri, SubsamplingScaleImageView subsamplingScaleImageView) {
        subsamplingScaleImageView.setQuickScaleEnabled(true);
        subsamplingScaleImageView.setZoomEnabled(true);
        subsamplingScaleImageView.setDoubleTapZoomDuration(100);
        subsamplingScaleImageView.setMinimumScaleType(2);
        subsamplingScaleImageView.setDoubleTapZoomDpi(2);
        subsamplingScaleImageView.D0(com.luck.picture.lib.widget.longimage.a.n(uri), new ImageViewState(0.0f, new PointF(0.0f, 0.0f), 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j(LocalMedia localMedia, String str, ViewGroup viewGroup, View view) {
        PictureCropParameterStyle pictureCropParameterStyle = PictureSelectionConfig.j1;
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putBoolean("isExternalPreviewVideo", true);
        bundle.putString("videoPath", str);
        intent.putExtras(bundle);
        yr1.b(viewGroup.getContext(), bundle, 166);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(View view, float f, float f2) {
        a aVar = this.f13060b;
        if (aVar != null) {
            aVar.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(View view) {
        a aVar = this.f13060b;
        if (aVar != null) {
            aVar.f();
        }
    }

    public void d(List<LocalMedia> list) {
        this.f13059a = list;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView((View) obj);
        if (this.d.size() > 20) {
            this.d.remove(i);
        }
    }

    public void e() {
        SparseArray<View> sparseArray = this.d;
        if (sparseArray != null) {
            sparseArray.clear();
            this.d = null;
        }
    }

    public List<LocalMedia> g() {
        List<LocalMedia> list = this.f13059a;
        return list == null ? new ArrayList() : list;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        List<LocalMedia> list = this.f13059a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(@NonNull Object obj) {
        return -2;
    }

    public LocalMedia h(int i) {
        if (i() <= 0 || i >= i()) {
            return null;
        }
        return this.f13059a.get(i);
    }

    public int i() {
        List<LocalMedia> list = this.f13059a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(final ViewGroup viewGroup, int i) {
        ri1 ri1Var;
        ri1 ri1Var2;
        View viewInflate = this.d.get(i);
        if (viewInflate == null) {
            viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.picture_image_preview, viewGroup, false);
            this.d.put(i, viewInflate);
        }
        PhotoView photoView = (PhotoView) viewInflate.findViewById(R.id.preview_image);
        SubsamplingScaleImageView subsamplingScaleImageView = (SubsamplingScaleImageView) viewInflate.findViewById(R.id.longImg);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.iv_play);
        final LocalMedia localMediaH = h(i);
        if (localMediaH != null) {
            String strI = localMediaH.i();
            final String strC = (!localMediaH.w() || localMediaH.v()) ? (localMediaH.v() || (localMediaH.w() && localMediaH.v())) ? localMediaH.c() : localMediaH.o() : localMediaH.d();
            boolean zF = jv2.f(strI);
            int i2 = 8;
            imageView.setVisibility(jv2.j(strI) ? 0 : 8);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: dw2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PictureSimpleFragmentAdapter.j(localMediaH, strC, viewGroup, view);
                }
            });
            boolean zS = q62.s(localMediaH);
            photoView.setVisibility((!zS || zF) ? 0 : 8);
            photoView.setOnViewTapListener(new en2() { // from class: ew2
                @Override // defpackage.en2
                public final void onViewTap(View view, float f, float f2) {
                    this.f20615a.k(view, f, f2);
                }
            });
            if (zS && !zF) {
                i2 = 0;
            }
            subsamplingScaleImageView.setVisibility(i2);
            subsamplingScaleImageView.setOnClickListener(new View.OnClickListener() { // from class: fw2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f21386a.l(view);
                }
            });
            if (!zF || localMediaH.v()) {
                if (this.f13061c != null && (ri1Var = PictureSelectionConfig.f13109l1) != null) {
                    if (zS) {
                        f(jv2.e(strC) ? Uri.parse(strC) : Uri.fromFile(new File(strC)), subsamplingScaleImageView);
                    } else {
                        ri1Var.b(viewInflate.getContext(), strC, photoView);
                    }
                }
            } else if (this.f13061c != null && (ri1Var2 = PictureSelectionConfig.f13109l1) != null) {
                ri1Var2.d(viewInflate.getContext(), strC, photoView);
            }
        }
        viewGroup.addView(viewInflate, 0);
        return viewInflate;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    public void m(int i) {
        if (i() > i) {
            this.f13059a.remove(i);
        }
    }

    public void n(int i) {
        SparseArray<View> sparseArray = this.d;
        if (sparseArray == null || i >= sparseArray.size()) {
            return;
        }
        this.d.removeAt(i);
    }
}
