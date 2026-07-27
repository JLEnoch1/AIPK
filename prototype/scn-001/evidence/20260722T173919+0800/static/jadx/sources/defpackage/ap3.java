package defpackage;

import android.database.sqlite.SQLiteStatement;

/* JADX INFO: loaded from: classes4.dex */
public class ap3 implements p80 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SQLiteStatement f1885a;

    public ap3(SQLiteStatement sQLiteStatement) {
        this.f1885a = sQLiteStatement;
    }

    @Override // defpackage.p80
    public void a(int i, double d) {
        this.f1885a.bindDouble(i, d);
    }

    @Override // defpackage.p80
    public Object b() {
        return this.f1885a;
    }

    @Override // defpackage.p80
    public long c() {
        return this.f1885a.executeInsert();
    }

    @Override // defpackage.p80
    public void close() {
        this.f1885a.close();
    }

    @Override // defpackage.p80
    public long d() {
        return this.f1885a.simpleQueryForLong();
    }

    @Override // defpackage.p80
    public void e(int i, String str) {
        this.f1885a.bindString(i, str);
    }

    @Override // defpackage.p80
    public void execute() {
        this.f1885a.execute();
    }

    @Override // defpackage.p80
    public void f(int i, long j) {
        this.f1885a.bindLong(i, j);
    }

    @Override // defpackage.p80
    public void g() {
        this.f1885a.clearBindings();
    }
}
