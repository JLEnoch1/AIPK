package com.huawei.hms.availableupdate;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.bytedance.pangle.ZeusPluginEventCallback;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.update.provider.UpdateProvider;
import com.huawei.hms.utils.Checker;
import com.huawei.hms.utils.FileUtil;
import com.huawei.hms.utils.IOUtils;
import com.sina.weibo.sdk.common.Version;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
public class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f12175b = new k();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f12176c = new b();
    public g d;
    public File e;

    public class a extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f12177b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f12178c;
        public final /* synthetic */ int d;
        public final /* synthetic */ String e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(File file, int i, int i2, String str) {
            super(file, i);
            this.d = i2;
            this.e = str;
            this.f12177b = 0L;
            this.f12178c = e.this.f12176c.a();
        }

        public final void a(int i) {
            e.this.f12176c.a(e.this.b(), i, this.e);
            e.this.a(ZeusPluginEventCallback.EVENT_FINISH_LOAD, i, this.d);
        }

        @Override // com.huawei.hms.availableupdate.c, java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            super.write(bArr, i, i2);
            int i3 = this.f12178c + i2;
            this.f12178c = i3;
            if (i3 > 209715200) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (Math.abs(jCurrentTimeMillis - this.f12177b) > 1000) {
                this.f12177b = jCurrentTimeMillis;
                a(this.f12178c);
            }
            int i4 = this.f12178c;
            if (i4 == this.d) {
                a(i4);
            }
        }
    }

    public e(Context context) {
        this.f12174a = context.getApplicationContext();
    }

    public Context b() {
        return this.f12174a;
    }

    public final synchronized void a(g gVar) {
        this.d = gVar;
    }

    public final synchronized void a(int i, int i2, int i3) {
        g gVar = this.d;
        if (gVar != null) {
            gVar.a(i, i2, i3, this.e);
        }
    }

    @Override // com.huawei.hms.availableupdate.f
    public void a() {
        HMSLog.i("UpdateDownload", "Enter cancel.");
        a((g) null);
        this.f12175b.a();
    }

    @Override // com.huawei.hms.availableupdate.f
    public void a(g gVar, h hVar) {
        Checker.checkNonNull(gVar, "callback must not be null.");
        HMSLog.i("UpdateDownload", "Enter downloadPackage.");
        a(gVar);
        if (hVar != null && hVar.a()) {
            if (!"mounted".equals(Environment.getExternalStorageState())) {
                HMSLog.e("UpdateDownload", "In downloadPackage, Invalid external storage for downloading file.");
                a(2204, 0, 0);
                return;
            }
            String str = hVar.f12182b;
            if (TextUtils.isEmpty(str)) {
                HMSLog.e("UpdateDownload", "In DownloadHelper.downloadPackage, Download the package,  packageName is null: ");
                a(2201, 0, 0);
                return;
            }
            File localFile = UpdateProvider.getLocalFile(this.f12174a, str + ".apk");
            this.e = localFile;
            if (localFile == null) {
                HMSLog.e("UpdateDownload", "In downloadPackage, Failed to get local file for downloading.");
                a(2204, 0, 0);
                return;
            }
            File parentFile = localFile.getParentFile();
            if (parentFile == null || !(parentFile.mkdirs() || parentFile.isDirectory())) {
                HMSLog.e("UpdateDownload", "In downloadPackage, Failed to create directory for downloading file.");
                a(2201, 0, 0);
                return;
            } else if (parentFile.getUsableSpace() < hVar.d * 3) {
                HMSLog.e("UpdateDownload", "In downloadPackage, No space for downloading file.");
                a(2203, 0, 0);
                return;
            } else {
                try {
                    a(hVar);
                    return;
                } catch (j unused) {
                    HMSLog.w("UpdateDownload", "In downloadPackage, Canceled to download the update file.");
                    a(2101, 0, 0);
                    return;
                }
            }
        }
        HMSLog.e("UpdateDownload", "In downloadPackage, Invalid update info.");
        a(2201, 0, 0);
    }

    public void a(h hVar) throws j {
        String str;
        HMSLog.i("UpdateDownload", "Enter downloadPackage.");
        c cVarA = null;
        try {
            try {
                str = hVar.f12182b;
            } catch (IOException e) {
                HMSLog.e("UpdateDownload", "In DownloadHelper.downloadPackage, Failed to download." + e.getMessage());
                a(2201, 0, 0);
            }
            if (TextUtils.isEmpty(str)) {
                HMSLog.e("UpdateDownload", "In DownloadHelper.downloadPackage, Download the package,  packageName is null: ");
                a(2201, 0, 0);
                return;
            }
            this.f12176c.a(b(), str);
            if (this.f12176c.b(hVar.f12183c, hVar.d, hVar.e)) {
                if (this.f12176c.a() == this.f12176c.b()) {
                    if (FileUtil.verifyHash(hVar.e, this.e)) {
                        a(2000, 0, 0);
                        return;
                    } else {
                        this.f12176c.a(hVar.f12183c, hVar.d, hVar.e);
                        cVarA = a(this.e, hVar.d, str);
                    }
                } else {
                    cVarA = a(this.e, hVar.d, str);
                    cVarA.a(this.f12176c.a());
                }
            } else {
                this.f12176c.a(hVar.f12183c, hVar.d, hVar.e);
                cVarA = a(this.e, hVar.d, str);
            }
            int iA = this.f12175b.a(hVar.f12183c, cVarA, this.f12176c.a(), this.f12176c.b(), this.f12174a);
            if (iA != 200 && iA != 206) {
                HMSLog.e("UpdateDownload", "In DownloadHelper.downloadPackage, Download the package, HTTP code: " + iA);
                a(2201, 0, 0);
                return;
            }
            if (!FileUtil.verifyHash(hVar.e, this.e)) {
                a(Version.WBSDK_VERSION, 0, 0);
            } else {
                a(2000, 0, 0);
            }
        } finally {
            this.f12175b.close();
            IOUtils.closeQuietly((OutputStream) null);
        }
    }

    public final c a(File file, int i, String str) throws IOException {
        return new a(file, i, i, str);
    }
}
