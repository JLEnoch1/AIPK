package com.zcy.gov.log.greendao;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import com.huawei.hms.push.constant.RemoteMessageConst;
import defpackage.a23;
import defpackage.a70;
import defpackage.m80;
import defpackage.p80;
import org.greenrobot.greendao.a;
import xyz.adscope.common.network.cookie.db.Field;

/* JADX INFO: loaded from: classes5.dex */
public class PriorityConfigDao extends a<PriorityConfig, Long> {
    public static final String TABLENAME = "PRIORITY_CONFIG";

    public static class Properties {
        public static final a23 Id = new a23(0, Long.class, "id", true, "ID");
        public static final a23 Type = new a23(1, String.class, "type", false, "TYPE");
        public static final a23 Name = new a23(2, String.class, "name", false, Field.NAME);
        public static final a23 Priority = new a23(3, Integer.class, RemoteMessageConst.Notification.PRIORITY, false, "PRIORITY");
    }

    public PriorityConfigDao(a70 a70Var) {
        super(a70Var);
    }

    public static void createTable(m80 m80Var, boolean z) {
        m80Var.execSQL("CREATE TABLE " + (z ? "IF NOT EXISTS " : "") + "\"PRIORITY_CONFIG\" (\"ID\" INTEGER PRIMARY KEY AUTOINCREMENT ,\"TYPE\" TEXT,\"NAME\" TEXT,\"PRIORITY\" INTEGER);");
    }

    public static void dropTable(m80 m80Var, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("DROP TABLE ");
        sb.append(z ? "IF EXISTS " : "");
        sb.append("\"PRIORITY_CONFIG\"");
        m80Var.execSQL(sb.toString());
    }

    @Override // org.greenrobot.greendao.a
    protected final boolean isEntityUpdateable() {
        return true;
    }

    public PriorityConfigDao(a70 a70Var, DaoSession daoSession) {
        super(a70Var, daoSession);
    }

    @Override // org.greenrobot.greendao.a
    public Long getKey(PriorityConfig priorityConfig) {
        if (priorityConfig != null) {
            return priorityConfig.getId();
        }
        return null;
    }

    @Override // org.greenrobot.greendao.a
    public boolean hasKey(PriorityConfig priorityConfig) {
        return priorityConfig.getId() != null;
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
    public final Long updateKeyAfterInsert(PriorityConfig priorityConfig, long j) {
        priorityConfig.setId(Long.valueOf(j));
        return Long.valueOf(j);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.a
    public final void bindValues(p80 p80Var, PriorityConfig priorityConfig) {
        p80Var.g();
        Long id = priorityConfig.getId();
        if (id != null) {
            p80Var.f(1, id.longValue());
        }
        String type = priorityConfig.getType();
        if (type != null) {
            p80Var.e(2, type);
        }
        String name = priorityConfig.getName();
        if (name != null) {
            p80Var.e(3, name);
        }
        if (priorityConfig.getPriority() != null) {
            p80Var.f(4, r6.intValue());
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.greenrobot.greendao.a
    public PriorityConfig readEntity(Cursor cursor, int i) {
        int i2 = i + 0;
        int i3 = i + 1;
        int i4 = i + 2;
        int i5 = i + 3;
        return new PriorityConfig(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)), cursor.isNull(i3) ? null : cursor.getString(i3), cursor.isNull(i4) ? null : cursor.getString(i4), cursor.isNull(i5) ? null : Integer.valueOf(cursor.getInt(i5)));
    }

    @Override // org.greenrobot.greendao.a
    public void readEntity(Cursor cursor, PriorityConfig priorityConfig, int i) {
        int i2 = i + 0;
        priorityConfig.setId(cursor.isNull(i2) ? null : Long.valueOf(cursor.getLong(i2)));
        int i3 = i + 1;
        priorityConfig.setType(cursor.isNull(i3) ? null : cursor.getString(i3));
        int i4 = i + 2;
        priorityConfig.setName(cursor.isNull(i4) ? null : cursor.getString(i4));
        int i5 = i + 3;
        priorityConfig.setPriority(cursor.isNull(i5) ? null : Integer.valueOf(cursor.getInt(i5)));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.greenrobot.greendao.a
    public final void bindValues(SQLiteStatement sQLiteStatement, PriorityConfig priorityConfig) {
        sQLiteStatement.clearBindings();
        Long id = priorityConfig.getId();
        if (id != null) {
            sQLiteStatement.bindLong(1, id.longValue());
        }
        String type = priorityConfig.getType();
        if (type != null) {
            sQLiteStatement.bindString(2, type);
        }
        String name = priorityConfig.getName();
        if (name != null) {
            sQLiteStatement.bindString(3, name);
        }
        if (priorityConfig.getPriority() != null) {
            sQLiteStatement.bindLong(4, r6.intValue());
        }
    }
}
