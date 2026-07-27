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
public class PageInfoDao extends a<PageInfo, Long> {
    public static final String TABLENAME = "PAGE_INFO";

    public static class Properties {
        public static final a23 Id = new a23(0, Long.class, "id", true, "ID");
        public static final a23 UtmCnt_b = new a23(1, String.class, "utmCnt_b", false, "UTM_CNT_B");
        public static final a23 UtmCnt_a = new a23(2, String.class, "utmCnt_a", false, "UTM_CNT_A");
        public static final a23 Uuid = new a23(3, String.class, "uuid", false, "UUID");
        public static final a23 UtmUrl = new a23(4, String.class, "utmUrl", false, "UTM_URL");
        public static final a23 LogType = new a23(5, String.class, "logType", false, "LOG_TYPE");
        public static final a23 LaunchId = new a23(6, Long.class, "launchId", false, "LAUNCH_ID");
        public static final a23 UtmCnt_e = new a23(7, Long.class, "utmCnt_e", false, "UTM_CNT_E");
        public static final a23 UmEventId = new a23(8, String.class, "umEventId", false, "UM_EVENT_ID");
        public static final a23 PageName = new a23(9, String.class, "pageName", false, "PAGE_NAME");
        public static final a23 Priority = new a23(10, Integer.class, RemoteMessageConst.Notification.PRIORITY, false, "PRIORITY");
        public static final a23 Bdata = new a23(11, String.class, "bdata", false, "BDATA");
        public static final a23 Tech = new a23(12, String.class, "tech", false, "TECH");
        public static final a23 CreateTime = new a23(13, Long.class, "createTime", false, "CREATE_TIME");
        public static final a23 Lver = new a23(14, String.class, "lver", false, "LVER");
        public static final a23 Os = new a23(15, String.class, "os", false, "OS");
        public static final a23 PhoneModel = new a23(16, String.class, "phoneModel", false, "PHONE_MODEL");
        public static final a23 Uid = new a23(17, String.class, "uid", false, "UID");
    }

    public PageInfoDao(a70 a70Var) {
        super(a70Var);
    }

    public static void createTable(m80 m80Var, boolean z) {
        m80Var.execSQL("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"PAGE_INFO\" (\"ID\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"UTM_CNT_B\" TEXT,\"UTM_CNT_A\" TEXT,\"UUID\" TEXT,\"UTM_URL\" TEXT,\"LOG_TYPE\" TEXT,\"LAUNCH_ID\" INTEGER,\"UTM_CNT_E\" INTEGER,\"UM_EVENT_ID\" TEXT,\"PAGE_NAME\" TEXT,\"PRIORITY\" INTEGER,\"BDATA\" TEXT,\"TECH\" TEXT,\"CREATE_TIME\" INTEGER,\"LVER\" TEXT,\"OS\" TEXT,\"PHONE_MODEL\" TEXT,\"UID\" TEXT);");
    }

    public static void dropTable(m80 m80Var, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"PAGE_INFO\"");
        m80Var.execSQL(sb.toString());
    }

    @Override // org.greenrobot.greendao.a
    protected final boolean isEntityUpdateable() {
        return true;
    }

    public PageInfoDao(a70 a70Var, DaoSession daoSession) {
        super(a70Var, daoSession);
    }

    @Override // org.greenrobot.greendao.a
    public Long getKey(PageInfo pageInfo) {
        if (pageInfo != null) {
            return pageInfo.getId();
        }
        return null;
    }

    @Override // org.greenrobot.greendao.a
    public boolean hasKey(PageInfo pageInfo) {
        return pageInfo.getId() != null;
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
    public final Long updateKeyAfterInsert(PageInfo pageInfo, long j) {
        pageInfo.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.a
    public final void bindValues(p80 p80Var, PageInfo pageInfo) {
        p80Var.g();
        Long id = pageInfo.getId();
        if (id != null) {
            p80Var.f(1, id.longValue());
        }
        String utmCnt_b = pageInfo.getUtmCnt_b();
        if (utmCnt_b != null) {
            p80Var.e(2, utmCnt_b);
        }
        String utmCnt_a = pageInfo.getUtmCnt_a();
        if (utmCnt_a != null) {
            p80Var.e(3, utmCnt_a);
        }
        String uuid = pageInfo.getUuid();
        if (uuid != null) {
            p80Var.e(4, uuid);
        }
        String utmUrl = pageInfo.getUtmUrl();
        if (utmUrl != null) {
            p80Var.e(5, utmUrl);
        }
        String logType = pageInfo.getLogType();
        if (logType != null) {
            p80Var.e(6, logType);
        }
        Long launchId = pageInfo.getLaunchId();
        if (launchId != null) {
            p80Var.f(7, launchId.longValue());
        }
        Long utmCnt_e = pageInfo.getUtmCnt_e();
        if (utmCnt_e != null) {
            p80Var.f(8, utmCnt_e.longValue());
        }
        String umEventId = pageInfo.getUmEventId();
        if (umEventId != null) {
            p80Var.e(9, umEventId);
        }
        String pageName = pageInfo.getPageName();
        if (pageName != null) {
            p80Var.e(10, pageName);
        }
        if (pageInfo.getPriority() != null) {
            p80Var.f(11, r0.intValue());
        }
        String bdata = pageInfo.getBdata();
        if (bdata != null) {
            p80Var.e(12, bdata);
        }
        String tech = pageInfo.getTech();
        if (tech != null) {
            p80Var.e(13, tech);
        }
        Long createTime = pageInfo.getCreateTime();
        if (createTime != null) {
            p80Var.f(14, createTime.longValue());
        }
        String lver = pageInfo.getLver();
        if (lver != null) {
            p80Var.e(15, lver);
        }
        String os = pageInfo.getOs();
        if (os != null) {
            p80Var.e(16, os);
        }
        String phoneModel = pageInfo.getPhoneModel();
        if (phoneModel != null) {
            p80Var.e(17, phoneModel);
        }
        String uid = pageInfo.getUid();
        if (uid != null) {
            p80Var.e(18, uid);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.greenrobot.greendao.a
    public PageInfo readEntity(Cursor cursor, int i) {
        int i2 = i + 0;
        Long lValueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        int i3 = i + 1;
        String string = cursor.isNull(i3) ? null : cursor.getString(i3);
        int i4 = i + 2;
        String string2 = cursor.isNull(i4) ? null : cursor.getString(i4);
        int i5 = i + 3;
        String string3 = cursor.isNull(i5) ? null : cursor.getString(i5);
        int i6 = i + 4;
        String string4 = cursor.isNull(i6) ? null : cursor.getString(i6);
        int i7 = i + 5;
        String string5 = cursor.isNull(i7) ? null : cursor.getString(i7);
        int i8 = i + 6;
        Long lValueOf2 = cursor.isNull(i8) ? null : Long.valueOf(cursor.getLong(i8));
        int i9 = i + 7;
        Long lValueOf3 = cursor.isNull(i9) ? null : Long.valueOf(cursor.getLong(i9));
        int i10 = i + 8;
        String string6 = cursor.isNull(i10) ? null : cursor.getString(i10);
        int i11 = i + 9;
        String string7 = cursor.isNull(i11) ? null : cursor.getString(i11);
        int i12 = i + 10;
        Integer numValueOf = cursor.isNull(i12) ? null : Integer.valueOf(cursor.getInt(i12));
        int i13 = i + 11;
        String string8 = cursor.isNull(i13) ? null : cursor.getString(i13);
        int i14 = i + 12;
        String string9 = cursor.isNull(i14) ? null : cursor.getString(i14);
        int i15 = i + 13;
        Long lValueOf4 = cursor.isNull(i15) ? null : Long.valueOf(cursor.getLong(i15));
        int i16 = i + 14;
        String string10 = cursor.isNull(i16) ? null : cursor.getString(i16);
        int i17 = i + 15;
        String string11 = cursor.isNull(i17) ? null : cursor.getString(i17);
        int i18 = i + 16;
        String string12 = cursor.isNull(i18) ? null : cursor.getString(i18);
        int i19 = i + 17;
        return new PageInfo(lValueOf, string, string2, string3, string4, string5, lValueOf2, lValueOf3, string6, string7, numValueOf, string8, string9, lValueOf4, string10, string11, string12, cursor.isNull(i19) ? null : cursor.getString(i19));
    }

    @Override // org.greenrobot.greendao.a
    public void readEntity(Cursor cursor, PageInfo pageInfo, int i) {
        int i2 = i + 0;
        pageInfo.setId(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)));
        int i3 = i + 1;
        pageInfo.setUtmCnt_b(cursor.isNull(i3) ? null : cursor.getString(i3));
        int i4 = i + 2;
        pageInfo.setUtmCnt_a(cursor.isNull(i4) ? null : cursor.getString(i4));
        int i5 = i + 3;
        pageInfo.setUuid(cursor.isNull(i5) ? null : cursor.getString(i5));
        int i6 = i + 4;
        pageInfo.setUtmUrl(cursor.isNull(i6) ? null : cursor.getString(i6));
        int i7 = i + 5;
        pageInfo.setLogType(cursor.isNull(i7) ? null : cursor.getString(i7));
        int i8 = i + 6;
        pageInfo.setLaunchId(cursor.isNull(i8) ? null : Long.valueOf(cursor.getLong(i8)));
        int i9 = i + 7;
        pageInfo.setUtmCnt_e(cursor.isNull(i9) ? null : Long.valueOf(cursor.getLong(i9)));
        int i10 = i + 8;
        pageInfo.setUmEventId(cursor.isNull(i10) ? null : cursor.getString(i10));
        int i11 = i + 9;
        pageInfo.setPageName(cursor.isNull(i11) ? null : cursor.getString(i11));
        int i12 = i + 10;
        pageInfo.setPriority(cursor.isNull(i12) ? null : Integer.valueOf(cursor.getInt(i12)));
        int i13 = i + 11;
        pageInfo.setBdata(cursor.isNull(i13) ? null : cursor.getString(i13));
        int i14 = i + 12;
        pageInfo.setTech(cursor.isNull(i14) ? null : cursor.getString(i14));
        int i15 = i + 13;
        pageInfo.setCreateTime(cursor.isNull(i15) ? null : Long.valueOf(cursor.getLong(i15)));
        int i16 = i + 14;
        pageInfo.setLver(cursor.isNull(i16) ? null : cursor.getString(i16));
        int i17 = i + 15;
        pageInfo.setOs(cursor.isNull(i17) ? null : cursor.getString(i17));
        int i18 = i + 16;
        pageInfo.setPhoneModel(cursor.isNull(i18) ? null : cursor.getString(i18));
        int i19 = i + 17;
        pageInfo.setUid(cursor.isNull(i19) ? null : cursor.getString(i19));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.a
    public final void bindValues(SQLiteStatement sQLiteStatement, PageInfo pageInfo) {
        sQLiteStatement.clearBindings();
        Long id = pageInfo.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        String utmCnt_b = pageInfo.getUtmCnt_b();
        if (utmCnt_b != null) {
            sQLiteStatement.bindString(2, utmCnt_b);
        }
        String utmCnt_a = pageInfo.getUtmCnt_a();
        if (utmCnt_a != null) {
            sQLiteStatement.bindString(3, utmCnt_a);
        }
        String uuid = pageInfo.getUuid();
        if (uuid != null) {
            sQLiteStatement.bindString(4, uuid);
        }
        String utmUrl = pageInfo.getUtmUrl();
        if (utmUrl != null) {
            sQLiteStatement.bindString(5, utmUrl);
        }
        String logType = pageInfo.getLogType();
        if (logType != null) {
            sQLiteStatement.bindString(6, logType);
        }
        Long launchId = pageInfo.getLaunchId();
        if (launchId != null) {
            sQLiteStatement.bindLong(7, launchId.longValue());
        }
        Long utmCnt_e = pageInfo.getUtmCnt_e();
        if (utmCnt_e != null) {
            sQLiteStatement.bindLong(8, utmCnt_e.longValue());
        }
        String umEventId = pageInfo.getUmEventId();
        if (umEventId != null) {
            sQLiteStatement.bindString(9, umEventId);
        }
        String pageName = pageInfo.getPageName();
        if (pageName != null) {
            sQLiteStatement.bindString(10, pageName);
        }
        if (pageInfo.getPriority() != null) {
            sQLiteStatement.bindLong(11, r0.intValue());
        }
        String bdata = pageInfo.getBdata();
        if (bdata != null) {
            sQLiteStatement.bindString(12, bdata);
        }
        String tech = pageInfo.getTech();
        if (tech != null) {
            sQLiteStatement.bindString(13, tech);
        }
        Long createTime = pageInfo.getCreateTime();
        if (createTime != null) {
            sQLiteStatement.bindLong(14, createTime.longValue());
        }
        String lver = pageInfo.getLver();
        if (lver != null) {
            sQLiteStatement.bindString(15, lver);
        }
        String os = pageInfo.getOs();
        if (os != null) {
            sQLiteStatement.bindString(16, os);
        }
        String phoneModel = pageInfo.getPhoneModel();
        if (phoneModel != null) {
            sQLiteStatement.bindString(17, phoneModel);
        }
        String uid = pageInfo.getUid();
        if (uid != null) {
            sQLiteStatement.bindString(18, uid);
        }
    }
}
