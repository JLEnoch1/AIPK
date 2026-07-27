package xyz.adscope.common.db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import xyz.adscope.common.constants.CommonConstants;
import xyz.adscope.common.tool.LogUtil;
import xyz.adscope.common.tool.security.Base64Util;

/* JADX INFO: loaded from: classes6.dex */
public class CommonDataBase {
    private void a(Map<String, Object> map, StringBuilder sb, String[] strArr, String str) {
        int i = 0;
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value != null) {
                if (value instanceof String) {
                    strArr[i] = Base64Util.encode(String.valueOf(value));
                } else {
                    strArr[i] = String.valueOf(value);
                }
            }
            if (i > 0) {
                sb.append(" and ");
            }
            sb.append(key);
            sb.append(str);
            i++;
            LogUtil.i(CommonConstants.TAG, "for循环执行了这个逻辑 + flag " + i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0123 A[Catch: all -> 0x000f, TRY_LEAVE, TryCatch #2 {, blocks: (B:5:0x0005, B:7:0x000b, B:31:0x00fd, B:40:0x0123, B:43:0x0128, B:45:0x012e, B:46:0x0131, B:38:0x011d, B:13:0x0014, B:14:0x0049, B:16:0x004f, B:18:0x0065, B:20:0x006b, B:23:0x0074, B:25:0x007a, B:26:0x009c, B:27:0x00be, B:29:0x00ca, B:30:0x00d9, B:37:0x0107), top: B:49:0x0001, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized <T> void createTable(SQLiteDatabase sQLiteDatabase, String str, Class<T> cls, List<String> list) {
        try {
            if (sQLiteDatabase == null) {
                if (sQLiteDatabase != null && sQLiteDatabase.inTransaction()) {
                    sQLiteDatabase.endTransaction();
                }
                return;
            }
            try {
                sQLiteDatabase.beginTransaction();
                Map<String, String> mapA = a((Class<?>) cls);
                StringBuilder sb = new StringBuilder("create table " + str + "(id integer primary key autoincrement,");
                Iterator<Map.Entry<String, String>> it = mapA.entrySet().iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry<String, String> next = it.next();
                    String key = next.getKey();
                    String value = next.getValue();
                    i++;
                    if (list == null || !list.contains(key)) {
                        if (!key.equals("id")) {
                            if (i == mapA.size()) {
                                sb.append(" " + key + " " + value + ")");
                                break;
                            }
                            sb.append(" " + key + " " + value + Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                    }
                }
                if (sb.toString().endsWith(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                    sb.replace(sb.length() - 1, sb.length(), ")");
                }
                LogUtil.i(CommonConstants.TAG, "stringBuilder : " + sb.toString());
                sQLiteDatabase.execSQL(sb.toString());
                sQLiteDatabase.setTransactionSuccessful();
            } catch (Exception e) {
                LogUtil.e(CommonConstants.TAG, "e : " + e);
                if (sQLiteDatabase.inTransaction()) {
                }
            }
            if (sQLiteDatabase.inTransaction()) {
                sQLiteDatabase.endTransaction();
            }
        } catch (Throwable th) {
            if (sQLiteDatabase.inTransaction()) {
                sQLiteDatabase.endTransaction();
            }
            throw th;
        }
    }

    public <T> List<T> cursorToList(Cursor cursor, Class<T> cls) {
        T tNewInstance;
        int i;
        ArrayList arrayList = new ArrayList();
        String[] columnNames = cursor.getColumnNames();
        while (cursor.moveToNext()) {
            try {
                tNewInstance = cls.newInstance();
            } catch (Exception e) {
                LogUtil.e(CommonConstants.TAG, "e : " + e);
            }
            for (String str : columnNames) {
                int columnIndex = cursor.getColumnIndex(str);
                if (!"id".equals(str)) {
                    Field declaredField = cls.getDeclaredField(str);
                    declaredField.setAccessible(true);
                    if (declaredField.getType() == Integer.TYPE || declaredField.getType() == Integer.class) {
                        declaredField.set(tNewInstance, Integer.valueOf(cursor.getInt(columnIndex)));
                    } else if (declaredField.getType() == Long.TYPE || declaredField.getType() == Long.class) {
                        declaredField.set(tNewInstance, Long.valueOf(cursor.getLong(columnIndex)));
                    } else if (declaredField.getType() == Float.TYPE || declaredField.getType() == Float.class) {
                        declaredField.set(tNewInstance, Float.valueOf(cursor.getFloat(columnIndex)));
                    } else if (declaredField.getType() == Double.TYPE || declaredField.getType() == Double.class) {
                        declaredField.set(tNewInstance, Double.valueOf(cursor.getDouble(columnIndex)));
                    } else {
                        if (declaredField.getType() != String.class) {
                            throw new IllegalArgumentException("Unsupported field type: " + declaredField.getType());
                        }
                        declaredField.set(tNewInstance, Base64Util.decode(cursor.getString(columnIndex)));
                    }
                }
            }
            arrayList.add(tNewInstance);
        }
        return arrayList;
    }

    public synchronized int deleteTable(SQLiteDatabase sQLiteDatabase, String str, String str2, Object obj) {
        if (sQLiteDatabase == null) {
            return 0;
        }
        try {
            Map<String, Object> mapA = obj instanceof Map ? (Map) obj : a(obj);
            StringBuilder sb = new StringBuilder();
            String[] strArr = new String[mapA.size()];
            a(mapA, sb, strArr, str2);
            int iDelete = sQLiteDatabase.delete(str, sb.toString(), strArr);
            LogUtil.i(CommonConstants.TAG, "deleteResult : " + iDelete);
            return iDelete;
        } catch (Exception e) {
            LogUtil.e(CommonConstants.TAG, "e : " + e);
            return 0;
        }
    }

    public synchronized long insertTable(SQLiteDatabase sQLiteDatabase, String str, Object obj) {
        if (sQLiteDatabase == null) {
            return 0L;
        }
        try {
            Map<String, Object> mapA = obj instanceof Map ? (Map) obj : a(obj);
            ContentValues contentValues = new ContentValues();
            for (Map.Entry<String, Object> entry : mapA.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    if (value instanceof Integer) {
                        contentValues.put(key, Integer.valueOf(Integer.parseInt(String.valueOf(value))));
                    } else if (value instanceof Long) {
                        contentValues.put(key, Long.valueOf(Long.parseLong(String.valueOf(value))));
                    } else if (value instanceof Float) {
                        contentValues.put(key, Float.valueOf(Float.parseFloat(String.valueOf(value))));
                    } else if (value instanceof Double) {
                        contentValues.put(key, Double.valueOf(Double.parseDouble(String.valueOf(value))));
                    } else {
                        if (!(value instanceof String)) {
                            throw new IllegalArgumentException("Unsupported value type: " + value);
                        }
                        contentValues.put(key, Base64Util.encode(String.valueOf(value)));
                    }
                }
            }
            LogUtil.i(CommonConstants.TAG, "contentValues : " + contentValues);
            long jInsert = sQLiteDatabase.insert(str, null, contentValues);
            LogUtil.i(CommonConstants.TAG, "insertResult : " + jInsert);
            return jInsert;
        } catch (Exception e) {
            LogUtil.e(CommonConstants.TAG, "e : " + e);
            return 0L;
        }
    }

    public boolean isTableExists(SQLiteDatabase sQLiteDatabase, String str) {
        if (str != null && sQLiteDatabase != null) {
            try {
                if (sQLiteDatabase.isOpen()) {
                    boolean z = true;
                    Cursor cursorQuery = sQLiteDatabase.query("sqlite_master", new String[]{"name"}, "type = ? AND name = ?", new String[]{"table", str}, null, null, null);
                    if (cursorQuery == null) {
                        return false;
                    }
                    if (cursorQuery.getCount() <= 0) {
                        z = false;
                    }
                    cursorQuery.close();
                    return z;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return false;
    }

    public synchronized String querySingleData(SQLiteDatabase sQLiteDatabase, String str, Object obj, String[] strArr, String str2, String str3, String str4) {
        if (sQLiteDatabase == null) {
            return null;
        }
        try {
            Map<String, Object> mapA = obj instanceof Map ? (Map) obj : a(obj);
            StringBuilder sb = new StringBuilder();
            String[] strArr2 = new String[mapA.size()];
            a(mapA, sb, strArr2, str2);
            LogUtil.i(CommonConstants.TAG, "selectionStr : " + ((Object) sb) + " , selectionArgs : " + strArr2);
            Cursor cursorQuery = sQLiteDatabase.query(str, strArr, sb.toString(), strArr2, null, null, str3, str4);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("queryCursor : ");
            sb2.append(cursorQuery);
            LogUtil.i(CommonConstants.TAG, sb2.toString());
            String strDecode = cursorQuery.moveToFirst() ? Base64Util.decode(cursorQuery.getString(cursorQuery.getColumnIndex(strArr[0]))) : "";
            LogUtil.i(CommonConstants.TAG, "result : " + strDecode);
            return strDecode;
        } catch (Exception e) {
            LogUtil.e(CommonConstants.TAG, "e : " + e);
            return null;
        }
    }

    public synchronized <T> List<T> querySingleTable(SQLiteDatabase sQLiteDatabase, String str, Class<T> cls, Object obj, String str2, String str3, String str4) {
        if (sQLiteDatabase == null) {
            return null;
        }
        try {
            Map<String, Object> mapA = obj instanceof Map ? (Map) obj : a(obj);
            StringBuilder sb = new StringBuilder();
            String[] strArr = new String[mapA.size()];
            a(mapA, sb, strArr, str2);
            LogUtil.i(CommonConstants.TAG, "selectionStr : " + ((Object) sb) + " , selectionArgs : " + strArr);
            Cursor cursorQuery = sQLiteDatabase.query(str, null, sb.toString(), strArr, null, null, str3, str4);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("queryCursor : ");
            sb2.append(cursorQuery);
            LogUtil.i(CommonConstants.TAG, sb2.toString());
            List<T> listCursorToList = cursorToList(cursorQuery, cls);
            LogUtil.i(CommonConstants.TAG, "mapResult : " + listCursorToList);
            return listCursorToList;
        } catch (Exception e) {
            LogUtil.e(CommonConstants.TAG, "e : " + e);
            return null;
        }
    }

    public synchronized <T> List<T> queryTable(SQLiteDatabase sQLiteDatabase, String str, Class<T> cls, Object obj, String str2) {
        Cursor cursorQuery;
        if (sQLiteDatabase == null) {
            return null;
        }
        try {
            if (obj != null) {
                Map<String, Object> mapA = obj instanceof Map ? (Map) obj : a(obj);
                StringBuilder sb = new StringBuilder();
                String[] strArr = new String[mapA.size()];
                a(mapA, sb, strArr, str2);
                LogUtil.i(CommonConstants.TAG, "selectionStr : " + ((Object) sb) + " , selectionArgs : " + strArr);
                cursorQuery = sQLiteDatabase.query(str, null, sb.toString(), strArr, null, null, null);
            } else {
                cursorQuery = sQLiteDatabase.query(str, null, null, null, null, null, null);
            }
            LogUtil.i(CommonConstants.TAG, "queryCursor : " + cursorQuery);
            List<T> listCursorToList = cursorToList(cursorQuery, cls);
            LogUtil.i(CommonConstants.TAG, "mapResult : " + listCursorToList);
            return listCursorToList;
        } catch (Exception e) {
            LogUtil.e(CommonConstants.TAG, "e : " + e);
            return null;
        }
    }

    public synchronized int updateTable(SQLiteDatabase sQLiteDatabase, String str, ContentValues contentValues, String str2, Object obj) {
        if (sQLiteDatabase == null) {
            return 0;
        }
        try {
            Map<String, Object> mapA = obj instanceof Map ? (Map) obj : a(obj);
            StringBuilder sb = new StringBuilder();
            String[] strArr = new String[mapA.size()];
            a(mapA, sb, strArr, str2);
            int iUpdate = sQLiteDatabase.update(str, contentValues, sb.toString(), strArr);
            LogUtil.i(CommonConstants.TAG, "updateResult : " + iUpdate);
            return iUpdate;
        } catch (Exception e) {
            LogUtil.e(CommonConstants.TAG, "e : " + e);
            return 0;
        }
    }

    private Map<String, String> a(Class<?> cls) {
        HashMap map = new HashMap();
        for (Field field : cls.getDeclaredFields()) {
            map.put(field.getName(), "nvarchar");
        }
        return map;
    }

    public synchronized <T> List<T> queryTable(SQLiteDatabase sQLiteDatabase, String str, Class<T> cls, String str2, String str3, String str4, String str5) {
        if (sQLiteDatabase == null) {
            return null;
        }
        try {
            Cursor cursorQuery = sQLiteDatabase.query(str, null, null, null, str2, str3, str4, str5);
            LogUtil.i(CommonConstants.TAG, "queryCursor : " + cursorQuery);
            List<T> listCursorToList = cursorToList(cursorQuery, cls);
            LogUtil.i(CommonConstants.TAG, "mapResult : " + listCursorToList);
            return listCursorToList;
        } catch (Exception e) {
            LogUtil.e(CommonConstants.TAG, "e : " + e);
            return null;
        }
    }

    private Map<String, Object> a(Object obj) {
        HashMap map = new HashMap();
        for (Field field : obj.getClass().getDeclaredFields()) {
            String name = field.getName();
            try {
                field.setAccessible(true);
                Object obj2 = field.get(obj);
                if (obj2 != null) {
                    map.put(name, obj2);
                }
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }
        return map;
    }
}
