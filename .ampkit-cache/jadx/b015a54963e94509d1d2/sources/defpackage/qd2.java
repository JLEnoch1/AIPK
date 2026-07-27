package defpackage;

import android.content.Context;
import com.umeng.analytics.pro.f;
import com.zcy.mobile.advertise.view.NativeSplashAdView;
import io.flutter.Log;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.StandardMessageCodec;
import io.flutter.plugin.platform.PlatformView;
import io.flutter.plugin.platform.PlatformViewFactory;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class qd2 extends PlatformViewFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BinaryMessenger f25525a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd2(BinaryMessenger binaryMessenger) {
        super(StandardMessageCodec.INSTANCE);
        pn1.f(binaryMessenger, "messenger");
        this.f25525a = binaryMessenger;
    }

    @Override // io.flutter.plugin.platform.PlatformViewFactory
    public PlatformView create(Context context, int i, Object obj) {
        pn1.f(context, f.X);
        Map map = (Map) obj;
        Log.e("NativeSplashAdView", "NativeSplashAdViewFactory create: " + i + ", " + map);
        return new NativeSplashAdView(context, this.f25525a, i, map);
    }
}
