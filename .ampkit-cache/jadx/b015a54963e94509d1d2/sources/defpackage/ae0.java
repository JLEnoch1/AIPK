package defpackage;

import android.content.Context;
import androidx.annotation.NonNull;
import defpackage.o20;

/* JADX INFO: loaded from: classes2.dex */
final class ae0 implements o20 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final o20.a f1255b;

    ae0(@NonNull Context context, @NonNull o20.a aVar) {
        this.f1254a = context.getApplicationContext();
        this.f1255b = aVar;
    }

    private void a() {
        hm3.a(this.f1254a).d(this.f1255b);
    }

    private void b() {
        hm3.a(this.f1254a).e(this.f1255b);
    }

    @Override // defpackage.mu1
    public void onDestroy() {
    }

    @Override // defpackage.mu1
    public void onStart() {
        a();
    }

    @Override // defpackage.mu1
    public void onStop() {
        b();
    }
}
