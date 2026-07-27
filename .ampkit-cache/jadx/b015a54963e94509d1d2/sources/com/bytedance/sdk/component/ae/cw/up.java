package com.bytedance.sdk.component.ae.cw;

import com.bytedance.sdk.component.utils.vl;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class up implements com.bytedance.sdk.component.ae.j, com.bytedance.sdk.component.ae.xt {
    private static boolean cw = false;
    private static Method j;
    private static Method xt;
    private final com.bytedance.sdk.component.r.j.j r;
    private final boolean up;

    static {
        try {
            Class<?> cls = Class.forName("com.android.internal.util.XmlUtils");
            j = cls.getDeclaredMethod("readMapXml", InputStream.class);
            xt = cls.getDeclaredMethod("writeMapXml", Map.class, OutputStream.class);
            j.setAccessible(true);
            xt.setAccessible(true);
            cw = true;
        } catch (Exception unused) {
            cw = false;
        }
    }

    public up(com.bytedance.sdk.component.r.j.j jVar) {
        this.r = jVar;
        this.up = false;
    }

    public static boolean j() {
        return cw;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.bytedance.sdk.component.ae.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Map<String, Object> j(File file) throws Throwable {
        Exception e;
        BufferedInputStream bufferedInputStream;
        if (cw && file.exists()) {
            BufferedInputStream bufferedInputStream2 = null;
            if (!file.canRead()) {
                vl.xt("PropReaderWriter", "can't read file ".concat(String.valueOf(file)));
                return null;
            }
            try {
                bufferedInputStream = new BufferedInputStream(new FileInputStream(file), 49152);
                try {
                    try {
                        Map<String, Object> mapJ = new com.bytedance.sdk.component.ae.j.xt().j((Map) j.invoke(null, bufferedInputStream), this.r, this.up);
                        try {
                            bufferedInputStream.close();
                        } catch (IOException unused) {
                        }
                        return mapJ;
                    } catch (Exception e2) {
                        e = e2;
                        vl.xt("XmlReader", "read file exception: ".concat(String.valueOf(file)), e);
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        return Collections.emptyMap();
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedInputStream2 = bufferedInputStream;
                    if (bufferedInputStream2 != null) {
                        try {
                            bufferedInputStream2.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
                bufferedInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                if (bufferedInputStream2 != null) {
                }
                throw th;
            }
        }
        return Collections.emptyMap();
    }

    public up(com.bytedance.sdk.component.r.j.j jVar, boolean z) {
        this.r = jVar;
        this.up = z;
    }

    @Override // com.bytedance.sdk.component.ae.xt
    public void j(Map<String, Object> map, File file) throws Throwable {
        FileOutputStream fileOutputStream;
        if (!cw || file == null) {
            return;
        }
        if (map == null) {
            map = new HashMap<>();
        }
        if (file.exists()) {
            file.delete();
        } else {
            file.getParentFile().mkdirs();
        }
        file.createNewFile();
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            xt.invoke(null, new com.bytedance.sdk.component.ae.j.xt().j(map, this.r, this.up), fileOutputStream);
            try {
                fileOutputStream.close();
            } catch (IOException unused) {
            }
        } catch (Exception e2) {
            e = e2;
            fileOutputStream2 = fileOutputStream;
            vl.xt("XmlReader", "write: to file exception: ".concat(String.valueOf(file)), e);
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException unused2) {
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException unused3) {
                }
            }
            throw th;
        }
    }
}
