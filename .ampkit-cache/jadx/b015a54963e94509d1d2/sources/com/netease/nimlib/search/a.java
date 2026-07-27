package com.netease.nimlib.search;

import android.database.Cursor;
import com.netease.nimlib.database.a.c;
import com.netease.nimlib.database.d;
import com.netease.nimlib.database.f;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.search.model.NIMIndexRecord;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    public static List<NIMIndexRecord> a(String str, int i) {
        String[] strArrA = a(str);
        if (strArrA == null) {
            return null;
        }
        if (strArrA.length < 1) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("select msgtype,messageid,sessiontype,id,time,content,count(*) from msghistory");
        sb.append(" where content like ");
        sb.append(c.b(strArrA[0]));
        if (strArrA.length > 1) {
            for (int i2 = 1; i2 < strArrA.length; i2++) {
                sb.append(" and content like ");
                sb.append(c.b(strArrA[i2]));
            }
        }
        sb.append(" group by id having max(time)");
        sb.append(" order by time desc");
        sb.append(" limit ");
        sb.append(i);
        return b(sb.toString());
    }

    private static ArrayList<NIMIndexRecord> b(String str) {
        Cursor cursorB = a().b(str);
        if (cursorB == null) {
            return new ArrayList<>();
        }
        ArrayList<NIMIndexRecord> arrayList = new ArrayList<>();
        while (cursorB.moveToNext()) {
            NIMIndexRecord nIMIndexRecord = new NIMIndexRecord();
            nIMIndexRecord.type = 65536L;
            nIMIndexRecord.subtype = cursorB.getInt(0);
            nIMIndexRecord.dataid = cursorB.getLong(1);
            nIMIndexRecord.id = com.netease.nimlib.search.a.a.a(SessionTypeEnum.typeOfValue(cursorB.getInt(2)), cursorB.getString(3));
            nIMIndexRecord.time = cursorB.getLong(4);
            nIMIndexRecord.content = cursorB.getString(5);
            nIMIndexRecord.count = cursorB.getInt(6);
            arrayList.add(nIMIndexRecord);
        }
        if (!cursorB.isClosed()) {
            cursorB.close();
        }
        return arrayList;
    }

    public static List<NIMIndexRecord> a(SessionTypeEnum sessionTypeEnum, String str, String str2, int i) {
        String[] strArrA = a(str2);
        if (strArrA == null) {
            return null;
        }
        if (strArrA.length < 1) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("select msgtype,messageid,sessiontype,id,time,content,1 from msghistory");
        sb.append(" where id='");
        sb.append(c.a(str));
        sb.append("'");
        sb.append(" and sessiontype='");
        sb.append(sessionTypeEnum.getValue());
        sb.append("'");
        sb.append(" and content like ");
        sb.append(c.b(strArrA[0]));
        if (strArrA.length > 1) {
            for (int i2 = 1; i2 < strArrA.length; i2++) {
                sb.append(" and content like ");
                sb.append(c.b(strArrA[i2]));
            }
        }
        sb.append(" order by time desc");
        sb.append(" limit ");
        sb.append(i);
        return b(sb.toString());
    }

    private static String[] a(String str) {
        return str.trim().split(" ");
    }

    private static d a() {
        return f.a().g();
    }
}
