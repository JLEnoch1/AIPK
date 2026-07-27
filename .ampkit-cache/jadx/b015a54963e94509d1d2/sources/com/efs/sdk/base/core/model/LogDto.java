package com.efs.sdk.base.core.model;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.efs.sdk.base.Constants;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.http.HttpResponse;
import com.efs.sdk.base.protocol.ILogProtocol;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public class LogDto {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f8280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f8281b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f8282c;
    private File d;

    public LogDto(String str, byte b2) {
        this.f8280a = new a(str, b2);
    }

    private void a() {
        if (getLogBodyType() == 0 && getData() != null) {
            this.f8280a.f = getData().length;
        } else if (getLogBodyType() == 1 && getFile().exists()) {
            this.f8280a.f = getFile().length();
        }
    }

    public static LogDto buildLogDto(ILogProtocol iLogProtocol) {
        LogDto logDto;
        LogDto logDto2 = null;
        try {
            logDto = new LogDto(iLogProtocol.getLogType(), iLogProtocol.getLogProtocol());
        } catch (Exception e) {
            e = e;
        }
        try {
            int bodyType = iLogProtocol.getBodyType();
            if (bodyType == 0) {
                logDto.setLogBodyType(0);
                logDto.setData(iLogProtocol.generate());
                if (Constants.LOG_TYPE_CODELOGPERF.equals(logDto.getLogType())) {
                    logDto.setUid(ControllerCenter.getGlobalEnvStruct().getLogUid());
                    logDto.setDid(ControllerCenter.getGlobalEnvStruct().getLogDid());
                    logDto.setBeginTime(iLogProtocol.getLogBeginTime());
                    logDto.setEndTime(iLogProtocol.getLogEndTime());
                }
            } else if (bodyType != 1) {
                Log.w("efs.base", "Can not support body type: " + iLogProtocol.getBodyType());
            } else {
                logDto.setLogBodyType(1);
                logDto.setFile(new File(iLogProtocol.getFilePath()));
            }
            return logDto;
        } catch (Exception e2) {
            e = e2;
            logDto2 = logDto;
            Log.e("efs.base", "log send error", e);
            return logDto2;
        }
    }

    public long getBeginTime() {
        return this.f8280a.j;
    }

    public long getBodySize() {
        a();
        return this.f8280a.f;
    }

    public String getCp() {
        return this.f8280a.d;
    }

    public byte[] getData() {
        return this.f8282c;
    }

    public int getDe() {
        return this.f8280a.e;
    }

    public String getDid() {
        return this.f8280a.i;
    }

    public long getEndTime() {
        return this.f8280a.k;
    }

    public File getFile() {
        return this.d;
    }

    public int getLogBodyType() {
        return this.f8280a.f8285c;
    }

    public int getLogCnt() {
        return this.f8280a.g;
    }

    public byte getLogProtocol() {
        return this.f8280a.f8284b;
    }

    public String getLogType() {
        return this.f8280a.f8283a;
    }

    @Nullable
    public HttpResponse getResponseDto() {
        return this.f8281b.f8288c;
    }

    public String getUid() {
        return this.f8280a.h;
    }

    public boolean isCp() {
        return !"none".equals(this.f8280a.d);
    }

    public boolean isDe() {
        return 1 != this.f8280a.e;
    }

    public boolean isLimitByFlow() {
        return this.f8281b.f8287b;
    }

    public boolean isSendImediately() {
        return this.f8281b.f8286a;
    }

    public void setBeginTime(long j) {
        this.f8280a.j = j;
    }

    public void setCp(String str) {
        this.f8280a.d = str;
    }

    public void setData(byte[] bArr) {
        this.f8282c = bArr;
        a();
    }

    public void setDe(int i) {
        this.f8280a.e = i;
        a();
    }

    public void setDid(String str) {
        this.f8280a.i = str;
    }

    public void setEndTime(long j) {
        this.f8280a.k = j;
    }

    public void setFile(File file) {
        this.d = file;
    }

    public void setLimitByFlow(boolean z) {
        this.f8281b.f8287b = z;
    }

    public void setLogBodyType(int i) {
        this.f8280a.f8285c = i;
    }

    public void setLogCnt(int i) {
        this.f8280a.g = i;
    }

    public void setResponseDto(@NonNull HttpResponse httpResponse) {
        this.f8281b.f8288c = httpResponse;
    }

    public void setSendImediately(boolean z) {
        this.f8281b.f8286a = z;
    }

    public void setUid(String str) {
        this.f8280a.h = str;
    }
}
