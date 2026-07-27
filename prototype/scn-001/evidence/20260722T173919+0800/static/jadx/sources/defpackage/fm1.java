package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fm1 implements re<int[]> {
    @Override // defpackage.re
    public int a() {
        return 4;
    }

    @Override // defpackage.re
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int b(int[] iArr) {
        return iArr.length;
    }

    @Override // defpackage.re
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public int[] newArray(int i) {
        return new int[i];
    }

    @Override // defpackage.re
    public String getTag() {
        return "IntegerArrayPool";
    }
}
