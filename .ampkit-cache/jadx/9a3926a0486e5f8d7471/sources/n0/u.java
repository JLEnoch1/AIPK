package n0;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;

/* JADX INFO: loaded from: classes.dex */
class u implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ViewGroupOverlay f12392a;

    u(ViewGroup viewGroup) {
        this.f12392a = viewGroup.getOverlay();
    }

    @Override // n0.v
    public void a(View view) {
        this.f12392a.add(view);
    }

    @Override // n0.z
    public void b(Drawable drawable) {
        this.f12392a.add(drawable);
    }

    @Override // n0.v
    public void c(View view) {
        this.f12392a.remove(view);
    }

    @Override // n0.z
    public void d(Drawable drawable) {
        this.f12392a.remove(drawable);
    }
}
