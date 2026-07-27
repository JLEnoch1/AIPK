package defpackage;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;

/* JADX INFO: loaded from: classes5.dex */
public class kj5 {

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static kj5 f23385a = new kj5();
    }

    public static kj5 a() {
        return b.f23385a;
    }

    public void b(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        String.format("sdk:%s.%s:", str, str2);
    }

    public void c(String str, String str2, String str3) {
        vl.r("[TTDownloaderLogger]", ((TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) ? "" : String.format("sdk:%s.%s:", str, str2)) + str3);
    }

    private kj5() {
    }
}
