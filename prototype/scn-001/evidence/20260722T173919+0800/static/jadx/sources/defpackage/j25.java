package defpackage;

import android.hardware.Camera;
import com.hisign.live.vl.sdk.THIDLiveDetectLibrary;
import defpackage.p75;

/* JADX INFO: loaded from: classes5.dex */
public class j25 implements Camera.PreviewCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c45 f22930a;

    public j25(c45 c45Var) {
        this.f22930a = c45Var;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        c45 c45Var = this.f22930a;
        if (c45Var.e != null) {
            g75 g75Var = c45Var.f25127a;
            int i = g75Var.f21477b;
            int i2 = g75Var.f21478c;
            int i3 = c45Var.f25128b;
            boolean z = c45Var.f25129c;
            if (i3 == 180) {
                THIDLiveDetectLibrary.INSTANCE.yuv420spFlip(bArr, i, i2);
            } else if (i3 == 90 || i3 == 270) {
                THIDLiveDetectLibrary.INSTANCE.yuv420spRotate(bArr, i, i2, i3, z ? 1 : 0);
            }
            c45 c45Var2 = this.f22930a;
            int i4 = c45Var2.f25128b;
            if (i4 == 90 || i4 == 270) {
                xt4 xt4Var = c45Var2.e;
                g75 g75Var2 = c45Var2.f25127a;
                ((p75.a) xt4Var).a(bArr, 0, g75Var2.f21478c, g75Var2.f21477b);
                return;
            }
            xt4 xt4Var2 = c45Var2.e;
            g75 g75Var3 = c45Var2.f25127a;
            ((p75.a) xt4Var2).a(bArr, 0, g75Var3.f21477b, g75Var3.f21478c);
        }
    }
}
