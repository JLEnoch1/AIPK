package e0;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f9531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f9532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC0156b f9533c;

    public interface a {
    }

    /* JADX INFO: renamed from: e0.b$b, reason: collision with other inner class name */
    public interface InterfaceC0156b {
        void onActionProviderVisibilityChanged(boolean z5);
    }

    public b(Context context) {
        this.f9531a = context;
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract View c(MenuItem menuItem);

    public abstract boolean d();

    public abstract void e(SubMenu subMenu);

    public abstract boolean f();

    public void g() {
        this.f9533c = null;
        this.f9532b = null;
    }

    public void h(a aVar) {
        this.f9532b = aVar;
    }

    public abstract void i(InterfaceC0156b interfaceC0156b);
}
