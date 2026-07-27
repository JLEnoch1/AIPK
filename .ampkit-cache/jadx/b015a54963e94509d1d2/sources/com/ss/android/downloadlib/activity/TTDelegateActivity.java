package com.ss.android.downloadlib.activity;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.downloader.ae;
import com.ss.android.socialbase.downloader.jy.j;
import defpackage.be5;
import defpackage.cz4;
import defpackage.e95;
import defpackage.ej5;
import defpackage.ez4;
import defpackage.fh5;
import defpackage.fi5;
import defpackage.i95;
import defpackage.ij5;
import defpackage.kc5;
import defpackage.lc5;
import defpackage.ml5;
import defpackage.na5;
import defpackage.qr4;
import defpackage.s95;
import defpackage.sk5;
import defpackage.ty4;
import defpackage.u95;
import defpackage.wa5;
import defpackage.wy4;
import defpackage.xj5;
import defpackage.zd5;
import defpackage.ze5;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class TTDelegateActivity extends Activity {
    private static s95 d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Intent f17731a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f17732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ml5 f17733c;

    class b implements ez4.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ml5 f17737a;

        b(ml5 ml5Var) {
            this.f17737a = ml5Var;
        }

        @Override // ez4.c
        public void cw(DialogInterface dialogInterface) {
            wy4.u(TTDelegateActivity.this);
        }

        @Override // ez4.c
        public void j(DialogInterface dialogInterface) {
            i95.l(this.f17737a);
            TTDelegateActivity tTDelegateActivity = TTDelegateActivity.this;
            if (tTDelegateActivity != null && !tTDelegateActivity.isFinishing()) {
                dialogInterface.dismiss();
            }
            wy4.u(TTDelegateActivity.this);
        }

        @Override // ez4.c
        public void xt(DialogInterface dialogInterface) {
            u95.a().w("market_openapp_cancel", this.f17737a);
            TTDelegateActivity tTDelegateActivity = TTDelegateActivity.this;
            if (tTDelegateActivity != null && !tTDelegateActivity.isFinishing()) {
                dialogInterface.dismiss();
            }
            wy4.u(TTDelegateActivity.this);
        }
    }

    public static void A(String str, na5 na5Var) {
        Intent intentA = a(na5Var);
        intentA.addFlags(268435456);
        intentA.putExtra("type", 11);
        intentA.putExtra("package_name", str);
        if (ij5.getContext() != null) {
            ij5.getContext().startActivity(intentA);
        }
    }

    private void B(String str, String[] strArr) {
        if (TextUtils.isEmpty(str) || strArr == null || strArr.length <= 0) {
            wy4.u(this);
            return;
        }
        a aVar = new a(str);
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                ij5.E().j(this, strArr, aVar);
                return;
            } catch (Exception e) {
                ij5.w().j(e, "requestPermission");
            }
        }
        aVar.j();
    }

    private static Intent a(@NonNull na5 na5Var) {
        return new Intent(ij5.getContext(), (Class<?>) TTDelegateActivity.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void b() {
        String str;
        int iA;
        int i;
        int i2;
        CharSequence charSequence;
        long longExtra = this.f17731a.getLongExtra("model_id", 0L);
        String stringExtra = this.f17731a.getStringExtra("message_text");
        String stringExtra2 = this.f17731a.getStringExtra("positive_button_text");
        String stringExtra3 = this.f17731a.getStringExtra("negative_button_text");
        String stringExtra4 = this.f17731a.getStringExtra("delete_button_text");
        int intExtra = this.f17731a.getIntExtra("type", 0);
        ml5 ml5VarQ = lc5.e().q(longExtra);
        if (ml5VarQ == null) {
            str = stringExtra3;
            iA = -1;
            i = 0;
            i2 = 0;
        } else {
            cw cwVarC = !TextUtils.isEmpty(ml5VarQ.h()) ? ze5.f(ij5.getContext()).c(ml5VarQ.h(), null, true) : ze5.f(ij5.getContext()).t(ml5VarQ.j());
            if (cwVarC != null) {
                long jUq = cwVarC.uq();
                long jKa = cwVarC.ka();
                if (jUq > 0 && jKa > 0) {
                    str = stringExtra3;
                    i2 = (int) (jUq / 1048576);
                    i = (int) (jKa / 1048576);
                    iA = zd5.a(cwVarC.ae(), (int) ((jUq * 100) / jKa));
                }
            }
        }
        fi5.d dVarA = new fi5.d(this).e(false).c(stringExtra).h(stringExtra2).a(str);
        if (intExtra == 7) {
            if (kc5.c() == null) {
                return;
            }
            dVarA.d(kc5.c());
            dVarA.f().show();
            charSequence = "download_percent";
        } else if (intExtra == 8) {
            if (e95.c() == null) {
                return;
            }
            dVarA.d(e95.c());
            dVarA.f().show();
            charSequence = "apk_size";
        } else if (intExtra == 20) {
            if (ty4.c() == null || ty4.i() == null) {
                return;
            }
            dVarA.d(ty4.c()).g(stringExtra4).b(ty4.i());
            dVarA.f().show();
            charSequence = "download_percent_cancel";
        } else if (intExtra != 21) {
            charSequence = "";
        } else {
            if (sk5.c() == null || sk5.i() == null) {
                return;
            }
            dVarA.d(sk5.c()).g(stringExtra4).b(sk5.i());
            dVarA.f().show();
            charSequence = "apk_size_cancel";
        }
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        this.f17732b = true;
        this.f17733c = ml5VarQ;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("pause_optimise_type", charSequence);
            jSONObject.putOpt("pause_optimise_action", "show_dialog");
            jSONObject.putOpt("download_percent", Integer.valueOf(iA));
            jSONObject.putOpt("download_current_bytes", Integer.valueOf(i2));
            jSONObject.putOpt("download_total_bytes", Integer.valueOf(i));
        } catch (JSONException e) {
            vl.j(e);
        }
        if (TextUtils.equals(charSequence, "download_percent") || TextUtils.equals(charSequence, "apk_size")) {
            u95.a().q("pause_optimise", jSONObject, ml5VarQ);
        } else if (TextUtils.equals(charSequence, "download_percent_cancel") || TextUtils.equals(charSequence, "apk_size_cancel")) {
            u95.a().q("pause_cancel_optimise", jSONObject, ml5VarQ);
        }
    }

    private void c(long j) {
        new com.ss.android.downloadlib.addownload.compliance.b(this, j).show();
    }

    public static void e(long j) {
        Intent intent = new Intent(ij5.getContext(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 10);
        intent.putExtra("app_info_id", j);
        if (ij5.getContext() != null) {
            ij5.getContext().startActivity(intent);
        }
    }

    private void f(long j, String str) {
        if (qr4.a() == null) {
            return;
        }
        ml5 ml5VarQ = lc5.e().q(j);
        if (ml5VarQ != null) {
            cw cwVarTl = ae.xt(ij5.getContext()).tl(ml5VarQ.mi());
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("time_after_click", Long.valueOf(System.currentTimeMillis() - ml5VarQ.k()));
                jSONObject.putOpt("click_download_size", Long.valueOf(ml5VarQ.s()));
                if (cwVarTl != null) {
                    jSONObject.putOpt("download_length", Long.valueOf(cwVarTl.uq()));
                    jSONObject.putOpt("download_percent", Long.valueOf(cwVarTl.uq() / cwVarTl.ka()));
                    jSONObject.putOpt("download_apk_size", Long.valueOf(cwVarTl.ka()));
                    jSONObject.putOpt("download_current_bytes", Integer.valueOf((int) (cwVarTl.uq() / 1048576)));
                    jSONObject.putOpt("download_total_bytes", Integer.valueOf((int) (cwVarTl.ka() / 1048576)));
                }
            } catch (Exception e) {
                vl.j(e);
            }
            if (TextUtils.isEmpty(str)) {
                u95.a().x("pause_reserve_wifi_dialog_show", jSONObject, ml5VarQ);
            } else {
                u95.a().q("cancel_pause_reserve_wifi_dialog_show", jSONObject, ml5VarQ);
            }
        }
        fi5.d dVarD = new fi5.d(this).e(false).d(qr4.a());
        if (!TextUtils.isEmpty(str)) {
            dVarD.g(str).b(qr4.f());
        }
        dVarD.f().show();
        this.f17732b = true;
        this.f17733c = ml5VarQ;
    }

    public static void g(Context context, String str, long j) {
        Intent intent = new Intent(context, (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 16);
        intent.putExtra("package_name", str);
        intent.putExtra("model_id", j);
        if (context != null) {
            context.startActivity(intent);
        }
    }

    public static void h(na5 na5Var) {
        Intent intentA = a(na5Var);
        intentA.addFlags(268435456);
        intentA.putExtra("type", 4);
        intentA.putExtra("model_id", na5Var.xt());
        if (ij5.getContext() != null) {
            ij5.getContext().startActivity(intentA);
        }
    }

    private static void i(@NonNull na5 na5Var, int i, String str, String str2, String str3, String str4) {
        Intent intentA = a(na5Var);
        intentA.addFlags(268435456);
        intentA.putExtra("type", i);
        if (!TextUtils.isEmpty(str2)) {
            intentA.putExtra("positive_button_text", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            intentA.putExtra("negative_button_text", str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            intentA.putExtra("delete_button_text", str4);
        }
        if (!TextUtils.isEmpty(str)) {
            intentA.putExtra("message_text", str);
        }
        intentA.putExtra("model_id", na5Var.xt());
        if (ij5.getContext() != null) {
            ij5.getContext().startActivity(intentA);
        }
    }

    public static void j(na5 na5Var, s95 s95Var) {
        Intent intentA = a(na5Var);
        intentA.addFlags(268435456);
        intentA.putExtra("type", 9);
        d = s95Var;
        if (ij5.getContext() != null) {
            ij5.getContext().startActivity(intentA);
        }
    }

    public static void k(@NonNull na5 na5Var, String str) {
        i(na5Var, 19, "", "", "", str);
    }

    public static void l(@NonNull na5 na5Var, String str, String str2, String str3) {
        i(na5Var, 8, str, str2, str3, "");
    }

    public static void m(@NonNull na5 na5Var, String str, String str2, String str3, String str4) {
        i(na5Var, 21, str, str2, str3, str4);
    }

    private void n(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Uri uri = Uri.parse(str);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uri);
            intent.putExtra("open_url", str);
            intent.addFlags(268435456);
            if (j.cw().j("fix_app_link_flag")) {
                intent.addFlags(TTAdConstant.KEY_CLICK_AREA);
            }
            intent.putExtra("start_only_for_android", true);
            startActivity(intent);
        } catch (Exception e) {
            vl.j(e);
        } finally {
            wy4.u(this);
        }
    }

    public static void o(String str, long j) {
        Intent intent = new Intent(ij5.getContext(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 15);
        intent.putExtra("package_name", str);
        intent.putExtra("model_id", j);
        if (ij5.getContext() != null) {
            ij5.getContext().startActivity(intent);
        }
    }

    public static void p(String str, long j, String str2) {
        Intent intent = new Intent(ij5.getContext(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 13);
        intent.putExtra("package_name", str);
        intent.putExtra("model_id", j);
        intent.putExtra("need_comment", str2);
        if (ij5.getContext() != null) {
            ij5.getContext().startActivity(intent);
        }
    }

    public static void q(String str, long j, String str2, @NonNull JSONObject jSONObject) {
        Intent intent = new Intent(ij5.getContext(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 12);
        intent.putExtra("package_name", str);
        intent.putExtra("model_id", j);
        intent.putExtra(RemoteMessageConst.MessageBody.PARAM, str2);
        intent.putExtra("ext_json", jSONObject.toString());
        if (ij5.getContext() != null) {
            ij5.getContext().startActivity(intent);
        }
    }

    public static void r(String str, na5 na5Var) {
        Intent intentA = a(na5Var);
        intentA.addFlags(268435456);
        intentA.putExtra("type", 2);
        intentA.putExtra("open_url", str);
        if (ij5.getContext() != null) {
            ij5.getContext().startActivity(intentA);
        }
    }

    public static void s(String str, String[] strArr) {
        Intent intent = new Intent(ij5.getContext(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 1);
        intent.putExtra("permission_id_key", str);
        intent.putExtra("permission_content_key", strArr);
        if (ij5.getContext() != null) {
            ij5.getContext().startActivity(intent);
        }
    }

    private void t() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        window.setAttributes(attributes);
    }

    private void u(long j) {
        ml5 ml5VarQ = lc5.e().q(j);
        if (ml5VarQ == null) {
            cz4.a().c("showOpenAppDialogInner nativeModel null");
            wy4.u(this);
            return;
        }
        xj5 xj5VarD = ij5.d();
        ez4.b bVarH = new ez4.b(this).h("已安装完成");
        Object[] objArr = new Object[1];
        objArr[0] = TextUtils.isEmpty(ml5VarQ.a0()) ? "刚刚下载的应用" : ml5VarQ.a0();
        xj5VarD.xt(bVarH.p(String.format("%1$s已安装完成，是否立即打开？", objArr)).b("打开").l("取消").i(false).f(wa5.D(this, ml5VarQ.up())).g(new b(ml5VarQ)).e(2).j());
        u95.a().w("market_openapp_window_show", ml5VarQ);
    }

    public static void v(@NonNull na5 na5Var) {
        i(na5Var, 5, "", "", "", "");
    }

    public static void w(@NonNull na5 na5Var, String str, String str2, String str3) {
        i(na5Var, 7, str, str2, str3, "");
    }

    public static void x(@NonNull na5 na5Var, String str, String str2, String str3, String str4) {
        i(na5Var, 20, str, str2, str3, str4);
    }

    private void y(String str) {
        Intent intentA = wa5.a(this, str);
        if (intentA == null) {
            return;
        }
        try {
            intentA.addFlags(268435456);
            intentA.putExtra("start_only_for_android", true);
            startActivity(intentA);
        } catch (Exception e) {
            vl.j(e);
        } finally {
            wy4.u(this);
        }
    }

    public static void z(String str, long j, String str2) {
        Intent intent = new Intent(ij5.getContext(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 14);
        intent.putExtra("package_name", str);
        intent.putExtra("model_id", j);
        intent.putExtra("market_app_id", str2);
        if (ij5.getContext() != null) {
            ij5.getContext().startActivity(intent);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    protected void d() {
        Intent intent = this.f17731a;
        if (intent != null) {
            switch (intent.getIntExtra("type", 0)) {
                case 1:
                    B(this.f17731a.getStringExtra("permission_id_key"), this.f17731a.getStringArrayExtra("permission_content_key"));
                    break;
                case 2:
                    n(this.f17731a.getStringExtra("open_url"));
                    break;
                case 3:
                case 6:
                case 17:
                case 18:
                default:
                    wy4.u(this);
                    break;
                case 4:
                    u(this.f17731a.getLongExtra("model_id", 0L));
                    break;
                case 5:
                    f(this.f17731a.getLongExtra("model_id", 0L), "");
                    break;
                case 7:
                case 8:
                case 20:
                case 21:
                    b();
                    break;
                case 9:
                    s95 s95Var = d;
                    if (s95Var != null) {
                        s95Var.j();
                    }
                    wy4.u(this);
                    break;
                case 10:
                    c(this.f17731a.getLongExtra("app_info_id", 0L));
                    break;
                case 11:
                    y(this.f17731a.getStringExtra("package_name"));
                    break;
                case 12:
                    fh5.t(this, this.f17731a.getStringExtra("package_name"), this.f17731a.getLongExtra("model_id", 0L), this.f17731a.getStringExtra(RemoteMessageConst.MessageBody.PARAM), this.f17731a.getStringExtra("ext_json"));
                    wy4.u(this);
                    break;
                case 13:
                    fh5.s(this, this.f17731a.getStringExtra("package_name"), this.f17731a.getLongExtra("model_id", 0L), this.f17731a.getStringExtra("need_comment"));
                    wy4.u(this);
                    break;
                case 14:
                    fh5.N(this, this.f17731a.getStringExtra("package_name"), this.f17731a.getLongExtra("model_id", 0L), this.f17731a.getStringExtra("market_app_id"));
                    wy4.u(this);
                    break;
                case 15:
                    fh5.r(this, this.f17731a.getStringExtra("package_name"), this.f17731a.getLongExtra("model_id", 0L));
                    wy4.u(this);
                    break;
                case 16:
                    fh5.M(this, this.f17731a.getStringExtra("package_name"), this.f17731a.getLongExtra("model_id", 0L));
                    wy4.u(this);
                    break;
                case 19:
                    f(this.f17731a.getLongExtra("model_id", 0L), this.f17731a.getStringExtra("delete_button_text"));
                    break;
            }
            this.f17731a = null;
        }
    }

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        t();
        this.f17731a = getIntent();
        ij5.L(this);
        d();
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        this.f17731a = intent;
        ij5.L(this);
        d();
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        ij5.E().j(this, i, strArr, iArr);
    }

    @Override // android.app.Activity
    protected void onStop() {
        ml5 ml5Var;
        super.onStop();
        if (!this.f17732b || (ml5Var = this.f17733c) == null) {
            return;
        }
        cw cwVarC = !TextUtils.isEmpty(ml5Var.h()) ? ze5.f(ij5.getContext()).c(this.f17733c.h(), null, true) : ze5.f(ij5.getContext()).t(this.f17733c.j());
        if (cwVarC == null || cwVarC.uq() < cwVarC.ka() || isFinishing()) {
            return;
        }
        finish();
    }

    class a implements ej5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakReference<Activity> f17734a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f17735b;

        a(String str) {
            this.f17735b = str;
            this.f17734a = new WeakReference<>(TTDelegateActivity.this);
        }

        @Override // defpackage.ej5
        public void j() {
            be5.b(this.f17735b);
            wy4.u(this.f17734a.get());
        }

        @Override // defpackage.ej5
        public void j(String str) {
            be5.c(this.f17735b, str);
            wy4.u(this.f17734a.get());
        }
    }
}
