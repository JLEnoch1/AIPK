package defpackage;

import android.os.Build;
import com.bytedance.sdk.openadsdk.TTAdConstant;

/* JADX INFO: loaded from: classes3.dex */
public final class cy5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f19976a;

    static {
        f19976a = Build.VERSION.SDK_INT >= 23 ? TTAdConstant.KEY_CLICK_AREA : 0;
    }
}
