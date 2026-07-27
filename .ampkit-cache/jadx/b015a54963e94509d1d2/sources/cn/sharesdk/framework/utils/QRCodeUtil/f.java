package cn.sharesdk.framework.utils.QRCodeUtil;

/* JADX INFO: loaded from: classes.dex */
public enum f {
    L(1),
    M(0),
    Q(3),
    H(2);

    private static final f[] e;
    private final int f;

    static {
        f fVar = L;
        f fVar2 = M;
        f fVar3 = Q;
        e = new f[]{fVar2, fVar, H, fVar3};
    }

    f(int i) {
        this.f = i;
    }

    public int a() {
        return this.f;
    }
}
