package com.netease.nimlib.avsignalling.b;

import android.text.TextUtils;
import com.netease.nimlib.push.packet.b.c;
import com.netease.nimlib.sdk.avsignalling.constant.ChannelType;
import com.netease.nimlib.sdk.avsignalling.model.MemberInfo;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    public static com.netease.nimlib.avsignalling.d.a a(c cVar) {
        int iD = cVar.d(1);
        String strC = cVar.c(2);
        String strC2 = cVar.c(3);
        String strC3 = cVar.c(7);
        long jE = cVar.e(4);
        long jE2 = cVar.e(5);
        String strC4 = cVar.c(6);
        Long lValueOf = cVar.g(26) ? Long.valueOf(cVar.e(26)) : null;
        String strC5 = cVar.c(27);
        com.netease.nimlib.avsignalling.d.a aVar = new com.netease.nimlib.avsignalling.d.a();
        aVar.a(ChannelType.retrieveType(iD));
        aVar.a(strC);
        aVar.b(strC2);
        aVar.c(strC3);
        aVar.a(jE);
        aVar.b(jE2);
        aVar.d(strC4);
        aVar.a(lValueOf);
        aVar.e(strC5);
        if (cVar.g(29)) {
            aVar.f(cVar.c(29));
        }
        return aVar;
    }

    public static ArrayList<MemberInfo> b(c cVar) {
        String strC = cVar.c(18);
        ArrayList<MemberInfo> arrayList = null;
        if (TextUtils.isEmpty(strC)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray(strC);
            int length = jSONArray.length();
            ArrayList<MemberInfo> arrayList2 = new ArrayList<>(length);
            for (int i = 0; i < length; i++) {
                try {
                    arrayList2.add(new MemberInfo(jSONArray.getJSONObject(i)));
                } catch (JSONException e) {
                    e = e;
                    arrayList = arrayList2;
                    e.printStackTrace();
                    com.netease.nimlib.log.c.b.a.f("SignallingHelper", "create members from json = " + strC + " , e = " + e);
                    return arrayList;
                }
            }
            return arrayList2;
        } catch (JSONException e2) {
            e = e2;
        }
    }
}
