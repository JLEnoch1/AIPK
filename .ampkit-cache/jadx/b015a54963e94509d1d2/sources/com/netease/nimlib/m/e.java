package com.netease.nimlib.m;

import com.netease.nimlib.m.d;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class e {
    public static synchronized void a(boolean z) {
        com.netease.nimlib.ipc.e.c(b(z));
    }

    public static synchronized void b(short s, long j) {
        com.netease.nimlib.ipc.e.c(d(s, j));
    }

    private static String c(short s, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("KEY_IPC_EVENT_TYPE", 1);
            jSONObject.put("KEY_PROTOCOL_SERIAL_ID", (int) s);
            jSONObject.put("KEY_REQUEST_SENT_TIMESTAMP", j);
        } catch (JSONException e) {
            e.printStackTrace();
            com.netease.nimlib.log.c.b.a.d("NtpUtils", String.format("ipcRequestSentJsonString timestamp %s JSONException %s", Long.valueOf(j), e));
        }
        return jSONObject.toString();
    }

    private static String d(short s, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("KEY_IPC_EVENT_TYPE", 2);
            jSONObject.put("KEY_PROTOCOL_SERIAL_ID", (int) s);
            jSONObject.put("KEY_RESPONSE_RECEIVED_TIMESTAMP", j);
        } catch (JSONException e) {
            e.printStackTrace();
            com.netease.nimlib.log.c.b.a.d("NtpUtils", String.format("ipcResponseReceivedJsonString timestamp %s JSONException %s", Long.valueOf(j), e));
        }
        return jSONObject.toString();
    }

    public static synchronized void a(short s, long j) {
        com.netease.nimlib.ipc.e.c(c(s, j));
    }

    private static String b(boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("KEY_IPC_EVENT_TYPE", 0);
            jSONObject.put("KEY_NTP_REFRESH_FORCE", z);
        } catch (JSONException e) {
            e.printStackTrace();
            com.netease.nimlib.log.c.b.a.d("NtpUtils", String.format("ipcNotifyHeartBeatJsonString JSONException %s", e));
        }
        return jSONObject.toString();
    }

    public static synchronized boolean a(d dVar, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int iOptInt = jSONObject.optInt("KEY_IPC_EVENT_TYPE", -1);
            if (iOptInt == -1) {
                com.netease.nimlib.log.c.b.a.e("NtpUtils", String.format("handleNtpIpcEvent %s eventType invalid %s", str, Integer.valueOf(iOptInt)));
                return false;
            }
            if (iOptInt == 0) {
                boolean zOptBoolean = jSONObject.optBoolean("KEY_NTP_REFRESH_FORCE", false);
                dVar.a((d.a) null, zOptBoolean);
                if (zOptBoolean) {
                    dVar.e();
                }
                return true;
            }
            short sOptInt = (short) jSONObject.optInt("KEY_PROTOCOL_SERIAL_ID", -1);
            if (sOptInt <= -1) {
                com.netease.nimlib.log.c.b.a.e("NtpUtils", String.format("handleNtpIpcEvent %s serial invalid %s", str, Short.valueOf(sOptInt)));
                return false;
            }
            if (iOptInt == 1) {
                long jOptLong = jSONObject.optLong("KEY_REQUEST_SENT_TIMESTAMP", -1L);
                if (jOptLong <= -1) {
                    com.netease.nimlib.log.c.b.a.e("NtpUtils", String.format("handleNtpIpcEvent %s requestSentTimestamp invalid %s", str, Long.valueOf(jOptLong)));
                    return false;
                }
                dVar.a(sOptInt, jOptLong);
                return true;
            }
            if (iOptInt == 2) {
                long jOptLong2 = jSONObject.optLong("KEY_RESPONSE_RECEIVED_TIMESTAMP", -1L);
                if (jOptLong2 <= -1) {
                    com.netease.nimlib.log.c.b.a.e("NtpUtils", String.format("handleNtpIpcEvent %s responseReceivedTimestamp invalid %s", str, Long.valueOf(jOptLong2)));
                    return false;
                }
                dVar.b(sOptInt, jOptLong2);
                return true;
            }
            com.netease.nimlib.log.c.b.a.e("NtpUtils", String.format("handleNtpIpcEvent %s no match case", str));
            return false;
        } catch (JSONException e) {
            e.printStackTrace();
            com.netease.nimlib.log.c.b.a.d("NtpUtils", String.format("handleNtpIpcEvent %s %s", str, e), e);
            return false;
        }
    }
}
