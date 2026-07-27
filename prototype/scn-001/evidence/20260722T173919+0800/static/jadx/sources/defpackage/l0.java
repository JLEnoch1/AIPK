package defpackage;

import android.util.Log;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.PlatformActionListener;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class l0 implements PlatformActionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final oi3 f23769a;

    public l0(oi3 oi3Var) {
        pn1.f(oi3Var, "listener");
        this.f23769a = oi3Var;
    }

    @Override // cn.sharesdk.framework.PlatformActionListener
    public void onCancel(Platform platform, int i) {
        Log.i(">>>>>>share", "onCancel p1:" + i);
        oi3 oi3Var = this.f23769a;
        StringBuilder sb = new StringBuilder();
        sb.append("name: ");
        sb.append(platform != null ? platform.getName() : null);
        sb.append(", status:");
        sb.append(i);
        oi3Var.a(0, sb.toString());
    }

    @Override // cn.sharesdk.framework.PlatformActionListener
    public void onComplete(Platform platform, int i, HashMap<String, Object> map) {
        Log.i(">>>>>>share", "onComplete p1:" + i + " p2:" + map);
        oi3 oi3Var = this.f23769a;
        StringBuilder sb = new StringBuilder();
        sb.append("name: ");
        sb.append(platform != null ? platform.getName() : null);
        sb.append(", status:");
        sb.append(i);
        sb.append(", detail:");
        sb.append(map != null ? map.toString() : null);
        oi3Var.a(1, sb.toString());
    }

    @Override // cn.sharesdk.framework.PlatformActionListener
    public void onError(Platform platform, int i, Throwable th) {
        Log.i(">>>>>>share", "onError p1:" + i + " p2:" + th);
        oi3 oi3Var = this.f23769a;
        StringBuilder sb = new StringBuilder();
        sb.append("name: ");
        sb.append(platform != null ? platform.getName() : null);
        sb.append(", status:");
        sb.append(i);
        sb.append(", error:");
        sb.append(th != null ? th.toString() : null);
        oi3Var.a(-1, sb.toString());
    }
}
