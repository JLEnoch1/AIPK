package com.journeyapps.barcodescanner;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import com.google.zxing.client.android.R;
import com.journeyapps.barcodescanner.CameraPreview;
import defpackage.jm3;
import defpackage.q83;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ViewfinderView extends View {
    protected static final int[] n = {0, 64, 128, 192, 255, 192, 128, 64};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Paint f13015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Bitmap f13016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f13017c;
    protected final int d;
    protected final int e;
    protected final int f;
    protected boolean g;
    protected int h;
    protected List<q83> i;
    protected List<q83> j;
    protected CameraPreview k;
    protected Rect l;
    protected jm3 m;

    class a implements CameraPreview.f {
        a() {
        }

        @Override // com.journeyapps.barcodescanner.CameraPreview.f
        public void a() {
            ViewfinderView.this.b();
            ViewfinderView.this.invalidate();
        }

        @Override // com.journeyapps.barcodescanner.CameraPreview.f
        public void b() {
        }

        @Override // com.journeyapps.barcodescanner.CameraPreview.f
        public void c(Exception exc) {
        }

        @Override // com.journeyapps.barcodescanner.CameraPreview.f
        public void d() {
        }

        @Override // com.journeyapps.barcodescanner.CameraPreview.f
        public void e() {
        }
    }

    public ViewfinderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13015a = new Paint(1);
        Resources resources = getResources();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.zxing_finder);
        this.f13017c = typedArrayObtainStyledAttributes.getColor(R.styleable.zxing_finder_zxing_viewfinder_mask, resources.getColor(R.color.zxing_viewfinder_mask));
        this.d = typedArrayObtainStyledAttributes.getColor(R.styleable.zxing_finder_zxing_result_view, resources.getColor(R.color.zxing_result_view));
        this.e = typedArrayObtainStyledAttributes.getColor(R.styleable.zxing_finder_zxing_viewfinder_laser, resources.getColor(R.color.zxing_viewfinder_laser));
        this.f = typedArrayObtainStyledAttributes.getColor(R.styleable.zxing_finder_zxing_possible_result_points, resources.getColor(R.color.zxing_possible_result_points));
        this.g = typedArrayObtainStyledAttributes.getBoolean(R.styleable.zxing_finder_zxing_viewfinder_laser_visibility, true);
        typedArrayObtainStyledAttributes.recycle();
        this.h = 0;
        this.i = new ArrayList(20);
        this.j = new ArrayList(20);
    }

    public void a(q83 q83Var) {
        if (this.i.size() < 20) {
            this.i.add(q83Var);
        }
    }

    protected void b() {
        CameraPreview cameraPreview = this.k;
        if (cameraPreview == null) {
            return;
        }
        Rect framingRect = cameraPreview.getFramingRect();
        jm3 previewSize = this.k.getPreviewSize();
        if (framingRect == null || previewSize == null) {
            return;
        }
        this.l = framingRect;
        this.m = previewSize;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        jm3 jm3Var;
        b();
        Rect rect = this.l;
        if (rect == null || (jm3Var = this.m) == null) {
            return;
        }
        int width = canvas.getWidth();
        int height = canvas.getHeight();
        this.f13015a.setColor(this.f13016b != null ? this.d : this.f13017c);
        float f = width;
        canvas.drawRect(0.0f, 0.0f, f, rect.top, this.f13015a);
        canvas.drawRect(0.0f, rect.top, rect.left, rect.bottom + 1, this.f13015a);
        canvas.drawRect(rect.right + 1, rect.top, f, rect.bottom + 1, this.f13015a);
        canvas.drawRect(0.0f, rect.bottom + 1, f, height, this.f13015a);
        if (this.f13016b != null) {
            this.f13015a.setAlpha(160);
            canvas.drawBitmap(this.f13016b, (Rect) null, rect, this.f13015a);
            return;
        }
        if (this.g) {
            this.f13015a.setColor(this.e);
            Paint paint = this.f13015a;
            int[] iArr = n;
            paint.setAlpha(iArr[this.h]);
            this.h = (this.h + 1) % iArr.length;
            int iHeight = (rect.height() / 2) + rect.top;
            canvas.drawRect(rect.left + 2, iHeight - 1, rect.right - 1, iHeight + 2, this.f13015a);
        }
        float width2 = getWidth() / jm3Var.f23116a;
        float height2 = getHeight() / jm3Var.f23117b;
        if (!this.j.isEmpty()) {
            this.f13015a.setAlpha(80);
            this.f13015a.setColor(this.f);
            for (q83 q83Var : this.j) {
                canvas.drawCircle((int) (q83Var.c() * width2), (int) (q83Var.d() * height2), 3.0f, this.f13015a);
            }
            this.j.clear();
        }
        if (!this.i.isEmpty()) {
            this.f13015a.setAlpha(160);
            this.f13015a.setColor(this.f);
            for (q83 q83Var2 : this.i) {
                canvas.drawCircle((int) (q83Var2.c() * width2), (int) (q83Var2.d() * height2), 6.0f, this.f13015a);
            }
            List<q83> list = this.i;
            List<q83> list2 = this.j;
            this.i = list2;
            this.j = list;
            list2.clear();
        }
        postInvalidateDelayed(80L, rect.left - 6, rect.top - 6, rect.right + 6, rect.bottom + 6);
    }

    public void setCameraPreview(CameraPreview cameraPreview) {
        this.k = cameraPreview;
        cameraPreview.i(new a());
    }

    public void setLaserVisibility(boolean z) {
        this.g = z;
    }

    public void setMaskColor(int i) {
        this.f13017c = i;
    }
}
