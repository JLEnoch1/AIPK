package com.bytedance.sdk.component.widget.recycler.j.xt;

/* JADX INFO: loaded from: classes2.dex */
public final class r {

    public interface j<T> {
        T j();

        boolean j(T t);
    }

    public static class xt<T> implements j<T> {
        private final Object[] j;
        private int xt;

        public xt(int i) {
            if (i <= 0) {
                throw new IllegalArgumentException("The max pool size must be > 0");
            }
            this.j = new Object[i];
        }

        private boolean xt(T t) {
            for (int i = 0; i < this.xt; i++) {
                if (this.j[i] == t) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.bytedance.sdk.component.widget.recycler.j.xt.r.j
        public T j() {
            int i = this.xt;
            if (i <= 0) {
                return null;
            }
            int i2 = i - 1;
            Object[] objArr = this.j;
            T t = (T) objArr[i2];
            objArr[i2] = null;
            this.xt = i - 1;
            return t;
        }

        @Override // com.bytedance.sdk.component.widget.recycler.j.xt.r.j
        public boolean j(T t) {
            if (!xt(t)) {
                int i = this.xt;
                Object[] objArr = this.j;
                if (i >= objArr.length) {
                    return false;
                }
                objArr[i] = t;
                this.xt = i + 1;
                return true;
            }
            throw new IllegalStateException("Already in the pool!");
        }
    }
}
