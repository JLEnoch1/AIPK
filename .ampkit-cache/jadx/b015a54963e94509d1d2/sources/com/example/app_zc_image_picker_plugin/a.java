package com.example.app_zc_image_picker_plugin;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.luck.picture.lib.widget.longimage.ImageViewState;
import com.luck.picture.lib.widget.longimage.SubsamplingScaleImageView;
import defpackage.hk1;
import defpackage.om2;
import defpackage.pn;
import defpackage.q62;
import defpackage.ri1;
import defpackage.v63;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class a implements ri1 {
    private static a d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f8943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f8944b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f8945c;

    /* JADX INFO: renamed from: com.example.app_zc_image_picker_plugin.a$a, reason: collision with other inner class name */
    class C0403a extends hk1<Bitmap> {
        final /* synthetic */ om2 i;
        final /* synthetic */ SubsamplingScaleImageView j;
        final /* synthetic */ ImageView k;
        final /* synthetic */ Context l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0403a(ImageView imageView, om2 om2Var, SubsamplingScaleImageView subsamplingScaleImageView, ImageView imageView2, Context context) {
            super(imageView);
            this.i = om2Var;
            this.j = subsamplingScaleImageView;
            this.k = imageView2;
            this.l = context;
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
                    if (a.this.f8943a) {
                        a.this.h(bitmap, this.k, this.l);
                        return;
                    } else {
                        this.k.setImageBitmap(bitmap);
                        return;
                    }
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

    private a() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(Bitmap bitmap, ImageView imageView, Context context) {
        Bitmap bitmap2;
        Bitmap bitmapCopy;
        double width;
        int height;
        double height2;
        try {
            bitmap2 = bitmap;
        } catch (IOException e) {
            e = e;
            bitmap2 = bitmap;
        }
        try {
            bitmapCopy = bitmap2.copy(Bitmap.Config.ARGB_8888, true);
        } catch (IOException e2) {
            e = e2;
            bitmapCopy = bitmap2;
            e.printStackTrace();
            imageView.setImageBitmap(bitmapCopy);
        }
        try {
            Canvas canvas = new Canvas(bitmapCopy);
            StringBuffer stringBuffer = new StringBuffer("flutter_assets");
            if (this.f8944b != null) {
                stringBuffer.append("/packages/" + this.f8944b);
            }
            if (this.f8945c != null) {
                stringBuffer.append(HXBridgeUtil.SPLIT_MARK + this.f8945c);
            }
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(context.getAssets().open(stringBuffer.toString()));
            if (bitmapCopy.getWidth() > bitmapCopy.getHeight()) {
                if (bitmapCopy.getWidth() > bitmapDecodeStream.getWidth()) {
                    width = bitmapDecodeStream.getWidth();
                    height2 = (((double) bitmapCopy.getHeight()) * 1.0d) / (((double) bitmapCopy.getWidth()) / (((double) bitmapDecodeStream.getWidth()) * 1.0d));
                    while (height2 > bitmapDecodeStream.getHeight()) {
                        height2 *= 0.99d;
                        width *= 0.99d;
                    }
                    Rect rect = new Rect();
                    rect.left = 0;
                    rect.top = 0;
                    rect.right = (int) width;
                    rect.bottom = (int) height2;
                    Rect rect2 = new Rect();
                    rect2.left = 0;
                    rect2.top = 0;
                    rect2.right = bitmapCopy.getWidth();
                    rect2.bottom = bitmapCopy.getHeight();
                    canvas.drawBitmap(bitmapDecodeStream, rect, rect2, new Paint());
                } else {
                    width = bitmapCopy.getWidth();
                    height = bitmapCopy.getHeight();
                    height2 = height;
                    Rect rect3 = new Rect();
                    rect3.left = 0;
                    rect3.top = 0;
                    rect3.right = (int) width;
                    rect3.bottom = (int) height2;
                    Rect rect22 = new Rect();
                    rect22.left = 0;
                    rect22.top = 0;
                    rect22.right = bitmapCopy.getWidth();
                    rect22.bottom = bitmapCopy.getHeight();
                    canvas.drawBitmap(bitmapDecodeStream, rect3, rect22, new Paint());
                }
            } else if (bitmapCopy.getHeight() > bitmapDecodeStream.getHeight()) {
                double height3 = bitmapDecodeStream.getHeight();
                width = (((double) bitmapCopy.getWidth()) * 1.0d) / (((double) bitmapCopy.getHeight()) / (((double) bitmapDecodeStream.getHeight()) * 1.0d));
                height2 = height3;
                while (width > bitmapDecodeStream.getWidth()) {
                    height2 *= 0.99d;
                    width *= 0.99d;
                }
                Rect rect32 = new Rect();
                rect32.left = 0;
                rect32.top = 0;
                rect32.right = (int) width;
                rect32.bottom = (int) height2;
                Rect rect222 = new Rect();
                rect222.left = 0;
                rect222.top = 0;
                rect222.right = bitmapCopy.getWidth();
                rect222.bottom = bitmapCopy.getHeight();
                canvas.drawBitmap(bitmapDecodeStream, rect32, rect222, new Paint());
            } else {
                width = bitmapCopy.getWidth();
                height = bitmapCopy.getHeight();
                height2 = height;
                Rect rect322 = new Rect();
                rect322.left = 0;
                rect322.top = 0;
                rect322.right = (int) width;
                rect322.bottom = (int) height2;
                Rect rect2222 = new Rect();
                rect2222.left = 0;
                rect2222.top = 0;
                rect2222.right = bitmapCopy.getWidth();
                rect2222.bottom = bitmapCopy.getHeight();
                canvas.drawBitmap(bitmapDecodeStream, rect322, rect2222, new Paint());
            }
        } catch (IOException e3) {
            e = e3;
            e.printStackTrace();
        }
        imageView.setImageBitmap(bitmapCopy);
    }

    public static a i(boolean z, String str, String str2) {
        if (d == null) {
            synchronized (a.class) {
                if (d == null) {
                    d = new a();
                }
            }
        }
        d.j(z, str, str2);
        return d;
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
        com.bumptech.glide.a.t(context).b().G0(str).z0(new C0403a(imageView, om2Var, subsamplingScaleImageView, imageView, context));
    }

    public void j(boolean z, String str, String str2) {
        this.f8943a = z;
        this.f8944b = str;
        this.f8945c = str2;
    }
}
