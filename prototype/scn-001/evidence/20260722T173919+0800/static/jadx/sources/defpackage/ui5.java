package defpackage;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.ss.android.socialbase.downloader.jy.j;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class ui5 {
    public static boolean A(na5 na5Var) {
        return k(na5Var).j("pause_reserve_on_wifi", 0) == 1 && na5Var.i();
    }

    public static long a(ml5 ml5Var) {
        return k(ml5Var).j("ttdownloader_app_install_detect_sum_timestamp", TTAdConstant.AD_MAX_EVENT_TIME);
    }

    public static boolean b(int i) {
        return j.j(i).j("clean_app_cache_dir", 0) == 1;
    }

    public static int c(@NonNull dz4 dz4Var) {
        return i(x(dz4Var));
    }

    public static long d(int i) {
        return j.j(i).j("clean_fetch_apk_head_time_out", 800L);
    }

    public static boolean e() {
        return ij5.f().optInt("is_enable_start_install_again") == 1;
    }

    public static boolean f(na5 na5Var) {
        return k(na5Var).j("cancel_pause_optimise_wifi_retain_switch", 0) == 1 && na5Var.i();
    }

    public static boolean g(ml5 ml5Var) {
        return ij5.f().optInt("market_install_finish_opt_switch", 0) == 1 || k(ml5Var).j("market_install_finish_opt_switch", 0) == 1;
    }

    public static double h(int i) {
        return j.j(i).j("clean_min_install_size", 0.0d);
    }

    public static int i(@NonNull j jVar) {
        return jVar.j("external_storage_permission_path_type", 0);
    }

    public static int j(ml5 ml5Var) {
        return k(ml5Var).j("ttdownloader_app_install_detect_count", 15);
    }

    @NonNull
    public static j k(na5 na5Var) {
        return na5Var == null ? j.cw() : na5Var.mi() != 0 ? j.j(na5Var.mi()) : na5Var.cw() ? j.j(l()) : na5Var.w() != null ? j.j(na5Var.w()) : j.cw();
    }

    @Nullable
    public static JSONObject l() {
        return ij5.f().optJSONObject("ad");
    }

    public static JSONObject m(dz4 dz4Var) {
        if (dz4Var == null) {
            return null;
        }
        return dz4Var.x() ? wa5.t(ij5.f(), dz4Var.w()) : dz4Var.w();
    }

    public static int n(ml5 ml5Var) {
        return k(ml5Var).j("app_install_keep_receiver_time_s", 60);
    }

    public static boolean o(int i) {
        return j.j(i).j("clean_space_switch", 0) == 1;
    }

    public static long p() {
        long jOptLong = ij5.f().optLong("start_install_interval");
        return jOptLong == 0 ? Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL : jOptLong;
    }

    public static boolean q(int i) {
        return j.j(i).j("clean_fetch_apk_switch", 0L) == 1;
    }

    public static boolean r(ml5 ml5Var) {
        return ij5.f().optInt("market_install_finish_opt_broadcast", 0) == 1 || k(ml5Var).j("market_install_finish_opt_broadcast", 0) == 1;
    }

    public static long s() {
        long jOptLong = ij5.f().optLong("next_install_min_interval");
        return jOptLong == 0 ? ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT : jOptLong;
    }

    public static boolean t(int i) {
        return j.j(i).j("clean_space_before_download_switch", 0L) == 1;
    }

    public static boolean u(ml5 ml5Var) {
        return ij5.f().optInt("market_install_finish_opt_polling_thread", 0) == 1 || k(ml5Var).j("market_install_finish_opt_polling_thread", 0) == 1;
    }

    public static int v(ml5 ml5Var) {
        return k(ml5Var).j("ttdownloader_app_install_detect_interval_ms", AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH);
    }

    public static long w(int i) {
        return j.j(i).j("storage_min_size", 0L);
    }

    @NonNull
    public static j x(dz4 dz4Var) {
        return j.j(m(dz4Var));
    }

    public static boolean y() {
        return j.cw().j("fix_notification_anr");
    }

    public static boolean z(j jVar) {
        return jVar != null && jVar.j("kllk_need_rename_apk", 0) == 1;
    }
}
