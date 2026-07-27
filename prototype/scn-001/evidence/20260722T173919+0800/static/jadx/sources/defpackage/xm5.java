package defpackage;

import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.b;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: loaded from: classes3.dex */
public final class xm5 extends pm5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotOnlyInitialized
    private final b f27816c;

    public xm5(b bVar) {
        super("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
        this.f27816c = bVar;
    }

    @Override // com.google.android.gms.common.api.c
    public final <A extends a.b, R extends f83, T extends com.google.android.gms.common.api.internal.b<R, A>> T a(@NonNull T t) {
        return (T) this.f27816c.i(t);
    }

    @Override // com.google.android.gms.common.api.c
    public final Looper b() {
        return this.f27816c.q();
    }

    @Override // com.google.android.gms.common.api.c
    public final Context getContext() {
        return this.f27816c.o();
    }
}
