package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes3.dex */
abstract class vq0 {
    @Singleton
    static Executor a() {
        return new hb3(Executors.newSingleThreadExecutor());
    }
}
