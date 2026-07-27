package com.netease.yunxin.artemis.ArtemisTask;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.netease.yunxin.artemis.Artemis.YXArtemisRunTaskCallback;
import com.netease.yunxin.artemis.Artemis.b;
import com.netease.yunxin.artemis.Artemis.d;
import com.netease.yunxin.artemis.Network.a;
import com.netease.yunxin.artemis.Network.c;
import com.umeng.umcrash.custommapping.UAPMCustomMapping;
import defpackage.ln4;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import org.json.JSONObject;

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
    */
    public YXArtemisFile(String str, String str2, String str3, int i, JSONObject jSONObject, String str4, String str5, int i2, String str6, Context context, String str7, YXArtemisRunTaskCallback yXArtemisRunTaskCallback) {
        byte b2;
        super(str, str2, str3, i, jSONObject, str4, str5, i2, str6, str7, yXArtemisRunTaskCallback);
        this.MAX_FILE_SIZE = 104857600;
        this.MIN_FILE_SIZE = 1;
        this.handlePullTask = new a() { // from class: com.netease.yunxin.artemis.ArtemisTask.YXArtemisFile.1
            @Override // com.netease.yunxin.artemis.Network.a
            public /* synthetic */ void a(HttpURLConnection httpURLConnection) throws IOException {
                ln4.a(this, httpURLConnection);
            }

            @Override // com.netease.yunxin.artemis.Network.a
            public /* synthetic */ byte[] a(InputStream inputStream, long j) {
                return ln4.b(this, inputStream, j);
            }

            @Override // com.netease.yunxin.artemis.Network.a
            public void onException(Throwable th) {
            }

            @Override // com.netease.yunxin.artemis.Network.a
            public void onFailure(int i3, Map<String, List<String>> map, byte[] bArr) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("code", i3);
                    jSONObject2.put("objectName", YXArtemisFile.this.objectName);
                    jSONObject2.put("bucket", YXArtemisFile.this.bucket);
                    jSONObject2.put("type", YXArtemisFile.this.storageType.getStorageTypeString());
                    jSONObject2.put(HiAnalyticsConstant.BI_KEY_COST_TIME, jCurrentTimeMillis - YXArtemisFile.this.startMill);
                    jSONObject2.put("file_size", YXArtemisFile.this.fileSize);
                    jSONObject2.put("failed_msg", new String(bArr));
                } catch (Throwable unused) {
                }
                d.a().a(YXArtemisFile.this, "task_failed", jSONObject2.toString(), YXArtemisFile.this.mReportAddr);
            }

            @Override // com.netease.yunxin.artemis.Network.a
            public void onFinish() {
            }

            @Override // com.netease.yunxin.artemis.Network.a
            public void onProgressChanged(long j, long j2) {
            }

            @Override // com.netease.yunxin.artemis.Network.a
            public void onStart(HttpURLConnection httpURLConnection) {
            }

            @Override // com.netease.yunxin.artemis.Network.a
            public void onSuccess(int i3, URL url, Map<String, List<String>> map, byte[] bArr) {
                String str8;
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("code", i3);
                    jSONObject2.put("objectName", YXArtemisFile.this.objectName);
                    jSONObject2.put("bucket", YXArtemisFile.this.bucket);
                    jSONObject2.put("type", YXArtemisFile.this.storageType.getStorageTypeString());
                    jSONObject2.put(HiAnalyticsConstant.BI_KEY_COST_TIME, jCurrentTimeMillis - YXArtemisFile.this.startMill);
                    jSONObject2.put("file_size", YXArtemisFile.this.fileSize);
                    str8 = bArr == null ? "" : new String(bArr);
                } catch (Throwable unused) {
                    str8 = null;
                }
                d.a().a(YXArtemisFile.this, str8, jSONObject2.toString(), YXArtemisFile.this.mReportAddr);
            }
        };
        try {
            String string = jSONObject.getString("url");
            this.url = string;
            if (!string.startsWith("http")) {
                this.url = "http://".concat(this.url);
            }
            this.bucket = jSONObject.getString("bucket");
            this.objectName = jSONObject.getString("objectName");
            String lowerCase = jSONObject.optString("type").toLowerCase();
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != 3616) {
                if (iHashCode != 97021) {
                    if (iHashCode != 109266) {
                        b2 = (iHashCode == 110351 && lowerCase.equals("oss")) ? (byte) 3 : (byte) -1;
                    } else if (lowerCase.equals("nos")) {
                        b2 = 0;
                    }
                } else if (lowerCase.equals("aws")) {
                    b2 = 2;
                }
            } else if (lowerCase.equals(UAPMCustomMapping.STRING_PARAM_3)) {
                b2 = 1;
            }
            if (b2 == 0) {
                this.storageType = StorageType.NOS;
            } else if (b2 == 1 || b2 == 2) {
                this.storageType = StorageType.AWS;
            } else if (b2 == 3) {
                this.storageType = StorageType.OSS;
            }
            int i3 = jSONObject.getInt("file_size");
            this.fileSize = i3;
            int iMax = Math.max(1, i3);
            this.fileSize = iMax;
            this.fileSize = Math.min(104857600, iMax);
            this.token = jSONObject.getString("token");
            this.tokenExpireTime = jSONObject.getString("token_expire_time");
        } catch (Throwable unused) {
        }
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
