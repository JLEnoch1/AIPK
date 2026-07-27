package com.netease.nimlib.superteam;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.netease.nimlib.biz.l;
import com.netease.nimlib.database.f;
import com.netease.nimlib.sdk.superteam.SuperTeam;
import com.netease.nimlib.sdk.superteam.SuperTeamMember;
import com.netease.nimlib.sdk.team.constant.TeamMemberType;
import com.netease.nimlib.sdk.team.model.MuteMemberAttachment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
public class SuperTeamDBHelperV2 {
    private static final String TAG = "SuperTeamDBHelper";

    public static void clearAllSuperTeams() {
        clearAllTeams("super_team");
    }

    public static void clearAllTeams(String str) {
        try {
            database().a("DELETE FROM " + str);
            com.netease.nimlib.log.c.b.a.d(TAG, "clear all teams");
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d(TAG, "clearAllTeams error", th);
            throw th;
        }
    }

    public static void clearTeamMembers(String str) {
        l.b(str, 0L);
        try {
            database().a(String.format("UPDATE %s SET %s=? WHERE %s=?", "super_tuser", "valid", AgooConstants.MESSAGE_BODY_GROUP), new Object[]{0, str});
            com.netease.nimlib.log.c.b.a.d(TAG, "clear team  member, tid is " + str);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d(TAG, "clearTeamMembers error", th);
            throw th;
        }
    }

    private static final com.netease.nimlib.database.b database() {
        return f.a().f();
    }

    public static void deleteSuperTeam(String str) {
        deleteTeam(str, "super_team");
    }

    public static void deleteTeam(String str, String str2) {
        try {
            database().a(String.format("UPDATE %s SET %s=? WHERE %s=?", str2, "valid_flag", "id"), new Object[]{0, str});
            com.netease.nimlib.log.c.b.a.d(TAG, "delete team id = " + str);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d(TAG, "deleteTeam error", th);
            throw th;
        }
    }

    public static void deleteTeamMember(String str, String str2) {
        try {
            database().a(String.format("UPDATE %s SET %s=? WHERE %s=? and %s=?", "super_tuser", "valid", AgooConstants.MESSAGE_BODY_GROUP, "account"), new Object[]{0, str, str2});
            com.netease.nimlib.log.c.b.a.d(TAG, String.format("delete team member tid: %s, account: %s", str, str2));
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d(TAG, "deleteTeamMember error", th);
            throw th;
        }
    }

    public static void deleteTeamMemberDirect(String str, List<c> list) {
        String str2 = "DELETE FROM super_tuser WHERE tid='" + com.netease.nimlib.database.a.c.a(str) + "' AND (";
        StringBuilder sb = new StringBuilder();
        for (c cVar : list) {
            if (sb.length() != 0) {
                sb.append(" OR account='");
            } else {
                sb.append(" account='");
            }
            sb.append(com.netease.nimlib.database.a.c.a(cVar.getAccount()) + "'");
            if (sb.length() > 10000) {
                sb.append(")");
                database().a(str2 + ((Object) sb));
                sb = new StringBuilder();
            }
        }
        if (sb.length() > 0) {
            sb.append(")");
            database().a(str2 + ((Object) sb));
        }
        com.netease.nimlib.log.c.b.a.d(TAG, String.format("delete team member direct tid: %s, memberList: %s", str, com.netease.nimlib.o.f.f(list)));
    }

    public static void deleteTeamMembers(String str, List<String> list) {
        com.netease.nimlib.database.b bVarDatabase;
        if (TextUtils.isEmpty(str) || com.netease.nimlib.o.f.c((Collection) list) || (bVarDatabase = database()) == null) {
            return;
        }
        bVarDatabase.f();
        try {
            for (String str2 : list) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("valid", (Integer) 0);
                bVarDatabase.a("super_tuser", contentValues, "tid=? and account=?", new String[]{str, str2});
            }
            bVarDatabase.h();
        } finally {
            try {
            } finally {
            }
        }
    }

    public static long getMemberBits(String str) {
        Cursor cursorB = database().b("SELECT bits FROM super_tuser where tid='" + com.netease.nimlib.database.a.c.a(str) + "' and account='" + com.netease.nimlib.database.a.c.a(com.netease.nimlib.e.b()) + "'");
        if (cursorB != null) {
            j = cursorB.moveToNext() ? cursorB.getLong(0) : 0L;
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        com.netease.nimlib.log.c.b.a.d(TAG, "get member bits, tid is " + str + ", bits is " + j);
        return j;
    }

    public static TeamMemberType getMemberType(String str, String str2) {
        Cursor cursorB = database().b("SELECT type FROM super_tuser where tid='" + com.netease.nimlib.database.a.c.a(str) + "' and account='" + com.netease.nimlib.database.a.c.a(str2) + "'");
        if (cursorB != null) {
            i = cursorB.moveToNext() ? cursorB.getInt(0) : 0;
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        return TeamMemberType.typeOfValue(i);
    }

    private static void insertBatchTeamMembers(List<c> list) {
        try {
            try {
                database().f();
                for (c cVar : list) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(AgooConstants.MESSAGE_BODY_GROUP, cVar.getTid());
                    contentValues.put("account", cVar.getAccount());
                    contentValues.put("type", Integer.valueOf(cVar.getType().getValue()));
                    contentValues.put("nick", cVar.getTeamNick());
                    contentValues.put("bits", Long.valueOf(cVar.a()));
                    contentValues.put("join_time", Long.valueOf(cVar.getJoinTime()));
                    contentValues.put("valid", Integer.valueOf(cVar.b()));
                    contentValues.put("custom", cVar.getExtension());
                    contentValues.put(MuteMemberAttachment.TAG_MUTE, Integer.valueOf(cVar.isMute() ? 1 : 0));
                    contentValues.put("invitor_accid", cVar.getInvitorAccid());
                    contentValues.put("update_time", Long.valueOf(cVar.getUpdateTime()));
                    database().b("super_tuser", null, contentValues);
                }
                database().h();
            } catch (Exception e) {
                e.printStackTrace();
                com.netease.nimlib.log.c.b.a.d(TAG, "insertBatchTeamMembers " + com.netease.nimlib.o.f.f(list), e);
            }
        } finally {
            database().g();
        }
    }

    private static c memberFromCursor(Cursor cursor) {
        c cVar = new c();
        cVar.a(cursor.getString(0));
        cVar.b(cursor.getString(1));
        cVar.a(cursor.getInt(2));
        cVar.c(cursor.getString(3));
        cVar.a(cursor.getLong(4));
        cVar.b(cursor.getLong(5));
        cVar.b(cursor.getInt(6));
        cVar.e(cursor.getString(7));
        cVar.c(cursor.getInt(8));
        cVar.d(cursor.getString(9));
        cVar.c(cursor.getLong(10));
        if (cVar.getUpdateTime() == 0) {
            cVar.c(cVar.getJoinTime());
        }
        return cVar;
    }

    public static void muteTeamMember(String str, String str2, boolean z) {
        try {
            String str3 = String.format("UPDATE %s SET %s=? WHERE %s=? and %s=?", "super_tuser", MuteMemberAttachment.TAG_MUTE, AgooConstants.MESSAGE_BODY_GROUP, "account");
            Object[] objArr = new Object[3];
            objArr[0] = Integer.valueOf(z ? 1 : 0);
            objArr[1] = str;
            objArr[2] = str2;
            database().a(str3, objArr);
            com.netease.nimlib.log.c.b.a.d(TAG, String.format("mute team member, tid=%s, account=%s, mute=%s", str, str2, Boolean.valueOf(z)));
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d(TAG, "muteTeamMember error", th);
            throw th;
        }
    }

    public static void muteTeamMembers(String str, List<String> list, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("update ");
        sb.append("super_tuser");
        sb.append(" set ");
        sb.append(MuteMemberAttachment.TAG_MUTE);
        sb.append(ContainerUtils.KEY_VALUE_DELIMITER);
        sb.append(z ? 1 : 0);
        sb.append(" where ");
        sb.append(AgooConstants.MESSAGE_BODY_GROUP);
        sb.append("='");
        sb.append(com.netease.nimlib.database.a.c.a(str));
        sb.append("' and ");
        sb.append("account");
        sb.append(" in ('");
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            sb.append(com.netease.nimlib.database.a.c.a(it.next()));
            sb.append("','");
        }
        sb.replace(sb.length() - 2, sb.length(), ")");
        database().a(sb.toString());
    }

    public static List<String> queryAllSuperTeamId() {
        return queryAllTeamId("super_team");
    }

    public static ArrayList<SuperTeam> queryAllSuperTeams() {
        return queryAllTeams("super_team");
    }

    public static List<String> queryAllTeamId(String str) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorB = database().b("SELECT id from " + str);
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

    public static ArrayList<SuperTeam> queryAllTeams() {
        return queryAllTeams("super_team");
    }

    public static Set<String> queryMemberAccountList(String str) {
        HashSet hashSet = new HashSet();
        Cursor cursorB = database().b("SELECT account from super_tuser where tid='" + com.netease.nimlib.database.a.c.a(str) + "' and CAST(valid AS INTEGER)=1 ORDER BY join_time ASC");
        if (cursorB != null) {
            while (cursorB.moveToNext()) {
                hashSet.add(cursorB.getString(0));
            }
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        com.netease.nimlib.log.c.b.a.d(TAG, "query member account list , tid = " + str + " , account size = " + hashSet.size());
        return hashSet;
    }

    public static List<c> queryMemberByIds(String str, List<String> list) {
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(list.size());
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            return arrayList;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time from super_tuser where tid='" + com.netease.nimlib.database.a.c.a(str) + "' and account in('");
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            sb.append(com.netease.nimlib.database.a.c.a(it.next()));
            sb.append("','");
        }
        sb.replace(sb.length() - 2, sb.length(), ")");
        Cursor cursorB = database().b(sb.toString());
        if (cursorB != null) {
            while (cursorB.moveToNext()) {
                arrayList.add(memberFromCursor(cursorB));
            }
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        return arrayList;
    }

    public static int queryMemberCount(String str) {
        Cursor cursorB = database().b("SELECT COUNT(*) from super_tuser where tid='" + com.netease.nimlib.database.a.c.a(str) + "' and CAST(valid AS INTEGER)=1");
        if (cursorB != null) {
            i = cursorB.moveToNext() ? cursorB.getInt(0) : 0;
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        return i;
    }

    public static ArrayList<c> queryMemberList(String str) {
        ArrayList<c> arrayList = new ArrayList<>();
        Cursor cursorB = database().b("SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time from super_tuser where tid='" + com.netease.nimlib.database.a.c.a(str) + "' and CAST(valid AS INTEGER)=1 ORDER BY join_time ASC");
        if (cursorB != null) {
            while (cursorB.moveToNext()) {
                arrayList.add(memberFromCursor(cursorB));
            }
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        com.netease.nimlib.log.c.b.a.d(TAG, "query member list , tid = " + str + " , member size = " + arrayList.size());
        return arrayList;
    }

    public static List<c> queryMemberListByServerTeamMembers(List<c> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            com.netease.nimlib.log.b.L("superTeam queryMemberListByServerTeamMembers memberList.size = " + size);
            if (size <= 100) {
                queryMemberListByServerTeamMembers(list, arrayList);
            } else {
                int i = size / 100;
                int i2 = size % 100;
                for (int i3 = 0; i3 < i; i3++) {
                    int i4 = i3 * 100;
                    int i5 = i4 + 100;
                    List<c> listSubList = list.subList(i4, i5);
                    com.netease.nimlib.log.b.a("superTeam queryMemberListByServerTeamMembers for i = %d,fromIndex = %d,toIndex = %d", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
                    queryMemberListByServerTeamMembers(listSubList, arrayList);
                }
                if (i2 > 0) {
                    int i6 = i * 100;
                    int i7 = i2 + i6;
                    List<c> listSubList2 = list.subList(i6, i7);
                    com.netease.nimlib.log.b.a("superTeam queryMemberListByServerTeamMembers lastFromIndex = %d,lastToIndex = %d", Integer.valueOf(i6), Integer.valueOf(i7));
                    queryMemberListByServerTeamMembers(listSubList2, arrayList);
                }
            }
            com.netease.nimlib.log.c.b.a.d(TAG, "superTeam queryMemberListByServerTeamMembers , result size = " + arrayList.size());
        }
        return arrayList;
    }

    public static Map<String, c> queryMemberMapByAccids(String str, List<String> list) {
        HashMap map = new HashMap();
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            return map;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time from super_tuser where tid='" + com.netease.nimlib.database.a.c.a(str) + "' and CAST(valid AS INTEGER)=1 and account in('");
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            sb.append(com.netease.nimlib.database.a.c.a(it.next()));
            sb.append("','");
        }
        sb.replace(sb.length() - 2, sb.length(), ")");
        Cursor cursorB = database().b(sb.toString());
        if (cursorB != null) {
            while (cursorB.moveToNext()) {
                c cVarMemberFromCursor = memberFromCursor(cursorB);
                map.put(cVarMemberFromCursor.getAccount(), cVarMemberFromCursor);
            }
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        return map;
    }

    public static long queryMemberTimetag(String str) {
        Cursor cursorB = database().b("SELECT member_tt from super_team where id='" + com.netease.nimlib.database.a.c.a(str) + "'");
        if (cursorB != null) {
            j = cursorB.moveToNext() ? cursorB.getLong(0) : 0L;
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        com.netease.nimlib.log.c.b.a.d(TAG, "query member timetag tid = " + str + ", timetag = " + j);
        return j;
    }

    public static ArrayList<SuperTeamMember> queryMutedMemberList(String str) {
        ArrayList<SuperTeamMember> arrayList = new ArrayList<>();
        Cursor cursorB = database().b("SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time from super_tuser where tid='" + com.netease.nimlib.database.a.c.a(str) + "' and CAST(valid AS INTEGER)=1 and CAST(" + MuteMemberAttachment.TAG_MUTE + " AS INTEGER)=1");
        if (cursorB != null) {
            while (cursorB.moveToNext()) {
                arrayList.add(memberFromCursor(cursorB));
            }
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        return arrayList;
    }

    public static b querySuperTeam(String str) {
        return queryTeam(str, "super_team");
    }

    public static ArrayList<SuperTeam> querySuperTeamListById(List<String> list) {
        return queryTeamListById(list, "super_team");
    }

    public static b queryTeam(String str, String str2) {
        Cursor cursorB = database().b("SELECT id,name,creator,type,level,valid_flag,count,member_tt,introduce,announcement,config,timetag,extension,create_time,join_mode,member_flag,ext_server,bits,icon,be_invite_mode,invite_mode,update_tinfo_mode,update_custom_mode,all_mute from " + str2 + " where id='" + com.netease.nimlib.database.a.c.a(str) + "'");
        if (cursorB != null) {
            bVarTeamFromCursor = cursorB.moveToNext() ? teamFromCursor(cursorB) : null;
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        com.netease.nimlib.log.c.b.a.d(TAG, "query team id = " + str + ", team = " + bVarTeamFromCursor);
        return bVarTeamFromCursor;
    }

    public static int queryTeamCount() {
        Cursor cursorB = database().b("SELECT COUNT(*) from super_team where CAST(valid_flag AS  )= 1 and CAST(member_flag AS INTEGER)= 1");
        if (cursorB != null) {
            i = cursorB.moveToNext() ? cursorB.getInt(0) : 0;
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        com.netease.nimlib.log.c.b.a.d(TAG, "query team count = " + i);
        return i;
    }

    public static ArrayList<String> queryTeamIdByName(String str) {
        String str2 = "SELECT id from super_team where name='" + com.netease.nimlib.database.a.c.a(str) + "'";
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

    public static ArrayList<SuperTeam> queryTeamListById(List<String> list, String str) {
        ArrayList<SuperTeam> arrayList = new ArrayList<>();
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT ");
            sb.append("id,name,creator,type,level,valid_flag,count,member_tt,introduce,announcement,config,timetag,extension,create_time,join_mode,member_flag,ext_server,bits,icon,be_invite_mode,invite_mode,update_tinfo_mode,update_custom_mode,all_mute");
            sb.append(" from ");
            sb.append(str);
            sb.append(" where ");
            sb.append("id");
            sb.append(" in ('");
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                sb.append(com.netease.nimlib.database.a.c.a(it.next()));
                sb.append("','");
            }
            sb.replace(sb.length() - 2, sb.length(), ")");
            Cursor cursorB = database().b(sb.toString());
            if (cursorB != null) {
                while (cursorB.moveToNext()) {
                    arrayList.add(teamFromCursor(cursorB));
                }
                if (!cursorB.isClosed()) {
                    cursorB.close();
                }
            }
        }
        return arrayList;
    }

    public static Map<String, b> queryTeamMapById(Collection<String> collection, String str) {
        HashMap map = new HashMap();
        if (collection != null && !collection.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT ");
            sb.append("id,name,creator,type,level,valid_flag,count,member_tt,introduce,announcement,config,timetag,extension,create_time,join_mode,member_flag,ext_server,bits,icon,be_invite_mode,invite_mode,update_tinfo_mode,update_custom_mode,all_mute");
            sb.append(" from ");
            sb.append(str);
            sb.append(" where ");
            sb.append("id");
            sb.append(" in ('");
            Iterator<String> it = collection.iterator();
            while (it.hasNext()) {
                sb.append(com.netease.nimlib.database.a.c.a(it.next()));
                sb.append("','");
            }
            sb.replace(sb.length() - 2, sb.length(), ")");
            Cursor cursorB = database().b(sb.toString());
            if (cursorB != null) {
                while (cursorB.moveToNext()) {
                    b bVarTeamFromCursor = teamFromCursor(cursorB);
                    map.put(bVarTeamFromCursor.getId(), bVarTeamFromCursor);
                }
                if (!cursorB.isClosed()) {
                    cursorB.close();
                }
            }
        }
        return map;
    }

    public static c queryTeamMember(String str, String str2) {
        Cursor cursorB = database().b("SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time from super_tuser where tid='" + com.netease.nimlib.database.a.c.a(str) + "' and account='" + com.netease.nimlib.database.a.c.a(str2) + "'");
        if (cursorB != null) {
            cVarMemberFromCursor = cursorB.moveToNext() ? memberFromCursor(cursorB) : null;
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        com.netease.nimlib.log.c.b.a.d(TAG, "query member , tid = " + str + " , account = " + str2 + " , member = " + cVarMemberFromCursor);
        return cVarMemberFromCursor;
    }

    public static String queryTeamMemberNick(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        sb.append(AgooConstants.MESSAGE_BODY_GROUP);
        sb.append(" = ? AND ");
        sb.append("account");
        sb.append(" = ?)");
        Cursor cursorA = database().a("SELECT nick from super_tuser where " + ((CharSequence) sb), new String[]{str, str2});
        if (cursorA != null) {
            string = cursorA.moveToNext() ? cursorA.getString(0) : null;
            if (!cursorA.isClosed()) {
                cursorA.close();
            }
        }
        com.netease.nimlib.log.c.b.a.d(TAG, "query super team member nick , tid = " + str + " , account = " + str2 + " , nick = " + string);
        return string;
    }

    public static List<c> queryTeamMembers(String str, List<String> list) {
        ArrayList arrayList = new ArrayList(list != null ? list.size() : 0);
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            return arrayList;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time from super_tuser where tid='" + com.netease.nimlib.database.a.c.a(str) + "' and CAST(valid AS INTEGER)=1 and account in('");
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            sb.append(com.netease.nimlib.database.a.c.a(it.next()));
            sb.append("','");
        }
        sb.replace(sb.length() - 2, sb.length(), ")");
        Cursor cursorB = database().b(sb.toString());
        if (cursorB != null) {
            while (cursorB.moveToNext()) {
                arrayList.add(memberFromCursor(cursorB));
            }
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        return arrayList;
    }

    public static String queryTeamName(String str) {
        Cursor cursorB = database().b("SELECT name from super_team where id='" + com.netease.nimlib.database.a.c.a(str) + "'");
        if (cursorB != null) {
            string = cursorB.moveToNext() ? cursorB.getString(0) : null;
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        com.netease.nimlib.log.c.b.a.d(TAG, "query team name id = " + str + ", name = " + string);
        return string;
    }

    public static void quitSuperTeam(String str) {
        quitTeam(str, "super_team");
    }

    public static void quitTeam(String str, String str2) {
        try {
            database().a(String.format("UPDATE %s SET %s=? WHERE %s=?", str2, "member_flag", "id"), new Object[]{0, str});
            com.netease.nimlib.log.c.b.a.d(TAG, "quit team id = " + str);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d(TAG, "quitTeam error", th);
            throw th;
        }
    }

    public static void refreshAllTeamMembers(String str, List<c> list, List<c> list2) {
        database().f();
        try {
            saveTeamMembers(list);
            deleteTeamMemberDirect(str, list2);
            database().h();
        } finally {
            try {
            } finally {
            }
        }
    }

    public static void saveSuperTeam(b bVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(bVar);
        saveTeams(arrayList);
    }

    public static void saveTeamMember(c cVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(cVar);
        saveTeamMembers(arrayList);
    }

    public static void saveTeamMembers(List<c> list) {
        saveTeamMembersB(list);
    }

    public static void saveTeamMembersB(List<c> list) {
        if (list == null) {
            return;
        }
        int size = list.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 200;
            insertBatchTeamMembers(list.subList(i, Math.min(i2, size)));
            i = i2;
        }
        com.netease.nimlib.log.c.b.a.d(TAG, "save team members: count=" + list.size());
    }

    public static void saveTeams(List<b> list) {
        saveTeams(list, "super_team");
    }

    private static void saveTeamsV2(List<b> list, String str) {
        if (list == null || list.isEmpty()) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = "super_team";
        }
        com.netease.nimlib.database.b bVar = null;
        try {
            com.netease.nimlib.database.b bVarDatabase = database();
            if (bVarDatabase == null) {
                if (bVarDatabase != null) {
                    try {
                        bVarDatabase.g();
                        return;
                    } catch (Throwable th) {
                        com.netease.nimlib.log.c.b.a.d(TAG, "saveTeamsV2 endTransaction error", th);
                        return;
                    }
                }
                return;
            }
            try {
                bVarDatabase.f();
                for (b bVar2 : list) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("id", bVar2.getId());
                    contentValues.put("name", bVar2.getName());
                    contentValues.put("creator", bVar2.getCreator());
                    contentValues.put("type", Integer.valueOf(bVar2.getType().getValue()));
                    contentValues.put(MapBundleKey.MapObjKey.OBJ_LEVEL, Integer.valueOf(bVar2.a()));
                    contentValues.put("valid_flag", Integer.valueOf(bVar2.b()));
                    contentValues.put("count", Integer.valueOf(bVar2.getMemberCount()));
                    contentValues.put("member_tt", Long.valueOf(bVar2.d()));
                    contentValues.put("introduce", bVar2.getIntroduce());
                    contentValues.put("announcement", bVar2.getAnnouncement());
                    contentValues.put("config", bVar2.f());
                    contentValues.put("timetag", Long.valueOf(bVar2.c()));
                    contentValues.put("extension", bVar2.getExtension());
                    contentValues.put("create_time", Long.valueOf(bVar2.getCreateTime()));
                    contentValues.put("join_mode", Integer.valueOf(bVar2.getVerifyType().getValue()));
                    contentValues.put("member_flag", Integer.valueOf(bVar2.e()));
                    contentValues.put("ext_server", bVar2.getExtServer());
                    contentValues.put("bits", Long.valueOf(bVar2.g()));
                    contentValues.put(RemoteMessageConst.Notification.ICON, bVar2.getIcon());
                    contentValues.put("be_invite_mode", Integer.valueOf(bVar2.getTeamBeInviteMode().getValue()));
                    contentValues.put("invite_mode", Integer.valueOf(bVar2.getTeamInviteMode().getValue()));
                    contentValues.put("update_tinfo_mode", Integer.valueOf(bVar2.getTeamUpdateMode().getValue()));
                    contentValues.put("update_custom_mode", Integer.valueOf(bVar2.getTeamExtensionUpdateMode().getValue()));
                    contentValues.put("all_mute", Integer.valueOf(bVar2.getMuteMode().getValue()));
                    bVarDatabase.c(str, null, contentValues);
                }
                bVarDatabase.h();
                try {
                    bVarDatabase.g();
                } catch (Throwable th2) {
                    com.netease.nimlib.log.c.b.a.d(TAG, "saveTeamsV2 endTransaction error", th2);
                }
            } catch (Throwable th3) {
                th = th3;
                bVar = bVarDatabase;
                try {
                    com.netease.nimlib.log.c.b.a.d(TAG, "saveTeamsV2 error" + th, th);
                    throw th;
                } catch (Throwable th4) {
                    if (bVar != null) {
                        try {
                            bVar.g();
                        } catch (Throwable th5) {
                            com.netease.nimlib.log.c.b.a.d(TAG, "saveTeamsV2 endTransaction error", th5);
                        }
                    }
                    throw th4;
                }
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    public static List<SuperTeam> searchTeamsByKeyword(String str) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorB = database().b("SELECT id,name,creator,type,level,valid_flag,count,member_tt,introduce,announcement,config,timetag,extension,create_time,join_mode,member_flag,ext_server,bits,icon,be_invite_mode,invite_mode,update_tinfo_mode,update_custom_mode,all_mute from super_team where CAST(valid_flag AS INTEGER)= 1 and CAST(member_flag AS INTEGER)= 1 and name like " + com.netease.nimlib.database.a.c.b(str));
        if (cursorB != null) {
            while (cursorB.moveToNext()) {
                arrayList.add(teamFromCursor(cursorB));
            }
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        return arrayList;
    }

    private static b teamFromCursor(Cursor cursor) {
        b bVar = new b();
        bVar.a(cursor.getString(0));
        bVar.b(cursor.getString(1));
        bVar.c(cursor.getString(2));
        bVar.a(cursor.getInt(3));
        bVar.b(cursor.getInt(4));
        bVar.c(cursor.getInt(5));
        bVar.d(cursor.getInt(6));
        bVar.b(cursor.getLong(7));
        bVar.d(cursor.getString(8));
        bVar.e(cursor.getString(9));
        bVar.f(cursor.getString(10));
        bVar.a(cursor.getLong(11));
        bVar.setExtension(cursor.getString(12));
        bVar.c(cursor.getLong(13));
        bVar.e(cursor.getInt(14));
        bVar.f(cursor.getInt(15));
        bVar.g(cursor.getString(16));
        bVar.d(cursor.getLong(17));
        bVar.h(cursor.getString(18));
        bVar.h(cursor.getInt(19));
        bVar.g(cursor.getInt(20));
        bVar.i(cursor.getInt(21));
        bVar.j(cursor.getInt(22));
        bVar.k(cursor.getInt(23));
        b.a(bVar, getMemberBits(bVar.getId()));
        return bVar;
    }

    public static void updateTeamMemberInvitor(String str, Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        database().f();
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                database().a(String.format("UPDATE %s SET %s=? WHERE %s=? and %s=?", "super_tuser", "invitor_accid", AgooConstants.MESSAGE_BODY_GROUP, "account"), new Object[]{entry.getValue(), str, entry.getKey()});
            }
            database().h();
        } finally {
            try {
            } finally {
            }
        }
    }

    public static void updateTeamMemberTimeTag(String str, long j) {
        updateTeamMemberTimeTag("super_team", str, j);
    }

    public static ArrayList<SuperTeam> queryAllTeams(String str) {
        ArrayList<SuperTeam> arrayList = new ArrayList<>();
        Cursor cursorB = database().b("SELECT id,name,creator,type,level,valid_flag,count,member_tt,introduce,announcement,config,timetag,extension,create_time,join_mode,member_flag,ext_server,bits,icon,be_invite_mode,invite_mode,update_tinfo_mode,update_custom_mode,all_mute from " + str + " where CAST(valid_flag AS INTEGER)= 1 and CAST(member_flag AS INTEGER)= 1 ");
        if (cursorB != null) {
            while (cursorB.moveToNext()) {
                arrayList.add(teamFromCursor(cursorB));
            }
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        com.netease.nimlib.log.c.b.a.d(TAG, "query all teams size = " + arrayList.size());
        return arrayList;
    }

    public static void saveTeams(List<b> list, String str) {
        if (list == null || list.isEmpty()) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = "super_team";
        }
        int size = list.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 200;
            saveTeamsV2(list.subList(i, Math.min(i2, size)), str);
            i = i2;
        }
        com.netease.nimlib.log.c.b.a.d(TAG, "save teams count = " + size);
    }

    public static void updateTeamMemberTimeTag(String str, String str2, long j) {
        try {
            database().a(String.format("UPDATE %s SET %s=? WHERE %s=?", str, "member_tt", "id"), new Object[]{Long.valueOf(j), str2});
            com.netease.nimlib.log.c.b.a.d(TAG, "updateTeamMemberTimeTag team id = " + str2 + ", timeTag = " + j);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d(TAG, "updateTeamMemberTimeTag error", th);
            throw th;
        }
    }

    public static int clearTeamMembers(boolean z, List<String> list) {
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            sb.append("DELETE FROM super_tuser WHERE ");
            if (!z) {
                sb.append("account");
                sb.append("!='");
                sb.append(com.netease.nimlib.database.a.c.a(com.netease.nimlib.e.b()));
                sb.append("' AND ");
            }
            sb.append(AgooConstants.MESSAGE_BODY_GROUP);
            sb.append(" in ('");
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                sb.append(com.netease.nimlib.database.a.c.a(it.next()));
                sb.append("','");
            }
            sb.replace(sb.length() - 2, sb.length(), ")");
            String strB = com.netease.nimlib.e.b();
            String strJ = database().j();
            if (strB != null && strJ != null && !strB.equals(strJ)) {
                com.netease.nimlib.log.c.b.a.d(TAG, "clearSuperTeamMembers, account not match, db uid=" + strJ + ", cache uid=" + strB);
                return -1;
            }
            database().a(sb.toString());
            com.netease.nimlib.log.c.b.a.d(TAG, String.format("clear team members, tidList: %s", com.netease.nimlib.o.f.f(list)));
        }
        return 0;
    }

    public static ArrayList<c> queryMemberList(String str, int i, int i2) {
        ArrayList<c> arrayList = new ArrayList<>();
        Cursor cursorB = database().b("SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time from super_tuser where tid='" + com.netease.nimlib.database.a.c.a(str) + "' and CAST(valid AS INTEGER)=1 ORDER BY join_time ASC limit " + i2 + " offset " + i);
        if (cursorB != null) {
            while (cursorB.moveToNext()) {
                arrayList.add(memberFromCursor(cursorB));
            }
            if (!cursorB.isClosed()) {
                cursorB.close();
            }
        }
        com.netease.nimlib.log.c.b.a.d(TAG, "query member list , tid = " + str + " , member size = " + arrayList.size());
        return arrayList;
    }

    private static List<c> queryMemberListByServerTeamMembers(List<c> list, List<c> list2) {
        if (list != null && !list.isEmpty()) {
            String[] strArr = new String[list.size() * 2];
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < list.size(); i++) {
                if (i != 0) {
                    sb.append(" OR ");
                }
                sb.append("(");
                sb.append(AgooConstants.MESSAGE_BODY_GROUP);
                sb.append(" = ? AND ");
                sb.append("account");
                sb.append(" = ?)");
                c cVar = list.get(i);
                int i2 = i * 2;
                strArr[i2] = cVar.getTid();
                strArr[i2 + 1] = cVar.getAccount();
            }
            String str = "SELECT tid,account,type,nick,bits,join_time,valid,custom,mute,invitor_accid,update_time from super_tuser where " + ((CharSequence) sb);
            com.netease.nimlib.log.b.L("superTeam queryMemberListByServerTeamMembers sql = " + str);
            Cursor cursorA = database().a(str, strArr);
            if (cursorA != null) {
                while (cursorA.moveToNext()) {
                    list2.add(memberFromCursor(cursorA));
                }
                if (!cursorA.isClosed()) {
                    cursorA.close();
                }
            }
            com.netease.nimlib.log.b.a("superTeam queryMemberListByServerTeamMembers result", list2);
        }
        return list2;
    }
}
