package q2;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.util.s0;
import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import q2.l;

/* JADX INFO: loaded from: classes.dex */
public final class z extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private RandomAccessFile f13123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Uri f13124f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f13125g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f13126h;

    public static final class a implements l.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private i0 f13127a;

        @Override // q2.l.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public z a() {
            z zVar = new z();
            i0 i0Var = this.f13127a;
            if (i0Var != null) {
                zVar.i(i0Var);
            }
            return zVar;
        }
    }

    public static class b extends IOException {
        public b(IOException iOException) {
            super(iOException);
        }

        public b(String str, IOException iOException) {
            super(str, iOException);
        }
    }

    public z() {
        super(false);
    }

    private static RandomAccessFile u(Uri uri) throws b {
        try {
            return new RandomAccessFile((String) com.google.android.exoplayer2.util.a.e(uri.getPath()), "r");
        } catch (FileNotFoundException e6) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new b(e6);
            }
            throw new b(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e6);
        }
    }

    @Override // q2.l
    public long b(o oVar) throws b {
        try {
            Uri uri = oVar.f13022a;
            this.f13124f = uri;
            s(oVar);
            RandomAccessFile randomAccessFileU = u(uri);
            this.f13123e = randomAccessFileU;
            randomAccessFileU.seek(oVar.f13028g);
            long length = oVar.f13029h;
            if (length == -1) {
                length = this.f13123e.length() - oVar.f13028g;
            }
            this.f13125g = length;
            if (length < 0) {
                throw new EOFException();
            }
            this.f13126h = true;
            t(oVar);
            return this.f13125g;
        } catch (IOException e6) {
            throw new b(e6);
        }
    }

    @Override // q2.l
    public void close() {
        this.f13124f = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.f13123e;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } catch (IOException e6) {
                throw new b(e6);
            }
        } finally {
            this.f13123e = null;
            if (this.f13126h) {
                this.f13126h = false;
                r();
            }
        }
    }

    @Override // q2.l
    public Uri k() {
        return this.f13124f;
    }

    @Override // q2.h
    public int read(byte[] bArr, int i6, int i7) throws b {
        if (i7 == 0) {
            return 0;
        }
        if (this.f13125g == 0) {
            return -1;
        }
        try {
            int i8 = ((RandomAccessFile) s0.j(this.f13123e)).read(bArr, i6, (int) Math.min(this.f13125g, i7));
            if (i8 > 0) {
                this.f13125g -= (long) i8;
                q(i8);
            }
            return i8;
        } catch (IOException e6) {
            throw new b(e6);
        }
    }
}
