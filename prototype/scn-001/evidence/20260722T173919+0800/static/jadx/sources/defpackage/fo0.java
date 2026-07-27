package defpackage;

import android.util.Pair;
import com.facebook.imagepipeline.request.ImageRequest;

/* JADX INFO: loaded from: classes3.dex */
public class fo0 extends ad2<Pair<xr, ImageRequest.RequestLevel>, io0> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final bs f20866c;

    public fo0(bs bsVar, b13 b13Var) {
        super(b13Var);
        this.f20866c = bsVar;
    }

    @Override // defpackage.ad2
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public io0 e(io0 io0Var) {
        return io0.m(io0Var);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ad2
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Pair<xr, ImageRequest.RequestLevel> h(c13 c13Var) {
        return Pair.create(this.f20866c.d(c13Var.c(), c13Var.a()), c13Var.f());
    }
}
