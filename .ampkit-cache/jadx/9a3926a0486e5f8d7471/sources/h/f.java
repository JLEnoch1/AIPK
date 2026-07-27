package h;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import h.b;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class f extends ActionMode {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f10748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b f10749b;

    public static class a implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ActionMode.Callback f10750a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Context f10751b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ArrayList f10752c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final l.g f10753d = new l.g();

        public a(Context context, ActionMode.Callback callback) {
            this.f10751b = context;
            this.f10750a = callback;
        }

        private Menu f(Menu menu) {
            Menu menu2 = (Menu) this.f10753d.get(menu);
            if (menu2 != null) {
                return menu2;
            }
            i.d dVar = new i.d(this.f10751b, (y.a) menu);
            this.f10753d.put(menu, dVar);
            return dVar;
        }

        @Override // h.b.a
        public boolean a(b bVar, MenuItem menuItem) {
            return this.f10750a.onActionItemClicked(e(bVar), new i.c(this.f10751b, (y.b) menuItem));
        }

        @Override // h.b.a
        public boolean b(b bVar, Menu menu) {
            return this.f10750a.onCreateActionMode(e(bVar), f(menu));
        }

        @Override // h.b.a
        public boolean c(b bVar, Menu menu) {
            return this.f10750a.onPrepareActionMode(e(bVar), f(menu));
        }

        @Override // h.b.a
        public void d(b bVar) {
            this.f10750a.onDestroyActionMode(e(bVar));
        }

        public ActionMode e(b bVar) {
            int size = this.f10752c.size();
            for (int i6 = 0; i6 < size; i6++) {
                f fVar = (f) this.f10752c.get(i6);
                if (fVar != null && fVar.f10749b == bVar) {
                    return fVar;
                }
            }
            f fVar2 = new f(this.f10751b, bVar);
            this.f10752c.add(fVar2);
            return fVar2;
        }
    }

    public f(Context context, b bVar) {
        this.f10748a = context;
        this.f10749b = bVar;
    }

    @Override // android.view.ActionMode
    public void finish() {
        this.f10749b.c();
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        return this.f10749b.d();
    }

    @Override // android.view.ActionMode
    public Menu getMenu() {
        return new i.d(this.f10748a, (y.a) this.f10749b.e());
    }

    @Override // android.view.ActionMode
    public MenuInflater getMenuInflater() {
        return this.f10749b.f();
    }

    @Override // android.view.ActionMode
    public CharSequence getSubtitle() {
        return this.f10749b.g();
    }

    @Override // android.view.ActionMode
    public Object getTag() {
        return this.f10749b.h();
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        return this.f10749b.i();
    }

    @Override // android.view.ActionMode
    public boolean getTitleOptionalHint() {
        return this.f10749b.j();
    }

    @Override // android.view.ActionMode
    public void invalidate() {
        this.f10749b.k();
    }

    @Override // android.view.ActionMode
    public boolean isTitleOptional() {
        return this.f10749b.l();
    }

    @Override // android.view.ActionMode
    public void setCustomView(View view) {
        this.f10749b.m(view);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(int i6) {
        this.f10749b.n(i6);
    }

    @Override // android.view.ActionMode
    public void setTag(Object obj) {
        this.f10749b.p(obj);
    }

    @Override // android.view.ActionMode
    public void setTitle(int i6) {
        this.f10749b.q(i6);
    }

    @Override // android.view.ActionMode
    public void setTitleOptionalHint(boolean z5) {
        this.f10749b.s(z5);
    }

    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        this.f10749b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        this.f10749b.r(charSequence);
    }
}
