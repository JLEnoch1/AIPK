package l1;

import android.content.Context;
import android.view.View;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes5.dex */
public class a extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a.a f23779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f23780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f23781c;
    public RelativeLayout.LayoutParams d;
    public RelativeLayout.LayoutParams e;

    public a(Context context, View view, boolean z) {
        super(context);
        this.f23780b = view.getWidth();
        this.f23781c = view.getHeight();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(0, 0);
        this.d = layoutParams;
        layoutParams.addRule(13);
        addView(view, this.d);
        this.f23779a = new a.a(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(0, 0);
        this.e = layoutParams2;
        layoutParams2.addRule(13);
        addView(this.f23779a, this.e);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        if (size * size2 == 0) {
            return;
        }
        float f = size * 1.0f;
        float f2 = size2 * 1.0f;
        float fMin = Math.min(f / this.f23780b, f2 / this.f23781c);
        RelativeLayout.LayoutParams layoutParams = this.d;
        float f3 = this.f23780b;
        layoutParams.width = (int) (f3 * fMin);
        float f4 = this.f23781c;
        layoutParams.height = (int) (fMin * f4);
        float fMin2 = Math.min(f / f3, f2 / f4);
        RelativeLayout.LayoutParams layoutParams2 = this.e;
        layoutParams2.width = (int) (this.f23780b * fMin2);
        layoutParams2.height = (int) (this.f23781c * fMin2);
        this.f23779a.setScale(fMin2);
    }
}
