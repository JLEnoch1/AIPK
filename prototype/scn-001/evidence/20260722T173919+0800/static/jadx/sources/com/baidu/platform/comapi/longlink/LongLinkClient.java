package com.baidu.platform.comapi.longlink;

import com.baidu.platform.comapi.exception.ComInitException;
import com.baidu.platform.comapi.exception.InvalidComException;
import com.baidu.platform.comjni.base.longlink.NALongLink;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class LongLinkClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f5827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5828c;

    private LongLinkClient(long j, int i) {
        this.f5827b = j;
        this.f5826a = i;
    }

    public static LongLinkClient create() throws ComInitException {
        long jCreate = NALongLink.create();
        if (jCreate != 0) {
            return new LongLinkClient(jCreate);
        }
        throw new ComInitException("LongLink Component created failed!");
    }

    public synchronized int getRequestId() {
        return this.f5828c;
    }

    public boolean init(String str, String str2) throws InvalidComException {
        if (isValid()) {
            return NALongLink.init(this.f5827b, str, str2);
        }
        throw new InvalidComException();
    }

    public boolean isValid() {
        return this.f5827b != 0;
    }

    public synchronized boolean register(LongLinkDataCallback longLinkDataCallback) throws InvalidComException {
        if (!isValid()) {
            throw new InvalidComException();
        }
        return NALongLink.register(this.f5827b, this.f5826a, longLinkDataCallback);
    }

    public int release() {
        if (!isValid() || NALongLink.release(this.f5827b) > 0) {
            return -1;
        }
        this.f5827b = 0L;
        return -1;
    }

    public synchronized ELongLinkStatus sendData(byte[] bArr) throws InvalidComException {
        ELongLinkStatus eLongLinkStatus;
        if (!isValid()) {
            throw new InvalidComException();
        }
        this.f5828c++;
        eLongLinkStatus = ELongLinkStatus.values()[NALongLink.sendData(this.f5827b, this.f5826a, this.f5828c, bArr)];
        eLongLinkStatus.setRequestId(this.f5828c);
        return eLongLinkStatus;
    }

    public synchronized ELongLinkStatus sendFileData(String str, ArrayList<LongLinkFileData> arrayList) throws InvalidComException {
        ELongLinkStatus eLongLinkStatus;
        if (!isValid()) {
            throw new InvalidComException();
        }
        this.f5828c++;
        eLongLinkStatus = ELongLinkStatus.values()[NALongLink.sendFileData(this.f5827b, this.f5826a, this.f5828c, str, arrayList)];
        eLongLinkStatus.setRequestId(this.f5828c);
        return eLongLinkStatus;
    }

    public void setModuleId(int i) {
        this.f5826a = i;
    }

    public boolean start() throws InvalidComException {
        if (isValid()) {
            return NALongLink.start(this.f5827b);
        }
        throw new InvalidComException();
    }

    public void stop() throws InvalidComException {
        if (!isValid()) {
            throw new InvalidComException();
        }
        NALongLink.stop(this.f5827b);
    }

    public synchronized boolean unRegister(LongLinkDataCallback longLinkDataCallback) throws InvalidComException {
        if (!isValid()) {
            throw new InvalidComException();
        }
        return NALongLink.unRegister(this.f5827b, this.f5826a, longLinkDataCallback);
    }

    private LongLinkClient(long j) {
        this.f5827b = j;
    }

    public static LongLinkClient create(int i) throws ComInitException {
        long jCreate = NALongLink.create();
        if (jCreate != 0) {
            return new LongLinkClient(jCreate, i);
        }
        throw new ComInitException("LongLink Component created failed!");
    }
}
