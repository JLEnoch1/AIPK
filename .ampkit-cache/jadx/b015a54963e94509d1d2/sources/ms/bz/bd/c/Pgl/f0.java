package ms.bz.bd.c.Pgl;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import com.facebook.stetho.dumpapp.Framer;
import java.lang.reflect.Method;
import java.util.List;
import ms.bz.bd.c.Pgl.pbly;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
final class f0 extends pbly.pgla {
    f0() {
    }

    @Override // ms.bz.bd.c.Pgl.pbly.pgla
    public final Object b(long j, String str, Object obj) throws Throwable {
        Method declaredMethod;
        Context contextC = pblv.a().c();
        JSONArray jSONArray = new JSONArray();
        AccessibilityManager accessibilityManager = (AccessibilityManager) contextC.getSystemService((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "46f67d", new byte[]{36, 55, 22, 71, 27, 96, 62, 21, 62, 106, 44, 32, 12}));
        if (accessibilityManager != null) {
            try {
                declaredMethod = accessibilityManager.getClass().getDeclaredMethod((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "c6daa2", new byte[]{117, Framer.STDOUT_FRAME_PREFIX, 3, 60, 80, 54, 116, 22, 57, 61, 119, 48, 54, 22, 93, 32, 115, 4, 60, 51, 123, 56, 30, 1, 71, 22, 101, 5, 35, 56, 113, Framer.STDOUT_FRAME_PREFIX, 59, 28, 77, Framer.STDOUT_FRAME_PREFIX}), new Class[0]);
            } catch (Throwable unused) {
            }
            List<AccessibilityServiceInfo> list = declaredMethod != null ? (List) declaredMethod.invoke(accessibilityManager, new Object[0]) : null;
            if (list == null || list.size() == 0) {
                return jSONArray.toString();
            }
            for (AccessibilityServiceInfo accessibilityServiceInfo : list) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "d3ac60", new byte[]{112, 39}), accessibilityServiceInfo.eventTypes);
                    jSONObject.put((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "6eb54c", new byte[]{46, 99}), accessibilityServiceInfo.getId());
                    jSONArray.put(jSONObject);
                } catch (Throwable unused2) {
                }
            }
        }
        return jSONArray.toString();
    }
}
