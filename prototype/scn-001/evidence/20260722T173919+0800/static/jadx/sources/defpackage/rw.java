package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.v0;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface rw {

    public interface a {
        @Nullable
        rw a(int i, v0 v0Var, boolean z, List<v0> list, @Nullable cz3 cz3Var, qx2 qx2Var);
    }

    public interface b {
        cz3 f(int i, int i2);
    }

    boolean a(os0 os0Var) throws IOException;

    void b(@Nullable b bVar, long j, long j2);

    @Nullable
    tw c();

    @Nullable
    v0[] d();

    void release();
}
