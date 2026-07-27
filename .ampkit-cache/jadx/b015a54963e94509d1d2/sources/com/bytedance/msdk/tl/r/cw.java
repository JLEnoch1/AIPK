package com.bytedance.msdk.tl.r;

import com.bytedance.sdk.component.cw.xt.s;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.component.xt.j.av;
import com.bytedance.sdk.component.xt.j.g;
import com.bytedance.sdk.component.xt.j.ws;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Map;
import xyz.adscope.amps.common.AMPSConstants;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    public static Map<String, Object> j;

    public static class j implements g {
        private ws xt(g.j jVar) {
            try {
                Field field = jVar.getClass().getDeclaredFields()[0];
                field.setAccessible(true);
                Object obj = field.get(jVar);
                Field declaredField = obj.getClass().getDeclaredField(AMPSConstants.FrequencyEventType.FREQUENCY_EVENT_TYPE_REQUEST);
                declaredField.setAccessible(true);
                s sVar = (s) declaredField.get(obj);
                declaredField.set(obj, sVar.m().j(String.valueOf(jVar.j().xt().ae().xt("b4oil169.fn.bytedance.net").j("http").xt())).xt("case-id", (String) cw.j.get("case_id")).j());
                return jVar.j();
            } catch (Throwable th) {
                vl.j(th);
                return jVar.j();
            }
        }

        @Override // com.bytedance.sdk.component.xt.j.g
        public av j(g.j jVar) throws IOException {
            ws wsVarJ = jVar.j();
            String string = wsVarJ.xt().toString();
            if (string.contains("/api/ad/union/mediation/config") || string.contains("/api/ad/union/mediation/exchange")) {
                wsVarJ = xt(jVar);
            }
            return jVar.j(wsVarJ);
        }
    }

    public static void j(Map map) {
        j = map;
    }

    public static boolean j() {
        return com.bytedance.msdk.core.j.qv().ch();
    }
}
