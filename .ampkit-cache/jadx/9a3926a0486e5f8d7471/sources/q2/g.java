package q2;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import com.google.android.exoplayer2.util.s0;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes.dex */
public final class g extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ContentResolver f12988e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Uri f12989f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private AssetFileDescriptor f12990g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private FileInputStream f12991h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f12992i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f12993j;

    public static class a extends IOException {
        public a(IOException iOException) {
            super(iOException);
        }
    }

    public g(Context context) {
        super(false);
        this.f12988e = context.getContentResolver();
    }

    @Override // q2.l
    public long b(o oVar) throws a {
        try {
            Uri uri = oVar.f13022a;
            this.f12989f = uri;
            s(oVar);
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = this.f12988e.openAssetFileDescriptor(uri, "r");
            this.f12990g = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                String strValueOf = String.valueOf(uri);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 36);
                sb.append("Could not open file descriptor for: ");
                sb.append(strValueOf);
                throw new FileNotFoundException(sb.toString());
            }
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
            this.f12991h = fileInputStream;
            long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
            long jSkip = fileInputStream.skip(oVar.f13028g + startOffset) - startOffset;
            if (jSkip != oVar.f13028g) {
                throw new EOFException();
            }
            long j6 = oVar.f13029h;
            if (j6 != -1) {
                this.f12992i = j6;
            } else {
                long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    long size = channel.size();
                    if (size == 0) {
                        this.f12992i = -1L;
                    } else {
                        long jPosition = size - channel.position();
                        this.f12992i = jPosition;
                        if (jPosition < 0) {
                            throw new EOFException();
                        }
                    }
                } else {
                    long j7 = length - jSkip;
                    this.f12992i = j7;
                    if (j7 < 0) {
                        throw new EOFException();
                    }
                }
            }
            this.f12993j = true;
            t(oVar);
            return this.f12992i;
        } catch (IOException e6) {
            throw new a(e6);
        }
    }

    @Override // q2.l
    public void close() {
        this.f12989f = null;
        try {
            try {
                FileInputStream fileInputStream = this.f12991h;
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                this.f12991h = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f12990g;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } finally {
                        this.f12990g = null;
                        if (this.f12993j) {
                            this.f12993j = false;
                            r();
                        }
                    }
                } catch (IOException e6) {
                    throw new a(e6);
                }
            } catch (IOException e7) {
                throw new a(e7);
            }
        } catch (Throwable th) {
            this.f12991h = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f12990g;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f12990g = null;
                    if (this.f12993j) {
                        this.f12993j = false;
                        r();
                    }
                    throw th;
                } catch (IOException e8) {
                    throw new a(e8);
                }
            } finally {
                this.f12990g = null;
                if (this.f12993j) {
                    this.f12993j = false;
                    r();
                }
            }
        }
    }

    @Override // q2.l
    public Uri k() {
        return this.f12989f;
    }

    @Override // q2.h
    public int read(byte[] bArr, int i6, int i7) throws a {
        if (i7 == 0) {
            return 0;
        }
        long j6 = this.f12992i;
        if (j6 == 0) {
            return -1;
        }
        if (j6 != -1) {
            try {
                i7 = (int) Math.min(j6, i7);
            } catch (IOException e6) {
                throw new a(e6);
            }
        }
        int i8 = ((FileInputStream) s0.j(this.f12991h)).read(bArr, i6, i7);
        if (i8 == -1) {
            if (this.f12992i == -1) {
                return -1;
            }
            throw new a(new EOFException());
        }
        long j7 = this.f12992i;
        if (j7 != -1) {
            this.f12992i = j7 - ((long) i8);
        }
        q(i8);
        return i8;
    }
}
