package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class qe0 implements er3<u62> {
    private int b() {
        int iMin = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        if (iMin < 16777216) {
            return 1048576;
        }
        return iMin < 33554432 ? 2097152 : 4194304;
    }

    @Override // defpackage.er3
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public u62 get() {
        int iB = b();
        return new u62(iB, Integer.MAX_VALUE, iB, Integer.MAX_VALUE, iB / 8);
    }
}
