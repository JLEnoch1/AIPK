package defpackage;

import androidx.annotation.WorkerThread;

/* JADX INFO: loaded from: classes3.dex */
@WorkerThread
public interface tr3 {

    public interface a<T> {
        T execute();
    }

    <T> T b(a<T> aVar);
}
