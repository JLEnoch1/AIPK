package defpackage;

import net.sqlcipher.database.SQLiteStatement;

/* JADX INFO: loaded from: classes4.dex */
public class so0 implements p80 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SQLiteStatement f26279a;

    public so0(SQLiteStatement sQLiteStatement) {
        this.f26279a = sQLiteStatement;
    }

    @Override // defpackage.p80
    public void a(int i, double d) {
        this.f26279a.bindDouble(i, d);
    }

    @Override // defpackage.p80
    public Object b() {
        return this.f26279a;
    }

    @Override // defpackage.p80
    public long c() {
        return this.f26279a.executeInsert();
    }

    @Override // defpackage.p80
    public void close() {
        this.f26279a.close();
    }

    @Override // defpackage.p80
    public long d() {
        return this.f26279a.simpleQueryForLong();
    }

    @Override // defpackage.p80
    public void e(int i, String str) {
        this.f26279a.bindString(i, str);
    }

    @Override // defpackage.p80
    public void execute() {
        this.f26279a.execute();
    }

    @Override // defpackage.p80
    public void f(int i, long j) {
        this.f26279a.bindLong(i, j);
    }

    @Override // defpackage.p80
    public void g() {
        this.f26279a.clearBindings();
    }
}
