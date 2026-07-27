package defpackage;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class t23 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static t23 f26369b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<WeakReference<c82>> f26370a;

    public static t23 a() {
        if (f26369b == null) {
            synchronized (t23.class) {
                if (f26369b == null) {
                    f26369b = new t23();
                }
            }
        }
        return f26369b;
    }

    public synchronized List<c82> b() {
        ArrayList arrayList;
        if (this.f26370a != null) {
            arrayList = new ArrayList();
            Iterator<WeakReference<c82>> it = this.f26370a.iterator();
            while (it.hasNext()) {
                c82 c82Var = it.next().get();
                if (c82Var == null) {
                    it.remove();
                } else {
                    arrayList.add(c82Var);
                }
            }
        } else {
            arrayList = null;
        }
        return arrayList;
    }

    public void c(Context context, k20 k20Var) {
        if (this.f26370a == null) {
            this.f26370a = new ArrayList();
        }
        try {
            s5 s5Var = new s5();
            s5Var.b(context);
            s5Var.a(k20Var);
        } catch (Exception unused) {
        }
    }

    public synchronized void d(c82 c82Var) {
        List<WeakReference<c82>> list = this.f26370a;
        if (list != null && c82Var != null) {
            Iterator<WeakReference<c82>> it = list.iterator();
            while (it.hasNext()) {
                c82 c82Var2 = it.next().get();
                if (c82Var2 == null) {
                    it.remove();
                } else if (c82Var2 == c82Var) {
                    return;
                }
            }
            this.f26370a.add(new WeakReference<>(c82Var));
        }
    }

    public synchronized void e(c82 c82Var) {
        List<WeakReference<c82>> list = this.f26370a;
        if (list != null && c82Var != null) {
            Iterator<WeakReference<c82>> it = list.iterator();
            while (it.hasNext()) {
                c82 c82Var2 = it.next().get();
                if (c82Var2 == null) {
                    it.remove();
                } else if (c82Var2 == c82Var) {
                    it.remove();
                }
            }
        }
    }
}
