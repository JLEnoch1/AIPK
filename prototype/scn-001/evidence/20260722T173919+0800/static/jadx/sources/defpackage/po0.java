package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class po0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a<?>> f25292a = new ArrayList();

    private static final class a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<T> f25293a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final no0<T> f25294b;

        a(@NonNull Class<T> cls, @NonNull no0<T> no0Var) {
            this.f25293a = cls;
            this.f25294b = no0Var;
        }

        boolean a(@NonNull Class<?> cls) {
            return this.f25293a.isAssignableFrom(cls);
        }
    }

    public synchronized <T> void a(@NonNull Class<T> cls, @NonNull no0<T> no0Var) {
        this.f25292a.add(new a<>(cls, no0Var));
    }

    @Nullable
    public synchronized <T> no0<T> b(@NonNull Class<T> cls) {
        for (a<?> aVar : this.f25292a) {
            if (aVar.a(cls)) {
                return (no0<T>) aVar.f25294b;
            }
        }
        return null;
    }
}
