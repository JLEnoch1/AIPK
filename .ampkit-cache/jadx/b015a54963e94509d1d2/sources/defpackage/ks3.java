package defpackage;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class ks3 implements mu1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<is3<?>> f23709a = Collections.newSetFromMap(new WeakHashMap());

    public void a() {
        this.f23709a.clear();
    }

    @NonNull
    public List<is3<?>> b() {
        return o54.j(this.f23709a);
    }

    public void c(@NonNull is3<?> is3Var) {
        this.f23709a.add(is3Var);
    }

    public void d(@NonNull is3<?> is3Var) {
        this.f23709a.remove(is3Var);
    }

    @Override // defpackage.mu1
    public void onDestroy() {
        Iterator it = o54.j(this.f23709a).iterator();
        while (it.hasNext()) {
            ((is3) it.next()).onDestroy();
        }
    }

    @Override // defpackage.mu1
    public void onStart() {
        Iterator it = o54.j(this.f23709a).iterator();
        while (it.hasNext()) {
            ((is3) it.next()).onStart();
        }
    }

    @Override // defpackage.mu1
    public void onStop() {
        Iterator it = o54.j(this.f23709a).iterator();
        while (it.hasNext()) {
            ((is3) it.next()).onStop();
        }
    }
}
