package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public interface mi0 {

    public interface a {
        @Nullable
        mi0 build();
    }

    public interface b {
        boolean a(@NonNull File file);
    }

    @Nullable
    File a(ct1 ct1Var);

    void b(ct1 ct1Var, b bVar);

    void clear();

    void delete(ct1 ct1Var);
}
