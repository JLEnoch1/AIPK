package defpackage;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.common.StandardMessageCodec;
import io.flutter.plugin.platform.PlatformView;
import io.flutter.plugin.platform.PlatformViewFactory;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class a11 extends PlatformViewFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    BinaryMessenger f1149a;

    public a11(BinaryMessenger binaryMessenger) {
        super(StandardMessageCodec.INSTANCE);
        this.f1149a = binaryMessenger;
    }

    @Override // io.flutter.plugin.platform.PlatformViewFactory
    @NonNull
    public PlatformView create(@Nullable Context context, int i, @Nullable Object obj) {
        return new b11(context, this.f1149a, i, (Map) obj);
    }
}
