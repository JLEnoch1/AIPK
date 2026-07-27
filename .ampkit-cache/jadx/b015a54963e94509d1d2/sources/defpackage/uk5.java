package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.provider.FontsContractCompat;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.api.plugin.xt;
import com.ss.android.socialbase.appdownloader.view.JumpUnknownSourceActivity;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.downloader.ae;
import com.ss.android.socialbase.downloader.j.j;
import com.ss.android.socialbase.downloader.ws.tl;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class uk5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c f26822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static d f26823b;

    static class a implements g {
        a() {
        }

        @Override // uk5.g
        public boolean j(@NonNull Context context) {
            return uk5.y(context);
        }
    }

    static class b implements g {
        b() {
        }

        @Override // uk5.g
        public boolean j(@NonNull Context context) {
            return uk5.z(context);
        }
    }

    public interface c {
        void a(cw cwVar, ca5 ca5Var);
    }

    private static class d implements j.InterfaceC0618j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f f26824a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f26825b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private JSONObject f26826c;

        public d(Context context, Intent intent, int i, JSONObject jSONObject, g gVar) {
            this.f26826c = jSONObject;
            int iOptInt = jSONObject.optInt("query_interval", 1000);
            this.f26825b = iOptInt;
            this.f26824a = new f(context, intent, i, gVar, iOptInt);
        }

        @Override // com.ss.android.socialbase.downloader.j.j.InterfaceC0618j
        public void cw() {
            int iOptInt = this.f26826c.optInt("time_out_second", 20);
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            this.f26824a.d.sendMessage(messageObtain);
            if (iOptInt <= 0 || iOptInt >= 60) {
                return;
            }
            Message messageObtain2 = Message.obtain();
            messageObtain2.what = 2;
            this.f26824a.d.sendMessageDelayed(messageObtain2, iOptInt * 1000);
        }

        @Override // com.ss.android.socialbase.downloader.j.j.InterfaceC0618j
        public void xt() {
            if (!this.f26824a.g) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 2;
                this.f26824a.d.sendMessage(messageObtain);
            }
            j.j().xt(this);
            d unused = uk5.f26823b = null;
        }
    }

    private static class e implements Callable<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f26827a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g f26828b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Handler f26829c;
        private final long d;

        public e(Handler handler, Context context, g gVar, long j) {
            this.f26827a = context;
            this.f26828b = gVar;
            this.f26829c = handler;
            this.d = j;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() throws Exception {
            g gVar;
            try {
                gVar = this.f26828b;
            } catch (Throwable unused) {
            }
            if (gVar != null) {
                long j = this.d;
                if (j > 0 && j <= ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT) {
                    Context context = this.f26827a;
                    boolean zJ = context != null ? gVar.j(context) : false;
                    Message messageObtain = Message.obtain();
                    if (zJ) {
                        messageObtain.what = 2;
                        this.f26829c.sendMessage(messageObtain);
                    } else {
                        messageObtain.what = 1;
                        this.f26829c.sendMessageDelayed(messageObtain, this.d);
                    }
                    return Boolean.FALSE;
                }
            }
            return Boolean.FALSE;
        }
    }

    private static class f implements tl.j {
        public static int h;
        private static int i;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f26830a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Intent f26831b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final g f26832c;
        private final Handler d;
        private final long e;
        private Future<Boolean> f;
        private boolean g = false;

        public f(Context context, Intent intent, int i2, g gVar, long j) {
            this.f26830a = context;
            this.f26831b = intent;
            i = i2;
            this.f26832c = gVar;
            this.d = new tl(Looper.getMainLooper(), this);
            this.e = j;
        }

        @Override // com.ss.android.socialbase.downloader.ws.tl.j
        public void j(Message message) {
            if (message != null) {
                int i2 = message.what;
                if (i2 == 1) {
                    long j = this.e;
                    if (j <= 0 || j > ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT) {
                        return;
                    }
                    h = 1;
                    this.f = com.ss.android.socialbase.downloader.downloader.cw.qv().submit(new e(this.d, this.f26830a, this.f26832c, this.e));
                    return;
                }
                if (i2 == 2) {
                    h = 2;
                    this.d.removeMessages(2);
                    this.d.removeMessages(1);
                    Future<Boolean> future = this.f;
                    if (future != null) {
                        future.cancel(true);
                    }
                    if (!this.g && (Build.VERSION.SDK_INT < 29 || j.j().xt())) {
                        Intent intent = this.f26831b;
                        if (intent != null) {
                            uk5.E(this.f26830a, intent);
                        } else {
                            cw cwVarTl = ae.xt(this.f26830a).tl(i);
                            if (cwVarTl != null && cwVarTl.hw()) {
                                wy4.J(this.f26830a, i, false);
                            }
                        }
                        this.g = true;
                    }
                    uk5.C(i, this.f26831b == null, uk5.n(this.f26830a));
                }
            }
        }
    }

    interface g {
        boolean j(@NonNull Context context);
    }

    public static ca5 A(JSONObject jSONObject, com.ss.android.socialbase.downloader.jy.j jVar) {
        ca5 ca5Var = new ca5();
        if (jSONObject == null) {
            return ca5Var;
        }
        ca5Var.f2448a = jSONObject.optString("type");
        ca5Var.e = "vbi";
        if (rf5.b(com.ss.android.socialbase.downloader.downloader.cw.nd(), "vbi", jSONObject, jVar)) {
            ca5Var.f2449b = 0;
        } else {
            k(ca5Var, 3);
        }
        return ca5Var;
    }

    public static void B(int i, JSONObject jSONObject) {
        int i2 = 1;
        boolean z = jSONObject.optInt("show_unknown_source_on_startup") == 1;
        JSONObject jSONObject2 = new JSONObject();
        if (!z) {
            i2 = 2;
        }
        try {
            jSONObject2.put(com.umeng.ccg.a.j, i2);
        } catch (Exception e2) {
            vl.j(e2);
        }
        com.ss.android.socialbase.downloader.downloader.cw.ol().xt(i, "guide_auth_dialog_cancel", jSONObject2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void C(int i, boolean z, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        int i2 = 1;
        try {
            jSONObject.put(com.umeng.ccg.a.j, z ? 1 : 2);
            if (!z2) {
                i2 = 2;
            }
            jSONObject.put(FontsContractCompat.Columns.RESULT_CODE, i2);
        } catch (Exception e2) {
            vl.j(e2);
        }
        com.ss.android.socialbase.downloader.downloader.cw.ol().xt(i, "guide_auth_result", jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean E(Context context, Intent intent) {
        return r(context, intent, true);
    }

    private static boolean F(Context context, @NonNull cw cwVar, JSONObject jSONObject, @NonNull ca5 ca5Var) {
        if (context != null && jSONObject != null) {
            String strQv = cwVar.qv();
            if (TextUtils.isEmpty(strQv)) {
                return false;
            }
            ca5Var.d = "custom";
            ea5 ea5VarA = rf5.a(context, "custom", jSONObject, cwVar);
            if (ea5VarA != null && ea5VarA.a()) {
                Intent intentXt = ea5VarA.xt();
                if (intentXt == null) {
                    return false;
                }
                if (!w(new File(strQv), cwVar, jSONObject)) {
                    ca5Var.f2449b = 6;
                } else {
                    if (E(context, intentXt)) {
                        ca5Var.f2449b = 0;
                        return true;
                    }
                    ca5Var.f2449b = 1;
                }
                return false;
            }
            ca5Var.f2449b = 3;
        }
        return false;
    }

    public static void a(int i, JSONObject jSONObject) {
        int i2 = 1;
        boolean z = jSONObject.optInt("show_unknown_source_on_startup") == 1;
        JSONObject jSONObject2 = new JSONObject();
        if (!z) {
            i2 = 2;
        }
        try {
            jSONObject2.put(com.umeng.ccg.a.j, i2);
        } catch (Exception e2) {
            vl.j(e2);
        }
        com.ss.android.socialbase.downloader.downloader.cw.ol().xt(i, "guide_auth_open_setting", jSONObject2);
    }

    public static int c(@NonNull com.ss.android.socialbase.downloader.jy.j jVar) {
        if (!(jVar.r("download_dir") != null ? !TextUtils.isEmpty(r0.optString("dir_name")) : false)) {
            return 5;
        }
        if (!com.ss.android.socialbase.downloader.jy.j.cw().j("get_download_info_by_list")) {
            return 4;
        }
        JSONArray jSONArrayUp = jVar.up("ah_plans");
        int i = -1;
        if (jSONArrayUp != null) {
            int length = jSONArrayUp.length();
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayUp.optJSONObject(i2);
                if (fa5.f(jSONObjectOptJSONObject)) {
                    String strOptString = jSONObjectOptJSONObject.optString("type");
                    if ("plan_a".equals(strOptString) || "plan_b".equals(strOptString) || "plan_e".equals(strOptString) || "plan_f".equals(strOptString)) {
                        i = d(jSONObjectOptJSONObject, jVar).f2449b;
                        if (i == 0) {
                            return 0;
                        }
                    } else if ("plan_d".equalsIgnoreCase(strOptString) || "plan_h".equalsIgnoreCase(strOptString) || ("plan_g".equalsIgnoreCase(strOptString) && (i = A(jSONObjectOptJSONObject, jVar).f2449b) == 0)) {
                        return 0;
                    }
                }
            }
        }
        return i;
    }

    @NonNull
    public static ca5 d(JSONObject jSONObject, com.ss.android.socialbase.downloader.jy.j jVar) {
        ca5 ca5Var = new ca5();
        if (jSONObject == null) {
            return ca5Var;
        }
        String strOptString = jSONObject.optString("type");
        ca5Var.f2448a = strOptString;
        if ("plan_b".equals(strOptString)) {
            ca5Var.e = "custom";
            if (rf5.b(com.ss.android.socialbase.downloader.downloader.cw.nd(), "custom", jSONObject, jVar)) {
                ca5Var.f2449b = 0;
                return ca5Var;
            }
            k(ca5Var, 3);
        } else {
            String strOptString2 = jSONObject.optString("device_plans");
            ca5Var.e = strOptString2;
            if (!TextUtils.isEmpty(strOptString2)) {
                for (String str : strOptString2.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                    if (rf5.b(com.ss.android.socialbase.downloader.downloader.cw.nd(), str, jSONObject, jVar)) {
                        ca5Var.f2449b = 0;
                        return ca5Var;
                    }
                    k(ca5Var, 3);
                }
            }
        }
        return ca5Var;
    }

    public static ca5 e(JSONObject jSONObject, String str, Context context, com.ss.android.socialbase.downloader.jy.j jVar) {
        ca5 ca5Var = new ca5();
        if (jSONObject != null && oi5.e()) {
            ca5Var.f2448a = jSONObject.optString("type");
            if (jVar.j("bi", 0) == 1) {
                ca5Var.f2449b = 0;
                return ca5Var;
            }
            if (n(context)) {
                ca5Var.f2449b = 2;
            } else if (fa5.b(str) != null) {
                ca5Var.f2449b = 0;
            } else {
                ca5Var.f2449b = 9;
            }
        }
        return ca5Var;
    }

    public static String f(Throwable th) {
        String string = th.toString();
        return string.length() > 800 ? string.substring(0, 500) : string;
    }

    public static void h(int i, JSONObject jSONObject) {
        int i2 = 1;
        boolean z = jSONObject.optInt("show_unknown_source_on_startup") == 1;
        JSONObject jSONObject2 = new JSONObject();
        if (!z) {
            i2 = 2;
        }
        try {
            jSONObject2.put(com.umeng.ccg.a.j, i2);
        } catch (Exception e2) {
            vl.j(e2);
        }
        com.ss.android.socialbase.downloader.downloader.cw.ol().xt(i, "guide_auth_dialog_confirm", jSONObject2);
    }

    private static void j(Context context, Intent intent, int i, JSONObject jSONObject, g gVar) {
        if (f26823b != null) {
            j.j().xt(f26823b);
            f26823b = null;
        }
        f26823b = new d(context, intent, i, jSONObject, gVar);
        j.j().j(f26823b);
    }

    private static void k(ca5 ca5Var, int i) {
        int i2 = ca5Var.f2449b;
        if (i2 != -1) {
            ca5Var.f2449b = (i2 * 10) + i;
        } else {
            ca5Var.f2449b = i;
        }
    }

    public static void l(c cVar) {
        f26822a = cVar;
    }

    public static boolean m() {
        return f.h == 1;
    }

    public static boolean n(Context context) {
        if (context == null) {
            return true;
        }
        if (oi5.e() && Build.VERSION.SDK_INT < 26) {
            return y(context);
        }
        if (Build.VERSION.SDK_INT >= 26 && context.getApplicationInfo().targetSdkVersion >= 26) {
            return z(context);
        }
        return true;
    }

    public static boolean p(Context context, @Nullable Intent intent, int i, JSONObject jSONObject) {
        try {
            if (oi5.e() && Build.VERSION.SDK_INT < 26 && !y(context)) {
                uc5 uc5Var = new uc5(context);
                if (uc5Var.a()) {
                    j(context, intent, i, jSONObject, new a());
                    return E(context, uc5Var.xt());
                }
            } else if (Build.VERSION.SDK_INT >= 26 && context.getApplicationInfo().targetSdkVersion >= 26 && !z(context)) {
                hl5 hl5Var = new hl5(context);
                if (hl5Var.a()) {
                    j(context, intent, i, jSONObject, new b());
                    return E(context, hl5Var.xt());
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static boolean q(Context context, @Nullable Intent intent, JSONObject jSONObject, int i, @Nullable ca5 ca5Var) {
        if (context != null && jSONObject != null) {
            long jOptLong = jSONObject.optLong("jump_interval", 0L);
            if (jOptLong <= 0) {
                return false;
            }
            SharedPreferences sharedPreferencesXt = xt.xt(context, "sp_ah_config", 0);
            if ((System.currentTimeMillis() - sharedPreferencesXt.getLong("last_jump_unknown_source_time", 0L)) / 60000 >= jOptLong && !n(context)) {
                sharedPreferencesXt.edit().putLong("last_jump_unknown_source_time", System.currentTimeMillis()).apply();
                if (!(jSONObject.optInt("show_unknown_source_dialog", 0) == 1)) {
                    if (p(context, intent, i, jSONObject)) {
                        a(i, jSONObject);
                    }
                    return true;
                }
                Intent intent2 = new Intent(context, (Class<?>) JumpUnknownSourceActivity.class);
                intent2.addFlags(268435456);
                intent2.putExtra("intent", intent);
                intent2.putExtra("config", jSONObject.toString());
                intent2.putExtra("id", i);
                try {
                    if (r(context, intent2, false)) {
                        x(i, jSONObject);
                    }
                    return true;
                } catch (Throwable th) {
                    if (ca5Var != null) {
                        ca5Var.f2449b = 1;
                        ca5Var.f2450c = "tryShowUnknownSourceDialog" + f(th);
                    }
                    return false;
                }
            }
        }
        return false;
    }

    public static boolean r(Context context, Intent intent, boolean z) {
        if (context == null || intent == null) {
            return false;
        }
        if (!z) {
            intent.putExtra("start_only_for_android", true);
            context.startActivity(intent);
            return true;
        }
        try {
            intent.putExtra("start_only_for_android", true);
            context.startActivity(intent);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0171 A[PHI: r15
      0x0171: PHI (r15v13 ca5) = (r15v2 ca5), (r15v8 ca5), (r15v14 ca5) binds: [B:98:0x016f, B:88:0x0147, B:60:0x00e7] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean s(Context context, cw cwVar, Intent intent, JSONObject jSONObject, boolean z) {
        com.ss.android.socialbase.downloader.jy.j jVarJ;
        ca5 ca5VarD;
        boolean zU;
        boolean z2 = false;
        if (jSONObject != null && cwVar != null) {
            ca5 ca5Var = new ca5();
            String strOptString = jSONObject.optString("type");
            if (!TextUtils.isEmpty(strOptString)) {
                jVarJ = com.ss.android.socialbase.downloader.jy.j.j(cwVar);
                ca5Var.f2448a = strOptString;
                strOptString.hashCode();
                switch (strOptString) {
                    case "plan_a":
                    case "plan_e":
                        if (cwVar.ag()) {
                            ca5VarD = d(jSONObject, jVarJ);
                            if (ca5VarD.f2449b != 0) {
                                ca5Var = ca5VarD;
                            } else if (strOptString.equals("plan_f") && TextUtils.isEmpty(cwVar.ws("file_content_uri"))) {
                                ca5Var.f2449b = cwVar.jy(10);
                            } else {
                                zU = u(context, cwVar, jSONObject, ca5Var);
                                z2 = zU;
                            }
                        } else {
                            ca5Var.f2449b = cwVar.jy(-1);
                        }
                        if (z2) {
                            cwVar.vm().put("ah_attempt", ca5Var.b());
                        }
                        if (f26822a != null) {
                            cwVar.vm().put("intent", intent);
                            f26822a.a(cwVar, ca5Var);
                            break;
                        }
                        break;
                    case "plan_b":
                        ca5VarD = d(jSONObject, jVarJ);
                        if (ca5VarD.f2449b == 0) {
                            if (cwVar.ag()) {
                                zU = F(context, cwVar, jSONObject, ca5Var);
                                z2 = zU;
                            } else {
                                ca5Var.f2449b = cwVar.jy(-1);
                            }
                        }
                        if (z2) {
                        }
                        if (f26822a != null) {
                        }
                        break;
                    case "plan_c":
                        if (Build.VERSION.SDK_INT >= 26 || oi5.e()) {
                            if ((jSONObject.optInt("enable_for_all", 0) == 1) || z) {
                                if (!(jSONObject.optInt("show_unknown_source_on_startup") == 1)) {
                                    zU = q(context, intent, jSONObject, cwVar.ae(), ca5Var);
                                    z2 = zU;
                                }
                            }
                        }
                        if (z2) {
                        }
                        if (f26822a != null) {
                        }
                        break;
                    case "plan_d":
                        ca5Var.f2448a = "plan_d";
                        if (oi5.p()) {
                            try {
                                wy4.j(context, intent);
                                ca5Var.f2449b = 0;
                                z2 = true;
                            } catch (Throwable th) {
                                ca5Var.f2449b = 4;
                                ca5Var.f2450c = th.toString();
                            }
                        } else {
                            ca5Var.f2449b = 2;
                        }
                        if (z2) {
                        }
                        if (f26822a != null) {
                        }
                        break;
                    case "plan_f":
                        break;
                    case "plan_g":
                        ca5VarD = A(jSONObject, jVarJ);
                        if (ca5VarD.f2449b == 0) {
                            zU = v(context, cwVar, jSONObject, ca5Var, jVarJ);
                            z2 = zU;
                            if (z2) {
                            }
                            if (f26822a != null) {
                            }
                        }
                        ca5Var = ca5VarD;
                        if (z2) {
                        }
                        if (f26822a != null) {
                        }
                        break;
                    case "plan_h":
                        String strB = iz4.b(jVarJ.cw("bh"), jVarJ.cw("s"));
                        ca5 ca5VarE = e(jSONObject, strB, context, jVarJ);
                        if (ca5VarE.f2449b != 0) {
                            ca5Var = ca5VarE;
                        } else {
                            String packageName = context.getPackageName();
                            if (fa5.g(com.ss.android.socialbase.downloader.jy.j.xt(), context, strB)) {
                                try {
                                    wy4.j(context, intent);
                                    ca5Var.f2449b = 0;
                                    z2 = true;
                                } catch (Throwable th2) {
                                    try {
                                        ca5Var.f2449b = 1;
                                        ca5Var.f2450c = th2.toString();
                                    } finally {
                                        fa5.g(com.ss.android.socialbase.downloader.jy.j.xt(), context, packageName);
                                    }
                                }
                            } else {
                                ca5Var.f2449b = 11;
                            }
                        }
                        if (z2) {
                        }
                        if (f26822a != null) {
                        }
                        break;
                    default:
                        if (z2) {
                        }
                        if (f26822a != null) {
                        }
                        break;
                }
            }
        }
        return z2;
    }

    public static boolean t(Context context, cw cwVar, Intent intent, boolean z) {
        JSONArray jSONArrayUp = com.ss.android.socialbase.downloader.jy.j.j(cwVar.ae()).up("ah_plans");
        if (jSONArrayUp == null) {
            return false;
        }
        int length = jSONArrayUp.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayUp.optJSONObject(i);
            if (fa5.f(jSONObjectOptJSONObject) && s(context, cwVar, intent, jSONObjectOptJSONObject, z)) {
                return true;
            }
        }
        return false;
    }

    private static boolean u(Context context, cw cwVar, JSONObject jSONObject, ca5 ca5Var) {
        String str;
        boolean z;
        if (context != null && jSONObject != null) {
            String strOptString = jSONObject.optString("device_plans");
            ca5Var.e = strOptString;
            if (!TextUtils.isEmpty(strOptString)) {
                String[] strArrSplit = strOptString.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                String strQv = cwVar.qv();
                if (TextUtils.isEmpty(strQv)) {
                    return false;
                }
                File file = new File(strQv);
                StringBuilder sb = new StringBuilder();
                int length = strArrSplit.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        str = null;
                        z = false;
                        break;
                    }
                    str = strArrSplit[i];
                    ea5 ea5VarA = rf5.a(context, str, jSONObject, cwVar);
                    if (ea5VarA != null) {
                        Intent intentXt = ea5VarA.xt();
                        if (intentXt == null) {
                            k(ca5Var, 3);
                            sb.append(str);
                            sb.append(" resolveActivity failed! ");
                        } else if (w(file, cwVar, jSONObject)) {
                            z = true;
                            try {
                                r(context, intentXt, false);
                                break;
                            } catch (Throwable th) {
                                sb.append(str);
                                sb.append(" startActivity failed : ");
                                sb.append(f(th));
                                k(ca5Var, 1);
                            }
                        } else {
                            k(ca5Var, 6);
                            sb.append(str);
                            sb.append(" createDescFile failed! ");
                        }
                    }
                    sb.append("  ");
                    i++;
                }
                if (z) {
                    ca5Var.d = str;
                    ca5Var.f2449b = 0;
                } else {
                    ca5Var.f2450c = sb.toString();
                }
                return z;
            }
        }
        return false;
    }

    private static boolean v(Context context, @NonNull cw cwVar, JSONObject jSONObject, @NonNull ca5 ca5Var, com.ss.android.socialbase.downloader.jy.j jVar) {
        boolean zE;
        String strOptString = jSONObject.optString("type");
        ca5Var.f2448a = strOptString;
        Intent intentXt = rf5.a(context, "vbi", jSONObject, cwVar).xt();
        StringBuilder sb = new StringBuilder();
        try {
            zE = E(context, intentXt);
        } catch (Throwable th) {
            sb.append(strOptString);
            sb.append(" startActivity failed : ");
            sb.append(f(th));
            k(ca5Var, 1);
            zE = false;
        }
        if (zE) {
            ca5Var.f2449b = 0;
        } else {
            ca5Var.f2450c = sb.toString();
        }
        return true;
    }

    private static boolean w(File file, cw cwVar, @NonNull JSONObject jSONObject) {
        if (file == null) {
            return false;
        }
        String path = file.getPath();
        JSONObject jSONObjectR = com.ss.android.socialbase.downloader.jy.j.j(cwVar.ae()).r("download_dir");
        File file2 = null;
        String strOptString = jSONObjectR != null ? jSONObjectR.optString("ins_desc") : null;
        if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString)) {
            file2 = new File(path + File.separator + strOptString);
        }
        if (file2 == null) {
            return true;
        }
        try {
            if (!file2.createNewFile()) {
                return true;
            }
            file2.deleteOnExit();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    private static void x(int i, JSONObject jSONObject) {
        int i2 = 1;
        boolean z = jSONObject.optInt("show_unknown_source_on_startup") == 1;
        JSONObject jSONObject2 = new JSONObject();
        if (!z) {
            i2 = 2;
        }
        try {
            jSONObject2.put(com.umeng.ccg.a.j, i2);
        } catch (Exception e2) {
            vl.j(e2);
        }
        com.ss.android.socialbase.downloader.downloader.cw.ol().xt(i, "guide_auth_dialog_show", jSONObject2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean y(Context context) {
        if (context == null) {
            return true;
        }
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "install_non_market_apps", 1) > 0;
        } catch (Throwable unused) {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresApi(api = 26)
    public static boolean z(Context context) {
        if (context == null) {
            return true;
        }
        try {
            return context.getPackageManager().canRequestPackageInstalls();
        } catch (Throwable unused) {
            return true;
        }
    }
}
