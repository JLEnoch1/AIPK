package defpackage;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: loaded from: classes4.dex */
public class zo3 implements m80 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SQLiteDatabase f28749a;

    public zo3(SQLiteDatabase sQLiteDatabase) {
        this.f28749a = sQLiteDatabase;
    }

    @Override // defpackage.m80
    public void a() {
        this.f28749a.beginTransaction();
    }

    @Override // defpackage.m80
    public Object b() {
        return this.f28749a;
    }

    @Override // defpackage.m80
    public void c() {
        this.f28749a.setTransactionSuccessful();
    }

    @Override // defpackage.m80
    public boolean d() {
        return this.f28749a.isDbLockedByCurrentThread();
    }

    @Override // defpackage.m80
    public void e() {
        this.f28749a.endTransaction();
    }

    @Override // defpackage.m80
    public void execSQL(String str) throws SQLException {
        this.f28749a.execSQL(str);
    }

    @Override // defpackage.m80
    public p80 f(String str) {
        return new ap3(this.f28749a.compileStatement(str));
    }

    @Override // defpackage.m80
    public Cursor g(String str, String[] strArr) {
        return this.f28749a.rawQuery(str, strArr);
    }
}
