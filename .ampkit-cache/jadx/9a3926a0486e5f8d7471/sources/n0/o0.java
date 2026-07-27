package n0;

import android.view.View;
import android.view.WindowId;

/* JADX INFO: loaded from: classes.dex */
class o0 implements p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WindowId f12378a;

    o0(View view) {
        this.f12378a = view.getWindowId();
    }

    public boolean equals(Object obj) {
        return (obj instanceof o0) && ((o0) obj).f12378a.equals(this.f12378a);
    }

    public int hashCode() {
        return this.f12378a.hashCode();
    }
}
