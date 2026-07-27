package defpackage;

import defpackage.cv0;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface ie2<FETCH_STATE extends cv0> {

    public interface a {
        void a();

        void b(InputStream inputStream, int i) throws IOException;

        void onFailure(Throwable th);
    }

    FETCH_STATE a(w20<io0> w20Var, c13 c13Var);

    boolean b(FETCH_STATE fetch_state);

    @Nullable
    Map<String, String> c(FETCH_STATE fetch_state, int i);

    void d(FETCH_STATE fetch_state, a aVar);

    void e(FETCH_STATE fetch_state, int i);
}
