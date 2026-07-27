package defpackage;

import android.content.Context;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
class q50 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f25451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ox f25452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ox f25453c;

    @Inject
    q50(Context context, ox oxVar, ox oxVar2) {
        this.f25451a = context;
        this.f25452b = oxVar;
        this.f25453c = oxVar2;
    }

    p50 a(String str) {
        return p50.a(this.f25451a, this.f25452b, this.f25453c, str);
    }
}
