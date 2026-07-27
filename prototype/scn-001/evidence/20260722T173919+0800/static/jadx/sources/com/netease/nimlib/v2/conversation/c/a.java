package com.netease.nimlib.v2.conversation.c;

import android.text.TextUtils;
import com.netease.nimlib.biz.e.a;
import com.netease.nimlib.biz.i;
import com.netease.nimlib.push.packet.b.c;
import com.netease.nimlib.push.packet.c.b;
import com.netease.nimlib.push.packet.c.d;
import com.netease.nimlib.push.packet.c.f;
import com.netease.nimlib.v2.l.a.x;
import com.netease.nimlib.v2.l.c.y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    public static void a(com.netease.nimlib.push.packet.a aVar, c cVar) {
        b bVarC = c(aVar, cVar);
        if (bVarC == null) {
            return;
        }
        a.C0543a c0543a = new a.C0543a();
        c0543a.f14604a = new com.netease.nimlib.push.packet.a((byte) 28, (byte) 21, true);
        c0543a.f14605b = new f(bVarC.b());
        i.a().a(c0543a, false);
    }

    public static void b(com.netease.nimlib.push.packet.a aVar, c cVar) {
        com.netease.nimlib.log.c.b.a.d("V2ConversationUtils", "processOnlineSyncNotify header = " + aVar + ",msgProperty = " + cVar);
        b bVarC = c(aVar, cVar);
        if (bVarC == null) {
            com.netease.nimlib.log.c.b.a.d("V2ConversationUtils", "processOnlineSyncNotify pack == null");
            return;
        }
        y yVar = new y();
        try {
            yVar.a(new f(bVarC.b()));
            x.a(yVar);
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("V2ConversationUtils", "processOnlineSyncNotify unpackBody error", th);
        }
    }

    private static b c(com.netease.nimlib.push.packet.a aVar, c cVar) {
        if (!com.netease.nimlib.c.m() || cVar == null || !a(aVar)) {
            return null;
        }
        String strC = cVar.c(51);
        if (TextUtils.isEmpty(strC)) {
            return null;
        }
        c cVar2 = new c();
        try {
            JSONObject jSONObject = new JSONObject(strC);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                cVar2.a(Integer.parseInt(next), jSONObject.getString(next));
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.c.b.a.d("V2ConversationUtils", "dispatchOnlineSyncNotify parse conversationOnlineSyncNotify error,msgProperty = " + cVar, th);
        }
        String strC2 = cVar.c(52);
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(strC2)) {
            c cVar3 = new c();
            arrayList.add(cVar3);
            try {
                JSONObject jSONObject2 = new JSONObject(strC2);
                Iterator<String> itKeys2 = jSONObject2.keys();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    cVar3.a(Integer.parseInt(next2), jSONObject2.getString(next2));
                }
                if (cVar3.g(5)) {
                    cVar3.a(5, cVar.b());
                }
            } catch (Throwable th2) {
                com.netease.nimlib.log.c.b.a.d("V2ConversationUtils", "dispatchOnlineSyncNotify parse conversationOnlineSyncData error,msgProperty = " + cVar, th2);
            }
        }
        b bVar = new b();
        bVar.a(cVar2);
        d.a(bVar, (Collection<?>) arrayList);
        return bVar;
    }

    private static boolean a(com.netease.nimlib.push.packet.a aVar) {
        if (aVar == null) {
            return false;
        }
        if (aVar.j() == 7 && aVar.k() == 2) {
            return true;
        }
        if (aVar.j() == 7 && aVar.k() == 14) {
            return true;
        }
        if (aVar.j() == 8 && aVar.k() == 3) {
            return true;
        }
        if (aVar.j() == 8 && aVar.k() == 4) {
            return true;
        }
        if (aVar.j() == 21 && aVar.k() == 3) {
            return true;
        }
        return aVar.j() == 21 && aVar.k() == 18;
    }
}
