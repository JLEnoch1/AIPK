package d0;

/* JADX INFO: loaded from: classes.dex */
public class g implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f9318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9319b;

    public g(int i6) {
        if (i6 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f9318a = new Object[i6];
    }

    private boolean c(Object obj) {
        for (int i6 = 0; i6 < this.f9319b; i6++) {
            if (this.f9318a[i6] == obj) {
                return true;
            }
        }
        return false;
    }

    @Override // d0.f
    public boolean a(Object obj) {
        if (c(obj)) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i6 = this.f9319b;
        Object[] objArr = this.f9318a;
        if (i6 >= objArr.length) {
            return false;
        }
        objArr[i6] = obj;
        this.f9319b = i6 + 1;
        return true;
    }

    @Override // d0.f
    public Object b() {
        int i6 = this.f9319b;
        if (i6 <= 0) {
            return null;
        }
        int i7 = i6 - 1;
        Object[] objArr = this.f9318a;
        Object obj = objArr[i7];
        objArr[i7] = null;
        this.f9319b = i6 - 1;
        return obj;
    }
}
