package androidx.core.view;

import android.view.Menu;
import android.view.MenuItem;
import com.baidu.platform.comapi.map.MapController;
import defpackage.e31;
import defpackage.k34;
import defpackage.nh3;
import defpackage.os1;
import defpackage.pn1;
import defpackage.s31;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class MenuKt {

    /* JADX INFO: renamed from: androidx.core.view.MenuKt$iterator$1, reason: invalid class name */
    public static final class AnonymousClass1 implements Iterator<MenuItem>, os1 {
        final /* synthetic */ Menu $this_iterator;
        private int index;

        AnonymousClass1(Menu menu) {
            this.$this_iterator = menu;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.index < this.$this_iterator.size();
        }

        @Override // java.util.Iterator
        public void remove() {
            k34 k34Var;
            Menu menu = this.$this_iterator;
            int i = this.index - 1;
            this.index = i;
            MenuItem item = menu.getItem(i);
            if (item != null) {
                pn1.e(item, "getItem(index)");
                menu.removeItem(item.getItemId());
                k34Var = k34.f23233a;
            } else {
                k34Var = null;
            }
            if (k34Var == null) {
                throw new IndexOutOfBoundsException();
            }
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public MenuItem next() {
            Menu menu = this.$this_iterator;
            int i = this.index;
            this.index = i + 1;
            MenuItem item = menu.getItem(i);
            if (item != null) {
                return item;
            }
            throw new IndexOutOfBoundsException();
        }
    }

    public static final boolean contains(Menu menu, MenuItem menuItem) {
        pn1.f(menu, "<this>");
        pn1.f(menuItem, MapController.ITEM_LAYER_TAG);
        int size = menu.size();
        for (int i = 0; i < size; i++) {
            if (pn1.a(menu.getItem(i), menuItem)) {
                return true;
            }
        }
        return false;
    }

    public static final void forEach(Menu menu, e31<? super MenuItem, k34> e31Var) {
        pn1.f(menu, "<this>");
        pn1.f(e31Var, com.umeng.ccg.a.z);
        int size = menu.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = menu.getItem(i);
            pn1.e(item, "getItem(index)");
            e31Var.invoke(item);
        }
    }

    public static final void forEachIndexed(Menu menu, s31<? super Integer, ? super MenuItem, k34> s31Var) {
        pn1.f(menu, "<this>");
        pn1.f(s31Var, com.umeng.ccg.a.z);
        int size = menu.size();
        for (int i = 0; i < size; i++) {
            Integer numValueOf = Integer.valueOf(i);
            MenuItem item = menu.getItem(i);
            pn1.e(item, "getItem(index)");
            s31Var.invoke(numValueOf, item);
        }
    }

    public static final MenuItem get(Menu menu, int i) {
        pn1.f(menu, "<this>");
        MenuItem item = menu.getItem(i);
        pn1.e(item, "getItem(index)");
        return item;
    }

    public static final nh3<MenuItem> getChildren(final Menu menu) {
        pn1.f(menu, "<this>");
        return new nh3<MenuItem>() { // from class: androidx.core.view.MenuKt$children$1
            @Override // defpackage.nh3
            public Iterator<MenuItem> iterator() {
                return MenuKt.iterator(menu);
            }
        };
    }

    public static final int getSize(Menu menu) {
        pn1.f(menu, "<this>");
        return menu.size();
    }

    public static final boolean isEmpty(Menu menu) {
        pn1.f(menu, "<this>");
        return menu.size() == 0;
    }

    public static final boolean isNotEmpty(Menu menu) {
        pn1.f(menu, "<this>");
        return menu.size() != 0;
    }

    public static final Iterator<MenuItem> iterator(Menu menu) {
        pn1.f(menu, "<this>");
        return new AnonymousClass1(menu);
    }

    public static final void minusAssign(Menu menu, MenuItem menuItem) {
        pn1.f(menu, "<this>");
        pn1.f(menuItem, MapController.ITEM_LAYER_TAG);
        menu.removeItem(menuItem.getItemId());
    }

    public static final void removeItemAt(Menu menu, int i) {
        k34 k34Var;
        pn1.f(menu, "<this>");
        MenuItem item = menu.getItem(i);
        if (item != null) {
            menu.removeItem(item.getItemId());
            k34Var = k34.f23233a;
        } else {
            k34Var = null;
        }
        if (k34Var == null) {
            throw new IndexOutOfBoundsException();
        }
    }
}
