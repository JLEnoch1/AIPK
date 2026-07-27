package a;

import android.content.Context;
import android.graphics.Paint;
import android.view.SurfaceHolder;
import android.view.SurfaceView;

/* JADX INFO: loaded from: classes.dex */
public class a extends SurfaceView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SurfaceHolder f1136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Paint f1137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Paint f1138c;
    public float d;
    public float e;

    public a(Context context) {
        super(context);
        this.e = 1.0f;
        a(context);
    }

    public final void a(Context context) {
        SurfaceHolder holder = getHolder();
        this.f1136a = holder;
        holder.setFormat(-2);
        setZOrderOnTop(true);
        Paint paint = new Paint(1);
        this.f1137b = paint;
        paint.setColor(-16711936);
        Paint paint2 = new Paint();
        this.f1138c = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f1138c.setColor(-16711936);
        this.d = context.getResources().getDisplayMetrics().density;
    }

    public void setScale(float f) {
        this.e = f;
    }
}
