package io.sentry;

import defpackage.ff1;
import defpackage.hg1;
import defpackage.if3;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class h implements ff1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Charset f22663b = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final hg1 f22664a;

    public h(hg1 hg1Var) {
        this.f22664a = hg1Var;
    }

    private p0 b(byte[] bArr, int i, int i2) {
        StringReader stringReader = new StringReader(new String(bArr, i, i2, f22663b));
        try {
            p0 p0Var = (p0) this.f22664a.c(stringReader, p0.class);
            stringReader.close();
            return p0Var;
        } catch (Throwable th) {
            try {
                stringReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private f1 c(byte[] bArr, int i, int i2) {
        StringReader stringReader = new StringReader(new String(bArr, i, i2, f22663b));
        try {
            f1 f1Var = (f1) this.f22664a.c(stringReader, f1.class);
            stringReader.close();
            return f1Var;
        } catch (Throwable th) {
            try {
                stringReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0081, code lost:
    
        r11 = new defpackage.if3(r0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0086, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0089, code lost:
    
        return r11;
     */
    @Override // defpackage.ff1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public if3 a(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[1024];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = -1;
        int i2 = 0;
        while (true) {
            try {
                int i3 = inputStream.read(bArr);
                if (i3 <= 0) {
                    break;
                }
                int i4 = 0;
                while (true) {
                    if (i != -1 || i4 >= i3) {
                        break;
                    }
                    if (bArr[i4] == 10) {
                        i = i2 + i4;
                        break;
                    }
                    i4++;
                }
                byteArrayOutputStream.write(bArr, 0, i3);
                i2 += i3;
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (byteArray.length == 0) {
            throw new IllegalArgumentException("Empty stream.");
        }
        if (i == -1) {
            throw new IllegalArgumentException("Envelope contains no header.");
        }
        p0 p0VarB = b(byteArray, 0, i);
        if (p0VarB == null) {
            throw new IllegalArgumentException("Envelope header is null.");
        }
        int i5 = i + 1;
        ArrayList arrayList = new ArrayList();
        while (true) {
            int i6 = i5;
            while (true) {
                if (i6 >= byteArray.length) {
                    i6 = -1;
                    break;
                }
                if (byteArray[i6] == 10) {
                    break;
                }
                i6++;
            }
            if (i6 == -1) {
                throw new IllegalArgumentException("Invalid envelope. Item at index '" + arrayList.size() + "'. has no header delimiter.");
            }
            f1 f1VarC = c(byteArray, i5, i6 - i5);
            if (f1VarC == null || f1VarC.a() <= 0) {
                break;
            }
            int iA = f1VarC.a() + i6 + 1;
            if (iA > byteArray.length) {
                throw new IllegalArgumentException("Invalid length for item at index '" + arrayList.size() + "'. Item is '" + iA + "' bytes. There are '" + byteArray.length + "' in the buffer.");
            }
            arrayList.add(new e1(f1VarC, Arrays.copyOfRange(byteArray, i6 + 1, iA)));
            if (iA == byteArray.length) {
                break;
            }
            i5 = iA + 1;
            if (i5 == byteArray.length) {
                if (byteArray[iA] != 10) {
                    throw new IllegalArgumentException("Envelope has invalid data following an item.");
                }
            }
        }
        throw new IllegalArgumentException("Item header at index '" + arrayList.size() + "' is null or empty.");
    }
}
