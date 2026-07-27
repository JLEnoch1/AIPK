package com.netease.nimlib.apm.event.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.netease.nimlib.sdk.msg.model.SearchOrderEnum;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class EventDBHelper {
    private static EventDBHelper instance = new EventDBHelper();
    private a eventDb = null;
    private boolean isOpen = false;

    public static EventDBHelper getInstance() {
        return instance;
    }

    private ContentValues toValue(com.netease.nimlib.apm.event.c.a aVar) {
        ContentValues contentValues = new ContentValues(3);
        contentValues.put("id", aVar.a());
        contentValues.put("time", Long.valueOf(aVar.c()));
        contentValues.put("content", aVar.b());
        contentValues.put(RemoteMessageConst.Notification.PRIORITY, Long.valueOf(aVar.e()));
        return contentValues;
    }

    public void clearEvent() {
        if (this.isOpen) {
            this.eventDb.a("DELETE FROM event_history");
        }
    }

    public void deleteEvent(List<com.netease.nimlib.apm.event.c.a> list) {
        if (this.isOpen) {
            StringBuilder sb = new StringBuilder();
            for (com.netease.nimlib.apm.event.c.a aVar : list) {
                if (aVar.d() >= 0) {
                    sb.append(", ");
                    sb.append("'");
                    sb.append(aVar.d());
                    sb.append("'");
                }
            }
            this.eventDb.a(String.format("DELETE FROM event_history where event_id IN (%s)", sb.substring(2)));
        }
    }

    public void deleteExpiredEvent(long j) {
        if (this.isOpen) {
            this.eventDb.a("DELETE FROM event_history where time < " + j);
        }
    }

    public List<com.netease.nimlib.apm.event.c.a> getAllEventOrderByTime(SearchOrderEnum searchOrderEnum) {
        if (!this.isOpen) {
            return new ArrayList();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT event_id,id,time,content FROM event_history ORDER BY time ");
        sb.append(searchOrderEnum == SearchOrderEnum.ASC ? "ASC" : "DESC");
        Cursor cursorB = this.eventDb.b(sb.toString());
        ArrayList arrayList = new ArrayList();
        if (cursorB != null) {
            while (cursorB.moveToNext()) {
                long j = cursorB.getLong(0);
                com.netease.nimlib.apm.event.c.a aVar = new com.netease.nimlib.apm.event.c.a(cursorB.getString(1), cursorB.getLong(2), cursorB.getString(3));
                aVar.a(j);
                arrayList.add(aVar);
            }
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        return arrayList;
    }

    public int getEventNum() {
        if (!this.isOpen) {
            return 0;
        }
        Cursor cursorB = this.eventDb.b("SELECT count(*) FROM event_history");
        if (cursorB != null) {
            i = cursorB.moveToNext() ? cursorB.getInt(0) : 0;
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        return i;
    }

    public List<com.netease.nimlib.apm.event.c.a> getOldEvent(long j) {
        if (!this.isOpen) {
            return new ArrayList();
        }
        Cursor cursorB = this.eventDb.b("SELECT event_id,id,time,content FROM event_history where time < " + j);
        ArrayList arrayList = new ArrayList();
        if (cursorB != null) {
            while (cursorB.moveToNext()) {
                long j2 = cursorB.getLong(0);
                com.netease.nimlib.apm.event.c.a aVar = new com.netease.nimlib.apm.event.c.a(cursorB.getString(1), cursorB.getLong(2), cursorB.getString(3));
                aVar.a(j2);
                arrayList.add(aVar);
            }
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        return arrayList;
    }

    public List<com.netease.nimlib.apm.event.c.a> getRecentEvent(int i) {
        if (!this.isOpen) {
            return new ArrayList();
        }
        Cursor cursorB = this.eventDb.b("SELECT event_id,id,time,content FROM event_history order by priority desc,time desc limit " + i);
        ArrayList arrayList = new ArrayList();
        if (cursorB != null) {
            while (cursorB.moveToNext()) {
                long j = cursorB.getLong(0);
                com.netease.nimlib.apm.event.c.a aVar = new com.netease.nimlib.apm.event.c.a(cursorB.getString(1), cursorB.getLong(2), cursorB.getString(3));
                aVar.a(j);
                arrayList.add(aVar);
            }
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        return arrayList;
    }

    public synchronized boolean open(Context context) {
        a aVar = this.eventDb;
        if (aVar != null && aVar.e()) {
            this.isOpen = true;
            return true;
        }
        try {
            a aVar2 = new a(context, null, false);
            this.eventDb = aVar2;
            boolean zD = aVar2.d();
            this.isOpen = zD;
            return zD;
        } catch (Exception e) {
            com.netease.nimlib.log.c.b.a.d("db", "open event database error", e);
            this.isOpen = false;
            return false;
        }
    }

    public void saveEvent(com.netease.nimlib.apm.event.c.a aVar) {
        if (aVar != null && this.isOpen) {
            this.eventDb.a("event_history", (String) null, toValue(aVar));
        }
    }
}
