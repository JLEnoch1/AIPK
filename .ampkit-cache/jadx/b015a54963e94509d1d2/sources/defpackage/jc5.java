package defpackage;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.vl;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class jc5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicInteger f23008a;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ti5 f23009a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ lh5 f23010b;

        a(ti5 ti5Var, lh5 lh5Var) {
            this.f23009a = ti5Var;
            this.f23010b = lh5Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            jc5 jc5Var = jc5.this;
            jc5Var.o(this.f23009a, jc5Var.m(), jc5.this.l(this.f23009a, true, 4), this.f23010b);
        }
    }

    class b implements eh5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ti5 f23012a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ lh5 f23013b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f23014c;
        final /* synthetic */ byte[] d;

        b(ti5 ti5Var, lh5 lh5Var, String str, byte[] bArr) {
            this.f23012a = ti5Var;
            this.f23013b = lh5Var;
            this.f23014c = str;
            this.d = bArr;
        }

        @Override // defpackage.eh5
        public void j(String str) {
            jc5.this.h(this.f23012a, str, this.f23013b);
        }

        @Override // defpackage.eh5
        public void j(Throwable th) {
            jc5.this.i(this.f23012a, this.f23014c, this.d, this.f23013b);
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f23015a;

        c(String str) {
            this.f23015a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            ij5.d().j(6, ij5.getContext(), null, this.f23015a, null, 0);
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static jc5 f23017a = new jc5(null);
    }

    /* synthetic */ jc5(a aVar) {
        this();
    }

    public static jc5 b() {
        return d.f23017a;
    }

    private void e(String str) {
        b65.c().s().post(new c(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(@NonNull ti5 ti5Var, String str, lh5 lh5Var) {
        try {
            if (TextUtils.isEmpty(str)) {
                cz4.a().c("response content is null");
                c(404, ti5Var);
                lh5Var.j();
                return;
            }
            this.f23008a.set(0);
            qi5 qi5VarA = qi5.a(str);
            if (qi5VarA.e() != 0) {
                c(403, ti5Var);
                lh5Var.j();
            } else if (!TextUtils.isEmpty(qi5VarA.t())) {
                lh5Var.j(qi5VarA.t());
            } else {
                c(405, ti5Var);
                lh5Var.j();
            }
        } catch (Exception e) {
            cz4.a().j(e, "DownloadMiuiMarketHelper parseResponse");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(ti5 ti5Var, String str, byte[] bArr, lh5 lh5Var) {
        if (this.f23008a.get() < 6) {
            this.f23008a.incrementAndGet();
            o(ti5Var, str, bArr, lh5Var);
        } else {
            e("当前网络不佳，请稍后再试");
            this.f23008a.set(0);
            c(402, ti5Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] l(ti5 ti5Var, boolean z, int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("download_url", ti5Var.j());
            jSONObject.put("package_name", ti5Var.up());
            jSONObject.put("call_scene", 50);
            if (z) {
                jSONObject.put("sender_package_name", ij5.getContext().getPackageName());
                jSONObject.put("sender_version", ij5.z().e);
                if (i > 0) {
                    jSONObject.put("store", i);
                }
            } else {
                jSONObject.put("id", String.valueOf(ti5Var.xt()));
                if (ti5Var.tj().l() != null) {
                    if (TextUtils.isEmpty(ti5Var.tj().l().b())) {
                        cz4.a().c("web_url is null");
                    }
                    jSONObject.put("web_url", ti5Var.tj().l().b());
                } else {
                    cz4.a().c("deeplink is null");
                }
            }
        } catch (Exception unused) {
            cz4.a().c("param build error");
        }
        return jSONObject.toString().getBytes();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String m() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f23008a.get() < 3 ? "https://apps.bytesfield.com" : "https://apps.bytesfield-b.com");
        sb.append("/customer/api/app/deep_link");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(@NonNull ti5 ti5Var, String str, byte[] bArr, lh5 lh5Var) {
        ij5.B().j(str, bArr, "application/json; charset=utf-8", 0, new b(ti5Var, lh5Var, str, bArr));
    }

    public void c(int i, ti5 ti5Var) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("download_miui_market_fail_code", Integer.valueOf(i));
        } catch (Exception e) {
            vl.j(e);
        }
        u95.a().q("get_miui_market_compliance_error", jSONObject, ti5Var);
    }

    public void d(int i, ti5 ti5Var, JSONObject jSONObject) {
        try {
            jSONObject.putOpt("download_miui_market_success_result", Integer.valueOf(i));
        } catch (Exception e) {
            vl.j(e);
        }
        u95.a().q("get_miui_market_compliance_success", jSONObject, ti5Var);
    }

    public void j(ti5 ti5Var, lh5 lh5Var) {
        if (ij5.B() != null) {
            mc5.c().d(new a(ti5Var, lh5Var));
        } else {
            cz4.a().c("getDownloadNetworkFactory == NULL");
            c(401, ti5Var);
        }
    }

    private jc5() {
        this.f23008a = new AtomicInteger(0);
    }
}
