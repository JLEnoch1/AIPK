package com.bytedance.sdk.component.panglearmor;

import android.app.Application;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Base64;
import android.view.MotionEvent;
import com.bytedance.component.sdk.annotation.DungeonFlag;
import com.bytedance.sdk.component.utils.vl;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class m {
    private static String j;
    private static ae oq;
    private static AtomicBoolean xt = new AtomicBoolean(false);
    private static final AtomicBoolean cw = new AtomicBoolean(false);
    private static String r = "";
    private static long up = 0;
    private static int m = 0;
    private static xt ae = null;
    private static volatile DisplayManager.DisplayListener tl = null;
    private static volatile boolean g = false;

    public static tl ae() {
        ae aeVar = oq;
        if (aeVar != null) {
            return aeVar.r();
        }
        return null;
    }

    public static String cw() {
        if (j == null) {
            Object objJ = j(1011, new Object[0]);
            if (objJ instanceof String) {
                j = (String) objJ;
            }
        }
        String str = j;
        return str != null ? str : "";
    }

    public static int g() {
        return m;
    }

    public static String m() {
        ae aeVar = oq;
        if (aeVar != null) {
            return aeVar.xt();
        }
        return null;
    }

    public static Context r() {
        ae aeVar = oq;
        if (aeVar != null) {
            return aeVar.j();
        }
        return null;
    }

    public static long tl() {
        return up;
    }

    public static boolean up() {
        ae aeVar = oq;
        if (aeVar != null) {
            return aeVar.cw();
        }
        return false;
    }

    @DungeonFlag
    public static String xt() {
        if (g.xt() && oq != null) {
            final Handler handlerJ = com.bytedance.sdk.component.utils.tl.j();
            final tl tlVarAe = ae();
            handlerJ.post(new Runnable() { // from class: com.bytedance.sdk.component.panglearmor.m.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (!m.cw.get()) {
                            xt unused = m.ae = xt.j((Application) m.oq.j());
                            m.xt(handlerJ);
                        }
                        up.j(m.oq.j());
                        if (SoftDecTool.acs == -1.0d) {
                            SoftDecTool.ua();
                        }
                        Object objJ = m.j(1001, new Object[]{m.oq.j()});
                        if (objJ instanceof String) {
                            String unused2 = m.r = (String) objJ;
                        }
                    } catch (Throwable th) {
                        String unused3 = m.r = m.xt(th);
                    }
                    if (tlVarAe == null || m.xt.getAndSet(true)) {
                        return;
                    }
                    JSONObject jSONObjectJ = com.bytedance.sdk.component.panglearmor.j.j.j().j(m.oq.j(), m.oq.xt());
                    if (jSONObjectJ != null && jSONObjectJ.length() > 0) {
                        tlVarAe.j("detailed_app_info", jSONObjectJ);
                    }
                    m.xt.set(false);
                }
            });
        }
        if (TextUtils.isEmpty(r)) {
            String strGc = SoftDecTool.gc();
            if (!TextUtils.isEmpty(strGc)) {
                r = strGc;
            }
        }
        return TextUtils.isEmpty(r) ? "eyJzdHRzIjoxfQ==" : r;
    }

    public static void j(ae aeVar) {
        oq = aeVar;
    }

    public static void j() {
        try {
            Context contextR = r();
            if (!up() || cw.getAndSet(true) || contextR == null) {
                return;
            }
            if (ae != null) {
                xt.j((Application) contextR).xt((Application) contextR);
                ae = null;
            }
            if (tl != null) {
                ((DisplayManager) contextR.getSystemService("display")).unregisterDisplayListener(tl);
                g = false;
                tl = null;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @DungeonFlag
    public static void xt(Handler handler) {
        if (!g.xt() || g || r() == null) {
            return;
        }
        g = true;
        if (tl == null) {
            tl = new DisplayManager.DisplayListener() { // from class: com.bytedance.sdk.component.panglearmor.m.2
                @Override // android.hardware.display.DisplayManager.DisplayListener
                public void onDisplayAdded(int i) {
                    if (i != 0) {
                        try {
                            m.j(1003, new Object[]{Integer.valueOf(i), m.r()});
                        } catch (Throwable th) {
                            vl.j(th);
                        }
                    }
                }

                @Override // android.hardware.display.DisplayManager.DisplayListener
                public void onDisplayChanged(int i) {
                    if (i != 0) {
                        try {
                            m.j(1005, new Object[]{Integer.valueOf(i), m.r()});
                        } catch (Throwable th) {
                            vl.j(th);
                        }
                    }
                }

                @Override // android.hardware.display.DisplayManager.DisplayListener
                public void onDisplayRemoved(int i) {
                    if (i != 0) {
                        try {
                            m.j(1004, new Object[]{Integer.valueOf(i), m.r()});
                        } catch (Throwable th) {
                            vl.j(th);
                        }
                    }
                }
            };
        }
        ((DisplayManager) r().getSystemService("display")).registerDisplayListener(tl, handler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @DungeonFlag
    public static String xt(Throwable th) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("stts", 3);
            jSONObject.put("exception:", th.toString());
            jSONObject.put("stacktrace:", Arrays.toString(th.getStackTrace()));
            jSONObject.put("cause:", String.valueOf(th.getCause()));
            r = Base64.encodeToString(jSONObject.toString().getBytes("UTF-8"), 0);
        } catch (Throwable th2) {
            vl.j(th2);
            r = "eyJzdHRzIjozfQ==";
        }
        return r;
    }

    @DungeonFlag
    public static Object j(int i, Object[] objArr) {
        return SoftDecTool.cn(i, objArr);
    }

    @DungeonFlag
    public static void j(final MotionEvent motionEvent) {
        if (motionEvent == null || !g.xt() || r() == null) {
            return;
        }
        if (motionEvent.getRawX() > 0.0f || motionEvent.getRawY() > 0.0f) {
            com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.component.panglearmor.m.3
                @Override // java.lang.Runnable
                public void run() {
                    m.j(1002, new Object[]{Integer.valueOf(motionEvent.getDeviceId()), m.r()});
                }
            });
        }
    }

    @DungeonFlag
    public static void j(long j2, int i) {
        up = j2;
        m = i;
    }

    public static String j(String str, long j2, int i, boolean z) {
        try {
            xt xtVar = ae;
            if (xtVar != null) {
                return xtVar.j(str, j2, i, z);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String j(String str, String str2) {
        Object objJ = j(1010, new String[]{str, str2});
        return objJ instanceof String ? (String) objJ : str2;
    }
}
