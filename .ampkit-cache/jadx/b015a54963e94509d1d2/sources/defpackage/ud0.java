package defpackage;

import android.app.ActivityManager;
import com.baidu.platform.comapi.bmsdk.BmLocated;

/* JADX INFO: loaded from: classes3.dex */
public class ud0 implements er3<u62> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ActivityManager f26763a;

    public ud0(ActivityManager activityManager) {
        this.f26763a = activityManager;
    }

    private int b() {
        int iMin = Math.min(this.f26763a.getMemoryClass() * 1048576, Integer.MAX_VALUE);
        if (iMin < 33554432) {
            return 4194304;
        }
        return iMin < 67108864 ? BmLocated.ALIGN_LEFT_BOTTOM : iMin / 4;
    }

    @Override // defpackage.er3
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public u62 get() {
        return new u62(b(), 256, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);
    }
}
