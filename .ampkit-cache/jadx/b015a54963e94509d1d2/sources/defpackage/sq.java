package defpackage;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.UnrecognizedInputFormatException;
import com.google.android.exoplayer2.source.r;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class sq implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ts0 f26286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private ns0 f26287b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private os0 f26288c;

    public sq(ts0 ts0Var) {
        this.f26286a = ts0Var;
    }

    @Override // com.google.android.exoplayer2.source.r
    public void a(long j, long j2) {
        ((ns0) mf.e(this.f26287b)).a(j, j2);
    }

    @Override // com.google.android.exoplayer2.source.r
    public void b() {
        ns0 ns0Var = this.f26287b;
        if (ns0Var instanceof gc2) {
            ((gc2) ns0Var).j();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0067  */
    @Override // com.google.android.exoplayer2.source.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(t70 t70Var, Uri uri, Map<String, List<String>> map, long j, long j2, ps0 ps0Var) throws IOException {
        te0 te0Var = new te0(t70Var, j, j2);
        this.f26288c = te0Var;
        if (this.f26287b != null) {
            return;
        }
        ns0[] ns0VarArrA = this.f26286a.a(uri, map);
        if (ns0VarArrA.length == 1) {
            this.f26287b = ns0VarArrA[0];
        } else {
            int length = ns0VarArrA.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                ns0 ns0Var = ns0VarArrA[i];
                try {
                } catch (EOFException unused) {
                    if (this.f26287b != null || te0Var.getPosition() == j) {
                    }
                } catch (Throwable th) {
                    mf.g(this.f26287b != null || te0Var.getPosition() == j);
                    te0Var.e();
                    throw th;
                }
                if (ns0Var.e(te0Var)) {
                    this.f26287b = ns0Var;
                    mf.g(true);
                    te0Var.e();
                    break;
                } else {
                    boolean z = this.f26287b != null || te0Var.getPosition() == j;
                    mf.g(z);
                    te0Var.e();
                    i++;
                }
                mf.g(z);
                te0Var.e();
                i++;
            }
            if (this.f26287b == null) {
                throw new UnrecognizedInputFormatException("None of the available extractors (" + p54.M(ns0VarArrA) + ") could read the stream.", (Uri) mf.e(uri));
            }
        }
        this.f26287b.c(ps0Var);
    }

    @Override // com.google.android.exoplayer2.source.r
    public long d() {
        os0 os0Var = this.f26288c;
        if (os0Var != null) {
            return os0Var.getPosition();
        }
        return -1L;
    }

    @Override // com.google.android.exoplayer2.source.r
    public int e(my2 my2Var) throws IOException {
        return ((ns0) mf.e(this.f26287b)).d((os0) mf.e(this.f26288c), my2Var);
    }

    @Override // com.google.android.exoplayer2.source.r
    public void release() {
        ns0 ns0Var = this.f26287b;
        if (ns0Var != null) {
            ns0Var.release();
            this.f26287b = null;
        }
        this.f26288c = null;
    }
}
