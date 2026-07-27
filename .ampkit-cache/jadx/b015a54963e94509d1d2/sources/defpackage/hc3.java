package defpackage;

import android.content.Intent;
import com.baidu.mapapi.SDKInitializer;
import de.mintware.barcode_scan.Protos$BarcodeFormat;
import de.mintware.barcode_scan.Protos$ResultType;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.PluginRegistry;

/* JADX INFO: loaded from: classes5.dex */
public final class hc3 implements PluginRegistry.ActivityResultListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MethodChannel.Result f21825a;

    public hc3(MethodChannel.Result result) {
        pn1.f(result, "result");
        this.f21825a = result;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
    public boolean onActivityResult(int i, int i2, Intent intent) {
        byte[] bArrC;
        byte[] bArr = new byte[0];
        if (i2 == -1) {
            byte[] byteArrayExtra = intent != null ? intent.getByteArrayExtra("scan_result") : null;
            if (byteArrayExtra != null) {
                bArr = byteArrayExtra;
            }
            bArrC = bArr;
        } else if (i2 != 0) {
            bArrC = e23.N().D(Protos$ResultType.Error).A(Protos$BarcodeFormat.unknown).C(intent != null ? intent.getStringExtra(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE) : null).build().c();
            pn1.e(bArrC, "newBuilder()\n           …           .toByteArray()");
        } else {
            bArrC = e23.N().D(Protos$ResultType.Cancelled).build().c();
            pn1.e(bArrC, "newBuilder()\n           …           .toByteArray()");
        }
        this.f21825a.success(bArrC);
        return true;
    }
}
