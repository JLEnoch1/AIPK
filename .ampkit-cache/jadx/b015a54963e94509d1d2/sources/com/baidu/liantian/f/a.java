package com.baidu.liantian.f;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.baidu.liantian.b;
import com.baidu.liantian.e;
import com.baidu.liantian.g.g;
import com.baidu.liantian.g.n;
import com.baidu.liantian.g.q;
import com.baidu.liantian.rp.receiver.Receiver;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.android.agoo.common.AgooConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static long f3938c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f3939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Receiver f3940b;
    private HandlerC0063a d = new HandlerC0063a(n.a());
    private e e;
    private com.baidu.liantian.e.a f;

    /* JADX INFO: renamed from: com.baidu.liantian.f.a$a, reason: collision with other inner class name */
    private class HandlerC0063a extends Handler {
        public HandlerC0063a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            try {
                switch (message.what) {
                    case 0:
                        a.b(a.this);
                        break;
                    case 1:
                        com.baidu.liantian.c.a.a(a.this.f3939a).a((com.baidu.liantian.d.a) message.obj);
                        b.a();
                        Message message2 = new Message();
                        message2.what = 10;
                        sendMessage(message2);
                        break;
                    case 2:
                        b.a();
                        a.b(a.this);
                        a.a(a.this, 0, com.baidu.liantian.g.e.m(a.this.f3939a));
                        break;
                    case 3:
                        com.baidu.liantian.b.a aVar = (com.baidu.liantian.b.a) message.obj;
                        if (aVar != null) {
                            a.a(a.this, aVar);
                            break;
                        }
                        break;
                    case 4:
                        String strValueOf = String.valueOf(message.obj);
                        if (!TextUtils.isEmpty(strValueOf)) {
                            com.baidu.liantian.c.a.a(a.this.f3939a).a(q.a(strValueOf));
                            break;
                        }
                        break;
                    case 5:
                        a.a(a.this);
                        Message message3 = new Message();
                        message3.what = 10;
                        sendMessage(message3);
                        break;
                    case 6:
                        a aVar2 = a.this;
                        a.a(aVar2, 1, com.baidu.liantian.g.e.m(aVar2.f3939a));
                        break;
                    case 7:
                        a.b(a.this);
                        a aVar3 = a.this;
                        a.a(aVar3, 1, com.baidu.liantian.g.e.m(aVar3.f3939a));
                        break;
                    case 8:
                        a aVar4 = a.this;
                        a.a(aVar4, 3, com.baidu.liantian.g.e.m(aVar4.f3939a));
                        break;
                    case 9:
                        a.a(a.this, 0, 2);
                        break;
                    case 10:
                        int iM = com.baidu.liantian.g.e.m(a.this.f3939a);
                        if (2 == iM) {
                            b.a();
                            if (com.baidu.liantian.c.a.a(a.this.f3939a).b() < new e(a.this.f3939a).e.getInt("up_nu_co", 50)) {
                                List<com.baidu.liantian.d.a> listA = com.baidu.liantian.c.a.a(a.this.f3939a).a(true, iM);
                                listA.size();
                                b.a();
                                if (listA.size() > 0) {
                                    b.a();
                                    a.a(a.this, 0, iM);
                                }
                            } else {
                                b.a();
                                a.a(a.this, 0, iM);
                            }
                        } else if (1 == iM) {
                            b.a();
                            a.a(a.this, 4, iM);
                        }
                        break;
                    case 11:
                        String strValueOf2 = String.valueOf(message.obj);
                        JSONObject jSONObjectA = com.baidu.liantian.g.e.a(a.this.f3939a, new JSONObject(strValueOf2));
                        com.baidu.liantian.e.a aVar5 = a.this.f;
                        String string = new JSONArray().put(jSONObjectA).toString();
                        a.b(new JSONObject(strValueOf2));
                        if (!aVar5.a(string)) {
                            com.baidu.liantian.g.e.a(a.this.f3939a, strValueOf2);
                        }
                        break;
                }
            } catch (Throwable unused) {
                com.baidu.liantian.g.e.a();
            }
        }
    }

    public a(Context context) {
        this.f3939a = context.getApplicationContext();
        this.e = new e(this.f3939a);
        this.f = new com.baidu.liantian.e.a(this.f3939a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("Common_section");
            if (jSONObject2 != null && jSONObject2.has(AgooConstants.ACK_PACK_NULL)) {
                return jSONObject2.optString(AgooConstants.ACK_PACK_NULL, "");
            }
            return null;
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
            return null;
        }
    }

    public final void a(Message message) {
        this.d.sendMessage(message);
    }

    private static boolean a() {
        if (f3938c <= 0) {
            return true;
        }
        if (System.currentTimeMillis() - f3938c < Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            return false;
        }
        f3938c = 0L;
        return true;
    }

    static /* synthetic */ void b(a aVar) {
        List<com.baidu.liantian.b.a> listX = aVar.e.x();
        if (listX != null) {
            for (com.baidu.liantian.b.a aVar2 : listX) {
                if (aVar.a(aVar.e.e.getString("li_pk_s", ""), aVar2.f3878b)) {
                    e eVar = aVar.e;
                    String str = aVar2.d;
                    String string = eVar.e.getString("re_net_ali2_" + str, "");
                    String strC = com.baidu.liantian.g.e.c();
                    if (!string.equals(strC)) {
                        String strD = aVar.e.d(aVar2.d);
                        com.baidu.liantian.d.a aVar3 = new com.baidu.liantian.d.a();
                        aVar3.f3929b = aVar2.d;
                        aVar3.g = 0;
                        aVar3.f3930c = 2;
                        aVar3.e = System.currentTimeMillis();
                        aVar3.f = 1;
                        aVar3.i = 5;
                        aVar3.d = com.baidu.liantian.g.e.a(aVar.f3939a, aVar2, strD, true).toString();
                        com.baidu.liantian.c.a.a(aVar.f3939a).a(aVar3);
                        String strA = q.a(com.baidu.liantian.g.e.l(aVar.f3939a).toString());
                        if (com.baidu.liantian.c.a.a(aVar.f3939a).b(strA)) {
                            aVar3.f3929b = "1001001";
                            aVar3.i = 0;
                            Context context = aVar.f3939a;
                            aVar3.d = com.baidu.liantian.g.e.a(context, aVar2.f3877a, aVar2.f3879c, "1001001", com.baidu.liantian.g.e.l(context).toString()).toString();
                            com.baidu.liantian.c.a.a(aVar.f3939a).a(aVar3);
                            com.baidu.liantian.c.a.a(aVar.f3939a).a(strA);
                        }
                        e eVar2 = aVar.e;
                        String str2 = aVar2.d;
                        eVar2.f.putString("re_net_ali2_" + str2, strC);
                        eVar2.f.commit();
                    }
                }
            }
        }
    }

    private List<com.baidu.liantian.d.a> a(int i, int i2) {
        if (i == 0 && i2 == 2) {
            return com.baidu.liantian.c.a.a(this.f3939a).a(i2);
        }
        return null;
    }

    private void a(List<com.baidu.liantian.d.a> list, int i, long j) {
        JSONObject jSONObject;
        int length;
        int i2 = this.e.e.getInt("re_net_one_lt", 5);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<com.baidu.liantian.d.a> it = list.iterator();
        int i3 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            com.baidu.liantian.d.a next = it.next();
            try {
                String string = com.baidu.liantian.g.e.a(this.f3939a, new JSONObject(next.d)).toString();
                try {
                    jSONObject = new JSONObject(string);
                    length = string.length() + i3;
                } catch (Exception unused) {
                    com.baidu.liantian.g.e.a();
                }
            } catch (Exception unused2) {
                com.baidu.liantian.g.e.a();
            }
            if (length >= 1048576 * i2) {
                b.a();
                break;
            } else {
                arrayList.add(Integer.valueOf(next.f3928a));
                arrayList2.add(new com.baidu.liantian.d.b(jSONObject, next.j, next.f3928a));
                i3 = length;
            }
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        JSONArray jSONArray = new JSONArray();
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            com.baidu.liantian.d.b bVar = (com.baidu.liantian.d.b) arrayList2.get(i4);
            if (bVar != null) {
                String str = bVar.f3932b;
                if (TextUtils.isEmpty(str)) {
                    jSONArray.put(bVar.f3931a);
                    arrayList3.add(Integer.valueOf(bVar.f3933c));
                } else {
                    if (map.containsKey(str)) {
                        JSONArray jSONArray2 = (JSONArray) map.get(str);
                        if (jSONArray2 == null) {
                            jSONArray2 = new JSONArray();
                        }
                        jSONArray2.put(bVar.f3931a);
                        map.put(str, jSONArray2);
                    } else {
                        JSONArray jSONArray3 = new JSONArray();
                        jSONArray3.put(bVar.f3931a);
                        map.put(str, jSONArray3);
                    }
                    ArrayList arrayList4 = (ArrayList) map2.get(str);
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                    }
                    arrayList4.add(Integer.valueOf(bVar.f3933c));
                    map2.put(str, arrayList4);
                }
            }
        }
        if (jSONArray.length() > 0) {
            if (this.f.a(jSONArray.toString())) {
                com.baidu.liantian.c.a.a(this.f3939a).a(arrayList3);
            } else {
                f3938c = System.currentTimeMillis();
            }
        }
        if (map.size() > 0) {
            for (String str2 : map.keySet()) {
                JSONArray jSONArray4 = (JSONArray) map.get(str2);
                if (jSONArray4 != null && jSONArray4.length() > 0) {
                    if (this.f.a(jSONArray4.toString())) {
                        com.baidu.liantian.c.a.a(this.f3939a).a((List<Integer>) map2.get(str2));
                    } else {
                        f3938c = System.currentTimeMillis();
                    }
                }
            }
        }
        com.baidu.liantian.c.a.a(this.f3939a).c();
        if (2 != i) {
            this.e.c(((long) i3) + j);
        }
    }

    private boolean a(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        if (str2.equals(this.f3939a.getPackageName())) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                if (str2.equals(jSONArray.get(i))) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    static /* synthetic */ void a(a aVar) {
        e eVar = new e(aVar.f3939a);
        int iY = eVar.y();
        Integer.toString(iY);
        b.a();
        long jCurrentTimeMillis = System.currentTimeMillis() - eVar.e.getLong("re_last_ofline_time", 0L);
        long j = iY * 3600000;
        if (jCurrentTimeMillis >= j) {
            g.a(aVar.f3939a).c();
            com.baidu.liantian.g.e.a(aVar.f3939a, j);
            eVar.b(System.currentTimeMillis());
            return;
        }
        com.baidu.liantian.g.e.a(aVar.f3939a, j - jCurrentTimeMillis);
    }

    static /* synthetic */ void a(a aVar, int i, int i2) {
        List<com.baidu.liantian.d.a> listA;
        if (i2 == 0) {
            b.a();
            return;
        }
        if (a()) {
            if (i == 1) {
                listA = com.baidu.liantian.c.a.a(aVar.f3939a).a();
                if (1 == i2) {
                    listA.size();
                    b.a();
                }
            } else if (i == 3) {
                listA = com.baidu.liantian.c.a.a(aVar.f3939a).a(false, i2);
            } else if (i == 4) {
                listA = com.baidu.liantian.c.a.a(aVar.f3939a).a(true, i2);
                listA.size();
                b.a();
            } else {
                listA = com.baidu.liantian.c.a.a(aVar.f3939a).a(i2);
            }
            if (listA.size() > 0) {
                long j = aVar.e.e.getLong("re_day_len", 0L);
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j2 = aVar.e.e.getLong("re_day_b_t", 0L);
                int i3 = aVar.e.e.getInt("re_net_dy_lt", 50);
                if (j2 == 0) {
                    aVar.e.d(jCurrentTimeMillis);
                    j2 = jCurrentTimeMillis;
                }
                b.a();
                b.a();
                if (jCurrentTimeMillis - j2 < 86400000) {
                    if (i == 3) {
                        int i4 = aVar.e.e.getInt("g_r_d_d_n", 0);
                        if (i4 >= 5) {
                            return;
                        } else {
                            aVar.e.h(i4 + 1);
                        }
                    }
                    if (j > i3 * 1048576) {
                        b.a();
                        return;
                    }
                } else {
                    aVar.e.c(0L);
                    aVar.e.d(jCurrentTimeMillis);
                    if (i == 3) {
                        aVar.e.h(0);
                    }
                }
                aVar.a(listA, i2, j);
                if (a()) {
                    List<com.baidu.liantian.d.a> listA2 = aVar.a(i, i2);
                    while (listA2 != null && listA2.size() != 0) {
                        aVar.a(listA2, i2, j);
                        if (!a()) {
                            return;
                        } else {
                            listA2 = aVar.a(i, i2);
                        }
                    }
                }
            }
        }
    }

    static /* synthetic */ void a(a aVar, com.baidu.liantian.b.a aVar2) {
        String strD = aVar.e.d(aVar2.e);
        com.baidu.liantian.d.a aVar3 = new com.baidu.liantian.d.a();
        aVar3.f3929b = aVar2.e;
        aVar3.g = 0;
        aVar3.f3930c = 1;
        aVar3.e = System.currentTimeMillis();
        aVar3.f = 1;
        aVar3.d = com.baidu.liantian.g.e.a(aVar.f3939a, aVar2, strD, false).toString();
        com.baidu.liantian.c.a.a(aVar.f3939a).a(aVar3);
        e eVar = aVar.e;
        String str = aVar2.e;
        eVar.f.putBoolean("re_net_ins_" + str, true);
        eVar.f.commit();
        String strA = q.a(com.baidu.liantian.g.e.l(aVar.f3939a).toString());
        if (com.baidu.liantian.c.a.a(aVar.f3939a).b(strA)) {
            aVar3.f3929b = "1001001";
            Context context = aVar.f3939a;
            aVar3.d = com.baidu.liantian.g.e.a(context, aVar2.f3877a, aVar2.f3879c, "1001001", com.baidu.liantian.g.e.l(context).toString()).toString();
            com.baidu.liantian.c.a.a(aVar.f3939a).a(aVar3);
            com.baidu.liantian.c.a.a(aVar.f3939a).a(strA);
        }
    }
}
