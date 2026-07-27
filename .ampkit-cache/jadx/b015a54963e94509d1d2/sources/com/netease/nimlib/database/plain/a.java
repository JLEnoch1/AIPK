package com.netease.nimlib.database.plain;

import android.database.sqlite.SQLiteDatabase;
import com.netease.nimlib.database.a.d;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0546a[] f15055a;

    public a(d[] dVarArr) {
        this.f15055a = new C0546a[dVarArr.length];
        for (int i = 0; i < dVarArr.length; i++) {
            this.f15055a[i] = new C0546a(dVarArr[i]);
        }
    }

    public void a(SQLiteDatabase sQLiteDatabase, int i) {
        for (C0546a c0546a : this.f15055a) {
            c0546a.a(sQLiteDatabase, i);
        }
    }

    /* JADX INFO: renamed from: com.netease.nimlib.database.plain.a$a, reason: collision with other inner class name */
    public static final class C0546a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f15056a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<d.a> f15057b;

        public C0546a(d dVar) {
            this.f15056a = dVar;
            this.f15057b = dVar.c();
        }

        private void b(SQLiteDatabase sQLiteDatabase, int i) {
            d.a aVar = this.f15057b.get(i);
            com.netease.nimlib.log.c.b.a.c("db", "create: table " + this + " target " + aVar);
            a(sQLiteDatabase, aVar.a());
        }

        void a(SQLiteDatabase sQLiteDatabase, int i) {
            int iA = a(i);
            if (iA < 0) {
                return;
            }
            b(sQLiteDatabase, iA);
        }

        public String toString() {
            return this.f15056a.a();
        }

        void a(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            int iA = a(i2);
            int iA2 = a(i);
            if (iA == iA2) {
                return;
            }
            if (iA2 < 0) {
                b(sQLiteDatabase, iA);
                return;
            }
            if (iA2 < iA) {
                if (!this.f15056a.b()) {
                    b(sQLiteDatabase, iA2, iA);
                    return;
                }
                while (iA2 < iA) {
                    int i3 = iA2 + 1;
                    b(sQLiteDatabase, iA2, i3);
                    iA2 = i3;
                }
            }
        }

        private void b(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            d.a aVar = this.f15057b.get(i);
            d.a aVar2 = this.f15057b.get(i2);
            com.netease.nimlib.log.c.b.a.c("db", "upgrade: table " + this + " initial " + aVar + " target " + aVar2);
            a(sQLiteDatabase, aVar2.a(aVar));
        }

        private int a(int i) {
            int i2 = -1;
            for (int i3 = 0; i3 < this.f15057b.size(); i3++) {
                if (i >= this.f15057b.get(i3).b()) {
                    i2 = i3;
                }
            }
            return i2;
        }

        private static void a(SQLiteDatabase sQLiteDatabase, String[] strArr) {
            if (strArr != null) {
                for (String str : strArr) {
                    try {
                        sQLiteDatabase.execSQL(str);
                    } catch (Exception e) {
                        com.netease.nimlib.log.c.b.a.f("db", "upgrade error: sql=" + str + " e=" + e);
                    }
                }
            }
        }
    }

    public void a(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        for (C0546a c0546a : this.f15055a) {
            c0546a.a(sQLiteDatabase, i, i2);
        }
    }
}
