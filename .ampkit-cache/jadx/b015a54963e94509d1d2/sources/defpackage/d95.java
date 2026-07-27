package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.downloadlib.activity.TTDelegateActivity;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.downloader.ae;
import defpackage.ez4;
import java.io.File;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class d95 {
    private static final String e = "d95";
    private static d95 f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private CopyOnWriteArrayList<p95> f20062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f20063b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f20064c;
    private ol5 d;

    class a implements ez4.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ml5 f20065a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f20066b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p95 f20067c;
        final /* synthetic */ b d;

        a(ml5 ml5Var, Context context, p95 p95Var, b bVar) {
            this.f20065a = ml5Var;
            this.f20066b = context;
            this.f20067c = p95Var;
            this.d = bVar;
        }

        @Override // ez4.c
        public void cw(DialogInterface dialogInterface) {
            d95.this.j("");
        }

        @Override // ez4.c
        public void j(DialogInterface dialogInterface) {
            u95.a().w("backdialog_install", this.f20065a);
            com.ss.android.socialbase.appdownloader.a.F(this.f20066b, (int) this.f20067c.f25172a);
            dialogInterface.dismiss();
        }

        @Override // ez4.c
        public void xt(DialogInterface dialogInterface) {
            u95.a().w("backdialog_exit", this.f20065a);
            b bVar = this.d;
            if (bVar != null) {
                bVar.j();
            }
            d95.this.j("");
            dialogInterface.dismiss();
        }
    }

    public interface b {
        void j();
    }

    private d95() {
        ol5 ol5Var = new ol5();
        this.d = ol5Var;
        this.f20062a = ol5Var.a("sp_ad_install_back_dialog", "key_uninstalled_list");
    }

    public static d95 b() {
        if (f == null) {
            f = new d95();
        }
        return f;
    }

    private void d(Context context, p95 p95Var, b bVar, boolean z) {
        ml5 ml5VarQ = lc5.e().q(p95Var.f25173b);
        if (ml5VarQ == null) {
            cz4.a().c("showBackInstallDialog nativeModel null");
            return;
        }
        xj5 xj5VarD = ij5.d();
        ez4.b bVarH = new ez4.b(context).h(z ? "应用安装确认" : "退出确认");
        Object[] objArr = new Object[1];
        objArr[0] = TextUtils.isEmpty(p95Var.e) ? "刚刚下载的应用" : p95Var.e;
        xj5VarD.xt(bVarH.p(String.format("%1$s下载完成，是否立即安装？", objArr)).b("立即安装").l(z ? "暂不安装" : String.format("退出%1$s", context.getResources().getString(context.getApplicationContext().getApplicationInfo().labelRes))).i(false).f(wa5.l(context, p95Var.g)).g(new a(ml5VarQ, context, p95Var, bVar)).e(1).j());
        u95.a().w("backdialog_show", ml5VarQ);
        this.f20064c = p95Var.d;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004f A[Catch: Exception -> 0x0014, TryCatch #0 {Exception -> 0x0014, blocks: (B:4:0x000b, B:10:0x0019, B:15:0x0024, B:17:0x002c, B:20:0x004f, B:22:0x005f, B:23:0x0069, B:25:0x006f, B:27:0x0077, B:29:0x0083, B:31:0x008b, B:33:0x009a, B:36:0x00c0, B:34:0x009e), top: B:40:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006f A[Catch: Exception -> 0x0014, TryCatch #0 {Exception -> 0x0014, blocks: (B:4:0x000b, B:10:0x0019, B:15:0x0024, B:17:0x002c, B:20:0x004f, B:22:0x005f, B:23:0x0069, B:25:0x006f, B:27:0x0077, B:29:0x0083, B:31:0x008b, B:33:0x009a, B:36:0x00c0, B:34:0x009e), top: B:40:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bf A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean g(Activity activity, cw cwVar, boolean z, b bVar) {
        boolean z2;
        ListIterator<p95> listIterator;
        if (cwVar == null) {
            try {
                if (this.f20062a.isEmpty()) {
                    return false;
                }
                if (activity != null && !activity.isFinishing()) {
                    z2 = true;
                    if (cwVar == null && this.f20062a.isEmpty()) {
                        e(activity, new p95(cwVar.ae(), 0L, 0L, cwVar.la(), cwVar.g(), null, cwVar.ws()), z, bVar);
                        return true;
                    }
                    long jLastModified = cwVar == null ? new File(cwVar.ws()).lastModified() : 0L;
                    CopyOnWriteArrayList<p95> copyOnWriteArrayList = this.f20062a;
                    listIterator = copyOnWriteArrayList.listIterator(copyOnWriteArrayList.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            z2 = false;
                            break;
                        }
                        p95 p95VarPrevious = listIterator.previous();
                        if (p95VarPrevious != null && !wa5.F(ij5.getContext(), p95VarPrevious.d) && wa5.z(p95VarPrevious.g)) {
                            if (new File(p95VarPrevious.g).lastModified() >= jLastModified) {
                                e(activity, p95VarPrevious, z, bVar);
                            } else {
                                e(activity, new p95(cwVar.ae(), 0L, 0L, cwVar.la(), cwVar.g(), null, cwVar.ws()), z, bVar);
                            }
                        }
                    }
                    bf5.d(e, "tryShowInstallDialog isShow:".concat(String.valueOf(z2)), null);
                    return z2;
                }
            } catch (Exception e2) {
                vl.j(e2);
            }
        } else if (activity != null) {
            z2 = true;
            if (cwVar == null) {
            }
            if (cwVar == null) {
            }
            CopyOnWriteArrayList<p95> copyOnWriteArrayList2 = this.f20062a;
            listIterator = copyOnWriteArrayList2.listIterator(copyOnWriteArrayList2.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                }
            }
            bf5.d(e, "tryShowInstallDialog isShow:".concat(String.valueOf(z2)), null);
            return z2;
        }
        return false;
    }

    public cw a(Context context) {
        long jS;
        List<cw> listXt;
        cw cwVar = null;
        try {
            jS = ze5.f(context).s();
        } catch (Exception e2) {
            vl.j(e2);
        }
        if (ij5.f().optInt("enable_miniapp_dialog", 0) != 0 && (listXt = ae.xt(context).xt("application/vnd.android.package-archive")) != null && !listXt.isEmpty()) {
            long j = 0;
            for (cw cwVar2 : listXt) {
                if (cwVar2 != null && !wa5.F(context, cwVar2.la()) && wa5.z(cwVar2.ws())) {
                    long jLastModified = new File(cwVar2.ws()).lastModified();
                    if (jLastModified >= jS && cwVar2.h() != null) {
                        try {
                            if (new JSONObject(cwVar2.h()).has("isMiniApp") && (j == 0 || jLastModified > j)) {
                                cwVar = cwVar2;
                                j = jLastModified;
                            }
                        } catch (Exception e3) {
                            vl.j(e3);
                        }
                    }
                }
            }
            return cwVar;
        }
        return null;
    }

    public void c(long j, long j2, long j3, String str, String str2, String str3, String str4) {
        for (int i = 0; i < this.f20062a.size(); i++) {
            p95 p95Var = this.f20062a.get(i);
            if (p95Var != null && p95Var.f25173b == j2) {
                this.f20062a.set(i, new p95(j, j2, j3, str, str2, str3, str4));
                this.d.b("sp_ad_install_back_dialog", "key_uninstalled_list", this.f20062a);
                return;
            }
        }
        this.f20062a.add(new p95(j, j2, j3, str, str2, str3, str4));
        this.d.b("sp_ad_install_back_dialog", "key_uninstalled_list", this.f20062a);
    }

    public void e(Context context, p95 p95Var, boolean z, b bVar) {
        this.f20062a.clear();
        d(context, p95Var, bVar, z);
        this.f20063b = true;
        ze5.f(context).b();
        this.d.c("sp_ad_install_back_dialog", "key_uninstalled_list");
        bf5.d(e, "tryShowInstallDialog isShow:true", null);
    }

    public void f(ml5 ml5Var) {
        if (ij5.f().optInt("enable_open_app_dialog", 0) == 1 && !ml5Var.U0() && ml5Var.i() && Build.VERSION.SDK_INT < 34) {
            ml5Var.o0(true);
            TTDelegateActivity.h(ml5Var);
        }
    }

    @MainThread
    public boolean h(Activity activity, boolean z, b bVar) {
        if (ij5.f().optInt("disable_install_app_dialog") == 1 || this.f20063b) {
            return false;
        }
        return g(activity, a(activity), z, bVar);
    }

    public boolean i(String str) {
        return TextUtils.equals(this.f20064c, str);
    }

    public void j(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f20064c = "";
        } else if (TextUtils.equals(this.f20064c, str)) {
            this.f20064c = "";
        }
    }
}
