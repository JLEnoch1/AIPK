package cn.gov.zcy.gpcclient.ui.adapter;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import cn.gov.zcy.gpcclient.R;
import cn.gov.zcy.gpcclient.data.domain.response.ImageInfo;
import com.facebook.drawee.backends.pipeline.b;
import defpackage.pn1;
import defpackage.qk;
import defpackage.xi1;
import defpackage.y21;
import java.util.List;
import me.relex.photodraweeview.PhotoDraweeView;

/* JADX INFO: loaded from: classes.dex */
public final class ImageAdapter extends PagerAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<ImageInfo.Info> f2580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final LayoutInflater f2582c;

    public static final class a extends qk<xi1> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PhotoDraweeView f2583b;

        a(PhotoDraweeView photoDraweeView) {
            this.f2583b = photoDraweeView;
        }

        @Override // defpackage.qk, defpackage.s40
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void d(String str, xi1 xi1Var, Animatable animatable) {
            PhotoDraweeView photoDraweeView;
            pn1.f(str, "id");
            super.d(str, xi1Var, animatable);
            if (xi1Var == null || (photoDraweeView = this.f2583b) == null) {
                return;
            }
            photoDraweeView.update(xi1Var.getWidth(), xi1Var.getHeight());
        }
    }

    public ImageAdapter(Context context, List<ImageInfo.Info> list, int i) {
        this.f2580a = list;
        this.f2581b = i;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        pn1.e(layoutInflaterFrom, "from(context)");
        this.f2582c = layoutInflaterFrom;
    }

    private final String a(int i) {
        List<ImageInfo.Info> list = this.f2580a;
        if (list == null || list.size() <= i || i < 0) {
            return null;
        }
        return this.f2580a.get(i).getUrl();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        pn1.f(viewGroup, "container");
        pn1.f(obj, "object");
        viewGroup.removeView((View) obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        List<ImageInfo.Info> list = this.f2580a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        pn1.f(viewGroup, "viewGroup");
        View viewInflate = this.f2582c.inflate(R.layout.item_picture_layout, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(R.id.image_view);
        pn1.e(viewFindViewById, "view.findViewById(R.id.image_view)");
        PhotoDraweeView photoDraweeView = (PhotoDraweeView) viewFindViewById;
        String strA = a(i);
        if (!TextUtils.isEmpty(strA)) {
            try {
                b bVarD = y21.d();
                bVarD.a(Uri.parse(strA));
                bVarD.b(photoDraweeView.getController());
                bVarD.x(new a(photoDraweeView));
                photoDraweeView.setController(bVarD.build());
                viewGroup.addView(viewInflate);
            } catch (Exception unused) {
            }
        }
        pn1.e(viewInflate, "view");
        return viewInflate;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        pn1.f(view, "arg0");
        pn1.f(obj, "arg1");
        return view == obj;
    }
}
