package defpackage;

import android.database.Cursor;
import android.database.SQLException;
import net.sqlcipher.database.SQLiteDatabase;

/* JADX INFO: loaded from: classes4.dex */
public class ro0 implements m80 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SQLiteDatabase f25965a;

    public ro0(SQLiteDatabase sQLiteDatabase) {
        this.f25965a = sQLiteDatabase;
    }

    @Override // defpackage.m80
    public void a() {
        this.f25965a.beginTransaction();
    }

    @Override // defpackage.m80
    public Object b() {
        return this.f25965a;
    }

    @Override // defpackage.m80
    public void c() {
        this.f25965a.setTransactionSuccessful();
    }

    @Override // defpackage.m80
    public boolean d() {
        return this.f25965a.isDbLockedByCurrentThread();
    }

    @Override // defpackage.m80
    public void e() {
        this.f25965a.endTransaction();
    }

    @Override // defpackage.m80
    public void execSQL(String str) throws SQLException {
        this.f25965a.execSQL(str);
    }

    @Override // defpackage.m80
    public p80 f(String str) {
        return new so0(this.f25965a.compileStatement(str));
    }

    @Override // defpackage.m80
    public Cursor g(String str, String[] strArr) {
        return this.f25965a.rawQuery(str, strArr);
    }
}
