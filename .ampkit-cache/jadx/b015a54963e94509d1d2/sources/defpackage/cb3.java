package defpackage;

import android.database.sqlite.SQLiteDatabase;
import defpackage.db3;

/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class cb3 implements db3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final db3 f2455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k04 f2456b;

    private cb3(db3 db3Var, k04 k04Var) {
        this.f2455a = db3Var;
        this.f2456b = k04Var;
    }

    public static db3.b a(db3 db3Var, k04 k04Var) {
        return new cb3(db3Var, k04Var);
    }

    @Override // db3.b
    public Object apply(Object obj) {
        return db3.T(this.f2455a, this.f2456b, (SQLiteDatabase) obj);
    }
}
