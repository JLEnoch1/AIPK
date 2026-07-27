package cn.sharesdk.framework.b.a;

import android.text.TextUtils;
import anetwork.channel.util.RequestConstant;
import com.mob.MobSDK;
import com.mob.tools.utils.SharePrefrenceHelper;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static e f2692b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SharePrefrenceHelper f2693a;

    private e() {
        SharePrefrenceHelper sharePrefrenceHelper = new SharePrefrenceHelper(MobSDK.getContext());
        this.f2693a = sharePrefrenceHelper;
        sharePrefrenceHelper.open("share_sdk", 1);
    }

    public static e a() {
        if (f2692b == null) {
            f2692b = new e();
        }
        return f2692b;
    }

    public long b() {
        return this.f2693a.getLong("service_time");
    }

    public boolean c() {
        String string = this.f2693a.getString("upload_device_info");
        if (TextUtils.isEmpty(string)) {
            return true;
        }
        return Boolean.parseBoolean(string);
    }

    public boolean d() {
        String string = this.f2693a.getString("upload_user_info");
        if (TextUtils.isEmpty(string)) {
            return true;
        }
        return Boolean.parseBoolean(string);
    }

    public boolean e() {
        String string = this.f2693a.getString("trans_short_link");
        if (TextUtils.isEmpty(string)) {
            return false;
        }
        return Boolean.parseBoolean(string);
    }

    public int f() {
        String string = this.f2693a.getString("upload_share_content");
        if (RequestConstant.TRUE.equals(string)) {
            return 1;
        }
        return RequestConstant.FALSE.equals(string) ? -1 : 0;
    }

    public boolean g() {
        String string = this.f2693a.getString("open_login_plus");
        if (TextUtils.isEmpty(string)) {
            return false;
        }
        return Boolean.parseBoolean(string);
    }

    public boolean h() {
        String string = this.f2693a.getString("open_sina_link_card");
        if (TextUtils.isEmpty(string)) {
            return false;
        }
        return Boolean.parseBoolean(string);
    }

    public String i() {
        return this.f2693a.getString("buffered_snsconf_" + MobSDK.getAppkey());
    }

    public Long j() {
        return Long.valueOf(this.f2693a.getLong("device_time"));
    }

    public boolean k() {
        return this.f2693a.getBoolean("connect_server");
    }

    public Long l() {
        return Long.valueOf(this.f2693a.getLong("connect_server_time"));
    }

    public boolean m() {
        return this.f2693a.getBoolean("sns_info_buffered");
    }

    public void b(String str) {
        this.f2693a.putString("upload_device_info", str);
    }

    public long i(String str) {
        return this.f2693a.getLong(str);
    }

    public int j(String str) {
        return this.f2693a.getInt(str);
    }

    public Object k(String str) {
        return this.f2693a.get(str);
    }

    public void b(boolean z) {
        this.f2693a.putBoolean("no_use_gpp", Boolean.valueOf(z));
    }

    public void a(String str) {
        this.f2693a.putString("trans_short_link", str);
    }

    public void b(long j) {
        this.f2693a.putLong("connect_server_time", Long.valueOf(j));
    }

    public void c(String str) {
        this.f2693a.putString("upload_user_info", str);
    }

    public void d(String str) {
        this.f2693a.putString("upload_share_content", str);
    }

    public void e(String str) {
        this.f2693a.putString("open_login_plus", str);
    }

    public void f(String str) {
        this.f2693a.putString("open_sina_link_card", str);
    }

    public void g(String str) {
        this.f2693a.putString("buffered_snsconf_" + MobSDK.getAppkey(), str);
    }

    public boolean h(String str) {
        return this.f2693a.getBoolean(str);
    }

    public void a(boolean z) {
        this.f2693a.putBoolean("gpp_ver_sent", Boolean.valueOf(z));
    }

    public void c(boolean z) {
        this.f2693a.putBoolean("connect_server", Boolean.valueOf(z));
    }

    public void d(boolean z) {
        this.f2693a.putBoolean("sns_info_buffered", Boolean.valueOf(z));
    }

    public void a(long j) {
        this.f2693a.putLong("device_time", Long.valueOf(j));
    }

    public void a(String str, Long l) {
        this.f2693a.putLong(str, l);
    }

    public void a(String str, int i) {
        this.f2693a.putInt(str, Integer.valueOf(i));
    }

    public void a(String str, Object obj) {
        this.f2693a.put(str, obj);
    }
}
