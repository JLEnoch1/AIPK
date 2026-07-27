package defpackage;

import defpackage.db3;

/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class ua3 implements db3.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final vc3 f26742a;

    private ua3(vc3 vc3Var) {
        this.f26742a = vc3Var;
    }

    public static db3.d b(vc3 vc3Var) {
        return new ua3(vc3Var);
    }

    @Override // db3.d
    public Object a() {
        return this.f26742a.getWritableDatabase();
    }
}
