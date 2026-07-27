package com.netease.nimlib.user;

import android.content.ContentValues;
import android.database.Cursor;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.netease.nimlib.database.f;
import com.netease.nimlib.session.MsgDBHelper;
import com.netease.nimlib.session.MsgDBHelperB;
import com.taobao.accs.utl.UtilityImpl;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public class UserInfoDBHelper {
    private static final String TABLE_NAME = "uinfo";
    private static final String TAG = "UserInfoDBHelper";

    private static com.netease.nimlib.database.b database() {
        return f.a().f();
    }

    public static void deleteUserInfo(String str) {
        database().a(String.format("DELETE FROM %s where account='%s'", TABLE_NAME, str));
    }

    @NonNull
    private static b fromCursorToNimUserInfo(Cursor cursor) {
        b bVar = new b();
        bVar.a(cursor.getString(0));
        bVar.b(cursor.getString(1));
        bVar.c(cursor.getString(2));
        bVar.d(cursor.getString(3));
        bVar.a(Integer.valueOf(cursor.getInt(4)));
        bVar.e(cursor.getString(5));
        bVar.f(cursor.getString(6));
        bVar.g(cursor.getString(7));
        bVar.h(cursor.getString(8));
        bVar.a(cursor.getLong(9));
        bVar.b(cursor.getLong(10));
        return bVar;
    }

    public static ArrayList<b> getAllUserInfo() {
        return queryUserInfoBySQL(String.format("SELECT * FROM %s", TABLE_NAME));
    }

    public static long getUpdateTimeTag(String str) {
        Cursor cursorB = database().b(String.format("SELECT updatetime from %s where account='%s'", TABLE_NAME, com.netease.nimlib.database.a.c.a(str)));
        if (cursorB != null) {
            j = cursorB.moveToNext() ? cursorB.getLong(0) : 0L;
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        return j;
    }

    public static Map<String, Long> getUpdateTimeTags(Set<String> set) {
        HashMap map = new HashMap();
        if (com.netease.nimlib.o.f.c((Collection) set)) {
            com.netease.nimlib.log.b.L("getUpdateTimeTags accounts is empty");
            return map;
        }
        int size = set.size();
        com.netease.nimlib.log.b.L("getUpdateTimeTags accounts = " + set);
        if (size <= 200) {
            getUpdateTimeTags(set, map);
        } else {
            int i = size / 200;
            int i2 = size % 200;
            ArrayList arrayList = new ArrayList(set);
            for (int i3 = 0; i3 < i; i3++) {
                int i4 = i3 * 200;
                int i5 = i4 + 200;
                List listSubList = arrayList.subList(i4, i5);
                com.netease.nimlib.log.b.a("getUpdateTimeTags for i = %d,fromIndex = %d,toIndex = %d", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
                getUpdateTimeTags(listSubList, map);
            }
            if (i2 > 0) {
                int i6 = i * 200;
                int i7 = i2 + i6;
                List listSubList2 = arrayList.subList(i6, i7);
                com.netease.nimlib.log.b.a("getUpdateTimeTags lastFromIndex = %d,lastToIndex = %d", Integer.valueOf(i6), Integer.valueOf(i7));
                getUpdateTimeTags(listSubList2, map);
            }
        }
        com.netease.nimlib.log.b.L("getUpdateTimeTags result = " + map);
        return map;
    }

    public static String getUserInfoJsonStringByAccids(List<String> list) {
        if (list == null || list.isEmpty()) {
            return new JSONArray().toString();
        }
        Cursor cursorA = database().a("SELECT " + userInfoColumnStr() + " FROM " + TABLE_NAME + " WHERE account IN (" + MsgDBHelperB.repeatPlaceholders(list.size()) + ")", (String[]) list.toArray(new String[0]));
        if (cursorA == null) {
            return new JSONArray().toString();
        }
        JSONArray jSONArrayFromCursorToJsonArray = MsgDBHelper.fromCursorToJsonArray(cursorA);
        cursorA.close();
        return jSONArrayFromCursorToJsonArray.toString();
    }

    private static void insertBatchUsers(List<b> list) {
        try {
            try {
                database().f();
                for (b bVar : list) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("account", bVar.getAccount());
                    contentValues.put("name", bVar.getName());
                    contentValues.put(RemoteMessageConst.Notification.ICON, bVar.getAvatar());
                    contentValues.put("sign", bVar.getSignature());
                    contentValues.put("gender", bVar.a());
                    contentValues.put(NotificationCompat.CATEGORY_EMAIL, bVar.getEmail());
                    contentValues.put("birth", bVar.getBirthday());
                    contentValues.put(UtilityImpl.NET_TYPE_MOBILE, bVar.getMobile());
                    contentValues.put("ex", bVar.getExtension());
                    contentValues.put("createtime", Long.valueOf(bVar.b()));
                    contentValues.put("updatetime", Long.valueOf(bVar.c()));
                    database().c(TABLE_NAME, null, contentValues);
                }
                database().h();
            } catch (Exception e) {
                e.printStackTrace();
                com.netease.nimlib.log.c.b.a.d(TAG, "insertBatchUsers " + com.netease.nimlib.o.f.f(list), e);
            }
        } finally {
            database().g();
        }
    }

    public static ArrayList<String> queryAccountByName(String str) {
        String str2 = String.format("SELECT account FROM %s where name='%s'", TABLE_NAME, com.netease.nimlib.database.a.c.a(str));
        ArrayList<String> arrayList = new ArrayList<>();
        Cursor cursorB = database().b(str2);
        if (cursorB != null) {
            while (cursorB.moveToNext()) {
                arrayList.add(cursorB.getString(0));
            }
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        return arrayList;
    }

    public static List<b> queryAllUserInfo() {
        return queryUserInfoBySQL(String.format("SELECT %s FROM %s", userInfoColumnStr(), TABLE_NAME));
    }

    public static b queryUserInfo(String str) {
        ArrayList<b> arrayListQueryUserInfoBySQL = queryUserInfoBySQL(String.format("SELECT %s FROM %s where account='%s'", userInfoColumnStr(), TABLE_NAME, com.netease.nimlib.database.a.c.a(str)));
        if (arrayListQueryUserInfoBySQL == null || arrayListQueryUserInfoBySQL.size() != 1) {
            return null;
        }
        return arrayListQueryUserInfoBySQL.get(0);
    }

    private static ArrayList<b> queryUserInfoBySQL(String str) {
        Cursor cursorB = database().b(str);
        if (cursorB == null) {
            return new ArrayList<>();
        }
        ArrayList<b> arrayList = new ArrayList<>(cursorB.getCount());
        while (cursorB.moveToNext()) {
            arrayList.add(fromCursorToNimUserInfo(cursorB));
        }
        if (!cursorB.isClosed()) {
            cursorB.close();
        }
        return arrayList;
    }

    public static Map<String, b> queryUserInfoMap(List<String> list) {
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            return new HashMap(0);
        }
        int size = list.size();
        ArrayList<b> arrayList = new ArrayList<>(size);
        if (size <= 500) {
            arrayList = queryUserInfo(list);
        } else {
            int i = size / 500;
            int i2 = size % 500;
            for (int i3 = 0; i3 < i; i3++) {
                int i4 = i3 * 500;
                ArrayList<b> arrayListQueryUserInfo = queryUserInfo(list.subList(i4, i4 + 500));
                if (com.netease.nimlib.o.f.d((Collection) arrayListQueryUserInfo)) {
                    arrayList.addAll(arrayListQueryUserInfo);
                }
            }
            if (i2 > 0) {
                int i5 = i * 500;
                ArrayList<b> arrayListQueryUserInfo2 = queryUserInfo(list.subList(i5, i2 + i5));
                if (com.netease.nimlib.o.f.d((Collection) arrayListQueryUserInfo2)) {
                    arrayList.addAll(arrayListQueryUserInfo2);
                }
            }
        }
        HashMap map = new HashMap();
        for (b bVar : arrayList) {
            if (bVar != null) {
                map.put(bVar.getAccount(), bVar);
            }
        }
        return map;
    }

    public static void saveUserInfo(b bVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(bVar);
        saveUserInfo(arrayList);
    }

    public static void saveUserInfoA(List<b> list) {
        String str = "INSERT OR REPLACE INTO uinfo (" + userInfoColumnStr() + ")";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            b bVar = list.get(i);
            if (sb.length() == 0) {
                sb.append(" select '");
            } else {
                sb.append(" union select '");
            }
            sb.append(com.netease.nimlib.database.a.c.a(bVar.getAccount()));
            sb.append("','");
            sb.append(com.netease.nimlib.database.a.c.a(bVar.getName()));
            sb.append("','");
            sb.append(com.netease.nimlib.database.a.c.a(bVar.getAvatar()));
            sb.append("','");
            sb.append(com.netease.nimlib.database.a.c.a(bVar.getSignature()));
            sb.append("','");
            sb.append(bVar.a());
            sb.append("','");
            sb.append(com.netease.nimlib.database.a.c.a(bVar.getEmail()));
            sb.append("','");
            sb.append(com.netease.nimlib.database.a.c.a(bVar.getBirthday()));
            sb.append("','");
            sb.append(com.netease.nimlib.database.a.c.a(bVar.getMobile()));
            sb.append("','");
            sb.append(com.netease.nimlib.database.a.c.a(bVar.getExtension()));
            sb.append("','");
            sb.append(bVar.b());
            sb.append("','");
            sb.append(bVar.c());
            sb.append("'");
            if (sb.length() > 10000) {
                database().a(str + ((Object) sb));
                sb = new StringBuilder();
            }
        }
        if (sb.length() > 0) {
            database().a(str + ((Object) sb));
        }
    }

    public static void saveUserInfoB(List<b> list) {
        if (list == null) {
            return;
        }
        int size = list.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 200;
            insertBatchUsers(list.subList(i, Math.min(i2, size)));
            i = i2;
        }
    }

    public static List<b> searchUinfo(String str, boolean z, boolean z2, boolean z3) {
        boolean z4;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        StringBuilder sb = new StringBuilder("SELECT * FROM uinfo");
        boolean z5 = true;
        if (z) {
            sb.append(" WHERE ");
            sb.append("name LIKE ?");
            arrayList2.add("%" + str + "%");
            z4 = true;
        } else {
            z4 = false;
        }
        if (z2) {
            sb.append(z4 ? " OR " : " WHERE ");
            sb.append("account LIKE ?");
            arrayList2.add("%" + str + "%");
            z4 = true;
        }
        if (z3) {
            sb.append(z4 ? " OR " : " WHERE ");
            sb.append("mobile LIKE ?");
            arrayList2.add("%" + str + "%");
        } else {
            z5 = z4;
        }
        if (!z5) {
            return arrayList;
        }
        Cursor cursorA = null;
        try {
            try {
                cursorA = database().a(sb.toString(), (String[]) arrayList2.toArray(new String[0]));
                if (cursorA.moveToFirst()) {
                    do {
                        arrayList.add(fromCursorToNimUserInfo(cursorA));
                    } while (cursorA.moveToNext());
                }
            } catch (Exception e) {
                e.printStackTrace();
                if (cursorA != null) {
                }
                return arrayList;
            }
            cursorA.close();
            return arrayList;
        } catch (Throwable th) {
            if (cursorA != null) {
                cursorA.close();
            }
            throw th;
        }
    }

    public static List<b> searchUserInfosByKeyword(String str) {
        return queryUserInfoBySQL(String.format("SELECT %s FROM %s where name like %s", userInfoColumnStr(), TABLE_NAME, com.netease.nimlib.database.a.c.b(str)));
    }

    public static void updateTimeTag(String str, long j) {
        database().a(String.format("UPDATE %s set updatetime='%s' where account='%s'", TABLE_NAME, Long.valueOf(j), com.netease.nimlib.database.a.c.a(str)));
    }

    private static String userInfoColumnStr() {
        return "account,name,icon,sign,gender,email,birth,mobile,ex,createtime,updatetime";
    }

    public static void saveUserInfo(List<b> list) {
        if (MsgDBHelper.abTestSelected) {
            Log.i(TAG, "saveUserInfoB abTestSelected: " + MsgDBHelper.abTestSelected);
            saveUserInfoB(list);
            return;
        }
        Log.i(TAG, "saveUserInfoA abTestSelected: " + MsgDBHelper.abTestSelected);
        saveUserInfoA(list);
    }

    public static ArrayList<b> queryUserInfo(List<String> list) {
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            return new ArrayList<>(0);
        }
        StringBuilder sb = new StringBuilder();
        for (String str : list) {
            sb.append("'");
            sb.append(str);
            sb.append("'");
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        sb.deleteCharAt(sb.length() - 1);
        return queryUserInfoBySQL(String.format("SELECT %s FROM %s where account in (%s)", userInfoColumnStr(), TABLE_NAME, sb.toString()));
    }

    private static Map<String, Long> getUpdateTimeTags(Collection<String> collection, Map<String, Long> map) {
        com.netease.nimlib.log.b.L("getUpdateTimeTags IN");
        if (collection != null && collection.size() != 0) {
            StringBuilder sb = new StringBuilder();
            sb.append("in ('");
            boolean z = true;
            for (String str : collection) {
                if (z) {
                    sb.append(str);
                    sb.append("'");
                    z = false;
                } else {
                    sb.append(", '");
                    sb.append(str);
                    sb.append("'");
                }
            }
            sb.append(")");
            String str2 = String.format("SELECT account, updatetime from %s where account %s", TABLE_NAME, sb.toString());
            com.netease.nimlib.log.b.L("getUpdateTimeTags sql = " + str2);
            Cursor cursorB = database().b(str2);
            if (cursorB == null) {
                return map;
            }
            while (cursorB.moveToNext()) {
                map.put(cursorB.getString(0), Long.valueOf(cursorB.getLong(1)));
            }
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
            return map;
        }
        com.netease.nimlib.log.b.L("getUpdateTimeTags OUT size = 0");
        return map;
    }
}
