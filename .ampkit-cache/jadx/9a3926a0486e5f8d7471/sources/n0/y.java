package n0;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* JADX INFO: loaded from: classes.dex */
class y implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewOverlay f12394a;

    y(View view) {
        this.f12394a = view.getOverlay();
    }

    @Override // n0.z
    public void b(Drawable drawable) {
        this.f12394a.add(drawable);
    }

    @Override // n0.z
    public void d(Drawable drawable) {
        this.f12394a.remove(drawable);
    }
}
