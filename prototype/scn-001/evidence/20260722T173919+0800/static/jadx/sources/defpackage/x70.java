package defpackage;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public interface x70 extends t70 {

    public interface a {
        x70 a();
    }

    long a(com.google.android.exoplayer2.upstream.a aVar) throws IOException;

    void close() throws IOException;

    Map<String, List<String>> d();

    void g(xz3 xz3Var);

    @Nullable
    Uri getUri();
}
