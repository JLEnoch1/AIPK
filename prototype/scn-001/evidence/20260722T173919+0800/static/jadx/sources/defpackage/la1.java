package defpackage;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class la1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ByteBuffer f23858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ka1 f23859c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f23857a = new byte[256];
    private int d = 0;

    private boolean b() {
        return this.f23859c.f23303b != 0;
    }

    private int d() {
        try {
            return this.f23858b.get() & 255;
        } catch (Exception unused) {
            this.f23859c.f23303b = 1;
            return 0;
        }
    }

    private void e() {
        this.f23859c.d.f22147a = n();
        this.f23859c.d.f22148b = n();
        this.f23859c.d.f22149c = n();
        this.f23859c.d.d = n();
        int iD = d();
        boolean z = (iD & 128) != 0;
        int iPow = (int) Math.pow(2.0d, (iD & 7) + 1);
        ia1 ia1Var = this.f23859c.d;
        ia1Var.e = (iD & 64) != 0;
        if (z) {
            ia1Var.k = g(iPow);
        } else {
            ia1Var.k = null;
        }
        this.f23859c.d.j = this.f23858b.position();
        r();
        if (b()) {
            return;
        }
        ka1 ka1Var = this.f23859c;
        ka1Var.f23304c++;
        ka1Var.e.add(ka1Var.d);
    }

    private void f() {
        int iD = d();
        this.d = iD;
        if (iD <= 0) {
            return;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            try {
                i2 = this.d;
                if (i >= i2) {
                    return;
                }
                i2 -= i;
                this.f23858b.get(this.f23857a, i, i2);
                i += i2;
            } catch (Exception e) {
                if (Log.isLoggable("GifHeaderParser", 3)) {
                    Log.d("GifHeaderParser", "Error Reading Block n: " + i + " count: " + i2 + " blockSize: " + this.d, e);
                }
                this.f23859c.f23303b = 1;
                return;
            }
        }
    }

    @Nullable
    private int[] g(int i) {
        byte[] bArr = new byte[i * 3];
        int[] iArr = null;
        try {
            this.f23858b.get(bArr);
            iArr = new int[256];
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                int i4 = i3 + 1;
                int i5 = bArr[i3] & 255;
                int i6 = i4 + 1;
                int i7 = bArr[i4] & 255;
                int i8 = i6 + 1;
                int i9 = i2 + 1;
                iArr[i2] = (i5 << 16) | ViewCompat.MEASURED_STATE_MASK | (i7 << 8) | (bArr[i6] & 255);
                i3 = i8;
                i2 = i9;
            }
        } catch (BufferUnderflowException e) {
            if (Log.isLoggable("GifHeaderParser", 3)) {
                Log.d("GifHeaderParser", "Format Error Reading Color Table", e);
            }
            this.f23859c.f23303b = 1;
        }
        return iArr;
    }

    private void h() {
        i(Integer.MAX_VALUE);
    }

    private void i(int i) {
        boolean z = false;
        while (!z && !b() && this.f23859c.f23304c <= i) {
            int iD = d();
            if (iD == 33) {
                int iD2 = d();
                if (iD2 == 1) {
                    q();
                } else if (iD2 == 249) {
                    this.f23859c.d = new ia1();
                    j();
                } else if (iD2 == 254) {
                    q();
                } else if (iD2 != 255) {
                    q();
                } else {
                    f();
                    StringBuilder sb = new StringBuilder();
                    for (int i2 = 0; i2 < 11; i2++) {
                        sb.append((char) this.f23857a[i2]);
                    }
                    if (sb.toString().equals("NETSCAPE2.0")) {
                        m();
                    } else {
                        q();
                    }
                }
            } else if (iD == 44) {
                ka1 ka1Var = this.f23859c;
                if (ka1Var.d == null) {
                    ka1Var.d = new ia1();
                }
                e();
            } else if (iD != 59) {
                this.f23859c.f23303b = 1;
            } else {
                z = true;
            }
        }
    }

    private void j() {
        d();
        int iD = d();
        ia1 ia1Var = this.f23859c.d;
        int i = (iD & 28) >> 2;
        ia1Var.g = i;
        if (i == 0) {
            ia1Var.g = 1;
        }
        ia1Var.f = (iD & 1) != 0;
        int iN = n();
        if (iN < 2) {
            iN = 10;
        }
        ia1 ia1Var2 = this.f23859c.d;
        ia1Var2.i = iN * 10;
        ia1Var2.h = d();
        d();
    }

    private void k() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append((char) d());
        }
        if (!sb.toString().startsWith("GIF")) {
            this.f23859c.f23303b = 1;
            return;
        }
        l();
        if (!this.f23859c.h || b()) {
            return;
        }
        ka1 ka1Var = this.f23859c;
        ka1Var.f23302a = g(ka1Var.i);
        ka1 ka1Var2 = this.f23859c;
        ka1Var2.l = ka1Var2.f23302a[ka1Var2.j];
    }

    private void l() {
        this.f23859c.f = n();
        this.f23859c.g = n();
        int iD = d();
        ka1 ka1Var = this.f23859c;
        ka1Var.h = (iD & 128) != 0;
        ka1Var.i = (int) Math.pow(2.0d, (iD & 7) + 1);
        this.f23859c.j = d();
        this.f23859c.k = d();
    }

    private void m() {
        do {
            f();
            byte[] bArr = this.f23857a;
            if (bArr[0] == 1) {
                this.f23859c.m = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.d <= 0) {
                return;
            }
        } while (!b());
    }

    private int n() {
        return this.f23858b.getShort();
    }

    private void o() {
        this.f23858b = null;
        Arrays.fill(this.f23857a, (byte) 0);
        this.f23859c = new ka1();
        this.d = 0;
    }

    private void q() {
        int iD;
        do {
            iD = d();
            this.f23858b.position(Math.min(this.f23858b.position() + iD, this.f23858b.limit()));
        } while (iD > 0);
    }

    private void r() {
        d();
        q();
    }

    public void a() {
        this.f23858b = null;
        this.f23859c = null;
    }

    @NonNull
    public ka1 c() {
        if (this.f23858b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (b()) {
            return this.f23859c;
        }
        k();
        if (!b()) {
            h();
            ka1 ka1Var = this.f23859c;
            if (ka1Var.f23304c < 0) {
                ka1Var.f23303b = 1;
            }
        }
        return this.f23859c;
    }

    public la1 p(@NonNull ByteBuffer byteBuffer) {
        o();
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f23858b = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.f23858b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }
}
