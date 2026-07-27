package i;

import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import l.g;

/* JADX INFO: loaded from: classes.dex */
abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f11019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g f11020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g f11021c;

    b(Context context) {
        this.f11019a = context;
    }

    final MenuItem c(MenuItem menuItem) {
        if (!(menuItem instanceof y.b)) {
            return menuItem;
        }
        y.b bVar = (y.b) menuItem;
        if (this.f11020b == null) {
            this.f11020b = new g();
        }
        MenuItem menuItem2 = (MenuItem) this.f11020b.get(menuItem);
        if (menuItem2 != null) {
            return menuItem2;
        }
        c cVar = new c(this.f11019a, bVar);
        this.f11020b.put(bVar, cVar);
        return cVar;
    }

    final SubMenu d(SubMenu subMenu) {
        return subMenu;
    }

    final void e() {
        g gVar = this.f11020b;
        if (gVar != null) {
            gVar.clear();
        }
        g gVar2 = this.f11021c;
        if (gVar2 != null) {
            gVar2.clear();
        }
    }

    final void f(int i6) {
        if (this.f11020b == null) {
            return;
        }
        int i7 = 0;
        while (i7 < this.f11020b.size()) {
            if (((y.b) this.f11020b.i(i7)).getGroupId() == i6) {
                this.f11020b.k(i7);
                i7--;
            }
            i7++;
        }
    }

    final void g(int i6) {
        if (this.f11020b == null) {
            return;
        }
        for (int i7 = 0; i7 < this.f11020b.size(); i7++) {
            if (((y.b) this.f11020b.i(i7)).getItemId() == i6) {
                this.f11020b.k(i7);
                return;
            }
        }
    }
}
