package g4;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ZipOutputStream f10721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10722b;

    public i(String str) {
        this.f10722b = true;
        try {
            this.f10721a = new ZipOutputStream(new FileOutputStream(str));
        } catch (Exception unused) {
            this.f10721a = null;
            this.f10722b = false;
        }
    }

    private static void c(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[Segment.SHARE_MINIMUM];
        while (true) {
            int i6 = inputStream.read(bArr);
            if (i6 <= 0) {
                return;
            } else {
                outputStream.write(bArr, 0, i6);
            }
        }
    }

    public void a(String str, String str2) {
        if (this.f10722b) {
            try {
                FileInputStream fileInputStream = new FileInputStream(str2);
                this.f10721a.putNextEntry(new ZipEntry(str));
                c(fileInputStream, this.f10721a);
                fileInputStream.close();
            } catch (Exception unused) {
                this.f10722b = false;
            }
        }
    }

    public void b() {
        ZipOutputStream zipOutputStream = this.f10721a;
        if (zipOutputStream != null) {
            try {
                zipOutputStream.close();
            } catch (Exception unused) {
                this.f10722b = false;
            }
            this.f10721a = null;
        }
    }
}
