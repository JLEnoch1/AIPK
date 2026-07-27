package com.netease.nimlib.robot;

import android.database.Cursor;
import android.text.TextUtils;
import com.netease.nimlib.database.a.c;
import com.netease.nimlib.database.b;
import com.netease.nimlib.database.f;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class RobotDBHelper {
    private static final String TABLE_NAME = "robot";

    public static void clearAll() {
        database().a(String.format("DELETE from %s", TABLE_NAME));
    }

    private static b database() {
        return f.a().f();
    }

    public static boolean isRobot(String str) {
        int i;
        Cursor cursorB = database().b(String.format("SELECT count(*) FROM %s where account='%s'", TABLE_NAME, str));
        if (cursorB != null) {
            i = cursorB.moveToNext() ? cursorB.getInt(0) : 0;
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        } else {
            i = 0;
        }
        return i > 0;
    }

    public static List<a> queryAllRobotInfo(boolean z) {
        ArrayList<a> arrayListQueryRobotInfoBySQL = queryRobotInfoBySQL(String.format("SELECT %s FROM %s", robotInfoColumnStr(), TABLE_NAME));
        ArrayList arrayList = new ArrayList(arrayListQueryRobotInfoBySQL.size());
        for (a aVar : arrayListQueryRobotInfoBySQL) {
            if (!z || !TextUtils.isEmpty(aVar.getBotId())) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    public static a queryRobotInfo(String str) {
        ArrayList<a> arrayListQueryRobotInfoBySQL = queryRobotInfoBySQL(String.format("SELECT %s FROM %s where account='%s'", robotInfoColumnStr(), TABLE_NAME, str));
        if (arrayListQueryRobotInfoBySQL == null || arrayListQueryRobotInfoBySQL.size() != 1) {
            return null;
        }
        return arrayListQueryRobotInfoBySQL.get(0);
    }

    private static ArrayList<a> queryRobotInfoBySQL(String str) {
        Cursor cursorB = database().b(str);
        if (cursorB == null) {
            return new ArrayList<>();
        }
        ArrayList<a> arrayList = new ArrayList<>(cursorB.getCount());
        while (cursorB.moveToNext()) {
            a aVar = new a();
            aVar.a(cursorB.getString(0));
            aVar.c(cursorB.getString(1));
            aVar.d(cursorB.getString(2));
            aVar.e(cursorB.getString(3));
            aVar.a(cursorB.getLong(4));
            aVar.b(cursorB.getLong(5));
            aVar.b(cursorB.getString(6));
            arrayList.add(aVar);
        }
        if (!cursorB.isClosed()) {
            cursorB.close();
        }
        return arrayList;
    }

    private static String robotInfoColumnStr() {
        return "account,name,icon,intro,createtime,updatetime,botid";
    }

    public static void saveRobotInfo(List<a> list) {
        String str = "INSERT OR REPLACE INTO robot (" + robotInfoColumnStr() + ")";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            a aVar = list.get(i);
            if (sb.length() == 0) {
                sb.append(" select '");
            } else {
                sb.append(" union select '");
            }
            sb.append(c.a(aVar.getAccount()));
            sb.append("','");
            sb.append(c.a(aVar.getName()));
            sb.append("','");
            sb.append(c.a(aVar.getAvatar()));
            sb.append("','");
            sb.append(c.a(aVar.getIntroduce()));
            sb.append("','");
            sb.append(aVar.a());
            sb.append("','");
            sb.append(aVar.b());
            sb.append("','");
            sb.append(c.a(aVar.getBotId()));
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

    public static ArrayList<a> queryRobotInfo(List<String> list) {
        StringBuilder sb = new StringBuilder();
        for (String str : list) {
            sb.append("'");
            sb.append(str);
            sb.append("'");
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        sb.deleteCharAt(sb.length() - 1);
        return queryRobotInfoBySQL(String.format("SELECT %s FROM %s where account in (%s)", robotInfoColumnStr(), TABLE_NAME, sb.toString()));
    }
}
