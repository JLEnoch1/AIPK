package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class n73 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a<?>> f24511a = new ArrayList();

    private static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<T> f24512a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final m73<T> f24513b;

        a(@NonNull Class<T> cls, @NonNull m73<T> m73Var) {
            this.f24512a = cls;
            this.f24513b = m73Var;
        }

        boolean a(@NonNull Class<?> cls) {
            return this.f24512a.isAssignableFrom(cls);
        }
    }

    public synchronized <Z> void a(@NonNull Class<Z> cls, @NonNull m73<Z> m73Var) {
        this.f24511a.add(new a<>(cls, m73Var));
    }

    @Nullable
    public synchronized <Z> m73<Z> b(@NonNull Class<Z> cls) {
        int size = this.f24511a.size();
        for (int i = 0; i < size; i++) {
            a<?> aVar = this.f24511a.get(i);
            if (aVar.a(cls)) {
                return (m73<Z>) aVar.f24513b;
            }
        }
        return null;
    }
}
