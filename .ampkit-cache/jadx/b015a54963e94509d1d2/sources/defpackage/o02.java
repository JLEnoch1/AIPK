package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.google.mlkit.common.MlKitException;
import defpackage.p02;

/* JADX INFO: loaded from: classes4.dex */
public abstract class o02<T, S extends p02> extends sb2 {
    @NonNull
    @WorkerThread
    public abstract T i(@NonNull S s) throws MlKitException;
}
