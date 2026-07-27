package g4;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class e implements View.OnClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static long f10706c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f10707b = 0;

    protected abstract void a(View view);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f10707b <= 600 || jCurrentTimeMillis - f10706c <= 400) {
            return;
        }
        this.f10707b = jCurrentTimeMillis;
        f10706c = jCurrentTimeMillis;
        a(view);
    }
}
