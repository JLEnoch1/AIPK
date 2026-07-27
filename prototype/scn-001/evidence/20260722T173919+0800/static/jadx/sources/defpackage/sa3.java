package defpackage;

import android.database.sqlite.SQLiteDatabase;
import defpackage.db3;

/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class sa3 implements db3.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SQLiteDatabase f26122a;

    private sa3(SQLiteDatabase sQLiteDatabase) {
        this.f26122a = sQLiteDatabase;
    }

    public static db3.d b(SQLiteDatabase sQLiteDatabase) {
        return new sa3(sQLiteDatabase);
    }

    @Override // db3.d
    public Object a() {
        return db3.I(this.f26122a);
    }
}
