package defpackage;

import android.util.Pair;
import com.facebook.imagepipeline.request.ImageRequest;

/* JADX INFO: loaded from: classes3.dex */
public class vn extends ad2<Pair<xr, ImageRequest.RequestLevel>, yx<vx>> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final bs f27159c;

    public vn(bs bsVar, b13 b13Var) {
        super(b13Var);
        this.f27159c = bsVar;
    }

    @Override // defpackage.ad2
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public yx<vx> e(yx<vx> yxVar) {
        return yx.r(yxVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ad2
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Pair<xr, ImageRequest.RequestLevel> h(c13 c13Var) {
        return Pair.create(this.f27159c.a(c13Var.c(), c13Var.a()), c13Var.f());
    }
}
