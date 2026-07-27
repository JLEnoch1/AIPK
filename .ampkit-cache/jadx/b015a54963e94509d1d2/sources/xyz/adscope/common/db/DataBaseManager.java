package xyz.adscope.common.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import java.util.List;
import xyz.adscope.common.db.inter.IDataBase;
import xyz.adscope.common.db.storage.DatabaseHelper;

/* JADX INFO: loaded from: classes6.dex */
public class DataBaseManager<T> implements IDataBase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DatabaseHelper f27952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SQLiteDatabase f27953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CommonDataBase f27954c = new CommonDataBase();
    private String d;
    private Class<T> e;

    public DataBaseManager(Context context) {
        this.f27952a = DatabaseHelper.getInstance(context);
        this.f27953b = this.f27952a.getWritableDatabase();
    }

    private synchronized void a() {
        if (!a(this.d)) {
            b();
        }
    }

    private synchronized void b() {
        this.f27954c.createTable(this.f27953b, this.d, this.e, null);
    }

    @Override // xyz.adscope.common.db.inter.IDataBase
    public synchronized int delete(Object obj) {
        a();
        return this.f27954c.deleteTable(this.f27953b, this.d, " = ? ", obj);
    }

    public synchronized int deleteOutTime(Object obj) {
        a();
        return this.f27954c.deleteTable(this.f27953b, this.d, " < ? ", obj);
    }

    @Override // xyz.adscope.common.db.inter.IDataBase
    public synchronized Long insert(Object obj) {
        a();
        return Long.valueOf(this.f27954c.insertTable(this.f27953b, this.d, obj));
    }

    @Override // xyz.adscope.common.db.inter.IDataBase
    public List query(Object obj) {
        a();
        return this.f27954c.queryTable(this.f27953b, this.d, this.e, obj, " = ? ");
    }

    public void setTableNameAndModel(String str, Class cls) {
        this.d = str;
        this.e = cls;
    }

    public synchronized int update(Object obj, ContentValues contentValues) {
        this.f27954c.updateTable(this.f27953b, this.d, contentValues, " = ? ", obj);
        return 0;
    }

    @Override // xyz.adscope.common.db.inter.IDataBase
    public synchronized int update(Object obj, Object obj2) {
        return 0;
    }

    private synchronized boolean a(String str) {
        return this.f27954c.isTableExists(this.f27953b, str);
    }

    @Override // xyz.adscope.common.db.inter.IDataBase
    public List query(Object obj, String str, String str2) {
        a();
        return this.f27954c.querySingleTable(this.f27953b, this.d, this.e, obj, " = ? ", str, str2);
    }

    public synchronized List query(String str, String str2) {
        a();
        return this.f27954c.queryTable(this.f27953b, this.d, this.e, null, null, str, str2);
    }

    public synchronized String query(Object obj, String[] strArr, String str, String str2) {
        a();
        return this.f27954c.querySingleData(this.f27953b, this.d, obj, strArr, " = ? ", str, str2);
    }
}
