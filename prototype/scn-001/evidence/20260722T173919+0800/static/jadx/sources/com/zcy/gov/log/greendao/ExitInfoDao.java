package com.zcy.gov.log.greendao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.huawei.hms.push.constant.RemoteMessageConst;
import defpackage.a23;
import defpackage.a70;
import defpackage.m80;
import defpackage.p80;
import org.greenrobot.greendao.a;

/* JADX INFO: loaded from: classes5.dex */
public class ExitInfoDao extends a<ExitInfo, Long> {
    public static final String TABLENAME = "EXIT_INFO";

    public static class Properties {
        public static final a23 Id = new a23(0, Long.class, "id", true, "ID");
        public static final a23 LogType = new a23(1, String.class, "logType", false, "LOG_TYPE");
        public static final a23 Uuid = new a23(2, String.class, "uuid", false, "UUID");
        public static final a23 Uid = new a23(3, String.class, "uid", false, "UID");
        public static final a23 LaunchId = new a23(4, Long.class, "launchId", false, "LAUNCH_ID");
        public static final a23 UtmCnt = new a23(5, String.class, "utmCnt", false, "UTM_CNT");
        public static final a23 UmEventId = new a23(6, String.class, "umEventId", false, "UM_EVENT_ID");
        public static final a23 Priority = new a23(7, Integer.class, RemoteMessageConst.Notification.PRIORITY, false, "PRIORITY");
        public static final a23 Bdata = new a23(8, String.class, "bdata", false, "BDATA");
        public static final a23 Tech = new a23(9, String.class, "tech", false, "TECH");
        public static final a23 CreateTime = new a23(10, Long.class, "createTime", false, "CREATE_TIME");
        public static final a23 Lver = new a23(11, String.class, "lver", false, "LVER");
        public static final a23 Os = new a23(12, String.class, "os", false, "OS");
        public static final a23 PhoneModel = new a23(13, String.class, "phoneModel", false, "PHONE_MODEL");
        public static final a23 UtmCnt_a = new a23(14, String.class, "utmCnt_a", false, "UTM_CNT_A");
    }

    public ExitInfoDao(a70 a70Var) {
        super(a70Var);
    }

    public static void createTable(m80 m80Var, boolean z) {
        m80Var.execSQL("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"EXIT_INFO\" (\"ID\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"LOG_TYPE\" TEXT,\"UUID\" TEXT,\"UID\" TEXT,\"LAUNCH_ID\" INTEGER,\"UTM_CNT\" TEXT,\"UM_EVENT_ID\" TEXT,\"PRIORITY\" INTEGER,\"BDATA\" TEXT,\"TECH\" TEXT,\"CREATE_TIME\" INTEGER,\"LVER\" TEXT,\"OS\" TEXT,\"PHONE_MODEL\" TEXT,\"UTM_CNT_A\" TEXT);");
    }

    public static void dropTable(m80 m80Var, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"EXIT_INFO\"");
        m80Var.execSQL(sb.toString());
    }

    @Override // org.greenrobot.greendao.a
    protected final boolean isEntityUpdateable() {
        return true;
    }

    public ExitInfoDao(a70 a70Var, DaoSession daoSession) {
        super(a70Var, daoSession);
    }

    @Override // org.greenrobot.greendao.a
    public Long getKey(ExitInfo exitInfo) {
        if (exitInfo != null) {
            return exitInfo.getId();
        }
        return null;
    }

    @Override // org.greenrobot.greendao.a
    public boolean hasKey(ExitInfo exitInfo) {
        return exitInfo.getId() != null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.greenrobot.greendao.a
    public Long readKey(Cursor cursor, int i) {
        int i2 = i + 0;
        if (cursor.isNull(i2)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(i2));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.a
    public final Long updateKeyAfterInsert(ExitInfo exitInfo, long j) {
        exitInfo.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.a
    public final void bindValues(p80 p80Var, ExitInfo exitInfo) {
        p80Var.g();
        Long id = exitInfo.getId();
        if (id != null) {
            p80Var.f(1, id.longValue());
        }
        String logType = exitInfo.getLogType();
        if (logType != null) {
            p80Var.e(2, logType);
        }
        String uuid = exitInfo.getUuid();
        if (uuid != null) {
            p80Var.e(3, uuid);
        }
        String uid = exitInfo.getUid();
        if (uid != null) {
            p80Var.e(4, uid);
        }
        Long launchId = exitInfo.getLaunchId();
        if (launchId != null) {
            p80Var.f(5, launchId.longValue());
        }
        String utmCnt = exitInfo.getUtmCnt();
        if (utmCnt != null) {
            p80Var.e(6, utmCnt);
        }
        String umEventId = exitInfo.getUmEventId();
        if (umEventId != null) {
            p80Var.e(7, umEventId);
        }
        if (exitInfo.getPriority() != null) {
            p80Var.f(8, r0.intValue());
        }
        String bdata = exitInfo.getBdata();
        if (bdata != null) {
            p80Var.e(9, bdata);
        }
        String tech = exitInfo.getTech();
        if (tech != null) {
            p80Var.e(10, tech);
        }
        Long createTime = exitInfo.getCreateTime();
        if (createTime != null) {
            p80Var.f(11, createTime.longValue());
        }
        String lver = exitInfo.getLver();
        if (lver != null) {
            p80Var.e(12, lver);
        }
        String os = exitInfo.getOs();
        if (os != null) {
            p80Var.e(13, os);
        }
        String phoneModel = exitInfo.getPhoneModel();
        if (phoneModel != null) {
            p80Var.e(14, phoneModel);
        }
        String utmCnt_a = exitInfo.getUtmCnt_a();
        if (utmCnt_a != null) {
            p80Var.e(15, utmCnt_a);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.greenrobot.greendao.a
    public ExitInfo readEntity(Cursor cursor, int i) {
        int i2 = i + 0;
        int i3 = i + 1;
        int i4 = i + 2;
        int i5 = i + 3;
        int i6 = i + 4;
        int i7 = i + 5;
        int i8 = i + 6;
        int i9 = i + 7;
        int i10 = i + 8;
        int i11 = i + 9;
        int i12 = i + 10;
        int i13 = i + 11;
        int i14 = i + 12;
        int i15 = i + 13;
        int i16 = i + 14;
        return new ExitInfo(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)), cursor.isNull(i3) ? null : cursor.getString(i3), cursor.isNull(i4) ? null : cursor.getString(i4), cursor.isNull(i5) ? null : cursor.getString(i5), cursor.isNull(i6) ? null : Long.valueOf(cursor.getLong(i6)), cursor.isNull(i7) ? null : cursor.getString(i7), cursor.isNull(i8) ? null : cursor.getString(i8), cursor.isNull(i9) ? null : Integer.valueOf(cursor.getInt(i9)), cursor.isNull(i10) ? null : cursor.getString(i10), cursor.isNull(i11) ? null : cursor.getString(i11), cursor.isNull(i12) ? null : Long.valueOf(cursor.getLong(i12)), cursor.isNull(i13) ? null : cursor.getString(i13), cursor.isNull(i14) ? null : cursor.getString(i14), cursor.isNull(i15) ? null : cursor.getString(i15), cursor.isNull(i16) ? null : cursor.getString(i16));
    }

    @Override // org.greenrobot.greendao.a
    public void readEntity(Cursor cursor, ExitInfo exitInfo, int i) {
        int i2 = i + 0;
        exitInfo.setId(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)));
        int i3 = i + 1;
        exitInfo.setLogType(cursor.isNull(i3) ? null : cursor.getString(i3));
        int i4 = i + 2;
        exitInfo.setUuid(cursor.isNull(i4) ? null : cursor.getString(i4));
        int i5 = i + 3;
        exitInfo.setUid(cursor.isNull(i5) ? null : cursor.getString(i5));
        int i6 = i + 4;
        exitInfo.setLaunchId(cursor.isNull(i6) ? null : Long.valueOf(cursor.getLong(i6)));
        int i7 = i + 5;
        exitInfo.setUtmCnt(cursor.isNull(i7) ? null : cursor.getString(i7));
        int i8 = i + 6;
        exitInfo.setUmEventId(cursor.isNull(i8) ? null : cursor.getString(i8));
        int i9 = i + 7;
        exitInfo.setPriority(cursor.isNull(i9) ? null : Integer.valueOf(cursor.getInt(i9)));
        int i10 = i + 8;
        exitInfo.setBdata(cursor.isNull(i10) ? null : cursor.getString(i10));
        int i11 = i + 9;
        exitInfo.setTech(cursor.isNull(i11) ? null : cursor.getString(i11));
        int i12 = i + 10;
        exitInfo.setCreateTime(cursor.isNull(i12) ? null : Long.valueOf(cursor.getLong(i12)));
        int i13 = i + 11;
        exitInfo.setLver(cursor.isNull(i13) ? null : cursor.getString(i13));
        int i14 = i + 12;
        exitInfo.setOs(cursor.isNull(i14) ? null : cursor.getString(i14));
        int i15 = i + 13;
        exitInfo.setPhoneModel(cursor.isNull(i15) ? null : cursor.getString(i15));
        int i16 = i + 14;
        exitInfo.setUtmCnt_a(cursor.isNull(i16) ? null : cursor.getString(i16));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.a
    public final void bindValues(SQLiteStatement sQLiteStatement, ExitInfo exitInfo) {
        sQLiteStatement.clearBindings();
        Long id = exitInfo.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        String logType = exitInfo.getLogType();
        if (logType != null) {
            sQLiteStatement.bindString(2, logType);
        }
        String uuid = exitInfo.getUuid();
        if (uuid != null) {
            sQLiteStatement.bindString(3, uuid);
        }
        String uid = exitInfo.getUid();
        if (uid != null) {
            sQLiteStatement.bindString(4, uid);
        }
        Long launchId = exitInfo.getLaunchId();
        if (launchId != null) {
            sQLiteStatement.bindLong(5, launchId.longValue());
        }
        String utmCnt = exitInfo.getUtmCnt();
        if (utmCnt != null) {
            sQLiteStatement.bindString(6, utmCnt);
        }
        String umEventId = exitInfo.getUmEventId();
        if (umEventId != null) {
            sQLiteStatement.bindString(7, umEventId);
        }
        if (exitInfo.getPriority() != null) {
            sQLiteStatement.bindLong(8, r0.intValue());
        }
        String bdata = exitInfo.getBdata();
        if (bdata != null) {
            sQLiteStatement.bindString(9, bdata);
        }
        String tech = exitInfo.getTech();
        if (tech != null) {
            sQLiteStatement.bindString(10, tech);
        }
        Long createTime = exitInfo.getCreateTime();
        if (createTime != null) {
            sQLiteStatement.bindLong(11, createTime.longValue());
        }
        String lver = exitInfo.getLver();
        if (lver != null) {
            sQLiteStatement.bindString(12, lver);
        }
        String os = exitInfo.getOs();
        if (os != null) {
            sQLiteStatement.bindString(13, os);
        }
        String phoneModel = exitInfo.getPhoneModel();
        if (phoneModel != null) {
            sQLiteStatement.bindString(14, phoneModel);
        }
        String utmCnt_a = exitInfo.getUtmCnt_a();
        if (utmCnt_a != null) {
            sQLiteStatement.bindString(15, utmCnt_a);
        }
    }
}
