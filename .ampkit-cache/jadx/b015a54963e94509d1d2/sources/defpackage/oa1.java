package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import com.example.flutter_official_webview.R;
import com.luck.picture.lib.widget.longimage.ImageViewState;
import com.luck.picture.lib.widget.longimage.SubsamplingScaleImageView;

/* JADX INFO: loaded from: classes3.dex */
public class oa1 implements ri1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static oa1 f24776a;

    class a extends hk1<Bitmap> {
        final /* synthetic */ om2 i;
        final /* synthetic */ SubsamplingScaleImageView j;
        final /* synthetic */ ImageView k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(ImageView imageView, om2 om2Var, SubsamplingScaleImageView subsamplingScaleImageView, ImageView imageView2) {
            super(imageView);
            this.i = om2Var;
            this.j = subsamplingScaleImageView;
            this.k = imageView2;
        }

        @Override // defpackage.hk1, defpackage.ha4, defpackage.hl, defpackage.is3
        public void j(@Nullable Drawable drawable) {
            super.j(drawable);
            om2 om2Var = this.i;
            if (om2Var != null) {
                om2Var.a();
            }
        }

        @Override // defpackage.hk1, defpackage.hl, defpackage.is3
        public void n(@Nullable Drawable drawable) {
            super.n(drawable);
            om2 om2Var = this.i;
            if (om2Var != null) {
                om2Var.b();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.hk1
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void o(@Nullable Bitmap bitmap) {
            om2 om2Var = this.i;
            if (om2Var != null) {
                om2Var.b();
            }
            if (bitmap != null) {
                boolean zR = q62.r(bitmap.getWidth(), bitmap.getHeight());
                this.j.setVisibility(zR ? 0 : 8);
                this.k.setVisibility(zR ? 8 : 0);
                if (!zR) {
                    this.k.setImageBitmap(bitmap);
                    return;
                }
                this.j.setQuickScaleEnabled(true);
                this.j.setZoomEnabled(true);
                this.j.setDoubleTapZoomDuration(100);
                this.j.setMinimumScaleType(2);
                this.j.setDoubleTapZoomDpi(2);
                this.j.D0(com.luck.picture.lib.widget.longimage.a.b(bitmap), new ImageViewState(0.0f, new PointF(0.0f, 0.0f), 0));
            }
        }
    }

    class b extends pn {
        final /* synthetic */ Context i;
        final /* synthetic */ ImageView j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(ImageView imageView, Context context, ImageView imageView2) {
            super(imageView);
            this.i = context;
            this.j = imageView2;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.pn, defpackage.hk1
        /* JADX INFO: renamed from: q */
        public void o(Bitmap bitmap) {
            RoundedBitmapDrawable roundedBitmapDrawableCreate = RoundedBitmapDrawableFactory.create(this.i.getResources(), bitmap);
            roundedBitmapDrawableCreate.setCornerRadius(8.0f);
            this.j.setImageDrawable(roundedBitmapDrawableCreate);
        }
    }

    private oa1() {
    }

    public static oa1 f() {
        if (f24776a == null) {
            synchronized (oa1.class) {
                if (f24776a == null) {
                    f24776a = new oa1();
                }
            }
        }
        return f24776a;
    }

    @Override // defpackage.ri1
    public void a(@NonNull Context context, @NonNull String str, @NonNull ImageView imageView) {
        com.bumptech.glide.a.t(context).b().G0(str).Y(180, 180).c().i0(0.5f).a(new v63().Z(R.drawable.picture_image_placeholder)).z0(new b(imageView, context, imageView));
    }

    @Override // defpackage.ri1
    public void b(@NonNull Context context, @NonNull String str, @NonNull ImageView imageView) {
        com.bumptech.glide.a.t(context).q(str).C0(imageView);
    }

    @Override // defpackage.ri1
    public void c(@NonNull Context context, @NonNull String str, @NonNull ImageView imageView) {
        com.bumptech.glide.a.t(context).q(str).Y(200, 200).c().a(new v63().Z(R.drawable.picture_image_placeholder)).C0(imageView);
    }

    @Override // defpackage.ri1
    public void d(@NonNull Context context, @NonNull String str, @NonNull ImageView imageView) {
        com.bumptech.glide.a.t(context).d().G0(str).C0(imageView);
    }

    @Override // defpackage.ri1
    public void e(@NonNull Context context, @NonNull String str, @NonNull ImageView imageView, SubsamplingScaleImageView subsamplingScaleImageView, om2 om2Var) {
        com.bumptech.glide.a.t(context).b().G0(str).z0(new a(imageView, om2Var, subsamplingScaleImageView, imageView));
    }
}
