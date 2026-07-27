package defpackage;

import defpackage.si1;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class ti1 {
    private static ti1 d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f26504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private List<si1.a> f26505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final si1.a f26506c = new if0();

    private ti1() {
        f();
    }

    public static si1 b(InputStream inputStream) throws IOException {
        return d().a(inputStream);
    }

    public static si1 c(InputStream inputStream) {
        try {
            return b(inputStream);
        } catch (IOException e) {
            throw zw3.a(e);
        }
    }

    public static synchronized ti1 d() {
        if (d == null) {
            d = new ti1();
        }
        return d;
    }

    private static int e(int i, InputStream inputStream, byte[] bArr) throws IOException {
        kz2.g(inputStream);
        kz2.g(bArr);
        kz2.b(bArr.length >= i);
        if (!inputStream.markSupported()) {
            return ir.a(inputStream, bArr, 0, i);
        }
        try {
            inputStream.mark(i);
            return ir.a(inputStream, bArr, 0, i);
        } finally {
            inputStream.reset();
        }
    }

    private void f() {
        this.f26504a = this.f26506c.b();
        List<si1.a> list = this.f26505b;
        if (list != null) {
            Iterator<si1.a> it = list.iterator();
            while (it.hasNext()) {
                this.f26504a = Math.max(this.f26504a, it.next().b());
            }
        }
    }

    public si1 a(InputStream inputStream) throws IOException {
        kz2.g(inputStream);
        int i = this.f26504a;
        byte[] bArr = new byte[i];
        int iE = e(i, inputStream, bArr);
        si1 si1VarA = this.f26506c.a(bArr, iE);
        if (si1VarA != null && si1VarA != si1.f26209c) {
            return si1VarA;
        }
        List<si1.a> list = this.f26505b;
        if (list != null) {
            Iterator<si1.a> it = list.iterator();
            while (it.hasNext()) {
                si1 si1VarA2 = it.next().a(bArr, iE);
                if (si1VarA2 != null && si1VarA2 != si1.f26209c) {
                    return si1VarA2;
                }
            }
        }
        return si1.f26209c;
    }
}
