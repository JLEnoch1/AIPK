package cn.sharesdk.wechat.utils;

import android.os.Bundle;
import cn.sharesdk.framework.utils.SSDKLog;

/* JADX INFO: loaded from: classes.dex */
public class i {

    public static final class a extends m {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f3108a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f3109b = "";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3110c = 0;
        public String d = "";

        @Override // cn.sharesdk.wechat.utils.m
        public final int a() {
            return 19;
        }

        @Override // cn.sharesdk.wechat.utils.m
        public final boolean a(boolean z) {
            String str = this.f3108a;
            if (str == null || str.length() == 0 || this.f3108a.length() > 10240) {
                SSDKLog.b().d("checkArgs fail, userName is invalid", new Object[0]);
                return false;
            }
            int i = this.f3110c;
            if (i >= 0 && i <= 2) {
                return true;
            }
            SSDKLog.b().d("checkArgs fail", "miniprogram type should between MINIPTOGRAM_TYPE_RELEASE and MINIPROGRAM_TYPE_PREVIEW");
            return false;
        }

        @Override // cn.sharesdk.wechat.utils.m
        public final void a(Bundle bundle) {
            super.a(bundle);
            bundle.putString("_launch_wxminiprogram_username", this.f3108a);
            bundle.putString("_launch_wxminiprogram_path", this.f3109b);
            bundle.putInt("_launch_wxminiprogram_type", this.f3110c);
            bundle.putString("_launch_wxminiprogram_extData", this.d);
        }
    }
}
