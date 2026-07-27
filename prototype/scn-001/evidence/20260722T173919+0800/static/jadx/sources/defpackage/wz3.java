package defpackage;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class wz3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a<?, ?>> f27597a = new ArrayList();

    private static final class a<Z, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Class<Z> f27598a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class<R> f27599b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final q73<Z, R> f27600c;

        a(@NonNull Class<Z> cls, @NonNull Class<R> cls2, @NonNull q73<Z, R> q73Var) {
            this.f27598a = cls;
            this.f27599b = cls2;
            this.f27600c = q73Var;
        }

        public boolean a(@NonNull Class<?> cls, @NonNull Class<?> cls2) {
            return this.f27598a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f27599b);
        }
    }

    @NonNull
    public synchronized <Z, R> q73<Z, R> a(@NonNull Class<Z> cls, @NonNull Class<R> cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return o34.b();
        }
        for (a<?, ?> aVar : this.f27597a) {
            if (aVar.a(cls, cls2)) {
                return (q73<Z, R>) aVar.f27600c;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    @NonNull
    public synchronized <Z, R> List<Class<R>> b(@NonNull Class<Z> cls, @NonNull Class<R> cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (a<?, ?> aVar : this.f27597a) {
            if (aVar.a(cls, cls2) && !arrayList.contains(aVar.f27599b)) {
                arrayList.add(aVar.f27599b);
            }
        }
        return arrayList;
    }

    public synchronized <Z, R> void c(@NonNull Class<Z> cls, @NonNull Class<R> cls2, @NonNull q73<Z, R> q73Var) {
        this.f27597a.add(new a<>(cls, cls2, q73Var));
    }
}
