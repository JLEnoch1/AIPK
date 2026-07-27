package xyz.adscope.common.v2.persistent.db;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import xyz.adscope.common.v2.log.SDKLog;
import xyz.adscope.common.v2.model.IDatabaseModel;

/* JADX INFO: loaded from: classes6.dex */
public abstract class IBaseDbHelper implements IBaseDBOperator {
    protected static final String CONDITION_EQUALS = " = ";
    protected static final String CONDITION_GREATER_THEN = " > ";
    public static final String CONDITION_IN = " IN ";
    protected static final String CONDITION_LESS_THEN = " < ";
    private static final String DB_SUFFIX = ".db";
    protected static final int DEFAULT_DB_VERSION = 1;
    public static final String PLACE_HOLDER_TABLE_NAME = "TABLE_NAME";
    private static final String TABLE_NAME_FORMAT = "t_%s_%s";
    private static final String TAG = "IBaseDbHelper";
    private static final String WHERE_CUSTOM_FORMAT = " %s %s ? ";
    private final List<Class<? extends IDatabaseModel>> mAcceptModel;
    private final String mFinalDbName = parseFinalDbName();
    private final DbOpenHelper mOpenHelper;
    private final Map<Class<? extends IDatabaseModel>, String> mTableNameMapping;
    private final SQLiteDatabase mWriteAble;

    private class DbOpenHelper extends SQLiteOpenHelper {
        private void createTable(SQLiteDatabase sQLiteDatabase, Map<Class<? extends IDatabaseModel>, String> map) {
            if (map == null || map.isEmpty()) {
                return;
            }
            SDKLog.d(IBaseDbHelper.TAG, "建表..." + map.size());
            for (Map.Entry<Class<? extends IDatabaseModel>, String> entry : map.entrySet()) {
                try {
                    IDatabaseModel iDatabaseModelNewInstance = entry.getKey().newInstance();
                    if (iDatabaseModelNewInstance.getColumns() != null) {
                        IBaseDbHelper.this.createTableByModel(sQLiteDatabase, entry.getValue(), iDatabaseModelNewInstance.getColumns());
                    }
                } catch (IllegalAccessException | InstantiationException e) {
                    SDKLog.stack(e);
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            SDKLog.d(IBaseDbHelper.TAG, "数据库创建...");
            createTable(sQLiteDatabase, IBaseDbHelper.this.mTableNameMapping);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            IBaseDbHelper.this.upgrade(sQLiteDatabase, i, i2);
            SDKLog.d(IBaseDbHelper.TAG, "数据库更新... old " + i + " new " + i2);
            if (i < i2) {
                createTable(sQLiteDatabase, IBaseDbHelper.this.mTableNameMapping);
            }
        }

        private DbOpenHelper(Context context) {
            super(context, IBaseDbHelper.this.mFinalDbName, IBaseDbHelper.this.getFactory(), IBaseDbHelper.this.getDbVersion());
        }
    }

    public IBaseDbHelper(Context context) {
        Context applicationContext = context.getApplicationContext();
        List<Class<? extends IDatabaseModel>> listAcceptTable = acceptTable();
        this.mAcceptModel = listAcceptTable;
        this.mTableNameMapping = createMappingByModel(listAcceptTable);
        DbOpenHelper dbOpenHelper = new DbOpenHelper(applicationContext);
        this.mOpenHelper = dbOpenHelper;
        this.mWriteAble = dbOpenHelper.getWritableDatabase();
    }

    private Map<Class<? extends IDatabaseModel>, String> createMappingByModel(List<Class<? extends IDatabaseModel>> list) {
        SDKLog.d(TAG, "创建数据库映射..." + list.size());
        if (list.isEmpty()) {
            return new HashMap();
        }
        HashMap map = new HashMap();
        for (Class<? extends IDatabaseModel> cls : list) {
            map.put(cls, parseTableName(cls));
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createTableByModel(SQLiteDatabase sQLiteDatabase, String str, String[] strArr) {
        if (sQLiteDatabase == null || strArr == null || strArr.length <= 0) {
            return;
        }
        try {
            sQLiteDatabase.beginTransaction();
            StringBuilder sb = new StringBuilder();
            sb.append("create table ");
            sb.append(str);
            sb.append("(");
            sb.append("id");
            sb.append(" integer primary key autoincrement, ");
            for (String str2 : strArr) {
                sb.append(" ");
                sb.append(str2);
                sb.append(" nvarchar, ");
            }
            sb.setCharAt(sb.lastIndexOf(Constants.ACCEPT_TIME_SEPARATOR_SP), ')');
            sQLiteDatabase.execSQL(sb.toString());
            sQLiteDatabase.setTransactionSuccessful();
        } catch (Throwable th) {
            try {
                SDKLog.stack(th);
            } finally {
                sQLiteDatabase.endTransaction();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean isAcceptModel(IDatabaseModel iDatabaseModel) {
        if (iDatabaseModel != null) {
            return isAcceptModel((Class<? extends IDatabaseModel>) iDatabaseModel.getClass());
        }
        return false;
    }

    private boolean isContentValuesValid(IDatabaseModel iDatabaseModel) {
        return (iDatabaseModel == null || iDatabaseModel.getContentValuesStruct() == null || iDatabaseModel.getContentValuesStruct().size() <= 0) ? false : true;
    }

    private String parseFinalDbName() {
        StringBuilder sb = new StringBuilder();
        String strCreateDBNameWithoutSuffix = createDBNameWithoutSuffix();
        if (!TextUtils.isEmpty(strCreateDBNameWithoutSuffix) && strCreateDBNameWithoutSuffix.lastIndexOf(".") > 0) {
            strCreateDBNameWithoutSuffix = strCreateDBNameWithoutSuffix.substring(strCreateDBNameWithoutSuffix.lastIndexOf(".") + 1);
        }
        sb.append("scope_");
        sb.append(strCreateDBNameWithoutSuffix);
        sb.append(HXBridgeUtil.UNDERLINE_STR);
        sb.append(".db");
        return sb.toString();
    }

    private String parseTableName(Class<? extends IDatabaseModel> cls) {
        return String.format(TABLE_NAME_FORMAT, createDBNameWithoutSuffix(), cls.getSimpleName());
    }

    protected abstract List<Class<? extends IDatabaseModel>> acceptTable();

    protected abstract String createDBNameWithoutSuffix();

    @Override // xyz.adscope.common.v2.persistent.db.IBaseDBOperator
    public synchronized int delete(Class<? extends IDatabaseModel> cls, String str, String[] strArr) {
        if (!isAcceptModel(cls)) {
            return -1;
        }
        return this.mWriteAble.delete(this.mTableNameMapping.get(cls), str, strArr);
    }

    @Override // xyz.adscope.common.v2.persistent.db.IBaseDBOperator
    public synchronized int deleteBetweenPrimaryKey(Class<? extends IDatabaseModel> cls, long[] jArr) {
        if (jArr == null) {
            return -1;
        }
        if (jArr.length < 2) {
            return deleteInPrimaryKey(cls, jArr);
        }
        Arrays.sort(jArr);
        return delete(cls, whereBetweenAnd("id"), new String[]{String.valueOf(jArr[0]), String.valueOf(jArr[jArr.length - 1])});
    }

    @Override // xyz.adscope.common.v2.persistent.db.IBaseDBOperator
    public synchronized int deleteByPrimaryKey(Class<? extends IDatabaseModel> cls, long j) {
        return delete(cls, whereEquals("id"), new String[]{String.valueOf(j)});
    }

    @Override // xyz.adscope.common.v2.persistent.db.IBaseDBOperator
    public int deleteEqualWhere(Class<? extends IDatabaseModel> cls, String str, String str2) {
        if (isAcceptModel(cls)) {
            return this.mWriteAble.delete(this.mTableNameMapping.get(cls), whereEquals(str), new String[]{str2});
        }
        return -1;
    }

    @Override // xyz.adscope.common.v2.persistent.db.IBaseDBOperator
    public int deleteGreaterThenWhere(Class<? extends IDatabaseModel> cls, String str, String str2) {
        if (isAcceptModel(cls)) {
            return this.mWriteAble.delete(this.mTableNameMapping.get(cls), whereGreaterThen(str), new String[]{str2});
        }
        return -1;
    }

    @Override // xyz.adscope.common.v2.persistent.db.IBaseDBOperator
    public synchronized int deleteInPrimaryKey(Class<? extends IDatabaseModel> cls, long[] jArr) {
        if (jArr != null) {
            if (jArr.length > 0) {
                String[] strArr = new String[jArr.length];
                for (int i = 0; i < jArr.length; i++) {
                    strArr[i] = String.valueOf(jArr[i]);
                }
                return delete(cls, whereIn("id", jArr.length), strArr);
            }
        }
        return -1;
    }

    @Override // xyz.adscope.common.v2.persistent.db.IBaseDBOperator
    public int deleteLessThenWhere(Class<? extends IDatabaseModel> cls, String str, String str2) {
        if (isAcceptModel(cls)) {
            return this.mWriteAble.delete(this.mTableNameMapping.get(cls), whereGreaterThen(str), new String[]{str2});
        }
        return -1;
    }

    @Override // xyz.adscope.common.v2.persistent.db.IBaseDBOperator
    public synchronized boolean execSQL(String str) {
        SQLiteDatabase sQLiteDatabase;
        if (!TextUtils.isEmpty(str) && (sQLiteDatabase = this.mWriteAble) != null) {
            try {
                sQLiteDatabase.execSQL(str);
                return true;
            } catch (SQLException e) {
                SDKLog.stack(e);
            }
        }
        return false;
    }

    protected int getDbVersion() {
        return 2;
    }

    protected SQLiteDatabase.CursorFactory getFactory() {
        return null;
    }

    @Override // xyz.adscope.common.v2.persistent.db.IBaseDBOperator
    public String getOrderByAsc(String str) {
        return str + " " + IBaseDBOperator.ORDER_BY_ASC;
    }

    @Override // xyz.adscope.common.v2.persistent.db.IBaseDBOperator
    public String getOrderByDesc(String str) {
        return str + " " + IBaseDBOperator.ORDER_BY_DESC;
    }

    @Override // xyz.adscope.common.v2.persistent.db.IBaseDBOperator
    public synchronized long insert(IDatabaseModel iDatabaseModel) {
        if (!isAcceptModel(iDatabaseModel) || !isContentValuesValid(iDatabaseModel)) {
            return -1L;
        }
        return this.mWriteAble.insert(this.mTableNameMapping.get(iDatabaseModel.getClass()), null, iDatabaseModel.getContentValuesStruct());
    }

    @Override // xyz.adscope.common.v2.persistent.db.IBaseDBOperator
    public synchronized <E extends IDatabaseModel> List<E> query(Class<E> cls, String str) {
        return query(cls, null, null, null, str, -1);
    }

    @Override // xyz.adscope.common.v2.persistent.db.IBaseDBOperator
    public synchronized <E extends IDatabaseModel> int queryNumEntries(Class<E> cls) {
        if (isAcceptModel((Class<? extends IDatabaseModel>) cls)) {
            try {
                Cursor cursorQuery = this.mWriteAble.query(this.mTableNameMapping.get(cls), new String[]{"id"}, null, null, null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        int count = cursorQuery.getCount();
                        cursorQuery.close();
                        return count;
                    } catch (Throwable th) {
                        try {
                            cursorQuery.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (SQLException unused) {
            }
        }
        return 0;
    }

    @Override // xyz.adscope.common.v2.persistent.db.IBaseDBOperator
    public synchronized <E extends IDatabaseModel> long[] queryPrimerByDeleteCount(Class<E> cls, int i) {
        if (isAcceptModel((Class<? extends IDatabaseModel>) cls)) {
            try {
                Cursor cursorQuery = this.mWriteAble.query(this.mTableNameMapping.get(cls), new String[]{"id"}, null, null, null, null, null, String.valueOf(i));
                if (cursorQuery != null) {
                    try {
                        long[] jArr = new long[cursorQuery.getCount()];
                        int i2 = 0;
                        while (cursorQuery.moveToNext()) {
                            int i3 = i2 + 1;
                            jArr[i2] = cursorQuery.getLong(0);
                            i2 = i3;
                        }
                        cursorQuery.close();
                        return jArr;
                    } catch (Throwable th) {
                        try {
                            cursorQuery.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (SQLException unused) {
            }
        }
        return null;
    }

    @Override // xyz.adscope.common.v2.persistent.db.IBaseDBOperator
    public synchronized int update(IDatabaseModel iDatabaseModel, String str, String[] strArr) {
        if (!isAcceptModel(iDatabaseModel) || !isContentValuesValid(iDatabaseModel)) {
            return 0;
        }
        return this.mWriteAble.update(this.mTableNameMapping.get(iDatabaseModel.getClass()), iDatabaseModel.getContentValuesStruct(), str, strArr);
    }

    @Override // xyz.adscope.common.v2.persistent.db.IBaseDBOperator
    public synchronized int updateByPrimaryKey(IDatabaseModel iDatabaseModel, long j) {
        return updateSignalCondition(iDatabaseModel, "id", CONDITION_EQUALS, new String[]{String.valueOf(j)});
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0087 A[Catch: all -> 0x0099, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0008, B:7:0x000e, B:9:0x001c, B:11:0x0024, B:45:0x008b, B:47:0x0091, B:41:0x0077, B:42:0x007d, B:43:0x0082, B:44:0x0087, B:20:0x0040, B:24:0x004b, B:28:0x0056, B:32:0x0061), top: B:55:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0091 A[Catch: all -> 0x0099, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0008, B:7:0x000e, B:9:0x001c, B:11:0x0024, B:45:0x008b, B:47:0x0091, B:41:0x0077, B:42:0x007d, B:43:0x0082, B:44:0x0087, B:20:0x0040, B:24:0x004b, B:28:0x0056, B:32:0x0061), top: B:55:0x0001 }] */
    @Override // xyz.adscope.common.v2.persistent.db.IBaseDBOperator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized int updateSignalCondition(xyz.adscope.common.v2.model.IDatabaseModel r7, java.lang.String r8, java.lang.String r9, java.lang.String[] r10) {
        /*
            r6 = this;
            monitor-enter(r6)
            boolean r0 = r6.isAcceptModel(r7)     // Catch: java.lang.Throwable -> L99
            r1 = 0
            if (r0 == 0) goto L97
            boolean r0 = r6.isContentValuesValid(r7)     // Catch: java.lang.Throwable -> L99
            if (r0 == 0) goto L97
            android.content.ContentValues r0 = r7.getContentValuesStruct()     // Catch: java.lang.Throwable -> L99
            java.util.Set r0 = r0.keySet()     // Catch: java.lang.Throwable -> L99
            boolean r0 = r0.contains(r8)     // Catch: java.lang.Throwable -> L99
            if (r0 != 0) goto L24
            java.lang.String r0 = "id"
            boolean r0 = r8.equals(r0)     // Catch: java.lang.Throwable -> L99
            if (r0 == 0) goto L97
        L24:
            r9.hashCode()     // Catch: java.lang.Throwable -> L99
            int r0 = r9.hashCode()     // Catch: java.lang.Throwable -> L99
            r2 = 32644(0x7f84, float:4.5744E-41)
            r3 = 3
            r4 = 2
            r5 = 1
            if (r0 == r2) goto L61
            r2 = 32675(0x7fa3, float:4.5787E-41)
            if (r0 == r2) goto L56
            r2 = 32706(0x7fc2, float:4.5831E-41)
            if (r0 == r2) goto L4b
            r2 = 1025915(0xfa77b, float:1.437613E-39)
            if (r0 == r2) goto L40
            goto L69
        L40:
            java.lang.String r0 = " IN "
            boolean r9 = r9.equals(r0)     // Catch: java.lang.Throwable -> L99
            if (r9 != 0) goto L49
            goto L69
        L49:
            r9 = 3
            goto L6c
        L4b:
            java.lang.String r0 = " > "
            boolean r9 = r9.equals(r0)     // Catch: java.lang.Throwable -> L99
            if (r9 != 0) goto L54
            goto L69
        L54:
            r9 = 2
            goto L6c
        L56:
            java.lang.String r0 = " = "
            boolean r9 = r9.equals(r0)     // Catch: java.lang.Throwable -> L99
            if (r9 != 0) goto L5f
            goto L69
        L5f:
            r9 = 1
            goto L6c
        L61:
            java.lang.String r0 = " < "
            boolean r9 = r9.equals(r0)     // Catch: java.lang.Throwable -> L99
            if (r9 != 0) goto L6b
        L69:
            r9 = -1
            goto L6c
        L6b:
            r9 = 0
        L6c:
            if (r9 == 0) goto L87
            if (r9 == r5) goto L82
            if (r9 == r4) goto L7d
            if (r9 == r3) goto L77
            java.lang.String r8 = ""
            goto L8b
        L77:
            int r9 = r10.length     // Catch: java.lang.Throwable -> L99
            java.lang.String r8 = r6.whereIn(r8, r9)     // Catch: java.lang.Throwable -> L99
            goto L8b
        L7d:
            java.lang.String r8 = r6.whereGreaterThen(r8)     // Catch: java.lang.Throwable -> L99
            goto L8b
        L82:
            java.lang.String r8 = r6.whereEquals(r8)     // Catch: java.lang.Throwable -> L99
            goto L8b
        L87:
            java.lang.String r8 = r6.whereLessThan(r8)     // Catch: java.lang.Throwable -> L99
        L8b:
            boolean r9 = android.text.TextUtils.isEmpty(r8)     // Catch: java.lang.Throwable -> L99
            if (r9 != 0) goto L97
            int r7 = r6.update(r7, r8, r10)     // Catch: java.lang.Throwable -> L99
            monitor-exit(r6)
            return r7
        L97:
            monitor-exit(r6)
            return r1
        L99:
            r7 = move-exception
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: xyz.adscope.common.v2.persistent.db.IBaseDbHelper.updateSignalCondition(xyz.adscope.common.v2.model.IDatabaseModel, java.lang.String, java.lang.String, java.lang.String[]):int");
    }

    protected void upgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    public String whereBetweenAnd(String str) {
        return String.format("%s BETWEEN ? AND ? ", str);
    }

    @Override // xyz.adscope.common.v2.persistent.db.IBaseDBOperator
    public String whereBuild(String[] strArr, String[] strArr2) {
        StringBuilder sb = new StringBuilder();
        if (strArr != null && strArr2 != null && strArr.length == strArr2.length) {
            for (int i = 0; i < strArr.length; i++) {
                if (i > 0) {
                    sb.append(" and ");
                }
                sb.append(String.format(WHERE_CUSTOM_FORMAT, strArr[i], strArr2[i]));
            }
        }
        return sb.toString();
    }

    public String whereEquals(String str) {
        return String.format(WHERE_CUSTOM_FORMAT, str, CONDITION_EQUALS);
    }

    public String whereGreaterThen(String str) {
        return String.format(WHERE_CUSTOM_FORMAT, str, CONDITION_GREATER_THEN);
    }

    public String whereIn(String str, int i) {
        StringBuilder sb = new StringBuilder(str + CONDITION_IN);
        sb.append("(");
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("?");
            if (i2 < i - 1) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public String whereLessThan(String str) {
        return String.format(WHERE_CUSTOM_FORMAT, str, CONDITION_LESS_THEN);
    }

    @Override // xyz.adscope.common.v2.persistent.db.IBaseDBOperator
    public synchronized <E extends IDatabaseModel> List<E> query(Class<E> cls, String str, String[] strArr, String str2, int i) {
        return query(cls, null, str, strArr, str2, i);
    }

    private boolean isAcceptModel(Class<? extends IDatabaseModel> cls) {
        List<Class<? extends IDatabaseModel>> list;
        return (this.mWriteAble == null || (list = this.mAcceptModel) == null || !list.contains(cls)) ? false : true;
    }

    @Override // xyz.adscope.common.v2.persistent.db.IBaseDBOperator
    public synchronized <E extends IDatabaseModel> List<E> query(Class<E> cls, String[] strArr, String str, String[] strArr2, String str2, int i) {
        return query(cls, strArr, str, strArr2, null, str2, null, i);
    }

    @Override // xyz.adscope.common.v2.persistent.db.IBaseDBOperator
    public synchronized boolean execSQL(Class<? extends IDatabaseModel> cls, String str) {
        Map<Class<? extends IDatabaseModel>, String> map;
        if (!TextUtils.isEmpty(str) && this.mWriteAble != null && str.contains(PLACE_HOLDER_TABLE_NAME) && (map = this.mTableNameMapping) != null) {
            String str2 = map.get(cls);
            if (!TextUtils.isEmpty(str2)) {
                try {
                    this.mWriteAble.execSQL(str.replaceAll(PLACE_HOLDER_TABLE_NAME, str2));
                    return true;
                } catch (SQLException e) {
                    SDKLog.stack(e);
                }
            }
        }
        return false;
    }

    @Override // xyz.adscope.common.v2.persistent.db.IBaseDBOperator
    public synchronized <E extends IDatabaseModel> List<E> query(Class<E> cls, String[] strArr, String str, String[] strArr2, String str2, String str3, String str4, int i) {
        if (isAcceptModel((Class<? extends IDatabaseModel>) cls)) {
            try {
                Cursor cursorQuery = this.mWriteAble.query(this.mTableNameMapping.get(cls), strArr, str, strArr2, str2, str4, str3, i > 0 ? String.valueOf(i) : null);
                if (cursorQuery != null) {
                    try {
                        ArrayList arrayList = new ArrayList();
                        while (cursorQuery.moveToNext()) {
                            try {
                                E eNewInstance = cls.newInstance();
                                eNewInstance.parseFromDb(cursorQuery);
                                arrayList.add(eNewInstance);
                            } catch (IllegalAccessException | InstantiationException e) {
                                SDKLog.stack(e);
                            }
                        }
                        cursorQuery.close();
                        return arrayList;
                    } finally {
                    }
                } else if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
