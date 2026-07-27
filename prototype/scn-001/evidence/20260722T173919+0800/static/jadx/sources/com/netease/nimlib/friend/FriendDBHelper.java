package com.netease.nimlib.friend;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.netease.nimlib.database.f;
import com.netease.nimlib.sdk.friend.constant.FriendRelationship;
import com.netease.nimlib.session.MsgDBHelper;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.ei5;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
public class FriendDBHelper {
    private static final String TABLE_NAME = "friend";
    private static final String TAG = "FriendDBHelper";

    public static void clearAll() {
        database().a(String.format("DELETE from %s", TABLE_NAME));
        c.c();
    }

    private static com.netease.nimlib.database.b database() {
        return f.a().f();
    }

    public static void deleteFriend(String str, boolean z) {
        database().a(z ? String.format("UPDATE %s SET flag='0',beflag='0',alias='' where account='%s'", TABLE_NAME, str) : String.format("UPDATE %s SET flag='0',beflag='0' where account='%s'", TABLE_NAME, str));
        c.a(str);
    }

    public static void deleteFriendInfo(String str) {
        database().a(String.format("DELETE from %s where account='%s'", TABLE_NAME, str));
        c.a(str);
    }

    private static String friendColumnStr() {
        return "account,flag,beflag,source,alias,bits,ex,createtime,updatetime,serverex";
    }

    private static b fromCursorToFriend(Cursor cursor) {
        b bVar = new b();
        bVar.b(cursor.getString(0));
        bVar.a(Integer.valueOf(cursor.getInt(1)));
        bVar.b(Integer.valueOf(cursor.getInt(2)));
        bVar.a(Byte.valueOf((byte) cursor.getInt(3)));
        bVar.c(cursor.getString(4));
        bVar.b(Long.valueOf(cursor.getLong(5)));
        bVar.d(cursor.getString(6));
        bVar.c(Long.valueOf(cursor.getLong(7)));
        bVar.a(Long.valueOf(cursor.getLong(8)));
        bVar.e(cursor.getString(9));
        return bVar;
    }

    public static ArrayList<String> getFriendAccounts() {
        Cursor cursorB = database().b(String.format("SELECT account FROM %s where flag!='%s'", TABLE_NAME, 0));
        if (cursorB == null) {
            return new ArrayList<>();
        }
        ArrayList<String> arrayList = new ArrayList<>(cursorB.getCount());
        while (cursorB.moveToNext()) {
            arrayList.add(cursorB.getString(0));
        }
        if (!cursorB.isClosed()) {
            cursorB.close();
        }
        return arrayList;
    }

    public static Map<String, String> getFriendNicks() {
        Cursor cursorB = database().b(String.format("SELECT account,alias FROM %s where flag!='%s'", TABLE_NAME, 0));
        if (cursorB == null) {
            return new HashMap(0);
        }
        HashMap map = new HashMap(cursorB.getCount());
        while (cursorB.moveToNext()) {
            String string = cursorB.getString(0);
            String string2 = cursorB.getString(1);
            if (!TextUtils.isEmpty(string)) {
                if (string2 == null) {
                    string2 = "";
                }
                map.put(string, string2);
            }
        }
        if (!cursorB.isClosed()) {
            cursorB.close();
        }
        return map;
    }

    public static ArrayList<b> getFriends() {
        return queryFriends(String.format("SELECT * FROM %s where flag!='%s'", TABLE_NAME, 0));
    }

    public static boolean isMyFriend(String str) {
        b bVarQueryFriend = queryFriend(str);
        com.netease.nimlib.log.b.v(String.format("isMyFriend, account=%s, friend=%s", str, b.a(bVarQueryFriend)));
        return (bVarQueryFriend == null || bVarQueryFriend.a() == FriendRelationship.NOT_FRIEND) ? false : true;
    }

    public static b queryFriend(String str) {
        if (TextUtils.isEmpty(str)) {
            com.netease.nimlib.log.b.v("queryFriend canceled, account is " + str);
            return null;
        }
        com.netease.nimlib.log.c.b.a.d(TAG, "queryFriend abTestSelected: " + MsgDBHelper.abTestSelected);
        return com.netease.nimlib.biz.a.h() ? queryFriendB(str) : queryFriendA(str);
    }

    public static b queryFriendA(String str) {
        ArrayList<b> arrayListQueryFriends = queryFriends(String.format("SELECT %s FROM %s where account='%s'", friendColumnStr(), TABLE_NAME, str));
        if (arrayListQueryFriends == null || arrayListQueryFriends.size() != 1) {
            return null;
        }
        return arrayListQueryFriends.get(0);
    }

    public static b queryFriendB(String str) {
        ArrayList<b> arrayListQueryFriends = queryFriends(String.format("SELECT %s FROM %s where account=?", friendColumnStr(), TABLE_NAME), new String[]{str});
        if (com.netease.nimlib.o.f.e(arrayListQueryFriends) == 1) {
            return arrayListQueryFriends.get(0);
        }
        return null;
    }

    private static ArrayList<b> queryFriends(String str) {
        return queryFriends(str, null);
    }

    public static List<b> queryFriendsBatch(List<String> list) {
        if (list != null && !list.isEmpty()) {
            return queryFriends(String.format("SELECT %s FROM %s WHERE account IN (%s) and flag!='%s'", friendColumnStr(), TABLE_NAME, ei5.a(Constants.ACCEPT_TIME_SEPARATOR_SP, Collections.nCopies(list.size(), "?")), 0), (String[]) list.toArray(new String[0]));
        }
        com.netease.nimlib.log.b.v("queryFriendsBatch canceled, accounts list is empty or null");
        return new ArrayList(0);
    }

    public static Map<String, b> queryFriendsMap(List<String> list) {
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            return new HashMap(0);
        }
        int size = list.size();
        List<b> arrayList = new ArrayList(size);
        if (size <= 500) {
            arrayList = queryFriendsBatch(list);
        } else {
            int i = size / 500;
            int i2 = size % 500;
            for (int i3 = 0; i3 < i; i3++) {
                int i4 = i3 * 500;
                List<b> listQueryFriendsBatch = queryFriendsBatch(list.subList(i4, i4 + 500));
                if (com.netease.nimlib.o.f.d((Collection) listQueryFriendsBatch)) {
                    arrayList.addAll(listQueryFriendsBatch);
                }
            }
            if (i2 > 0) {
                int i5 = i * 500;
                List<b> listQueryFriendsBatch2 = queryFriendsBatch(list.subList(i5, i2 + i5));
                if (com.netease.nimlib.o.f.d((Collection) listQueryFriendsBatch2)) {
                    arrayList.addAll(listQueryFriendsBatch2);
                }
            }
        }
        HashMap map = new HashMap(arrayList.size() * 2);
        for (b bVar : arrayList) {
            if (bVar != null) {
                map.put(bVar.getAccount(), bVar);
            }
        }
        return map;
    }

    public static void saveFriend(b bVar, boolean z) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(bVar);
        if (z) {
            saveFriendsV2(arrayList);
        } else {
            saveFriends(arrayList);
        }
        c.a(bVar);
    }

    public static void saveFriends(List<b> list) {
        String str = "INSERT OR REPLACE INTO friend (" + friendColumnStr() + ")";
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
            sb.append(bVar.c());
            sb.append("','");
            sb.append(bVar.d());
            sb.append("','");
            sb.append((int) bVar.b().getValue());
            sb.append("','");
            sb.append(com.netease.nimlib.database.a.c.a(bVar.getAlias()));
            sb.append("','");
            sb.append(bVar.e());
            sb.append("','");
            sb.append(com.netease.nimlib.database.a.c.a(bVar.h()));
            sb.append("','");
            sb.append(bVar.f());
            sb.append("','");
            sb.append(bVar.g());
            sb.append("','");
            sb.append(com.netease.nimlib.database.a.c.a(bVar.getServerExtension()));
            sb.append("'");
            if (sb.length() > 10000) {
                database().a(str + ((Object) sb));
                sb = new StringBuilder();
            }
        }
        if (sb.length() > 0) {
            database().a(str + ((Object) sb));
        }
        c.a(list);
    }

    public static void saveFriendsV2(List<b> list) {
        for (b bVar : list) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("account", bVar.getAccount());
            contentValues.put(AgooConstants.MESSAGE_FLAG, bVar.c());
            contentValues.put("beflag", bVar.d());
            contentValues.put("source", Byte.valueOf(bVar.b().getValue()));
            contentValues.put("alias", bVar.getAlias());
            contentValues.put("bits", bVar.e());
            contentValues.put("ex", bVar.h());
            contentValues.put("createtime", bVar.f());
            contentValues.put("updatetime", bVar.g());
            contentValues.put("serverex", bVar.getServerExtension());
            database().c(TABLE_NAME, null, contentValues);
        }
        c.a(list);
    }

    public static ArrayList<String> searchAccountByAlias(String str) {
        String str2 = String.format("SELECT account FROM %s where alias='%s'", TABLE_NAME, str);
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

    public static List<b> searchFriends(String str, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        StringBuilder sb = new StringBuilder("SELECT * FROM friend WHERE ");
        if (z && z2) {
            sb.append("(alias LIKE ? OR account LIKE ?)");
            arrayList2.add("%" + str + "%");
            arrayList2.add("%" + str + "%");
        } else if (z) {
            sb.append("alias LIKE ?");
            arrayList2.add("%" + str + "%");
        } else {
            if (!z2) {
                return new ArrayList();
            }
            sb.append("account LIKE ?");
            arrayList2.add("%" + str + "%");
        }
        Cursor cursorA = null;
        try {
            try {
                cursorA = database().a(sb.toString(), (String[]) arrayList2.toArray(new String[0]));
                if (cursorA.moveToFirst()) {
                    do {
                        arrayList.add(fromCursorToFriend(cursorA));
                    } while (cursorA.moveToNext());
                }
            } catch (Exception unused) {
                com.netease.nimlib.log.c.b.a.f(TAG, String.format("searchFriends %s %s %s", str, Boolean.valueOf(z), Boolean.valueOf(z2)));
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

    public static List<b> searchFriendsByKeyword(String str) {
        return queryFriends(String.format("SELECT * FROM %s where flag!='%s' and alias like %s", TABLE_NAME, 0, com.netease.nimlib.database.a.c.b(str)));
    }

    private static ArrayList<b> queryFriends(String str, String[] strArr) {
        Cursor cursorA = database().a(str, strArr);
        if (cursorA == null) {
            return new ArrayList<>();
        }
        ArrayList<b> arrayList = new ArrayList<>(cursorA.getCount());
        while (cursorA.moveToNext()) {
            arrayList.add(fromCursorToFriend(cursorA));
        }
        if (!cursorA.isClosed()) {
            cursorA.close();
        }
        return arrayList;
    }
}
