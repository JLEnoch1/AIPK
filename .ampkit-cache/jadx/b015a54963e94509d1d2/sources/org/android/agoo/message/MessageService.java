package org.android.agoo.message;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Bundle;
import android.text.TextUtils;
import com.baidu.location.LocationConst;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.accs.utl.UTMini;
import com.umeng.analytics.pro.bt;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.common.MsgDO;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class MessageService {
    public static final String MSG_ACCS_NOTIFY_CLICK = "8";
    public static final String MSG_ACCS_NOTIFY_DISMISS = "9";
    public static final String MSG_ACCS_READY_REPORT = "4";
    public static final String MSG_DB_COMPLETE = "100";
    public static final String MSG_DB_NOTIFY_CLICK = "2";
    public static final String MSG_DB_NOTIFY_DISMISS = "3";
    public static final String MSG_DB_NOTIFY_REACHED = "1";
    public static final String MSG_DB_READY_REPORT = "0";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f24957a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Map<String, Integer> f24958c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile SQLiteOpenHelper f24959b = null;

    private static class a extends SQLiteOpenHelper {
        public a(Context context) {
            super(context, "emas_message_accs_db", (SQLiteDatabase.CursorFactory) null, 4);
        }

        private void a(SQLiteDatabase sQLiteDatabase) {
            try {
                sQLiteDatabase.execSQL("ALTER TABLE message ADD COLUMN task_id TEXT");
            } catch (Throwable th) {
                ALog.e("MessageService", "insert task_id column fail ", th, new Object[0]);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public SQLiteDatabase getWritableDatabase() {
            if (AdapterUtilityImpl.checkIsWritable(super.getWritableDatabase().getPath(), 102400)) {
                return super.getWritableDatabase();
            }
            return null;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            if (sQLiteDatabase != null) {
                try {
                    sQLiteDatabase.execSQL("create table message(id text UNIQUE not null,state integer,body_code integer,report long,target_time long,interval integer,type text,message text,notify integer,create_time date,task_id text);");
                    sQLiteDatabase.execSQL("CREATE INDEX id_index ON message(id)");
                    sQLiteDatabase.execSQL("CREATE INDEX body_code_index ON message(body_code)");
                    sQLiteDatabase.execSQL("create table accs_message(id text UNIQUE not null,state text,message text,create_time date);");
                } catch (Throwable th) {
                    ALog.e("MessageService", "messagedbhelper create", th, new Object[0]);
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            while (i < i2) {
                if (i == 3) {
                    a(sQLiteDatabase);
                } else {
                    if (sQLiteDatabase != null) {
                        try {
                            sQLiteDatabase.execSQL("delete from message where create_time< date('now','-7 day') and state=1");
                            try {
                                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS accs_message");
                                sQLiteDatabase.execSQL("create table accs_message(id text UNIQUE not null,state text,message text,create_time date);");
                            } catch (Throwable th) {
                                ALog.e("MessageService", "MessageService onUpgrade is error", th, new Object[0]);
                            }
                        } finally {
                            try {
                            } catch (Throwable th2) {
                            }
                        }
                    } else {
                        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS accs_message");
                        sQLiteDatabase.execSQL("create table accs_message(id text UNIQUE not null,state text,message text,create_time date);");
                    }
                }
                i++;
            }
        }
    }

    private String b(String str) {
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split("&&");
            if (strArrSplit.length > 1) {
                return strArrSplit[1];
            }
        }
        return "";
    }

    public void a(Context context) {
        f24958c = new HashMap();
        f24957a = context;
        this.f24959b = new a(context);
    }

    public void deleteCacheMessage() {
        SQLiteDatabase writableDatabase = null;
        try {
            writableDatabase = this.f24959b.getWritableDatabase();
            if (writableDatabase == null) {
                if (writableDatabase != null) {
                    try {
                        writableDatabase.close();
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                return;
            }
            writableDatabase.execSQL("delete from message where create_time< date('now','-7 day') and state=1");
            writableDatabase.execSQL("delete from accs_message where create_time< date('now','-1 day') ");
        } catch (Throwable th) {
            try {
                ALog.e("MessageService", "deleteCacheMessage sql Throwable", th, new Object[0]);
                if (0 == 0) {
                    return;
                }
            } catch (Throwable th2) {
                if (0 != 0) {
                    try {
                        writableDatabase.close();
                    } catch (Throwable unused2) {
                    }
                }
                throw th2;
            }
        }
        try {
            writableDatabase.close();
        } catch (Throwable unused3) {
        }
    }

    public void a(String str, String str2) {
        if (ALog.isPrintLog(ALog.Level.I)) {
            ALog.i("MessageService", "updateAccsMessage sqlite3--->[" + str + ",state=" + str2 + "]", new Object[0]);
        }
        SQLiteDatabase writableDatabase = null;
        try {
        } catch (Throwable th) {
            try {
                if (ALog.isPrintLog(ALog.Level.E)) {
                    ALog.e("MessageService", "updateAccsMessage error,e--->[" + th + "],ex=" + th.getStackTrace().toString(), new Object[0]);
                }
                UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, "accs.add_agoo_message", AdapterUtilityImpl.getDeviceId(f24957a), "updateAccsMessageFailed", th.toString());
                if (0 == 0) {
                    return;
                }
            } finally {
                if (0 != 0) {
                    writableDatabase.close();
                }
            }
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            writableDatabase = this.f24959b.getWritableDatabase();
            if (writableDatabase == null) {
                if (writableDatabase != null) {
                    return;
                } else {
                    return;
                }
            } else if (TextUtils.equals(str2, "1")) {
                writableDatabase.execSQL("UPDATE accs_message set state = ? where id = ? and state = ?", new Object[]{str2, str, "0"});
            } else {
                writableDatabase.execSQL("UPDATE accs_message set state = ? where id = ?", new Object[]{str2, str});
            }
            writableDatabase.close();
        }
    }

    private MsgDO b(String str, String str2) {
        boolean z;
        ALog.Level level = ALog.Level.I;
        if (ALog.isPrintLog(level)) {
            ALog.i("MessageService", "msgReceive,message--->[" + str + "],utdid=" + AdapterUtilityImpl.getDeviceId(f24957a), new Object[0]);
        }
        String string = null;
        if (TextUtils.isEmpty(str)) {
            UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, "accs.dealMessage", AdapterUtilityImpl.getDeviceId(f24957a), "message==null");
            if (ALog.isPrintLog(level)) {
                ALog.i("MessageService", "handleMessage message==null,utdid=" + AdapterUtilityImpl.getDeviceId(f24957a), new Object[0]);
            }
            return null;
        }
        MsgDO msgDO = new MsgDO();
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            new Bundle();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                if (jSONObject != null) {
                    String string2 = jSONObject.getString("p");
                    String string3 = jSONObject.getString(bt.aA);
                    String string4 = jSONObject.getString("b");
                    long j = jSONObject.getLong("f");
                    if (!jSONObject.isNull("ext")) {
                        string = jSONObject.getString("ext");
                    }
                    int i2 = length - 1;
                    msgDO.msgIds = string3;
                    msgDO.extData = string;
                    msgDO.messageSource = "accs";
                    msgDO.type = "cache";
                    if (TextUtils.isEmpty(string4)) {
                        msgDO.errorCode = AgooConstants.ACK_BODY_NULL;
                    } else if (TextUtils.isEmpty(string2)) {
                        msgDO.errorCode = AgooConstants.ACK_PACK_NULL;
                    } else if (j == -1) {
                        msgDO.errorCode = AgooConstants.ACK_FLAG_NULL;
                    } else if (!a(f24957a, string2)) {
                        ALog.d("MessageService", "ondata checkpackage is del,pack=" + string2, new Object[0]);
                        UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, "accs.dealMessage", AdapterUtilityImpl.getDeviceId(f24957a), "deletePack", string2);
                        msgDO.removePacks = string2;
                    } else {
                        String string5 = a(j, msgDO).getString(AgooConstants.MESSAGE_ENCRYPTED);
                        if (!f24957a.getPackageName().equals(string2)) {
                            z = true;
                        } else if (TextUtils.equals(Integer.toString(0), string5) || TextUtils.equals(Integer.toString(4), string5)) {
                            z = false;
                        } else {
                            msgDO.errorCode = AgooConstants.ACK_PACK_ERROR;
                            ALog.e("MessageService", "error encrypted: " + string5, new Object[0]);
                        }
                        msgDO.agooFlag = z;
                        if (!TextUtils.isEmpty(str2)) {
                            msgDO.msgStatus = str2;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            if (ALog.isPrintLog(ALog.Level.E)) {
                ALog.e("MessageService", "createMsg is error,e: " + th, new Object[0]);
            }
        }
        return msgDO;
    }

    public void a(String str, String str2, String str3) {
        Cursor cursor;
        if (ALog.isPrintLog(ALog.Level.I)) {
            ALog.i("MessageService", "addAccsMessage sqlite3--->[" + str + ",message=" + str2 + ",state=" + str3 + "]", new Object[0]);
        }
        SQLiteDatabase sQLiteDatabase = null;
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                SQLiteDatabase writableDatabase = this.f24959b.getWritableDatabase();
                if (writableDatabase == null) {
                    if (writableDatabase != null) {
                        writableDatabase.close();
                        return;
                    }
                    return;
                }
                try {
                    Cursor cursorRawQuery = writableDatabase.rawQuery("select count(1) from accs_message where id = ?", new String[]{str});
                    if (cursorRawQuery != null && cursorRawQuery.moveToFirst() && cursorRawQuery.getInt(0) > 0) {
                        cursorRawQuery.close();
                        cursorRawQuery.close();
                        writableDatabase.close();
                    } else {
                        writableDatabase.execSQL("INSERT INTO accs_message VALUES(?,?,?,date('now'))", new Object[]{str, str3, str2});
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        writableDatabase.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = null;
                    sQLiteDatabase = writableDatabase;
                    try {
                        if (ALog.isPrintLog(ALog.Level.E)) {
                            ALog.e("MessageService", "addAccsMessage error,e--->[" + th + "],ex=" + a(th), new Object[0]);
                        }
                        UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, "accs.add_agoo_message", AdapterUtilityImpl.getDeviceId(f24957a), "addAccsMessageFailed", th.toString());
                    } finally {
                        if (cursor != null) {
                            cursor.close();
                        }
                        if (sQLiteDatabase != null) {
                            sQLiteDatabase.close();
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            cursor = null;
        }
    }

    private String a(Throwable th) {
        StringBuilder sb = new StringBuilder();
        StackTraceElement[] stackTrace = th.getStackTrace();
        if (stackTrace != null && stackTrace.length > 0) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                sb.append(stackTraceElement.toString());
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    public void a(String str, String str2, String str3, int i) {
        a(str, str2, str3, 1, -1L, -1, i);
    }

    private void a(String str, String str2, String str3, int i, long j, int i2, int i3) {
        Throwable th;
        int iHashCode;
        String str4;
        StringBuilder sb = new StringBuilder();
        sb.append("add sqlite3--->[");
        sb.append(str);
        sb.append("]");
        ALog.d("MessageService", sb.toString(), new Object[0]);
        SQLiteDatabase sQLiteDatabase = null;
        try {
            String str5 = "";
            if (TextUtils.isEmpty(str2)) {
                str4 = "";
                iHashCode = -1;
            } else {
                iHashCode = str2.hashCode();
                str4 = str2;
            }
            if (!TextUtils.isEmpty(str3)) {
                str5 = str3;
            }
            String strB = b(str);
            if (!TextUtils.isEmpty(strB)) {
                f24958c.put(strB, Integer.valueOf(iHashCode));
                if (ALog.isPrintLog(ALog.Level.I)) {
                    ALog.i("MessageService", "addMessage,taskId=" + strB + ",messageStores＝" + f24958c.toString(), new Object[0]);
                }
            }
            try {
                SQLiteDatabase writableDatabase = this.f24959b.getWritableDatabase();
                if (writableDatabase == null) {
                    if (writableDatabase != null) {
                        try {
                            writableDatabase.close();
                            return;
                        } catch (Throwable th2) {
                            if (ALog.isPrintLog(ALog.Level.E)) {
                                ALog.e("MessageService", "addMessage,db.close(),error,e--->[" + th2 + "]", new Object[0]);
                            }
                            UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, "accs.add_agoo_message", AdapterUtilityImpl.getDeviceId(f24957a), "addMessageDBcloseFailed", th2.toString());
                            return;
                        }
                    }
                    return;
                }
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("id", str);
                    contentValues.put(LocationConst.HDYawConst.KEY_HD_YAW_STATE, Integer.valueOf(i));
                    contentValues.put("body_code", Integer.valueOf(iHashCode));
                    contentValues.put(AgooConstants.MESSAGE_REPORT, (Integer) 0);
                    contentValues.put("target_time", Long.valueOf(j));
                    contentValues.put("interval", Integer.valueOf(i2));
                    contentValues.put("type", str5);
                    contentValues.put("message", str4);
                    contentValues.put(AgooConstants.MESSAGE_NOTIFICATION, Integer.valueOf(i3));
                    contentValues.put("create_time", new SimpleDateFormat("yyyy-MM-dd", Locale.CHINA).format(new Date()));
                    contentValues.put("task_id", strB);
                    writableDatabase.insert("message", null, contentValues);
                    if (ALog.isPrintLog(ALog.Level.D)) {
                        ALog.d("MessageService", "addMessage to db success", new Object[0]);
                    }
                    try {
                        writableDatabase.close();
                    } catch (Throwable th3) {
                        th = th3;
                        if (ALog.isPrintLog(ALog.Level.E)) {
                            ALog.e("MessageService", "addMessage,db.close(),error,e--->[" + th + "]", new Object[0]);
                        }
                        UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, "accs.add_agoo_message", AdapterUtilityImpl.getDeviceId(f24957a), "addMessageDBcloseFailed", th.toString());
                    }
                } catch (Throwable th4) {
                    th = th4;
                    sQLiteDatabase = writableDatabase;
                    try {
                        if (ALog.isPrintLog(ALog.Level.E)) {
                            ALog.e("MessageService", "addMessage error,e--->[" + th + "]", new Object[0]);
                        }
                        UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, "accs.add_agoo_message", AdapterUtilityImpl.getDeviceId(f24957a), "addMessageFailed", th.toString());
                        if (sQLiteDatabase != null) {
                            try {
                                sQLiteDatabase.close();
                            } catch (Throwable th5) {
                                th = th5;
                                if (ALog.isPrintLog(ALog.Level.E)) {
                                    ALog.e("MessageService", "addMessage,db.close(),error,e--->[" + th + "]", new Object[0]);
                                }
                                UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, "accs.add_agoo_message", AdapterUtilityImpl.getDeviceId(f24957a), "addMessageDBcloseFailed", th.toString());
                            }
                        }
                    } finally {
                    }
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0144 A[Catch: all -> 0x0187, TRY_LEAVE, TryCatch #4 {all -> 0x0187, blocks: (B:59:0x013c, B:61:0x0144), top: B:94:0x013c }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0165 A[Catch: all -> 0x0161, TRY_LEAVE, TryCatch #0 {all -> 0x0161, blocks: (B:63:0x015d, B:67:0x0165), top: B:86:0x015d }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x015d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ArrayList<MsgDO> a() {
        Cursor cursor;
        SQLiteDatabase readableDatabase;
        ArrayList<MsgDO> arrayList;
        int i;
        int i2;
        String str;
        try {
            readableDatabase = this.f24959b.getReadableDatabase();
        } catch (Throwable th) {
            th = th;
            cursor = null;
            readableDatabase = null;
        }
        if (readableDatabase == null) {
            if (readableDatabase != null) {
                try {
                    readableDatabase.close();
                } catch (Throwable th2) {
                    if (ALog.isPrintLog(ALog.Level.E)) {
                        ALog.e("MessageService", "getUnReportMsg close cursor or db, e: " + th2, new Object[0]);
                    }
                }
            }
            return null;
        }
        try {
            arrayList = new ArrayList<>();
            try {
                Cursor cursorRawQuery = readableDatabase.rawQuery("select * from accs_message where state = ? or state = ? or state = ?", new String[]{"0", "2", "3"});
                if (cursorRawQuery != null) {
                    try {
                        int columnIndex = cursorRawQuery.getColumnIndex("id");
                        int columnIndex2 = cursorRawQuery.getColumnIndex(LocationConst.HDYawConst.KEY_HD_YAW_STATE);
                        int columnIndex3 = cursorRawQuery.getColumnIndex("message");
                        int columnIndex4 = cursorRawQuery.getColumnIndex("create_time");
                        while (cursorRawQuery.moveToNext() && !TextUtils.isEmpty(cursorRawQuery.getString(columnIndex3))) {
                            String string = cursorRawQuery.getString(columnIndex2);
                            String string2 = cursorRawQuery.getString(columnIndex3);
                            if (ALog.isPrintLog(ALog.Level.I)) {
                                StringBuilder sb = new StringBuilder();
                                i2 = columnIndex2;
                                sb.append("state: ");
                                sb.append(string);
                                sb.append(" ,cursor.message:");
                                sb.append(string2);
                                sb.append(" ,cursor.id:");
                                sb.append(cursorRawQuery.getString(columnIndex));
                                sb.append(" ,cursor.time:");
                                sb.append(cursorRawQuery.getString(columnIndex4));
                                i = columnIndex;
                                ALog.i("MessageService", sb.toString(), new Object[0]);
                            } else {
                                i = columnIndex;
                                i2 = columnIndex2;
                            }
                            if (TextUtils.equals("0", string)) {
                                str = "4";
                            } else if (TextUtils.equals("2", string)) {
                                str = "8";
                            } else {
                                str = TextUtils.equals("3", string) ? "9" : null;
                            }
                            new MsgDO();
                            if (!TextUtils.isEmpty(string2) && !TextUtils.isEmpty(str)) {
                                MsgDO msgDOB = b(string2, str);
                                msgDOB.messageSource = "cache";
                                arrayList.add(msgDOB);
                            }
                            columnIndex2 = i2;
                            columnIndex = i;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        cursor = cursorRawQuery;
                        try {
                            if (ALog.isPrintLog(ALog.Level.E)) {
                                ALog.e("MessageService", "getUnReportMsg, e: " + th, new Object[0]);
                            }
                            if (cursor != null) {
                                try {
                                    cursor.close();
                                } catch (Throwable th4) {
                                    if (ALog.isPrintLog(ALog.Level.E)) {
                                        ALog.e("MessageService", "getUnReportMsg close cursor or db, e: " + th4, new Object[0]);
                                    }
                                }
                            }
                            if (readableDatabase != null) {
                                readableDatabase.close();
                            }
                        } finally {
                        }
                    }
                }
                if (cursorRawQuery != null) {
                    try {
                        cursorRawQuery.close();
                    } catch (Throwable th5) {
                        if (ALog.isPrintLog(ALog.Level.E)) {
                            ALog.e("MessageService", "getUnReportMsg close cursor or db, e: " + th5, new Object[0]);
                        }
                    }
                }
                readableDatabase.close();
            } catch (Throwable th6) {
                th = th6;
                cursor = null;
            }
        } catch (Throwable th7) {
            th = th7;
            cursor = null;
            arrayList = null;
            if (ALog.isPrintLog(ALog.Level.E)) {
            }
            if (cursor != null) {
            }
            if (readableDatabase != null) {
            }
            return arrayList;
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean a(String str) {
        SQLiteDatabase readableDatabase;
        String strB = b(str);
        boolean z = true;
        if (f24958c.containsKey(strB)) {
            if (ALog.isPrintLog(ALog.Level.E)) {
                ALog.e("MessageService", "hasMessageDuplicate,taskId=" + strB, new Object[0]);
            }
            return true;
        }
        Cursor cursorQuery = null;
        try {
            readableDatabase = this.f24959b.getReadableDatabase();
            if (readableDatabase == null) {
                if (readableDatabase != null) {
                    try {
                        readableDatabase.close();
                    } catch (Throwable unused) {
                    }
                }
                return false;
            }
            try {
                cursorQuery = readableDatabase.query("message", new String[]{"id"}, "id = ? OR task_id = ?", new String[]{str, strB}, null, null, null);
                if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                    z = false;
                } else if (TextUtils.isEmpty(cursorQuery.getString(cursorQuery.getColumnIndex("id")))) {
                }
                if (cursorQuery != null) {
                    try {
                        cursorQuery.close();
                    } catch (Throwable unused2) {
                    }
                }
                readableDatabase.close();
                return z;
            } catch (Throwable th) {
                th = th;
                try {
                    if (ALog.isPrintLog(ALog.Level.E)) {
                        ALog.e("MessageService", "hasMessageDuplicate error,e--->[" + th + "]", new Object[0]);
                    }
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Throwable unused3) {
                            return false;
                        }
                    }
                } finally {
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Throwable unused4) {
                        }
                    }
                    if (readableDatabase != null) {
                        readableDatabase.close();
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            readableDatabase = null;
        }
    }

    public static boolean a(Context context, String str) {
        return context.getPackageManager().getApplicationInfo(str, 0) != null;
    }

    private static Bundle a(long j, MsgDO msgDO) {
        Bundle bundle = new Bundle();
        try {
            char[] charArray = Long.toBinaryString(j).toCharArray();
            if (charArray != null && 8 <= charArray.length) {
                if (8 <= charArray.length) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("");
                    sb.append(Integer.parseInt("" + charArray[1] + charArray[2] + charArray[3] + charArray[4], 2));
                    bundle.putString(AgooConstants.MESSAGE_ENCRYPTED, sb.toString());
                    if (charArray[6] == '1') {
                        bundle.putString(AgooConstants.MESSAGE_REPORT, "1");
                        msgDO.reportStr = "1";
                    }
                    if (charArray[7] == '1') {
                        bundle.putString(AgooConstants.MESSAGE_NOTIFICATION, "1");
                    }
                }
                if (9 <= charArray.length && charArray[8] == '1') {
                    bundle.putString(AgooConstants.MESSAGE_HAS_TEST, "1");
                }
                if (10 <= charArray.length && charArray[9] == '1') {
                    bundle.putString(AgooConstants.MESSAGE_DUPLICATE, "1");
                }
                if (11 <= charArray.length && charArray[10] == '1') {
                    bundle.putInt("popup", 1);
                }
            }
        } catch (Throwable unused) {
        }
        return bundle;
    }
}
