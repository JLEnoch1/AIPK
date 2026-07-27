package com.netease.yunxin.artemis.ArtemisTask;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.netease.yunxin.artemis.Artemis.b;
import com.netease.yunxin.artemis.Network.a;
import com.netease.yunxin.artemis.Network.c;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public class YXArtemisFile extends b {
    private static final String TAG = "YXArtemisFile";
    private final int MAX_FILE_SIZE;
    private final int MIN_FILE_SIZE;
    private String bucket;
    private int fileSize;
    a handlePullTask;
    private String objectName;
    private long startMill;
    private StorageType storageType;
    private String token;
    private String tokenExpireTime;
    private String url;

    /* JADX INFO: renamed from: com.netease.yunxin.artemis.ArtemisTask.YXArtemisFile$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$netease$yunxin$artemis$ArtemisTask$YXArtemisFile$StorageType;

        static {
            int[] iArr = new int[StorageType.values().length];
            $SwitchMap$com$netease$yunxin$artemis$ArtemisTask$YXArtemisFile$StorageType = iArr;
            try {
                iArr[StorageType.NOS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$netease$yunxin$artemis$ArtemisTask$YXArtemisFile$StorageType[StorageType.AWS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$netease$yunxin$artemis$ArtemisTask$YXArtemisFile$StorageType[StorageType.OSS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    enum StorageType {
        NOS,
        AWS,
        OSS;

        /* JADX INFO: Access modifiers changed from: private */
        public String getStorageTypeString() {
            int i = AnonymousClass2.$SwitchMap$com$netease$yunxin$artemis$ArtemisTask$YXArtemisFile$StorageType[ordinal()];
            return i != 1 ? i != 2 ? i != 3 ? "" : "oss" : "aws" : "nos";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public YXArtemisFile(java.lang.String r15, java.lang.String r16, java.lang.String r17, int r18, org.json.JSONObject r19, java.lang.String r20, java.lang.String r21, int r22, java.lang.String r23, android.content.Context r24, java.lang.String r25, com.netease.yunxin.artemis.Artemis.YXArtemisRunTaskCallback r26) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.yunxin.artemis.ArtemisTask.YXArtemisFile.<init>(java.lang.String, java.lang.String, java.lang.String, int, org.json.JSONObject, java.lang.String, java.lang.String, int, java.lang.String, android.content.Context, java.lang.String, com.netease.yunxin.artemis.Artemis.YXArtemisRunTaskCallback):void");
    }

    private void doNosUpload() {
        try {
            if (TextUtils.isEmpty(this.url) || TextUtils.isEmpty(this.bucket) || TextUtils.isEmpty(this.objectName) || TextUtils.isEmpty(this.token) || TextUtils.isEmpty(this.tokenExpireTime) || this.fileSize <= 0 || System.currentTimeMillis() > Long.parseLong(this.tokenExpireTime)) {
                return;
            }
            byte[] bArr = new byte[this.fileSize];
            new Random().nextBytes(bArr);
            c cVar = new c(bArr);
            String str = String.format("%s/%s/%s?offset=%s&complete=%s&context=%s&version=1.0", this.url, this.bucket, this.objectName, 0, Boolean.TRUE, null);
            HashMap<String, String> map = new HashMap<>();
            map.put("x-nos-token", this.token);
            map.put("Content-Type", "application/octet-stream");
            map.put("Content-MD5", com.netease.yunxin.artemis.a.b.a(bArr));
            map.put("Content-Length", String.valueOf(this.fileSize));
            map.toString();
            Arrays.toString(bArr);
            com.netease.yunxin.artemis.Network.b.a().b(str, cVar, this.handlePullTask, map);
        } catch (Throwable unused) {
        }
    }

    @Override // com.netease.yunxin.artemis.Artemis.b
    public void aggregateResult() {
    }

    @Override // com.netease.yunxin.artemis.Artemis.b
    public void finishTask() {
    }

    @Override // com.netease.yunxin.artemis.Artemis.b
    public void taskRun() {
        this.startMill = System.currentTimeMillis();
        if (AnonymousClass2.$SwitchMap$com$netease$yunxin$artemis$ArtemisTask$YXArtemisFile$StorageType[this.storageType.ordinal()] != 1) {
            return;
        }
        doNosUpload();
    }
}
