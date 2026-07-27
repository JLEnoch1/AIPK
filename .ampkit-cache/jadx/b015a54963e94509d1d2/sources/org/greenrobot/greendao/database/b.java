package org.greenrobot.greendao.database;

import defpackage.m80;
import defpackage.ro0;
import net.sqlcipher.database.SQLiteDatabase;
import net.sqlcipher.database.SQLiteOpenHelper;
import org.greenrobot.greendao.database.a;

/* JADX INFO: loaded from: classes4.dex */
class b extends SQLiteOpenHelper implements a.InterfaceC0713a {
    private m80 e(SQLiteDatabase sQLiteDatabase) {
        return new ro0(sQLiteDatabase);
    }

    @Override // org.greenrobot.greendao.database.a.InterfaceC0713a
    public m80 a(String str) {
        return e(getReadableDatabase(str));
    }

    @Override // org.greenrobot.greendao.database.a.InterfaceC0713a
    public m80 b(String str) {
        return e(getWritableDatabase(str));
    }

    @Override // org.greenrobot.greendao.database.a.InterfaceC0713a
    public m80 c(char[] cArr) {
        return e(getReadableDatabase(cArr));
    }

    @Override // org.greenrobot.greendao.database.a.InterfaceC0713a
    public m80 d(char[] cArr) {
        return e(getWritableDatabase(cArr));
    }
}
