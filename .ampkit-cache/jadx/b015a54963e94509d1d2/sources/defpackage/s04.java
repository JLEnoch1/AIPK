package defpackage;

import android.content.Context;
import java.io.Closeable;
import java.io.IOException;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes3.dex */
@Singleton
abstract class s04 implements Closeable {

    interface a {
        a a(Context context);

        s04 build();
    }

    s04() {
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        h().close();
    }

    abstract zp0 h();

    abstract r04 q();
}
