package com.bykv.vk.component.ttvideo.mediakit.net;

import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLLog;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public class AVMDLDNSParserBridge implements AVMDLDNSParserListener {
    private static final String TAG = "AVMDLDNSParserBridge";
    private static boolean v2Usable = true;
    public String host;
    String ipList = null;
    boolean isFinish = false;
    private Lock lock = new ReentrantLock();
    private long handle = 0;

    private static native void _notifyParserResult(long j, String str, String str2, long j2, String str3);

    private static native void _notifyParserResultV2(long j, String str, String str2, long j2, String str3, int i);

    private int parserResult(long j, String str, int i) {
        boolean z;
        int i2;
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        this.lock.lock();
        this.handle = j;
        AVMDLDNSParserBridge aVMDLDNSParserBridge = null;
        try {
            try {
                this.host = str;
                AVMDLDNSInfo aVMDLDNSInfo = IPCache.getInstance().get(str);
                if (aVMDLDNSInfo != null) {
                    this.ipList = aVMDLDNSInfo.mIpList;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String.format("get result from cache expiredT:%d curT:%d ", Long.valueOf(aVMDLDNSInfo.mExpiredTime), Long.valueOf(jCurrentTimeMillis));
                    if (aVMDLDNSInfo.mExpiredTime <= jCurrentTimeMillis) {
                        String.format("cache has expired need try call but not need listener", new Object[0]);
                        z = true;
                    } else {
                        z = false;
                    }
                    try {
                        long j2 = this.handle;
                        if (j2 != 0) {
                            if (i == 1) {
                                v2Usable = false;
                                _notifyParserResult(j2, str, this.ipList, aVMDLDNSInfo.mExpiredTime, null);
                            } else {
                                v2Usable = true;
                                _notifyParserResultV2(j2, str, this.ipList, aVMDLDNSInfo.mExpiredTime, null, aVMDLDNSInfo.mType);
                            }
                        }
                        i2 = 1;
                    } catch (UnsatisfiedLinkError e) {
                        e = e;
                        AVMDLLog.e(TAG, e.toString());
                        if (v2Usable) {
                            v2Usable = false;
                        }
                        this.lock.unlock();
                        i2 = 0;
                    }
                } else {
                    i2 = 0;
                    aVMDLDNSParserBridge = this;
                    z = true;
                }
            } catch (UnsatisfiedLinkError e2) {
                e = e2;
                z = true;
            }
            if (z) {
                String.format("call add host to parser listener:%s", aVMDLDNSParserBridge);
                AVMDLDNSParser.getInstance().addHost(str, aVMDLDNSParserBridge);
            }
            String.format("****call start end, listener:%s", aVMDLDNSParserBridge);
            return i2;
        } finally {
            this.lock.unlock();
        }
    }

    public String getBackUp(String str) {
        AVMDLDNSInfo backUpIp;
        if (AVMDLDNSParser.getIntValue(5) != 1 || (backUpIp = IPCache.getInstance().getBackUpIp(str)) == null) {
            return null;
        }
        return backUpIp.mIpList;
    }

    public String getResult() {
        this.lock.lock();
        try {
            return this.ipList;
        } finally {
            this.lock.unlock();
        }
    }

    boolean isFinish() {
        return this.isFinish;
    }

    @Override // com.bykv.vk.component.ttvideo.mediakit.net.AVMDLDNSParserListener
    public void onCompletion(int i, String str, String str2, long j, String str3, int i2) {
        if (!this.isFinish && v2Usable) {
            parserResult(i, str, str2, j, str3, i2, 2);
        }
        if (this.isFinish) {
            return;
        }
        parserResult(i, str, str2, j, str3, i2, 1);
    }

    public void release() {
        String.format("----start release:%s", this);
        this.lock.lock();
        try {
            this.handle = 0L;
            this.lock.unlock();
            String.format("remove host:%s", this.host);
            AVMDLDNSParser.getInstance().removeHost(this.host, this);
            String.format("****end call release:%s", this);
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    public int start(long j, String str) {
        int i = v2Usable ? parserResult(j, str, 2) : 0;
        return i <= 0 ? parserResult(j, str, 1) : i;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void parserResult(int r17, java.lang.String r18, java.lang.String r19, long r20, java.lang.String r22, int r23, int r24) {
        /*
            r16 = this;
            r1 = r16
            java.util.concurrent.locks.Lock r0 = r1.lock
            r0.lock()
            r0 = 0
            boolean r2 = r1.isFinish     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 != 0) goto L8d
            java.util.Locale r2 = java.util.Locale.ENGLISH     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            java.lang.String r6 = "receive completion code:%d result:%s type:%d"
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            java.lang.Integer r7 = java.lang.Integer.valueOf(r17)     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            r3[r0] = r7     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            boolean r7 = android.text.TextUtils.isEmpty(r19)     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            if (r7 == 0) goto L24
            java.lang.String r7 = "null"
            goto L26
        L24:
            r7 = r19
        L26:
            r3[r5] = r7     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            java.lang.Integer r7 = java.lang.Integer.valueOf(r23)     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            r3[r4] = r7     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            java.lang.String.format(r2, r6, r3)     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            boolean r3 = android.text.TextUtils.isEmpty(r19)     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            r6 = 0
            if (r3 == 0) goto L63
            r3 = 5
            int r3 = com.bykv.vk.component.ttvideo.mediakit.net.AVMDLDNSParser.getIntValue(r3)     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            if (r3 != r5) goto L63
            com.bykv.vk.component.ttvideo.mediakit.net.IPCache r3 = com.bykv.vk.component.ttvideo.mediakit.net.IPCache.getInstance()     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            r10 = r18
            com.bykv.vk.component.ttvideo.mediakit.net.AVMDLDNSInfo r3 = r3.getBackUpIp(r10)     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            if (r3 == 0) goto L65
            java.lang.String r8 = r3.mIpList     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            int r3 = r3.mType     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            java.lang.String r9 = "get backup ip, result:%s type:%d"
            java.lang.Object[] r11 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            r11[r0] = r8     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            java.lang.Integer r12 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            r11[r5] = r12     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            java.lang.String.format(r2, r9, r11)     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            r15 = r3
            r12 = r6
            r11 = r8
            goto L6b
        L63:
            r10 = r18
        L65:
            r11 = r19
            r12 = r20
            r15 = r23
        L6b:
            r1.ipList = r11     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            r1.isFinish = r5     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            long r8 = r1.handle     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            int r2 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r2 == 0) goto La4
            r2 = r24
            if (r2 != r4) goto L83
            com.bykv.vk.component.ttvideo.mediakit.net.AVMDLDNSParserBridge.v2Usable = r5     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            r10 = r18
            r14 = r22
            _notifyParserResultV2(r8, r10, r11, r12, r14, r15)     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            goto La4
        L83:
            com.bykv.vk.component.ttvideo.mediakit.net.AVMDLDNSParserBridge.v2Usable = r0     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            r10 = r18
            r14 = r22
            _notifyParserResult(r8, r10, r11, r12, r14)     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            goto La4
        L8d:
            java.util.Locale r2 = java.util.Locale.ENGLISH     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            java.lang.String r6 = "has finished not nedd cur completion code:%d result:%s expiredTime:%d"
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            java.lang.Integer r7 = java.lang.Integer.valueOf(r17)     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            r3[r0] = r7     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            r3[r5] = r19     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            java.lang.Long r5 = java.lang.Long.valueOf(r20)     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            r3[r4] = r5     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
            java.lang.String.format(r2, r6, r3)     // Catch: java.lang.Throwable -> Laa java.lang.UnsatisfiedLinkError -> Lac
        La4:
            java.util.concurrent.locks.Lock r0 = r1.lock
            r0.unlock()
            return
        Laa:
            r0 = move-exception
            goto Lb5
        Lac:
            boolean r2 = com.bykv.vk.component.ttvideo.mediakit.net.AVMDLDNSParserBridge.v2Usable     // Catch: java.lang.Throwable -> Laa
            if (r2 == 0) goto Lb2
            com.bykv.vk.component.ttvideo.mediakit.net.AVMDLDNSParserBridge.v2Usable = r0     // Catch: java.lang.Throwable -> Laa
        Lb2:
            r1.isFinish = r0     // Catch: java.lang.Throwable -> Laa
            goto La4
        Lb5:
            java.util.concurrent.locks.Lock r2 = r1.lock
            r2.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.component.ttvideo.mediakit.net.AVMDLDNSParserBridge.parserResult(int, java.lang.String, java.lang.String, long, java.lang.String, int, int):void");
    }
}
