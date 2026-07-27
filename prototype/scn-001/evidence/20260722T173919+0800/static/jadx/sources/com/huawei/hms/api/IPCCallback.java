package com.huawei.hms.api;

import android.os.RemoteException;
import android.text.TextUtils;
import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.core.aidl.ResponseHeader;
import com.huawei.hms.core.aidl.c;
import com.huawei.hms.core.aidl.e;
import com.huawei.hms.support.api.transport.DatagramTransport;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes4.dex */
public class IPCCallback extends c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<? extends IMessageEntity> f12138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DatagramTransport.a f12139b;

    public IPCCallback(Class<? extends IMessageEntity> cls, DatagramTransport.a aVar) {
        this.f12138a = cls;
        this.f12139b = aVar;
    }

    @Override // com.huawei.hms.core.aidl.c
    public void call(com.huawei.hms.core.aidl.b bVar) throws RemoteException {
        IMessageEntity iMessageEntityNewResponseInstance;
        if (bVar == null || TextUtils.isEmpty(bVar.f12216a)) {
            HMSLog.e("IPCCallback", "In call, URI cannot be empty.");
            throw new RemoteException();
        }
        e eVarA = com.huawei.hms.core.aidl.a.a(bVar.c());
        if (bVar.b() > 0) {
            iMessageEntityNewResponseInstance = newResponseInstance();
            if (iMessageEntityNewResponseInstance != null) {
                eVarA.a(bVar.a(), iMessageEntityNewResponseInstance);
            }
        } else {
            iMessageEntityNewResponseInstance = null;
        }
        if (bVar.f12217b == null) {
            this.f12139b.a(0, iMessageEntityNewResponseInstance);
            return;
        }
        ResponseHeader responseHeader = new ResponseHeader();
        eVarA.a(bVar.f12217b, responseHeader);
        this.f12139b.a(responseHeader.getStatusCode(), iMessageEntityNewResponseInstance);
    }

    protected IMessageEntity newResponseInstance() {
        Class<? extends IMessageEntity> cls = this.f12138a;
        if (cls == null) {
            return null;
        }
        try {
            return cls.newInstance();
        } catch (IllegalAccessException | InstantiationException e) {
            HMSLog.e("IPCCallback", "In newResponseInstance, instancing exception." + e.getMessage());
            return null;
        }
    }
}
