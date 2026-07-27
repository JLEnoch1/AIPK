package defpackage;

import android.database.sqlite.SQLiteDatabase;
import defpackage.db3;

/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class ya3 implements db3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final db3 f28346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k04 f28347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final pp0 f28348c;

    private ya3(db3 db3Var, k04 k04Var, pp0 pp0Var) {
        this.f28346a = db3Var;
        this.f28347b = k04Var;
        this.f28348c = pp0Var;
    }

    public static db3.b a(db3 db3Var, k04 k04Var, pp0 pp0Var) {
        return new ya3(db3Var, k04Var, pp0Var);
    }

    @Override // db3.b
    public Object apply(Object obj) {
        return db3.o0(this.f28346a, this.f28347b, this.f28348c, (SQLiteDatabase) obj);
    }
}
