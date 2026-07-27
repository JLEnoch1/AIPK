package cn.sharesdk.sina.weibo.sdk;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Handler;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public class LoadingBar extends TextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f2969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Paint f2971c;
    private Handler d;
    private Runnable e;

    public LoadingBar(Context context) {
        super(context);
        this.e = new Runnable() { // from class: cn.sharesdk.sina.weibo.sdk.LoadingBar.1
            @Override // java.lang.Runnable
            public void run() {
                LoadingBar.this.f2969a++;
                LoadingBar loadingBar = LoadingBar.this;
                loadingBar.a(loadingBar.f2969a);
            }
        };
        a(context);
    }

    private Rect b() {
        int left = getLeft();
        int top = getTop();
        return new Rect(0, 0, (getLeft() + (((getRight() - getLeft()) * this.f2969a) / 100)) - left, getBottom() - top);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.f2971c.setColor(this.f2970b);
        canvas.drawRect(b(), this.f2971c);
    }

    private void a(Context context) {
        this.d = new Handler();
        this.f2971c = new Paint();
        a();
    }

    public LoadingBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public LoadingBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a(context);
    }

    public void a() {
        this.f2970b = -11693826;
    }

    public void a(int i) {
        if (i < 7) {
            this.d.postDelayed(this.e, 70L);
        } else {
            this.d.removeCallbacks(this.e);
            this.f2969a = i;
        }
        invalidate();
    }
}
