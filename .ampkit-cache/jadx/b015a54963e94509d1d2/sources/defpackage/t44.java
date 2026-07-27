package defpackage;

import android.media.MediaPlayer;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class t44 implements hn3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f26384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f26385b;

    public t44(String str, boolean z) {
        pn1.f(str, "url");
        this.f26384a = str;
        this.f26385b = z;
    }

    private final byte[] c(URL url) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        InputStream inputStreamOpenStream = url.openStream();
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                Integer numValueOf = Integer.valueOf(inputStreamOpenStream.read(bArr));
                if (!(numValueOf.intValue() > 0)) {
                    numValueOf = null;
                }
                if (numValueOf == null) {
                    k34 k34Var = k34.f23233a;
                    wx.a(inputStreamOpenStream, null);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    pn1.e(byteArray, "outputStream.toByteArray()");
                    return byteArray;
                }
                byteArrayOutputStream.write(bArr, 0, numValueOf.intValue());
            }
        } finally {
        }
    }

    private final File e() throws IOException {
        URL url = URI.create(this.f26384a).toURL();
        pn1.e(url, "create(url).toURL()");
        byte[] bArrC = c(url);
        File fileCreateTempFile = File.createTempFile(RemoteMessageConst.Notification.SOUND, "");
        FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
        try {
            fileOutputStream.write(bArrC);
            fileCreateTempFile.deleteOnExit();
            k34 k34Var = k34.f23233a;
            wx.a(fileOutputStream, null);
            pn1.e(fileCreateTempFile, "tempFile");
            return fileCreateTempFile;
        } finally {
        }
    }

    @Override // defpackage.hn3
    public void a(MediaPlayer mediaPlayer) throws IOException {
        pn1.f(mediaPlayer, "mediaPlayer");
        mediaPlayer.setDataSource(this.f26384a);
    }

    @Override // defpackage.hn3
    public void b(fn3 fn3Var) {
        pn1.f(fn3Var, "soundPoolPlayer");
        fn3Var.n(this);
    }

    public final String d() {
        return this.f26385b ? StringsKt__StringsKt.c0(this.f26384a, "file://") : e().getAbsolutePath();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t44)) {
            return false;
        }
        t44 t44Var = (t44) obj;
        return pn1.a(this.f26384a, t44Var.f26384a) && this.f26385b == t44Var.f26385b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    public int hashCode() {
        int iHashCode = this.f26384a.hashCode() * 31;
        boolean z = this.f26385b;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode + r1;
    }

    public String toString() {
        return "UrlSource(url=" + this.f26384a + ", isLocal=" + this.f26385b + ')';
    }
}
