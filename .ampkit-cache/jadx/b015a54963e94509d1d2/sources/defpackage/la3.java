package defpackage;

import android.database.sqlite.SQLiteDatabase;
import defpackage.db3;

/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class la3 implements db3.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f23861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k04 f23862b;

    private la3(long j, k04 k04Var) {
        this.f23861a = j;
        this.f23862b = k04Var;
    }

    public static db3.b a(long j, k04 k04Var) {
        return new la3(j, k04Var);
    }

    @Override // db3.b
    public Object apply(Object obj) {
        return db3.v0(this.f23861a, this.f23862b, (SQLiteDatabase) obj);
    }
}
