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
public class InitInfoDao extends a<InitInfo, Long> {
    public static final String TABLENAME = "INIT_INFO";

    public static class Properties {
        public static final a23 Id = new a23(0, Long.class, "id", true, "ID");
        public static final a23 LogType = new a23(1, String.class, "logType", false, "LOG_TYPE");
        public static final a23 Uid = new a23(2, String.class, "uid", false, "UID");
        public static final a23 Uuid = new a23(3, String.class, "uuid", false, "UUID");
        public static final a23 LaunchId = new a23(4, Long.class, "launchId", false, "LAUNCH_ID");
        public static final a23 UtmCnt_a = new a23(5, String.class, "utmCnt_a", false, "UTM_CNT_A");
        public static final a23 Lver = new a23(6, String.class, "lver", false, "LVER");
        public static final a23 Priority = new a23(7, Integer.class, RemoteMessageConst.Notification.PRIORITY, false, "PRIORITY");
        public static final a23 Bdata = new a23(8, String.class, "bdata", false, "BDATA");
        public static final a23 IpAdder = new a23(9, String.class, "ipAdder", false, "IP_ADDER");
        public static final a23 Lat = new a23(10, Double.class, "lat", false, "LAT");
        public static final a23 Lng = new a23(11, Double.class, "lng", false, "LNG");
        public static final a23 PhoneModel = new a23(12, String.class, "phoneModel", false, "PHONE_MODEL");
        public static final a23 Carrier = new a23(13, String.class, "carrier", false, "CARRIER");
        public static final a23 Network = new a23(14, String.class, "network", false, "NETWORK");
        public static final a23 Scr = new a23(15, String.class, "scr", false, "SCR");
        public static final a23 Os = new a23(16, String.class, "os", false, "OS");
        public static final a23 CreateTime = new a23(17, Long.class, "createTime", false, "CREATE_TIME");
        public static final a23 B = new a23(18, String.class, "b", false, "B");
        public static final a23 UmEventId = new a23(19, String.class, "umEventId", false, "UM_EVENT_ID");
        public static final a23 Tech = new a23(20, String.class, "tech", false, "TECH");
    }

    public InitInfoDao(a70 a70Var) {
        super(a70Var);
    }

    public static void createTable(m80 m80Var, boolean z) {
        m80Var.execSQL("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"INIT_INFO\" (\"ID\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"LOG_TYPE\" TEXT,\"UID\" TEXT,\"UUID\" TEXT,\"LAUNCH_ID\" INTEGER,\"UTM_CNT_A\" TEXT,\"LVER\" TEXT,\"PRIORITY\" INTEGER,\"BDATA\" TEXT,\"IP_ADDER\" TEXT,\"LAT\" REAL,\"LNG\" REAL,\"PHONE_MODEL\" TEXT,\"CARRIER\" TEXT,\"NETWORK\" TEXT,\"SCR\" TEXT,\"OS\" TEXT,\"CREATE_TIME\" INTEGER,\"B\" TEXT,\"UM_EVENT_ID\" TEXT,\"TECH\" TEXT);");
    }

    public static void dropTable(m80 m80Var, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"INIT_INFO\"");
        m80Var.execSQL(sb.toString());
    }

    @Override // org.greenrobot.greendao.a
    protected final boolean isEntityUpdateable() {
        return true;
    }

    public InitInfoDao(a70 a70Var, DaoSession daoSession) {
        super(a70Var, daoSession);
    }

    @Override // org.greenrobot.greendao.a
    public Long getKey(InitInfo initInfo) {
        if (initInfo != null) {
            return initInfo.getId();
        }
        return null;
    }

    @Override // org.greenrobot.greendao.a
    public boolean hasKey(InitInfo initInfo) {
        return initInfo.getId() != null;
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
    public final Long updateKeyAfterInsert(InitInfo initInfo, long j) {
        initInfo.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.a
    public final void bindValues(p80 p80Var, InitInfo initInfo) {
        p80Var.g();
        Long id = initInfo.getId();
        if (id != null) {
            p80Var.f(1, id.longValue());
        }
        String logType = initInfo.getLogType();
        if (logType != null) {
            p80Var.e(2, logType);
        }
        String uid = initInfo.getUid();
        if (uid != null) {
            p80Var.e(3, uid);
        }
        String uuid = initInfo.getUuid();
        if (uuid != null) {
            p80Var.e(4, uuid);
        }
        Long launchId = initInfo.getLaunchId();
        if (launchId != null) {
            p80Var.f(5, launchId.longValue());
        }
        String utmCnt_a = initInfo.getUtmCnt_a();
        if (utmCnt_a != null) {
            p80Var.e(6, utmCnt_a);
        }
        String lver = initInfo.getLver();
        if (lver != null) {
            p80Var.e(7, lver);
        }
        if (initInfo.getPriority() != null) {
            p80Var.f(8, r0.intValue());
        }
        String bdata = initInfo.getBdata();
        if (bdata != null) {
            p80Var.e(9, bdata);
        }
        String ipAdder = initInfo.getIpAdder();
        if (ipAdder != null) {
            p80Var.e(10, ipAdder);
        }
        Double lat = initInfo.getLat();
        if (lat != null) {
            p80Var.a(11, lat.doubleValue());
        }
        Double lng = initInfo.getLng();
        if (lng != null) {
            p80Var.a(12, lng.doubleValue());
        }
        String phoneModel = initInfo.getPhoneModel();
        if (phoneModel != null) {
            p80Var.e(13, phoneModel);
        }
        String carrier = initInfo.getCarrier();
        if (carrier != null) {
            p80Var.e(14, carrier);
        }
        String network = initInfo.getNetwork();
        if (network != null) {
            p80Var.e(15, network);
        }
        String scr = initInfo.getScr();
        if (scr != null) {
            p80Var.e(16, scr);
        }
        String os = initInfo.getOs();
        if (os != null) {
            p80Var.e(17, os);
        }
        Long createTime = initInfo.getCreateTime();
        if (createTime != null) {
            p80Var.f(18, createTime.longValue());
        }
        String b2 = initInfo.getB();
        if (b2 != null) {
            p80Var.e(19, b2);
        }
        String umEventId = initInfo.getUmEventId();
        if (umEventId != null) {
            p80Var.e(20, umEventId);
        }
        String tech = initInfo.getTech();
        if (tech != null) {
            p80Var.e(21, tech);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.greenrobot.greendao.a
    public InitInfo readEntity(Cursor cursor, int i) {
        int i2 = i + 0;
        Long lValueOf = cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2));
        int i3 = i + 1;
        String string = cursor.isNull(i3) ? null : cursor.getString(i3);
        int i4 = i + 2;
        String string2 = cursor.isNull(i4) ? null : cursor.getString(i4);
        int i5 = i + 3;
        String string3 = cursor.isNull(i5) ? null : cursor.getString(i5);
        int i6 = i + 4;
        Long lValueOf2 = cursor.isNull(i6) ? null : Long.valueOf(cursor.getLong(i6));
        int i7 = i + 5;
        String string4 = cursor.isNull(i7) ? null : cursor.getString(i7);
        int i8 = i + 6;
        String string5 = cursor.isNull(i8) ? null : cursor.getString(i8);
        int i9 = i + 7;
        Integer numValueOf = cursor.isNull(i9) ? null : Integer.valueOf(cursor.getInt(i9));
        int i10 = i + 8;
        String string6 = cursor.isNull(i10) ? null : cursor.getString(i10);
        int i11 = i + 9;
        String string7 = cursor.isNull(i11) ? null : cursor.getString(i11);
        int i12 = i + 10;
        Double dValueOf = cursor.isNull(i12) ? null : Double.valueOf(cursor.getDouble(i12));
        int i13 = i + 11;
        Double dValueOf2 = cursor.isNull(i13) ? null : Double.valueOf(cursor.getDouble(i13));
        int i14 = i + 12;
        String string8 = cursor.isNull(i14) ? null : cursor.getString(i14);
        int i15 = i + 13;
        String string9 = cursor.isNull(i15) ? null : cursor.getString(i15);
        int i16 = i + 14;
        String string10 = cursor.isNull(i16) ? null : cursor.getString(i16);
        int i17 = i + 15;
        String string11 = cursor.isNull(i17) ? null : cursor.getString(i17);
        int i18 = i + 16;
        String string12 = cursor.isNull(i18) ? null : cursor.getString(i18);
        int i19 = i + 17;
        Long lValueOf3 = cursor.isNull(i19) ? null : Long.valueOf(cursor.getLong(i19));
        int i20 = i + 18;
        String string13 = cursor.isNull(i20) ? null : cursor.getString(i20);
        int i21 = i + 19;
        String string14 = cursor.isNull(i21) ? null : cursor.getString(i21);
        int i22 = i + 20;
        return new InitInfo(lValueOf, string, string2, string3, lValueOf2, string4, string5, numValueOf, string6, string7, dValueOf, dValueOf2, string8, string9, string10, string11, string12, lValueOf3, string13, string14, cursor.isNull(i22) ? null : cursor.getString(i22));
    }

    @Override // org.greenrobot.greendao.a
    public void readEntity(Cursor cursor, InitInfo initInfo, int i) {
        int i2 = i + 0;
        initInfo.setId(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)));
        int i3 = i + 1;
        initInfo.setLogType(cursor.isNull(i3) ? null : cursor.getString(i3));
        int i4 = i + 2;
        initInfo.setUid(cursor.isNull(i4) ? null : cursor.getString(i4));
        int i5 = i + 3;
        initInfo.setUuid(cursor.isNull(i5) ? null : cursor.getString(i5));
        int i6 = i + 4;
        initInfo.setLaunchId(cursor.isNull(i6) ? null : Long.valueOf(cursor.getLong(i6)));
        int i7 = i + 5;
        initInfo.setUtmCnt_a(cursor.isNull(i7) ? null : cursor.getString(i7));
        int i8 = i + 6;
        initInfo.setLver(cursor.isNull(i8) ? null : cursor.getString(i8));
        int i9 = i + 7;
        initInfo.setPriority(cursor.isNull(i9) ? null : Integer.valueOf(cursor.getInt(i9)));
        int i10 = i + 8;
        initInfo.setBdata(cursor.isNull(i10) ? null : cursor.getString(i10));
        int i11 = i + 9;
        initInfo.setIpAdder(cursor.isNull(i11) ? null : cursor.getString(i11));
        int i12 = i + 10;
        initInfo.setLat(cursor.isNull(i12) ? null : Double.valueOf(cursor.getDouble(i12)));
        int i13 = i + 11;
        initInfo.setLng(cursor.isNull(i13) ? null : Double.valueOf(cursor.getDouble(i13)));
        int i14 = i + 12;
        initInfo.setPhoneModel(cursor.isNull(i14) ? null : cursor.getString(i14));
        int i15 = i + 13;
        initInfo.setCarrier(cursor.isNull(i15) ? null : cursor.getString(i15));
        int i16 = i + 14;
        initInfo.setNetwork(cursor.isNull(i16) ? null : cursor.getString(i16));
        int i17 = i + 15;
        initInfo.setScr(cursor.isNull(i17) ? null : cursor.getString(i17));
        int i18 = i + 16;
        initInfo.setOs(cursor.isNull(i18) ? null : cursor.getString(i18));
        int i19 = i + 17;
        initInfo.setCreateTime(cursor.isNull(i19) ? null : Long.valueOf(cursor.getLong(i19)));
        int i20 = i + 18;
        initInfo.setB(cursor.isNull(i20) ? null : cursor.getString(i20));
        int i21 = i + 19;
        initInfo.setUmEventId(cursor.isNull(i21) ? null : cursor.getString(i21));
        int i22 = i + 20;
        initInfo.setTech(cursor.isNull(i22) ? null : cursor.getString(i22));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.a
    public final void bindValues(SQLiteStatement sQLiteStatement, InitInfo initInfo) {
        sQLiteStatement.clearBindings();
        Long id = initInfo.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        String logType = initInfo.getLogType();
        if (logType != null) {
            sQLiteStatement.bindString(2, logType);
        }
        String uid = initInfo.getUid();
        if (uid != null) {
            sQLiteStatement.bindString(3, uid);
        }
        String uuid = initInfo.getUuid();
        if (uuid != null) {
            sQLiteStatement.bindString(4, uuid);
        }
        Long launchId = initInfo.getLaunchId();
        if (launchId != null) {
            sQLiteStatement.bindLong(5, launchId.longValue());
        }
        String utmCnt_a = initInfo.getUtmCnt_a();
        if (utmCnt_a != null) {
            sQLiteStatement.bindString(6, utmCnt_a);
        }
        String lver = initInfo.getLver();
        if (lver != null) {
            sQLiteStatement.bindString(7, lver);
        }
        if (initInfo.getPriority() != null) {
            sQLiteStatement.bindLong(8, r0.intValue());
        }
        String bdata = initInfo.getBdata();
        if (bdata != null) {
            sQLiteStatement.bindString(9, bdata);
        }
        String ipAdder = initInfo.getIpAdder();
        if (ipAdder != null) {
            sQLiteStatement.bindString(10, ipAdder);
        }
        Double lat = initInfo.getLat();
        if (lat != null) {
            sQLiteStatement.bindDouble(11, lat.doubleValue());
        }
        Double lng = initInfo.getLng();
        if (lng != null) {
            sQLiteStatement.bindDouble(12, lng.doubleValue());
        }
        String phoneModel = initInfo.getPhoneModel();
        if (phoneModel != null) {
            sQLiteStatement.bindString(13, phoneModel);
        }
        String carrier = initInfo.getCarrier();
        if (carrier != null) {
            sQLiteStatement.bindString(14, carrier);
        }
        String network = initInfo.getNetwork();
        if (network != null) {
            sQLiteStatement.bindString(15, network);
        }
        String scr = initInfo.getScr();
        if (scr != null) {
            sQLiteStatement.bindString(16, scr);
        }
        String os = initInfo.getOs();
        if (os != null) {
            sQLiteStatement.bindString(17, os);
        }
        Long createTime = initInfo.getCreateTime();
        if (createTime != null) {
            sQLiteStatement.bindLong(18, createTime.longValue());
        }
        String b2 = initInfo.getB();
        if (b2 != null) {
            sQLiteStatement.bindString(19, b2);
        }
        String umEventId = initInfo.getUmEventId();
        if (umEventId != null) {
            sQLiteStatement.bindString(20, umEventId);
        }
        String tech = initInfo.getTech();
        if (tech != null) {
            sQLiteStatement.bindString(21, tech);
        }
    }
}
