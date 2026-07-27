package ms.bz.bd.c.Pgl;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.view.InputDeviceCompat;
import com.facebook.stetho.dumpapp.Framer;
import com.umeng.analytics.pro.ei;
import com.volcengine.mobsecBiz.metasec.listener.PglITokenObserver;
import defpackage.vt2;
import defpackage.wt2;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes5.dex */
public final class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile boolean f24338a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ConcurrentHashMap f24339b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static CopyOnWriteArraySet f24340c = new CopyOnWriteArraySet();

    public interface pgla {
        Map<String, String> a(String str, byte[] bArr);

        void b(String str);

        void c(String str);
    }

    protected n0() {
    }

    public static void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "03a485", new byte[]{46, 63, 32, 69, 23, Framer.STDIN_FRAME_PREFIX, Framer.ENTER_FRAME_PREFIX, 6, 22, 109, 47, 56, 1, 72, 71, 54, 60, 25, 53, 106, 97, 124, Framer.STDIN_REQUEST_FRAME_PREFIX, ei.k, 71});
        Iterator it = f24340c.iterator();
        while (it.hasNext()) {
            ((PglITokenObserver) it.next()).onTokenLoaded(str);
        }
    }

    static synchronized void b(Context context) {
        if (!f24338a) {
            Context applicationContext = context.getApplicationContext();
            pblv.a().b(applicationContext);
            e1.a(applicationContext);
            com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "a3d8a5", new byte[]{62, 60, 4});
            pbly.b(16777218, new j());
            pbly.b(16777217, new u());
            com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "955618", new byte[]{102, 58, 66});
            pbly.b(16777219, new f0());
            pbly.b(16777221, new g0());
            pbly.b(16777222, new h0());
            pbly.b(16777223, new i0());
            pbly.b(16777224, new j0());
            pbly.b(16777225, new k0());
            pbly.b(16777226, new l0());
            pbly.b(16777228, new pblz());
            pbly.b(InputDeviceCompat.SOURCE_JOYSTICK, new a());
            pbly.b(16777233, new b());
            pbly.b(16777235, new c());
            pbly.b(16777238, new d());
            pbly.b(16777239, new e());
            pbly.b(16777241, new f());
            pbly.b(16777242, new g());
            pbly.b(16777243, new h());
            pbly.b(16777244, new i());
            pbly.b(16777245, new k());
            pbly.b(16777246, new l());
            pbly.b(16777247, new m());
            pbly.b(16777248, new n());
            pbly.b(16777249, new o());
            pbly.b(16777250, new p());
            pbly.b(16777251, new q());
            pbly.b(16777240, new r());
            pbly.b(16777252, new s());
            pbly.b(16777253, new t());
            pbly.b(16777254, new v());
            pbly.b(16777255, new w());
            pbly.b(16777256, new x());
            pbly.b(16777257, new y());
            pbly.b(16777258, new z());
            pbly.b(16777259, new a0());
            pbly.b(16777261, new b0());
            pbly.b(16777266, new c0());
            pbly.b(16777272, new d0());
            pbly.b(33554435, new e0());
            v0.a();
            w0.a();
            com.volcengine.mobsecBiz.matrix.pgla.a(16777219, 0, 0L, null, applicationContext);
            f24338a = true;
        }
    }

    public static synchronized void c(String str) {
        if (pblv.a().c() != null) {
            pblu pbluVar = (pblu) f24339b.get(str);
            if (e(str) != null && pbluVar != null) {
                f24340c.addAll(pbluVar.p);
                vt2 vt2VarA = wt2.a(str);
                if (vt2VarA != null) {
                    vt2VarA.b((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "3856e8", new byte[]{29, 51, 72, 75, 78, 16, 34, 28, 116, 105, 48, 46}));
                }
            }
        }
    }

    public static synchronized boolean d(Context context, pblu pbluVar) {
        if (context == null) {
            throw new NullPointerException((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "074801", new byte[]{34, 58, 73, 88, 10, 62, 39, 86, 102, 103, 52, 57, 67, 12, 1, 41, 39, 86, 103, 109, 97, 59, 82, 64, 3}));
        }
        if (pbluVar == null) {
            throw new NullPointerException((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "1649cb", new byte[]{35, 59, 73, 75, 85, 114, 114, 20, 106, 124, 44, 48, 7, 67, 83, 97, 114, 21, 96, 41, 46, Framer.ENTER_FRAME_PREFIX, 75, 65}));
        }
        String str = pbluVar.f24374a;
        String str2 = (str == null || str.length() <= 0) ? pbluVar.g : pbluVar.f24374a;
        if (str2 == null || str2.length() <= 0) {
            throw new NullPointerException((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "1497c9", new byte[]{Framer.ENTER_FRAME_PREFIX, 38, 90, 106, Framer.EXIT_FRAME_PREFIX, 110, 63, 0, 123, 115, 96, 52, 79, 3, 79, 43, 38}));
        }
        if (!f24338a) {
            synchronized (n0.class) {
                if (!f24338a) {
                    b(context);
                    f24338a = true;
                }
            }
        }
        if (f24339b.containsKey(str2)) {
            return false;
        }
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(pblu.a(pbluVar.f24374a));
        jSONArray.put(pblu.a(pbluVar.h));
        jSONArray.put(pblu.a(pbluVar.g));
        jSONArray.put(pblu.a(pbluVar.i));
        jSONArray.put(pblu.a(n1.a()));
        jSONArray.put(pblu.a(pbluVar.f24375b));
        jSONArray.put(pblu.a(pbluVar.f24376c));
        jSONArray.put(pblu.a(pbluVar.d));
        jSONArray.put(pblu.a(pbluVar.e));
        jSONArray.put(pblu.a(pbluVar.f));
        jSONArray.put(String.valueOf(pbluVar.k));
        jSONArray.put(String.valueOf(pbluVar.l));
        jSONArray.put(String.valueOf(pbluVar.m));
        JSONArray jSONArray2 = new JSONArray();
        for (Map.Entry<String, String> entry : pbluVar.n.entrySet()) {
            if (!TextUtils.isEmpty(entry.getKey())) {
                jSONArray2.put(pblu.a(entry.getKey()));
                jSONArray2.put(pblu.a(entry.getValue()));
            }
        }
        jSONArray.put(jSONArray2);
        JSONArray jSONArray3 = new JSONArray();
        for (Map.Entry entry2 : pbluVar.o.entrySet()) {
            if (!TextUtils.isEmpty((CharSequence) entry2.getKey())) {
                if (((String) entry2.getKey()).equals("kOA1") && TextUtils.equals((CharSequence) entry2.getValue(), "1")) {
                    a1.f24312c = false;
                    a1.d = pbluVar.j;
                }
                jSONArray3.put(pblu.a(entry2.getKey()));
                jSONArray3.put(pblu.a(entry2.getValue()));
            }
        }
        jSONArray.put(jSONArray3);
        String string = jSONArray.toString();
        int i = pbly.f24383b;
        if (!((Boolean) com.volcengine.mobsecBiz.matrix.pgla.a(67108865, 0, 0L, string, null)).booleanValue()) {
            return false;
        }
        f24339b.put(str2, pbluVar);
        return true;
    }

    public static synchronized m0 e(String str) {
        if (str == null) {
            throw new NullPointerException((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "45d9c4", new byte[]{36, 39, 7, 100, Framer.EXIT_FRAME_PREFIX, 99, 58, 1, 38, 125, 101, 53, 18, ei.k, 79, 38, 35}));
        }
        if (!f24338a) {
            return null;
        }
        int i = pbly.f24383b;
        Object objA = com.volcengine.mobsecBiz.matrix.pgla.a(67108866, 0, 0L, str, null);
        if (objA == null) {
            return null;
        }
        pblu pbluVar = (pblu) f24339b.get(str);
        if (pbluVar == null) {
            return null;
        }
        return new m0(pbluVar, pblv.a().c(), ((Long) objA).longValue());
    }
}
