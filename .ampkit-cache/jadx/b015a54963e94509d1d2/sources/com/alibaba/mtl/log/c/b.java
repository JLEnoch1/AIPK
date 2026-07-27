package com.alibaba.mtl.log.c;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.alibaba.mtl.log.d.i;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.umeng.analytics.pro.bx;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    d f3260a;
    String ae = "SELECT count(*) FROM %s";
    String af = "DELETE FROM log where _id in ( select _id from log  ORDER BY _id ASC LIMIT %d )";

    protected b(Context context) {
        this.f3260a = new d(context);
    }

    @Override // com.alibaba.mtl.log.c.a
    public synchronized void c(String str, String str2) {
        d dVar;
        SQLiteDatabase writableDatabase = this.f3260a.getWritableDatabase();
        if (writableDatabase != null) {
            try {
                writableDatabase.delete("log", str + " < ?", new String[]{String.valueOf(str2)});
                dVar = this.f3260a;
            } catch (Throwable unused) {
                dVar = this.f3260a;
            }
            dVar.a(writableDatabase);
        } else {
            i.a("UTSqliteLogStore", "db is null");
        }
    }

    @Override // com.alibaba.mtl.log.c.a
    public synchronized void clear() {
        SQLiteDatabase writableDatabase = this.f3260a.getWritableDatabase();
        if (writableDatabase != null) {
            writableDatabase.delete("log", null, null);
            this.f3260a.a(writableDatabase);
        }
    }

    @Override // com.alibaba.mtl.log.c.a
    public void e(int i) {
        if (i <= 0) {
            return;
        }
        SQLiteDatabase writableDatabase = this.f3260a.getWritableDatabase();
        if (writableDatabase == null) {
            i.a("UTSqliteLogStore", "db is null");
        } else {
            try {
                writableDatabase.execSQL(String.format(this.af, Integer.valueOf(i)));
            } catch (Throwable unused) {
            }
            this.f3260a.a(writableDatabase);
        }
    }

    @Override // com.alibaba.mtl.log.c.a
    public synchronized int g() {
        int i;
        d dVar;
        SQLiteDatabase writableDatabase = this.f3260a.getWritableDatabase();
        i = 0;
        if (writableDatabase != null) {
            Cursor cursorRawQuery = null;
            try {
                cursorRawQuery = writableDatabase.rawQuery(String.format(this.ae, "log"), null);
                if (cursorRawQuery != null) {
                    cursorRawQuery.moveToFirst();
                    i = cursorRawQuery.getInt(0);
                }
                this.f3260a.a(cursorRawQuery);
                dVar = this.f3260a;
            } catch (Throwable unused) {
                this.f3260a.a(cursorRawQuery);
                dVar = this.f3260a;
            }
            dVar.a(writableDatabase);
        } else {
            i.a("UTSqliteLogStore", "db is null");
        }
        return i;
    }

    @Override // com.alibaba.mtl.log.c.a
    /* JADX INFO: renamed from: a */
    public synchronized boolean mo33a(List<com.alibaba.mtl.log.model.a> list) {
        boolean z = true;
        if (list != null) {
            if (list.size() != 0) {
                boolean z2 = false;
                SQLiteDatabase writableDatabase = null;
                try {
                    writableDatabase = this.f3260a.getWritableDatabase();
                    if (writableDatabase != null) {
                        writableDatabase.beginTransaction();
                        int i = 0;
                        while (true) {
                            try {
                                if (i >= list.size()) {
                                    break;
                                }
                                com.alibaba.mtl.log.model.a aVar = list.get(i);
                                if (aVar != null) {
                                    ContentValues contentValues = new ContentValues();
                                    contentValues.put("eventId", aVar.X);
                                    contentValues.put(RemoteMessageConst.Notification.PRIORITY, aVar.Y);
                                    contentValues.put("content", aVar.j());
                                    contentValues.put("time", aVar.aa);
                                    contentValues.put("_index", aVar.ab);
                                    long jInsert = writableDatabase.insert("log", "", contentValues);
                                    if (jInsert == -1) {
                                        z = false;
                                        break;
                                    }
                                    i.a("UTSqliteLogStore", "[insert] ", aVar.ab, " isSuccess:", Boolean.TRUE, "ret", Long.valueOf(jInsert));
                                }
                                i++;
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    i.a("UTSqliteLogStore", "insert error", th);
                                    com.alibaba.mtl.appmonitor.b.b.m29a(th);
                                    if (writableDatabase != null) {
                                        try {
                                            writableDatabase.setTransactionSuccessful();
                                        } catch (Throwable unused) {
                                        }
                                        try {
                                            writableDatabase.endTransaction();
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                    this.f3260a.a(writableDatabase);
                                    z2 = z;
                                } finally {
                                    if (writableDatabase != null) {
                                        try {
                                            writableDatabase.setTransactionSuccessful();
                                        } catch (Throwable unused3) {
                                        }
                                        try {
                                            writableDatabase.endTransaction();
                                        } catch (Throwable unused4) {
                                        }
                                    }
                                    this.f3260a.a(writableDatabase);
                                }
                            }
                        }
                        z2 = z;
                    } else {
                        i.a("UTSqliteLogStore", "db is null");
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z = false;
                }
                return z2;
            }
        }
        return true;
    }

    @Override // com.alibaba.mtl.log.c.a
    public synchronized int a(List<com.alibaba.mtl.log.model.a> list) {
        boolean z;
        int i;
        if (list != null) {
            if (list.size() != 0) {
                SQLiteDatabase writableDatabase = this.f3260a.getWritableDatabase();
                if (writableDatabase != null) {
                    try {
                        writableDatabase.beginTransaction();
                        z = true;
                        i = 0;
                        for (int i2 = 0; i2 < list.size(); i2++) {
                            long jDelete = writableDatabase.delete("log", "_id=?", new String[]{list.get(i2).id + ""});
                            if (jDelete <= 0) {
                                i.a("UTSqliteLogStore", "[delete]  ", Integer.valueOf(list.get(i2).id), " ret:", Long.valueOf(jDelete));
                                z = false;
                            } else if (!"6005".equalsIgnoreCase(list.get(i2).X)) {
                                i++;
                            }
                        }
                    } finally {
                        try {
                            writableDatabase.setTransactionSuccessful();
                        } catch (Throwable unused) {
                        }
                        try {
                            writableDatabase.endTransaction();
                        } catch (Throwable unused2) {
                        }
                        this.f3260a.a(writableDatabase);
                    }
                } else {
                    i.a("UTSqliteLogStore", "db is null");
                    z = false;
                    i = 0;
                }
                i.a("UTSqliteLogStore", "delete ", Integer.valueOf(list.size()), " isSuccess:", Boolean.valueOf(z));
                return i;
            }
        }
        return 0;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.alibaba.mtl.log.c.a
    public synchronized ArrayList<com.alibaba.mtl.log.model.a> a(String str, int i) {
        d dVar;
        ArrayList<com.alibaba.mtl.log.model.a> arrayList = null;
        Cursor cursorRawQuery = null;
        if (i <= 0) {
            return (ArrayList) Collections.EMPTY_LIST;
        }
        ArrayList<com.alibaba.mtl.log.model.a> arrayList2 = new ArrayList<>(i);
        try {
            SQLiteDatabase writableDatabase = this.f3260a.getWritableDatabase();
            if (writableDatabase != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("SELECT * FROM ");
                sb.append("log");
                if (!TextUtils.isEmpty(str)) {
                    sb.append(" WHERE ");
                    sb.append(str);
                }
                sb.append(" ORDER BY ");
                sb.append("time");
                sb.append(" ASC ");
                sb.append(" LIMIT ");
                sb.append(i + "");
                String string = sb.toString();
                i.a("UTSqliteLogStore", "sql:" + string);
                try {
                    cursorRawQuery = writableDatabase.rawQuery(string, null);
                    while (cursorRawQuery != null) {
                        if (!cursorRawQuery.moveToNext()) {
                            break;
                        }
                        com.alibaba.mtl.log.model.a aVar = new com.alibaba.mtl.log.model.a();
                        i.a("UTSqliteLogStore", "pos", Integer.valueOf(cursorRawQuery.getPosition()), "count", Integer.valueOf(cursorRawQuery.getCount()));
                        aVar.id = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex(bx.d));
                        aVar.X = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("eventId"));
                        aVar.Y = cursorRawQuery.getString(cursorRawQuery.getColumnIndex(RemoteMessageConst.Notification.PRIORITY));
                        aVar.l(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("content")));
                        aVar.aa = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("time"));
                        try {
                            aVar.ab = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("_index"));
                        } catch (Throwable unused) {
                        }
                        arrayList2.add(aVar);
                    }
                    this.f3260a.a(cursorRawQuery);
                    dVar = this.f3260a;
                } catch (Throwable th) {
                    try {
                        i.a("UTSqliteLogStore", "[get]", th);
                        this.f3260a.a(cursorRawQuery);
                        dVar = this.f3260a;
                    } catch (Throwable th2) {
                        this.f3260a.a(cursorRawQuery);
                        this.f3260a.a(writableDatabase);
                        throw th2;
                    }
                }
                dVar.a(writableDatabase);
            } else {
                i.a("UTSqliteLogStore", "db is null");
            }
        } catch (Throwable unused2) {
            arrayList = arrayList2;
            arrayList2 = arrayList;
        }
        return arrayList2;
    }
}
