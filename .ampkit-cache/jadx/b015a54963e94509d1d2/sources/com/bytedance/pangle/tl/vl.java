package com.bytedance.pangle.tl;

import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import com.bytedance.pangle.util.FieldUtils;
import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
class vl implements qv {
    private static final long j = Os.sysconf(OsConstants._SC_PAGESIZE);
    private final long cw;
    private final long r;
    private final FileDescriptor xt;

    vl(FileDescriptor fileDescriptor, long j2, long j3) {
        this.xt = fileDescriptor;
        this.cw = j2;
        this.r = j3;
    }

    @Override // com.bytedance.pangle.tl.qv
    public long j() {
        return this.r;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0109 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0138 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0050 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.pangle.tl.qv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void j(oq oqVar, long j2, int i) throws Throwable {
        long j3;
        long jMmap;
        int iIntValue;
        ByteBuffer byteBuffer;
        long j4 = this.cw + j2;
        long j5 = j;
        long j6 = (j4 / j5) * j5;
        int i2 = (int) (j4 - j6);
        long j7 = i + i2;
        try {
            try {
                ByteBuffer byteBuffer2 = null;
                if (com.bytedance.pangle.util.g.qv()) {
                    try {
                        iIntValue = ((Integer) FieldUtils.readField(OsConstants.class.getField("MAP_POPULATE"), (Object) null)).intValue();
                    } catch (IllegalAccessException e) {
                        com.bytedance.sdk.openadsdk.api.m.j(e);
                        iIntValue = 0;
                    } catch (Exception e2) {
                        com.bytedance.sdk.openadsdk.api.m.j(e2);
                        iIntValue = 0;
                    }
                    jMmap = Os.mmap(0L, j7, OsConstants.PROT_READ, OsConstants.MAP_SHARED | iIntValue, this.xt, j6);
                    try {
                        try {
                            if (com.bytedance.pangle.util.g.jy()) {
                                try {
                                    Constructor<?> declaredConstructor = Class.forName("java.nio.DirectByteBuffer").getDeclaredConstructor(Long.TYPE, Integer.TYPE);
                                    if (declaredConstructor != null) {
                                        declaredConstructor.setAccessible(true);
                                        byteBuffer = (ByteBuffer) declaredConstructor.newInstance(Long.valueOf(((long) i2) + jMmap), Integer.valueOf(i));
                                        byteBuffer2 = byteBuffer;
                                    }
                                } catch (ClassNotFoundException e3) {
                                    com.bytedance.sdk.openadsdk.api.m.j(e3);
                                } catch (IllegalAccessException e4) {
                                    com.bytedance.sdk.openadsdk.api.m.j(e4);
                                } catch (InstantiationException e5) {
                                    com.bytedance.sdk.openadsdk.api.m.j(e5);
                                } catch (InvocationTargetException e6) {
                                    com.bytedance.sdk.openadsdk.api.m.j(e6);
                                } catch (Exception e7) {
                                    com.bytedance.sdk.openadsdk.api.m.j(e7);
                                }
                            } else {
                                try {
                                    Class<?> cls = Class.forName("java.nio.DirectByteBuffer");
                                    Class<?>[] clsArr = {Integer.TYPE, Long.TYPE, FileDescriptor.class, Runnable.class, Boolean.TYPE};
                                    Constructor<?> constructor = cls.getConstructor(clsArr);
                                    if (constructor == null) {
                                        constructor = cls.getDeclaredConstructor(clsArr);
                                    }
                                    if (constructor != null) {
                                        constructor.setAccessible(true);
                                        byteBuffer = (ByteBuffer) constructor.newInstance(Integer.valueOf(i), Long.valueOf(((long) i2) + jMmap), this.xt, null, Boolean.TRUE);
                                        byteBuffer2 = byteBuffer;
                                    }
                                } catch (ClassNotFoundException e8) {
                                    com.bytedance.sdk.openadsdk.api.m.j(e8);
                                } catch (IllegalAccessException e9) {
                                    com.bytedance.sdk.openadsdk.api.m.j(e9);
                                } catch (InstantiationException e10) {
                                    com.bytedance.sdk.openadsdk.api.m.j(e10);
                                } catch (InvocationTargetException e11) {
                                    com.bytedance.sdk.openadsdk.api.m.j(e11);
                                } catch (Exception e12) {
                                    com.bytedance.sdk.openadsdk.api.m.j(e12);
                                }
                            }
                            oqVar.j(byteBuffer2);
                            if (jMmap == 0) {
                                try {
                                    Os.munmap(jMmap, j7);
                                    return;
                                } catch (ErrnoException unused) {
                                    return;
                                }
                            }
                            return;
                        } catch (ErrnoException e13) {
                            e = e13;
                            throw new IOException("Failed to mmap " + j7 + " bytes", e);
                        }
                    } catch (Throwable th) {
                        th = th;
                        j3 = 0;
                        if (jMmap != j3) {
                        }
                        throw th;
                    }
                }
                iIntValue = 0;
                jMmap = Os.mmap(0L, j7, OsConstants.PROT_READ, OsConstants.MAP_SHARED | iIntValue, this.xt, j6);
                if (com.bytedance.pangle.util.g.jy()) {
                }
                oqVar.j(byteBuffer2);
                if (jMmap == 0) {
                }
            } catch (ErrnoException e14) {
                e = e14;
                jMmap = 0;
            }
            throw new IOException("Failed to mmap " + j7 + " bytes", e);
        } catch (Throwable th2) {
            th = th2;
            j3 = 0;
            jMmap = 0;
            if (jMmap != j3) {
                try {
                    Os.munmap(jMmap, j7);
                } catch (ErrnoException unused2) {
                }
            }
            throw th;
        }
    }
}
