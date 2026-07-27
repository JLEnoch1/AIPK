package defpackage;

import anet.channel.strategy.dispatch.DispatchConstants;
import com.taobao.accs.common.Constants;
import defpackage.ev0;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class yf6 implements fl2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final yf6 f28405a = new yf6();

    static {
        ev0.b bVarA = ev0.a("status");
        r16 r16Var = new r16();
        r16Var.a(1);
        bVarA.b(r16Var.b()).a();
        ev0.b bVarA2 = ev0.a("options");
        r16 r16Var2 = new r16();
        r16Var2.a(2);
        bVarA2.b(r16Var2.b()).a();
        ev0.b bVarA3 = ev0.a(Constants.KEY_MODEL);
        r16 r16Var3 = new r16();
        r16Var3.a(3);
        bVarA3.b(r16Var3.b()).a();
        ev0.b bVarA4 = ev0.a("language");
        r16 r16Var4 = new r16();
        r16Var4.a(4);
        bVarA4.b(r16Var4.b()).a();
        ev0.b bVarA5 = ev0.a("segmentationRequest");
        r16 r16Var5 = new r16();
        r16Var5.a(5);
        bVarA5.b(r16Var5.b()).a();
        ev0.b bVarA6 = ev0.a("segmentationResult");
        r16 r16Var6 = new r16();
        r16Var6.a(6);
        bVarA6.b(r16Var6.b()).a();
        ev0.b bVarA7 = ev0.a("aggregatedSegmentations");
        r16 r16Var7 = new r16();
        r16Var7.a(7);
        bVarA7.b(r16Var7.b()).a();
        ev0.b bVarA8 = ev0.a("durationMs");
        r16 r16Var8 = new r16();
        r16Var8.a(8);
        bVarA8.b(r16Var8.b()).a();
        ev0.b bVarA9 = ev0.a("nativeSegmentationException");
        r16 r16Var9 = new r16();
        r16Var9.a(9);
        bVarA9.b(r16Var9.b()).a();
        ev0.b bVarA10 = ev0.a("downloadErrorCodes");
        r16 r16Var10 = new r16();
        r16Var10.a(10);
        bVarA10.b(r16Var10.b()).a();
        ev0.b bVarA11 = ev0.a(DispatchConstants.DOMAIN);
        r16 r16Var11 = new r16();
        r16Var11.a(11);
        bVarA11.b(r16Var11.b()).a();
    }

    private yf6() {
    }

    @Override // defpackage.fl2
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
