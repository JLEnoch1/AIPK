package h;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.widget.ActionBarContextView;
import h.b;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class e extends b implements e.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f10741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ActionBarContextView f10742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b.a f10743f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private WeakReference f10744g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f10745h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f10746i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private androidx.appcompat.view.menu.e f10747j;

    public e(Context context, ActionBarContextView actionBarContextView, b.a aVar, boolean z5) {
        this.f10741d = context;
        this.f10742e = actionBarContextView;
        this.f10743f = aVar;
        androidx.appcompat.view.menu.e eVarS = new androidx.appcompat.view.menu.e(actionBarContextView.getContext()).S(1);
        this.f10747j = eVarS;
        eVarS.R(this);
        this.f10746i = z5;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        return this.f10743f.a(this, menuItem);
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void b(androidx.appcompat.view.menu.e eVar) {
        k();
        this.f10742e.l();
    }

    @Override // h.b
    public void c() {
        if (this.f10745h) {
            return;
        }
        this.f10745h = true;
        this.f10742e.sendAccessibilityEvent(32);
        this.f10743f.d(this);
    }

    @Override // h.b
    public View d() {
        WeakReference weakReference = this.f10744g;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // h.b
    public Menu e() {
        return this.f10747j;
    }

    @Override // h.b
    public MenuInflater f() {
        return new g(this.f10742e.getContext());
    }

    @Override // h.b
    public CharSequence g() {
        return this.f10742e.getSubtitle();
    }

    @Override // h.b
    public CharSequence i() {
        return this.f10742e.getTitle();
    }

    @Override // h.b
    public void k() {
        this.f10743f.c(this, this.f10747j);
    }

    @Override // h.b
    public boolean l() {
        return this.f10742e.j();
    }

    @Override // h.b
    public void m(View view) {
        this.f10742e.setCustomView(view);
        this.f10744g = view != null ? new WeakReference(view) : null;
    }

    @Override // h.b
    public void n(int i6) {
        o(this.f10741d.getString(i6));
    }

    @Override // h.b
    public void o(CharSequence charSequence) {
        this.f10742e.setSubtitle(charSequence);
    }

    @Override // h.b
    public void q(int i6) {
        r(this.f10741d.getString(i6));
    }

    @Override // h.b
    public void r(CharSequence charSequence) {
        this.f10742e.setTitle(charSequence);
    }

    @Override // h.b
    public void s(boolean z5) {
        super.s(z5);
        this.f10742e.setTitleOptional(z5);
    }
}
