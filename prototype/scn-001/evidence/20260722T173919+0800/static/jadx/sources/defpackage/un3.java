package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class un3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<Object> f26850a;

    public un3(int i) {
        this.f26850a = new ArrayList<>(i);
    }

    public void a(Object obj) {
        this.f26850a.add(obj);
    }

    public void b(Object obj) {
        if (obj == null) {
            return;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr.length > 0) {
                ArrayList<Object> arrayList = this.f26850a;
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(this.f26850a, objArr);
                return;
            }
            return;
        }
        if (obj instanceof Collection) {
            this.f26850a.addAll((Collection) obj);
            return;
        }
        if (obj instanceof Iterable) {
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                this.f26850a.add(it.next());
            }
            return;
        }
        if (obj instanceof Iterator) {
            Iterator it2 = (Iterator) obj;
            while (it2.hasNext()) {
                this.f26850a.add(it2.next());
            }
        } else {
            throw new UnsupportedOperationException("Don't know how to spread " + obj.getClass());
        }
    }

    public int c() {
        return this.f26850a.size();
    }

    public Object[] d(Object[] objArr) {
        return this.f26850a.toArray(objArr);
    }
}
