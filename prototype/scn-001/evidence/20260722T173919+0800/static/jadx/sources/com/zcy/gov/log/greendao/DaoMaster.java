package com.zcy.gov.log.greendao;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import defpackage.m80;
import defpackage.zo3;
import org.greenrobot.greendao.b;
import org.greenrobot.greendao.database.a;
import org.greenrobot.greendao.identityscope.IdentityScopeType;

/* JADX INFO: loaded from: classes5.dex */
public class DaoMaster extends b {
    public static final int SCHEMA_VERSION = 5;

    public static class DevOpenHelper extends OpenHelper {
        public DevOpenHelper(Context context, String str) {
            super(context, str);
        }

        @Override // org.greenrobot.greendao.database.a
        public void onUpgrade(m80 m80Var, int i, int i2) {
            Log.i("greenDAO", "Upgrading schema from version " + i + " to " + i2 + " by dropping all tables");
            DaoMaster.dropAllTables(m80Var, true);
            onCreate(m80Var);
        }

        public DevOpenHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory) {
            super(context, str, cursorFactory);
        }
    }

    public static abstract class OpenHelper extends a {
        public OpenHelper(Context context, String str) {
            super(context, str, 5);
        }

        @Override // org.greenrobot.greendao.database.a
        public void onCreate(m80 m80Var) {
            Log.i("greenDAO", "Creating tables for schema version 5");
            DaoMaster.createAllTables(m80Var, false);
        }

        public OpenHelper(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory) {
            super(context, str, cursorFactory, 5);
        }
    }

    public DaoMaster(SQLiteDatabase sQLiteDatabase) {
        this(new zo3(sQLiteDatabase));
    }

    public static void createAllTables(m80 m80Var, boolean z) {
        InitInfoDao.createTable(m80Var, z);
        ExitInfoDao.createTable(m80Var, z);
        EventInfoDao.createTable(m80Var, z);
        PageInfoDao.createTable(m80Var, z);
        PriorityConfigDao.createTable(m80Var, z);
    }

    public static void dropAllTables(m80 m80Var, boolean z) {
        InitInfoDao.dropTable(m80Var, z);
        ExitInfoDao.dropTable(m80Var, z);
        EventInfoDao.dropTable(m80Var, z);
        PageInfoDao.dropTable(m80Var, z);
        PriorityConfigDao.dropTable(m80Var, z);
    }

    public static DaoSession newDevSession(Context context, String str) {
        return new DaoMaster(new DevOpenHelper(context, str).getWritableDb()).newSession();
    }

    public DaoMaster(m80 m80Var) {
        super(m80Var, 5);
        registerDaoClass(InitInfoDao.class);
        registerDaoClass(ExitInfoDao.class);
        registerDaoClass(EventInfoDao.class);
        registerDaoClass(PageInfoDao.class);
        registerDaoClass(PriorityConfigDao.class);
    }

    @Override // org.greenrobot.greendao.b
    public DaoSession newSession() {
        return new DaoSession(this.db, IdentityScopeType.Session, this.daoConfigMap);
    }

    @Override // org.greenrobot.greendao.b
    public DaoSession newSession(IdentityScopeType identityScopeType) {
        return new DaoSession(this.db, identityScopeType, this.daoConfigMap);
    }
}
