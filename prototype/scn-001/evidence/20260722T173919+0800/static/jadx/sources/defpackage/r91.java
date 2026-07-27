package defpackage;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.flutter.embedding.engine.plugins.FlutterPlugin;

/* JADX INFO: loaded from: classes2.dex */
public final class r91 implements FlutterPlugin {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private ta2 f25842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private q91 f25843b;

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        q91 q91Var = new q91(flutterPluginBinding.getApplicationContext());
        this.f25843b = q91Var;
        ta2 ta2Var = new ta2(q91Var);
        this.f25842a = ta2Var;
        ta2Var.c(flutterPluginBinding.getBinaryMessenger());
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(@NonNull FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        ta2 ta2Var = this.f25842a;
        if (ta2Var == null) {
            Log.wtf("GeocodingPlugin", "Already detached from the engine.");
            return;
        }
        ta2Var.d();
        this.f25842a = null;
        this.f25843b = null;
    }
}
