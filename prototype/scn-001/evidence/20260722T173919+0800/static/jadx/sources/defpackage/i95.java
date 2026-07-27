package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.baidu.mapapi.SDKInitializer;
import com.bykv.vk.component.ttvideo.LiveConfigKey;
import com.ss.android.socialbase.downloader.jy.j;
import com.ss.android.socialbase.downloader.notification.xt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class i95 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f22137a = "i95";

    static class a implements dg5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSONObject f22138a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ na5 f22139b;

        a(JSONObject jSONObject, na5 na5Var) {
            this.f22138a = jSONObject;
            this.f22139b = na5Var;
        }

        @Override // defpackage.dg5
        public void j(boolean z) {
            u95.a().x(z ? "deeplink_success" : "deeplink_failed", this.f22138a, this.f22139b);
            if (z) {
                ij5.C();
                ij5.getContext();
                this.f22139b.tj();
                this.f22139b.v();
                this.f22139b.f();
            }
        }
    }

    static class b implements dg5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSONObject f22140a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ na5 f22141b;

        b(JSONObject jSONObject, na5 na5Var) {
            this.f22140a = jSONObject;
            this.f22141b = na5Var;
        }

        @Override // defpackage.dg5
        public void j(boolean z) {
            u95.a().x(z ? "deeplink_success" : "deeplink_failed", this.f22140a, this.f22141b);
            if (z) {
                ij5.C();
                ij5.getContext();
                this.f22141b.tj();
                this.f22141b.v();
                this.f22141b.f();
            }
        }
    }

    static class c implements dg5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f22142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ti5 f22143b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ JSONObject f22144c;

        c(String str, ti5 ti5Var, JSONObject jSONObject) {
            this.f22142a = str;
            this.f22143b = ti5Var;
            this.f22144c = jSONObject;
        }

        @Override // defpackage.dg5
        public void j(boolean z) {
            if (!z && !"open_market".equals(this.f22142a)) {
                i95.a(t65.b(ij5.getContext(), Uri.parse("market://details?id=" + this.f22143b.up())), this.f22143b, false);
            }
            u95.a().q(z ? "market_delay_success" : "market_delay_failed", this.f22144c, this.f22143b);
            if (z) {
                ij5.C();
                ij5.getContext();
            }
        }
    }

    public static void a(yq4 yq4Var, ti5 ti5Var, boolean z) {
        String strQ = wa5.q(yq4Var.b(), "open_market");
        JSONObject jSONObject = new JSONObject();
        wa5.u(jSONObject, "ttdownloader_type", LiveConfigKey.BACKUP);
        int type = yq4Var.getType();
        if (type == 5) {
            d(strQ, jSONObject, ti5Var, z);
        } else {
            if (type != 6) {
                return;
            }
            wa5.u(jSONObject, SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, Integer.valueOf(yq4Var.a()));
            wa5.u(jSONObject, "download_scene", Integer.valueOf(ti5Var.kt()));
            u95.a().x("market_open_failed", jSONObject, ti5Var);
        }
    }

    public static void b(String str, @NonNull yq4 yq4Var, @NonNull JSONObject jSONObject, @NonNull na5 na5Var) {
        wa5.u(jSONObject, "applink_source", str);
        wa5.u(jSONObject, SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, Integer.valueOf(yq4Var.a()));
        wa5.u(jSONObject, "download_scene", Integer.valueOf(na5Var.kt()));
        u95.a().x("deeplink_app_open_fail", jSONObject, na5Var);
    }

    public static void c(String str, @NonNull JSONObject jSONObject, @NonNull na5 na5Var) {
        wa5.u(jSONObject, "applink_source", str);
        wa5.u(jSONObject, "download_scene", Integer.valueOf(na5Var.kt()));
        u95.a().x("deeplink_app_open", jSONObject, na5Var);
        str.hashCode();
        switch (str) {
            case "notify_by_package":
            case "auto_by_package":
            case "by_package":
            case "dialog_by_package":
                if ((ij5.f().optInt("check_applink_mode") & 1) == 0) {
                    ij5.K();
                    ij5.getContext();
                    na5Var.tj();
                    na5Var.v();
                    na5Var.f();
                    break;
                } else {
                    wa5.u(jSONObject, "check_applink_result_by_sdk", 1);
                    gi5.b().c(new a(jSONObject, na5Var));
                    break;
                }
                break;
        }
    }

    public static void d(String str, @Nullable JSONObject jSONObject, ti5 ti5Var, boolean z) {
        if (jSONObject == null) {
            try {
                jSONObject = new JSONObject();
            } catch (Exception e) {
                cz4.a().j(e, "onMarketSuccess");
                return;
            }
        }
        wa5.u(jSONObject, "applink_source", str);
        wa5.u(jSONObject, "download_scene", Integer.valueOf(ti5Var.kt()));
        if (z) {
            u95.a().x("market_open_success", jSONObject, ti5Var);
        }
        if ((ij5.f().optInt("check_applink_mode") & 4) != 0) {
            gi5.b().e(new c(str, ti5Var, jSONObject));
        } else {
            ij5.K();
            ij5.getContext();
        }
        ml5 ml5VarH = lc5.e().h(ti5Var.f26510b.s());
        if (ml5VarH != null) {
            kj5.a().b(f22137a, "onMarketSuccess", "商店场景,缓存中已有NativeDownloadModel记录,进行复用");
        } else {
            kj5.a().b(f22137a, "onMarketSuccess", "商店场景,缓存中没有相应的NativeDownloadModel,需要新建");
            ml5VarH = new ml5(ti5Var.f26510b, ti5Var.f26511c, ti5Var.d);
        }
        ml5VarH.G0(2);
        ml5VarH.V(System.currentTimeMillis());
        ml5VarH.B0(4);
        ml5VarH.y(2);
        lc5.e().m(ml5VarH);
        kj5.a().b(f22137a, "onMarketSuccess", "检测到跳商店成功事件,准备开始检测安装行为");
        yd5.a().c(ti5Var, ml5VarH);
    }

    public static void e(@NonNull ml5 ml5Var) {
        String strM = ml5Var.m();
        JSONObject jSONObjectB = cd5.b(new JSONObject(), ml5Var);
        wa5.u(jSONObjectB, "applink_source", "notify_click_by_sdk");
        u95.a().x("applink_click", jSONObjectB, ml5Var);
        yq4 yq4VarG = t65.g(strM, ml5Var);
        if (yq4VarG.getType() == 2) {
            if (!TextUtils.isEmpty(strM)) {
                j("notify_by_url", yq4VarG, jSONObjectB, ml5Var);
            }
            yq4VarG = t65.d(ij5.getContext(), ml5Var.up(), ml5Var);
        }
        int type = yq4VarG.getType();
        if (type == 1) {
            k("notify_by_url", jSONObjectB, ml5Var);
            return;
        }
        if (type == 3) {
            c("notify_by_package", jSONObjectB, ml5Var);
        } else if (type != 4) {
            cz4.a().f("AppLinkClickNotification default");
        } else {
            b("notify_by_package", yq4VarG, jSONObjectB, ml5Var);
        }
    }

    public static boolean f(long j) {
        return lc5.e().q(j) == null;
    }

    public static boolean g(String str, @NonNull ml5 ml5Var) {
        if (!r65.j(ml5Var.t0())) {
            return false;
        }
        if (TextUtils.isEmpty(ml5Var.m()) && TextUtils.isEmpty(str)) {
            return false;
        }
        xt.j().m(ml5Var.mi());
        JSONObject jSONObject = new JSONObject();
        cd5.b(jSONObject, ml5Var);
        wa5.u(jSONObject, "applink_source", "auto_click");
        u95.a().w("applink_click", ml5Var);
        yq4 yq4VarH = t65.h(ml5Var, ml5Var.m(), ml5Var.up());
        int type = yq4VarH.getType();
        if (type == 1) {
            k("auto_by_url", jSONObject, ml5Var);
            return true;
        }
        if (type == 2) {
            j("auto_by_url", yq4VarH, jSONObject, ml5Var);
            return false;
        }
        if (type == 3) {
            c("auto_by_package", jSONObject, ml5Var);
            return true;
        }
        if (type != 4) {
            return false;
        }
        b("auto_by_package", yq4VarH, jSONObject, ml5Var);
        return false;
    }

    public static boolean h(@NonNull ti5 ti5Var) {
        boolean z;
        dl5 dl5VarL = ti5Var.f26510b.l();
        String strF = dl5VarL == null ? null : dl5VarL.f();
        JSONObject jSONObjectB = cd5.b(new JSONObject(), ti5Var);
        wa5.u(jSONObjectB, "applink_source", "click_by_sdk");
        u95.a().x("applink_click", jSONObjectB, ti5Var);
        yq4 yq4VarG = t65.g(strF, ti5Var);
        if (yq4VarG.getType() == 2) {
            if (!TextUtils.isEmpty(strF)) {
                j("by_url", yq4VarG, jSONObjectB, ti5Var);
            }
            yq4VarG = t65.d(ij5.getContext(), ti5Var.f26510b.s(), ti5Var);
        }
        boolean z2 = false;
        if (f(ti5Var.f26509a) && ij5.f().optInt("link_ad_click_event") == 1) {
            dz4 dz4Var = ti5Var.f26510b;
            if (dz4Var instanceof jz4) {
                ((jz4) dz4Var).e(4);
            }
            u95.a().c(ti5Var.f26509a, 0);
            z = true;
        } else {
            z = false;
        }
        int type = yq4VarG.getType();
        if (type == 1) {
            k("by_url", jSONObjectB, ti5Var);
        } else {
            if (type != 3) {
                if (type != 4) {
                    cz4.a().f("AppLinkClick default");
                } else {
                    b("by_package", yq4VarG, jSONObjectB, ti5Var);
                }
                if (z2 && !z && ((bz4.c().e() && !bz4.c().f(ti5Var.f26509a, ti5Var.f26510b.ch())) || bz4.c().b())) {
                    u95.a().c(ti5Var.f26509a, 2);
                }
                return z2;
            }
            c("by_package", jSONObjectB, ti5Var);
        }
        z2 = true;
        if (z2) {
            u95.a().c(ti5Var.f26509a, 2);
        }
        return z2;
    }

    public static boolean i(@NonNull ti5 ti5Var, int i) {
        JSONObject jSONObject = new JSONObject();
        wa5.u(jSONObject, "download_scene", Integer.valueOf(ti5Var.kt()));
        u95.a().x("market_click_open", jSONObject, ti5Var);
        yq4 yq4VarE = t65.e(ij5.getContext(), ti5Var, ti5Var.f26510b.s());
        String strQ = wa5.q(yq4VarE.b(), "open_market");
        int type = yq4VarE.getType();
        if (type == 5) {
            d(strQ, jSONObject, ti5Var, true);
        } else {
            if (type == 6) {
                wa5.u(jSONObject, SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, Integer.valueOf(yq4VarE.a()));
                wa5.u(jSONObject, "download_scene", Integer.valueOf(ti5Var.kt()));
                u95.a().x("market_open_failed", jSONObject, ti5Var);
                return false;
            }
            if (type != 7) {
                return false;
            }
        }
        u95.a().c(ti5Var.f26509a, i);
        return true;
    }

    public static void j(String str, @NonNull yq4 yq4Var, @NonNull JSONObject jSONObject, @NonNull na5 na5Var) {
        wa5.u(jSONObject, "applink_source", str);
        wa5.u(jSONObject, SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, Integer.valueOf(yq4Var.a()));
        wa5.u(jSONObject, "download_scene", Integer.valueOf(na5Var.kt()));
        u95.a().x("deeplink_url_open_fail", jSONObject, na5Var);
    }

    public static void k(String str, @NonNull JSONObject jSONObject, @NonNull na5 na5Var) {
        wa5.u(jSONObject, "applink_source", str);
        wa5.u(jSONObject, "download_scene", Integer.valueOf(na5Var.kt()));
        u95.a().x("deeplink_url_open", jSONObject, na5Var);
        str.hashCode();
        switch (str) {
            case "auto_by_url":
            case "by_url":
            case "notify_by_url":
            case "dialog_by_url":
                if ((ij5.f().optInt("check_applink_mode") & 1) == 0) {
                    ij5.K();
                    ij5.getContext();
                    na5Var.tj();
                    na5Var.v();
                    na5Var.f();
                    break;
                } else {
                    wa5.u(jSONObject, "check_applink_result_by_sdk", 1);
                    gi5.b().c(new b(jSONObject, na5Var));
                    break;
                }
                break;
        }
    }

    public static void l(ml5 ml5Var) {
        if (ml5Var == null) {
            return;
        }
        String strM = j.cw().xt("app_link_opt") == 1 ? ml5Var.m() : null;
        JSONObject jSONObjectB = cd5.b(new JSONObject(), ml5Var);
        wa5.u(jSONObjectB, "applink_source", "dialog_click_by_sdk");
        u95.a().x("applink_click", jSONObjectB, ml5Var);
        yq4 yq4VarG = t65.g(strM, ml5Var);
        if (yq4VarG.getType() == 2) {
            if (!TextUtils.isEmpty(strM)) {
                j("dialog_by_url", yq4VarG, jSONObjectB, ml5Var);
            }
            yq4VarG = t65.d(ij5.getContext(), ml5Var.up(), ml5Var);
        }
        int type = yq4VarG.getType();
        if (type == 1) {
            k("dialog_by_url", jSONObjectB, ml5Var);
            return;
        }
        if (type == 3) {
            c("dialog_by_package", jSONObjectB, ml5Var);
        } else if (type != 4) {
            cz4.a().f("AppLinkClickDialog default");
        } else {
            b("dialog_by_package", yq4VarG, jSONObjectB, ml5Var);
        }
    }
}
