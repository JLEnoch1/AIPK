package defpackage;

import com.facebook.common.memory.PooledByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public class go0 {

    static class a implements e64<PooledByteBuffer> {
        a() {
        }

        @Override // defpackage.e64
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int a(PooledByteBuffer pooledByteBuffer) {
            return pooledByteBuffer.size();
        }
    }

    public static j50<xr, PooledByteBuffer> a(er3<u62> er3Var, c72 c72Var) {
        j50<xr, PooledByteBuffer> j50Var = new j50<>(new a(), new od2(), er3Var);
        c72Var.a(j50Var);
        return j50Var;
    }
}
