package c;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.ImageView;
import defpackage.w65;

/* JADX INFO: loaded from: classes.dex */
public class b extends ImageView implements w65 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f2339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2341c;
    public Runnable d;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b bVar = b.this;
            float f = bVar.f2339a + 30.0f;
            bVar.f2339a = f;
            if (f >= 360.0f) {
                f -= 360.0f;
            }
            bVar.f2339a = f;
            bVar.invalidate();
            b bVar2 = b.this;
            if (bVar2.f2341c) {
                bVar2.postDelayed(this, bVar2.f2340b);
            }
        }
    }

    public b(Context context) {
        super(context);
        b(context);
    }

    @Override // defpackage.w65
    public void a(float f) {
        this.f2340b = (int) (83.0f / f);
    }

    public final void b(Context context) {
        setImageResource(context.getResources().getIdentifier("htjc_progresshud_spinner", "drawable", context.getPackageName()));
        this.f2340b = 83;
        this.d = new a();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f2341c = true;
        post(this.d);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        this.f2341c = false;
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        canvas.rotate(this.f2339a, getWidth() / 2, getHeight() / 2);
        super.onDraw(canvas);
    }
}
