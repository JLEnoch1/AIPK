package com.google.android.exoplayer2.upstream;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.util.s0;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import okhttp3.HttpUrl;
import q2.f;
import q2.o;

/* JADX INFO: loaded from: classes.dex */
public final class RawResourceDataSource extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Resources f4705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f4706f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Uri f4707g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AssetFileDescriptor f4708h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private InputStream f4709i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f4710j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f4711k;

    public static class a extends IOException {
        public a(IOException iOException) {
            super(iOException);
        }

        public a(String str) {
            super(str);
        }
    }

    public RawResourceDataSource(Context context) {
        super(false);
        this.f4705e = context.getResources();
        this.f4706f = context.getPackageName();
    }

    public static Uri buildRawResourceUri(int i6) {
        StringBuilder sb = new StringBuilder(26);
        sb.append("rawresource:///");
        sb.append(i6);
        return Uri.parse(sb.toString());
    }

    @Override // q2.l
    public long b(o oVar) throws a {
        int identifier;
        Uri uri = oVar.f13022a;
        this.f4707g = uri;
        if (TextUtils.equals("rawresource", uri.getScheme()) || (TextUtils.equals("android.resource", uri.getScheme()) && uri.getPathSegments().size() == 1 && ((String) com.google.android.exoplayer2.util.a.e(uri.getLastPathSegment())).matches("\\d+"))) {
            try {
                identifier = Integer.parseInt((String) com.google.android.exoplayer2.util.a.e(uri.getLastPathSegment()));
            } catch (NumberFormatException unused) {
                throw new a("Resource identifier must be an integer.");
            }
        } else {
            if (!TextUtils.equals("android.resource", uri.getScheme())) {
                throw new a("URI must either use scheme rawresource or android.resource");
            }
            String strSubstring = (String) com.google.android.exoplayer2.util.a.e(uri.getPath());
            if (strSubstring.startsWith("/")) {
                strSubstring = strSubstring.substring(1);
            }
            String host = uri.getHost();
            String strValueOf = String.valueOf(TextUtils.isEmpty(host) ? HttpUrl.FRAGMENT_ENCODE_SET : String.valueOf(host).concat(":"));
            String strValueOf2 = String.valueOf(strSubstring);
            identifier = this.f4705e.getIdentifier(strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf), "raw", this.f4706f);
            if (identifier == 0) {
                throw new a("Resource not found.");
            }
        }
        s(oVar);
        AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = this.f4705e.openRawResourceFd(identifier);
        this.f4708h = assetFileDescriptorOpenRawResourceFd;
        if (assetFileDescriptorOpenRawResourceFd == null) {
            String strValueOf3 = String.valueOf(uri);
            StringBuilder sb = new StringBuilder(strValueOf3.length() + 24);
            sb.append("Resource is compressed: ");
            sb.append(strValueOf3);
            throw new a(sb.toString());
        }
        FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenRawResourceFd.getFileDescriptor());
        this.f4709i = fileInputStream;
        try {
            fileInputStream.skip(assetFileDescriptorOpenRawResourceFd.getStartOffset());
            if (fileInputStream.skip(oVar.f13028g) < oVar.f13028g) {
                throw new EOFException();
            }
            long j6 = oVar.f13029h;
            if (j6 != -1) {
                this.f4710j = j6;
            } else {
                long length = assetFileDescriptorOpenRawResourceFd.getLength();
                this.f4710j = length != -1 ? length - oVar.f13028g : -1L;
            }
            this.f4711k = true;
            t(oVar);
            return this.f4710j;
        } catch (IOException e6) {
            throw new a(e6);
        }
    }

    @Override // q2.l
    public void close() {
        this.f4707g = null;
        try {
            try {
                InputStream inputStream = this.f4709i;
                if (inputStream != null) {
                    inputStream.close();
                }
                this.f4709i = null;
                try {
                    try {
                        AssetFileDescriptor assetFileDescriptor = this.f4708h;
                        if (assetFileDescriptor != null) {
                            assetFileDescriptor.close();
                        }
                    } finally {
                        this.f4708h = null;
                        if (this.f4711k) {
                            this.f4711k = false;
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
            this.f4709i = null;
            try {
                try {
                    AssetFileDescriptor assetFileDescriptor2 = this.f4708h;
                    if (assetFileDescriptor2 != null) {
                        assetFileDescriptor2.close();
                    }
                    this.f4708h = null;
                    if (this.f4711k) {
                        this.f4711k = false;
                        r();
                    }
                    throw th;
                } catch (IOException e8) {
                    throw new a(e8);
                }
            } finally {
                this.f4708h = null;
                if (this.f4711k) {
                    this.f4711k = false;
                    r();
                }
            }
        }
    }

    @Override // q2.l
    public Uri k() {
        return this.f4707g;
    }

    @Override // q2.h
    public int read(byte[] bArr, int i6, int i7) throws a {
        if (i7 == 0) {
            return 0;
        }
        long j6 = this.f4710j;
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
        int i8 = ((InputStream) s0.j(this.f4709i)).read(bArr, i6, i7);
        if (i8 == -1) {
            if (this.f4710j == -1) {
                return -1;
            }
            throw new a(new EOFException());
        }
        long j7 = this.f4710j;
        if (j7 != -1) {
            this.f4710j = j7 - ((long) i8);
        }
        q(i8);
        return i8;
    }
}
