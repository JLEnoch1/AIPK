package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public abstract class il2<T> implements Iterable<T>, Closeable {

    public interface a<T> {
        void a(T t, OutputStream outputStream) throws IOException;

        T b(byte[] bArr) throws IOException;
    }

    public static <T> il2<T> I(f33 f33Var, a<T> aVar) {
        return new tv0(f33Var, aVar);
    }

    public static <T> il2<T> M() {
        return new co0();
    }

    public List<T> A() throws IOException {
        return P(size());
    }

    public List<T> P(int i) throws IOException {
        int iMin = Math.min(i, size());
        ArrayList arrayList = new ArrayList(iMin);
        Iterator<T> it = iterator();
        for (int i2 = 0; i2 < iMin; i2++) {
            arrayList.add(it.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    public abstract void T(int i) throws IOException;

    public void clear() throws IOException {
        T(size());
    }

    public abstract void m(T t) throws IOException;

    public abstract int size();
}
