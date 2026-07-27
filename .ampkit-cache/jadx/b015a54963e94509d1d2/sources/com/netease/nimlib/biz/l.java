package com.netease.nimlib.biz;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.Nullable;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.netease.nimlib.o.w;
import com.netease.nimlib.qchat.model.t;
import com.netease.nimlib.sdk.auth.LoginInfo;
import com.netease.nimlib.sdk.qchat.enums.QChatPushMsgType;
import com.taobao.accs.common.Constants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class l {
    public static long A() {
        return l("k_msg_read_tt");
    }

    public static long B() {
        return l("k_my_tmember_tt");
    }

    public static long C() {
        return l("k_my_super_tmember_tt");
    }

    public static e D() {
        return k("k_dnd_push_config_tag");
    }

    public static long E() {
        return l("k_clear_all_msg_time");
    }

    public static long F() {
        long jL = l("k_msg_delete_self");
        com.netease.nimlib.log.c.b.a.d("UserPreferences", "getMsgDeleteSelfTimeTag: " + jL);
        return jL;
    }

    public static long G() {
        return l("k_login_time");
    }

    public static boolean H() {
        return a("k_sqlcipher_rollback_msg", false);
    }

    public static boolean I() {
        return a("k_sqlcipher_reset_timetag", false);
    }

    public static boolean J() {
        return a("k_reset_roaming_msg_time_tag", false);
    }

    public static long K() {
        return l("k_stick_top_session");
    }

    public static long L() {
        return l("k_session_history_msgs_delete");
    }

    public static d M() {
        String strQueryStringValue = SyncCrossProcessDBHelper.queryStringValue("KEY_LOGIN_INFO", "");
        if (w.a((CharSequence) strQueryStringValue)) {
            return null;
        }
        try {
            d dVar = new d();
            JSONObject jSONObject = new JSONObject(strQueryStringValue);
            dVar.a(new LoginInfo.LoginInfoBuilder(jSONObject.optString("account"), jSONObject.optString("token"), jSONObject.optInt("authType"), jSONObject.optString("loginExt")).withAppKey(jSONObject.optString(Constants.KEY_APP_KEY)).withCustomClientType(jSONObject.optInt("customClientType")).build());
            dVar.a(jSONObject.optBoolean("isManualLogging"));
            return dVar;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean N() {
        return a("KEY_ALLOW_AUTO_LOGIN", false);
    }

    public static ArrayList<Long> O() {
        String strO = o("k_record_custom_sys_notify_by_msg_id");
        if (TextUtils.isEmpty(strO)) {
            return new ArrayList<>();
        }
        try {
            ArrayList<Long> arrayList = (ArrayList) i(strO);
            return arrayList == null ? new ArrayList<>() : arrayList;
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public static com.netease.nimlib.ipc.a.f P() {
        return com.netease.nimlib.ipc.a.f.a(SyncCrossProcessDBHelper.queryStringValue("k_sync_time_tag", ""));
    }

    public static SharedPreferences Q() {
        return h(com.netease.nimlib.e.b());
    }

    public static void a(String str) {
        SyncCrossProcessDBHelper.saveStringValue("k_grow_device_token", str);
    }

    public static boolean b() {
        return a("k_qchat_push_enable", true);
    }

    public static t c() {
        return j("k_qchat_dnd_push_config_tag");
    }

    public static long d() {
        return l("k_qchat_dndpush_config_tt");
    }

    public static long e() {
        return n("k_app_gray_invalid_time");
    }

    public static boolean f() {
        return a("k_mix_store_enable", false);
    }

    public static boolean g() {
        return a("k_app_status_back", true);
    }

    public static String h() {
        return o("k_client_ip");
    }

    public static long i() {
        return l("k_robot_list_tt");
    }

    public static long j() {
        return l("k_latest_broadcast");
    }

    public static String k() {
        return o("k_online_broadcasts");
    }

    public static long l() {
        return l("k_session_ack_tt");
    }

    public static long m() {
        return l("k_super_teamsession_ack_tt");
    }

    public static boolean n() {
        return a("k_mix_push_enable", true);
    }

    public static long o() {
        return l("k_dndpush_config_tt");
    }

    public static long p() {
        return l("k_revoke_msg_tt");
    }

    public static long q() {
        return l("k_super_revoke_msg_tt");
    }

    public static boolean r() {
        return a("k_donop_config_tag", false);
    }

    public static long s() {
        return l("k_donop_config_tt");
    }

    public static long t() {
        return l("k_uinfo_tt");
    }

    public static long u() {
        return l("k_friend_uinfo_tt");
    }

    public static long v() {
        return l("k_tinfo_tt");
    }

    public static long w() {
        return l("k_super_tinfo_tt");
    }

    public static long x() {
        return com.netease.nimlib.j.b() ? l("k_roaming_msg") : m("k_roaming_msg");
    }

    public static long y() {
        long jD = d("k_friend_list", -1L);
        com.netease.nimlib.log.c.b.a.N("get friend list timetag, " + jD);
        long jMax = Math.max(0L, jD);
        com.netease.nimlib.log.c.b.a.N("get friend list return timetag, " + jMax);
        return jMax;
    }

    public static long z() {
        return l("k_black_mute");
    }

    public static String a() {
        return SyncCrossProcessDBHelper.queryStringValue("k_grow_device_token", "");
    }

    public static void b(long j) {
        f("k_app_gray_invalid_time", j);
    }

    public static void c(boolean z) {
        b("k_app_status_back", z);
    }

    public static void d(long j) {
        c("k_latest_broadcast", j);
        com.netease.nimlib.log.c.b.a.d("UserPreferences", "save sync time tags: lastBroadcastMsgId =" + j);
    }

    public static void e(long j) {
        c("k_session_ack_tt", j);
        com.netease.nimlib.log.c.b.a.d("UserPreferences", "save sync time tags: sessionAckListTimeTag =" + j);
    }

    public static void f(long j) {
        c("k_super_teamsession_ack_tt", j);
        com.netease.nimlib.log.c.b.a.d("UserPreferences", "save sync time tags: superTeamSessionAckListTimeTag =" + j);
    }

    public static void g(long j) {
        c("k_dndpush_config_tt", j);
        com.netease.nimlib.log.c.b.a.d("UserPreferences", "save sync time tags: noDisturbConfigTimeTag =" + j);
    }

    public static void h(long j) {
        c("k_revoke_msg_tt", j);
        com.netease.nimlib.log.c.b.a.d("UserPreferences", "save sync time tags: revokeMsgTimeTag =" + j);
    }

    public static void i(long j) {
        c("k_super_revoke_msg_tt", j);
        com.netease.nimlib.log.c.b.a.d("UserPreferences", "save sync time tags: superTeamRevokeMsgTimeTag =" + j);
    }

    public static void j(long j) {
        c("k_donop_config_tt", j);
        com.netease.nimlib.log.c.b.a.d("UserPreferences", "save sync time tags: dontPushConfigTimeTag =" + j);
    }

    public static void k(long j) {
        c("k_uinfo_tt", j);
        com.netease.nimlib.log.c.b.a.d("UserPreferences", "save sync time tags: myUserInfoTimeTag =" + j);
    }

    public static void l(long j) {
        c("k_friend_uinfo_tt", j);
        com.netease.nimlib.log.c.b.a.d("UserPreferences", "save sync time tags: friendInfoTimeTag =" + j);
    }

    public static void m(long j) {
        c("k_tinfo_tt", j);
        com.netease.nimlib.log.c.b.a.d("UserPreferences", "save sync time tags: teamInfoTimeTag =" + j);
    }

    public static void n(long j) {
        c("k_super_tinfo_tt", j);
        com.netease.nimlib.log.c.b.a.d("UserPreferences", "save sync time tags: superTeamInfoTimeTag =" + j);
    }

    public static void o(long j) {
        if (com.netease.nimlib.e.m() || j <= x()) {
            return;
        }
        if (com.netease.nimlib.j.b()) {
            c("k_roaming_msg", j);
        } else {
            e("k_roaming_msg", j);
        }
        com.netease.nimlib.log.c.b.a.d("UserPreferences", "save sync time tags: roamingMsgTimeTag =" + j);
    }

    public static void p(long j) {
        if (j > y()) {
            c("k_friend_list", j);
            com.netease.nimlib.log.c.b.a.d("UserPreferences", "save sync time tags: friendListTimeTag =" + j);
        }
    }

    public static void q(long j) {
        if (j > z()) {
            c("k_black_mute", j);
            com.netease.nimlib.log.c.b.a.d("UserPreferences", "save sync time tags: blackAndMuteListTimeTag =" + j);
        }
    }

    public static void r(long j) {
        if (j > A()) {
            c("k_msg_read_tt", j);
            com.netease.nimlib.log.c.b.a.d("UserPreferences", "save sync time tags: p2pSessionMsgReadTimeTag =" + j);
        }
    }

    public static void s(long j) {
        if (j > B()) {
            c("k_my_tmember_tt", j);
            com.netease.nimlib.log.c.b.a.d("UserPreferences", "save sync time tags: myTeamMemberListTimeTag =" + j);
        }
    }

    public static void t(long j) {
        if (j > C()) {
            c("k_my_super_tmember_tt", j);
            com.netease.nimlib.log.c.b.a.d("UserPreferences", "save sync time tags: mySuperTeamMemberListTimeTag =" + j);
        }
    }

    public static void u(long j) {
        c("k_clear_all_msg_time", j);
    }

    public static void v(long j) {
        com.netease.nimlib.log.c.b.a.d("UserPreferences", "save sync time tags: deleteMsgSelfTimeTag =" + j);
        c("k_msg_delete_self", j);
    }

    public static void w(long j) {
        c("k_login_time", j);
    }

    public static void a(boolean z) {
        b("k_qchat_push_enable", z);
    }

    public static void b(boolean z) {
        b("k_mix_store_enable", z);
    }

    public static void c(long j) {
        if (j > i()) {
            c("k_robot_list_tt", j);
            com.netease.nimlib.log.c.b.a.d("UserPreferences", "save sync time tags: robotListTimeTag =" + j);
        }
    }

    public static void a(t tVar) {
        a("k_qchat_dnd_push_config_tag", tVar);
    }

    public static void b(String str) {
        a("k_client_ip", str);
    }

    public static void d(boolean z) {
        b("k_mix_push_enable", z);
    }

    public static void e(boolean z) {
        b("k_donop_config_tag", z);
    }

    public static void f(String str) {
        SharedPreferences.Editor editorEdit = h(str).edit();
        editorEdit.putBoolean("k_sqlcipher_rollback_main", true);
        editorEdit.commit();
    }

    public static void g(String str) {
        SharedPreferences.Editor editorEdit = h(str).edit();
        editorEdit.putBoolean("k_sqlcipher_rollback_msg", true);
        editorEdit.commit();
    }

    public static void h(boolean z) {
        b("KEY_ALLOW_AUTO_LOGIN", z);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0040 A[Catch: Exception -> 0x0044, TRY_LEAVE, TryCatch #6 {Exception -> 0x0044, blocks: (B:25:0x003b, B:27:0x0040), top: B:39:0x003b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static <T> T i(String str) throws Throwable {
        ObjectInputStream objectInputStream;
        Throwable th;
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(Base64.decode(str, 0));
        try {
            objectInputStream = new ObjectInputStream(byteArrayInputStream);
            try {
                try {
                    T t = (T) objectInputStream.readObject();
                    try {
                        byteArrayInputStream.close();
                        objectInputStream.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    return t;
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                    try {
                        byteArrayInputStream.close();
                        if (objectInputStream != null) {
                            objectInputStream.close();
                        }
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    byteArrayInputStream.close();
                    if (objectInputStream != null) {
                        objectInputStream.close();
                    }
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
            objectInputStream = null;
        } catch (Throwable th3) {
            objectInputStream = null;
            th = th3;
            byteArrayInputStream.close();
            if (objectInputStream != null) {
            }
            throw th;
        }
    }

    private static t j(String str) {
        t tVar = new t();
        String string = Q().getString(str, "");
        if (TextUtils.isEmpty(string)) {
            b(tVar);
            return tVar;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            tVar.setNoDisturbOpen(jSONObject.getBoolean("isOpen"));
            tVar.setPushShowNoDetail(jSONObject.getBoolean("isPushShow"));
            tVar.a(jSONObject.getInt("startH"));
            tVar.b(jSONObject.getInt("startM"));
            tVar.c(jSONObject.getInt("stopH"));
            tVar.d(jSONObject.getInt("stopM"));
            tVar.a(jSONObject.getBoolean("isPushDndValid"));
            tVar.setPushMsgType(QChatPushMsgType.typeOfValue(jSONObject.optInt("pushMsgType")));
            return tVar;
        } catch (Exception e) {
            e.printStackTrace();
            b(tVar);
            return tVar;
        }
    }

    private static e k(String str) {
        e eVar = new e();
        String string = Q().getString(str, "");
        if (TextUtils.isEmpty(string)) {
            b(eVar);
            return eVar;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            eVar.setOpen(jSONObject.getBoolean("isOpen"));
            eVar.b(jSONObject.getBoolean("isPushShow"));
            eVar.a(jSONObject.getInt("startH"));
            eVar.b(jSONObject.getInt("startM"));
            eVar.c(jSONObject.getInt("stopH"));
            eVar.d(jSONObject.getInt("stopM"));
            eVar.a(jSONObject.getBoolean("isPushDndValid"));
            return eVar;
        } catch (Exception e) {
            e.printStackTrace();
            b(eVar);
            return eVar;
        }
    }

    private static long l(String str) {
        return Q().getLong(str, 0L);
    }

    private static long m(String str) {
        return SyncCrossProcessDBHelper.queryLongValue(str, 0L);
    }

    private static long n(String str) {
        return Q().getLong(str, 0L);
    }

    public static void x(long j) {
        c("k_stick_top_session", j);
        com.netease.nimlib.log.c.b.a.d("UserPreferences", "save sync time tags: stickTopSessionTimeTag =" + j);
    }

    public static void a(long j) {
        c("k_qchat_dndpush_config_tt", j);
    }

    public static void b(String str, long j) {
        c("k_super_tmember_tt_tag_" + str, j);
        com.netease.nimlib.log.c.b.a.d("UserPreferences", "save super team member timetag, teamId=" + str + ", timetag=" + j);
    }

    public static long d(String str) {
        return l("k_tmember_tt_tag_" + str);
    }

    public static long e(String str) {
        return l("k_super_tmember_tt_tag_" + str);
    }

    public static SharedPreferences h(String str) {
        return com.netease.nimlib.c.b().getSharedPreferences("NIMSDK_Config_" + com.netease.nimlib.c.d() + HXBridgeUtil.UNDERLINE_STR + str, 4);
    }

    public static void y(long j) {
        c("k_session_history_msgs_delete", j);
        com.netease.nimlib.log.c.b.a.d("UserPreferences", "save sync time tags: sessionHistoryMsgDeleteTimeTag =" + j);
    }

    public static void a(String str, @Nullable SharedPreferences sharedPreferences) {
        if (sharedPreferences == null) {
            sharedPreferences = Q();
        }
        sharedPreferences.edit().putString("k_mix_push_token", str).commit();
    }

    public static void c(String str) {
        a("k_online_broadcasts", str);
    }

    private static long d(String str, long j) {
        return Q().getLong(str, j);
    }

    private static void e(String str, long j) {
        SyncCrossProcessDBHelper.saveLongValue(str, j);
    }

    private static void b(e eVar) {
        eVar.setOpen(false);
        eVar.setStartTime("22:00");
        eVar.setStopTime("08:00");
        eVar.a(false);
    }

    private static void c(String str, long j) {
        SharedPreferences.Editor editorEdit = Q().edit();
        editorEdit.putLong(str, j);
        editorEdit.commit();
    }

    public static void f(boolean z) {
        b("k_sqlcipher_reset_timetag", z);
    }

    public static void g(boolean z) {
        b("k_reset_roaming_msg_time_tag", z);
    }

    private static String o(String str) {
        return Q().getString(str, null);
    }

    public static void a(String str, long j) {
        c("k_tmember_tt_tag_" + str, j);
        com.netease.nimlib.log.c.b.a.d("UserPreferences", "save team member timetag, teamId=" + str + ", timetag=" + j);
    }

    private static void f(String str, long j) {
        SharedPreferences.Editor editorEdit = Q().edit();
        editorEdit.putLong(str, j);
        editorEdit.commit();
    }

    public static void a(e eVar) {
        a("k_dnd_push_config_tag", eVar);
    }

    private static void a(String str, e eVar) {
        SharedPreferences.Editor editorEdit = Q().edit();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isOpen", eVar.isOpen());
            jSONObject.put("isPushShow", eVar.f());
            jSONObject.put("startH", eVar.b());
            jSONObject.put("startM", eVar.c());
            jSONObject.put("stopH", eVar.d());
            jSONObject.put("stopM", eVar.e());
            jSONObject.put("isPushDndValid", eVar.a());
        } catch (Exception e) {
            e.printStackTrace();
        }
        editorEdit.putString(str, jSONObject.toString());
        editorEdit.commit();
    }

    private static void b(t tVar) {
        tVar.setNoDisturbOpen(false);
        tVar.setStartTime("22:00");
        tVar.setStopTime("08:00");
        tVar.a(false);
        tVar.setPushShowNoDetail(false);
        tVar.setPushMsgType(null);
    }

    private static void b(String str, boolean z) {
        SharedPreferences.Editor editorEdit = Q().edit();
        editorEdit.putBoolean(str, z);
        editorEdit.commit();
    }

    private static void a(String str, t tVar) {
        SharedPreferences.Editor editorEdit = Q().edit();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isOpen", tVar.isNoDisturbOpen());
            jSONObject.put("isPushShow", tVar.isPushShowNoDetail());
            jSONObject.put("startH", tVar.a());
            jSONObject.put("startM", tVar.b());
            jSONObject.put("stopH", tVar.c());
            jSONObject.put("stopM", tVar.d());
            jSONObject.put("isPushDndValid", tVar.e());
            QChatPushMsgType pushMsgType = tVar.getPushMsgType();
            if (pushMsgType != null) {
                jSONObject.put("pushMsgType", pushMsgType.getValue());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        editorEdit.putString(str, jSONObject.toString());
        editorEdit.commit();
    }

    public static void a(ArrayList<Long> arrayList) {
        a("k_record_custom_sys_notify_by_msg_id", a((Object) arrayList));
    }

    private static boolean a(String str, boolean z) {
        return Q().getBoolean(str, z);
    }

    private static void a(String str, String str2) {
        SharedPreferences.Editor editorEdit = Q().edit();
        editorEdit.putString(str, str2);
        editorEdit.commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0046 A[Catch: IOException -> 0x004a, TRY_LEAVE, TryCatch #0 {IOException -> 0x004a, blocks: (B:26:0x0041, B:28:0x0046), top: B:33:0x0041 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(Object obj) throws Throwable {
        ObjectOutputStream objectOutputStream;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream2 = null;
        try {
            objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                try {
                    objectOutputStream.writeObject(obj);
                    String str = new String(Base64.encode(byteArrayOutputStream.toByteArray(), 0));
                    try {
                        byteArrayOutputStream.close();
                        objectOutputStream.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    return str;
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                    try {
                        byteArrayOutputStream.close();
                        if (objectOutputStream != null) {
                            objectOutputStream.close();
                        }
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                objectOutputStream2 = objectOutputStream;
                try {
                    byteArrayOutputStream.close();
                    if (objectOutputStream2 != null) {
                        objectOutputStream2.close();
                    }
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
            objectOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            byteArrayOutputStream.close();
            if (objectOutputStream2 != null) {
            }
            throw th;
        }
    }
}
