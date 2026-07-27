package com.bytedance.sdk.component.m.cw.j.j;

import com.bytedance.sdk.component.m.cw.j.j.j;
import com.bytedance.sdk.component.utils.vl;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public class xt implements com.bytedance.sdk.component.m.cw {
    private long j;
    private j xt;

    public xt(File file, long j, ExecutorService executorService) {
        this.j = j;
        try {
            this.xt = j.j(file, 20210302, 1, j, executorService);
        } catch (IOException e) {
            vl.xt("LruCountDiskCache", e.toString());
        }
    }

    @Override // com.bytedance.sdk.component.m.j
    /* JADX INFO: renamed from: cw, reason: merged with bridge method [inline-methods] */
    public boolean xt(String str) {
        try {
            try {
                j.cw cwVarJ = this.xt.j(str);
                boolean z = cwVarJ != null;
                com.bytedance.sdk.component.m.cw.cw.xt.j(cwVarJ);
                return z;
            } catch (IOException e) {
                vl.xt("LruCountDiskCache", e.getMessage());
                com.bytedance.sdk.component.m.cw.cw.xt.j(null);
                return false;
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.m.cw.cw.xt.j(null);
            throw th;
        }
    }

    @Override // com.bytedance.sdk.component.m.j
    /* JADX INFO: renamed from: xt, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public byte[] j(String str) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        InputStream inputStreamJ;
        j jVar = this.xt;
        InputStream inputStream = null;
        if (jVar == null || str == null) {
            return null;
        }
        try {
            j.cw cwVarJ = jVar.j(str);
            if (cwVarJ == null) {
                com.bytedance.sdk.component.m.cw.cw.xt.j(null);
                com.bytedance.sdk.component.m.cw.cw.xt.j(null);
                return null;
            }
            inputStreamJ = cwVarJ.j(0);
            if (inputStreamJ != null) {
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        try {
                            byte[] bArr = new byte[1024];
                            while (true) {
                                int i = inputStreamJ.read(bArr);
                                if (i == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr, 0, i);
                            }
                        } catch (IOException e) {
                            e = e;
                            vl.xt("LruCountDiskCache", e.toString());
                            com.bytedance.sdk.component.m.cw.cw.xt.j(inputStreamJ);
                            com.bytedance.sdk.component.m.cw.cw.xt.j(byteArrayOutputStream);
                            return null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        inputStream = inputStreamJ;
                        com.bytedance.sdk.component.m.cw.cw.xt.j(inputStream);
                        com.bytedance.sdk.component.m.cw.cw.xt.j(byteArrayOutputStream);
                        throw th;
                    }
                } catch (IOException e2) {
                    e = e2;
                    byteArrayOutputStream = null;
                    vl.xt("LruCountDiskCache", e.toString());
                    com.bytedance.sdk.component.m.cw.cw.xt.j(inputStreamJ);
                    com.bytedance.sdk.component.m.cw.cw.xt.j(byteArrayOutputStream);
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayOutputStream = null;
                    inputStream = inputStreamJ;
                    com.bytedance.sdk.component.m.cw.cw.xt.j(inputStream);
                    com.bytedance.sdk.component.m.cw.cw.xt.j(byteArrayOutputStream);
                    throw th;
                }
            } else {
                byteArrayOutputStream = null;
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            com.bytedance.sdk.component.m.cw.cw.xt.j(inputStreamJ);
            com.bytedance.sdk.component.m.cw.cw.xt.j(byteArrayOutputStream);
            return byteArray;
        } catch (IOException e3) {
            e = e3;
            inputStreamJ = null;
            byteArrayOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
            com.bytedance.sdk.component.m.cw.cw.xt.j(inputStream);
            com.bytedance.sdk.component.m.cw.cw.xt.j(byteArrayOutputStream);
            throw th;
        }
        vl.xt("LruCountDiskCache", e.toString());
        com.bytedance.sdk.component.m.cw.cw.xt.j(inputStreamJ);
        com.bytedance.sdk.component.m.cw.cw.xt.j(byteArrayOutputStream);
        return null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.sdk.component.m.cw
    public InputStream j(String str) {
        j jVar = this.xt;
        if (jVar == null) {
            return null;
        }
        try {
            j.cw cwVarJ = jVar.j(str);
            if (cwVarJ != null) {
                return cwVarJ.j(0);
            }
        } catch (IOException e) {
            vl.xt("LruCountDiskCache", e.getMessage());
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.m.j
    public boolean j(String str, byte[] bArr) throws Throwable {
        Closeable closeable;
        j.C0289j c0289jXt;
        j jVar = this.xt;
        if (jVar == null || bArr == null || str == null) {
            return false;
        }
        j.C0289j c0289j = null;
        Closeable closeable2 = null;
        try {
            try {
                c0289jXt = jVar.xt(str);
            } catch (Throwable th) {
                th = th;
                com.bytedance.sdk.component.m.cw.cw.xt.j(closeable2);
                throw th;
            }
        } catch (IOException e) {
            e = e;
            closeable = null;
        }
        try {
            if (c0289jXt == null) {
                vl.xt("LruCountDiskCache", "save " + str + " failed for edit null");
                com.bytedance.sdk.component.m.cw.cw.xt.j(null);
                return false;
            }
            OutputStream outputStreamJ = c0289jXt.j(0);
            if (outputStreamJ == j.cw) {
                vl.xt("LruCountDiskCache", "save " + str + " failed for null OutputStream");
                com.bytedance.sdk.component.m.cw.cw.xt.j(outputStreamJ);
                return false;
            }
            outputStreamJ.write(bArr);
            c0289jXt.j();
            this.xt.j();
            com.bytedance.sdk.component.m.cw.cw.xt.j(outputStreamJ);
            return true;
        } catch (IOException e2) {
            e = e2;
            closeable = null;
            c0289j = c0289jXt;
            try {
                vl.xt("LruCountDiskCache", e.toString());
                if (c0289j != null) {
                    try {
                        c0289j.xt();
                    } catch (IOException unused) {
                    }
                }
                com.bytedance.sdk.component.m.cw.cw.xt.j(closeable);
                return false;
            } catch (Throwable th2) {
                th = th2;
                closeable2 = closeable;
                com.bytedance.sdk.component.m.cw.cw.xt.j(closeable2);
                throw th;
            }
        }
    }

    @Override // com.bytedance.sdk.component.m.j
    public void j(double d) {
        this.xt.j((long) (this.j * d));
    }
}
