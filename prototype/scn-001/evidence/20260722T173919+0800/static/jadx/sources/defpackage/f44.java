package defpackage;

import com.google.android.datatransport.runtime.backends.BackendResponse;
import defpackage.tr3;

/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class f44 implements tr3.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i44 f20696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BackendResponse f20697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Iterable f20698c;
    private final k04 d;
    private final int e;

    private f44(i44 i44Var, BackendResponse backendResponse, Iterable iterable, k04 k04Var, int i) {
        this.f20696a = i44Var;
        this.f20697b = backendResponse;
        this.f20698c = iterable;
        this.d = k04Var;
        this.e = i;
    }

    public static tr3.a a(i44 i44Var, BackendResponse backendResponse, Iterable iterable, k04 k04Var, int i) {
        return new f44(i44Var, backendResponse, iterable, k04Var, i);
    }

    @Override // tr3.a
    public Object execute() {
        return i44.c(this.f20696a, this.f20697b, this.f20698c, this.d, this.e);
    }
}
