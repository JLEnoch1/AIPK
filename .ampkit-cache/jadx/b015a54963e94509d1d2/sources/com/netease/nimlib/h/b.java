package com.netease.nimlib.h;

import android.content.Context;
import com.netease.nim.highavailable.FCSChannelResponseCallback;
import com.netease.nim.highavailable.FCSCustomAuthTokenCallback;
import com.netease.nim.highavailable.HighAvailableFCSCallback;
import com.netease.nim.highavailable.HighAvailableFCSService;
import com.netease.nim.highavailable.HighAvailableLBSCallback;
import com.netease.nim.highavailable.HighAvailableLBSService;
import com.netease.nim.highavailable.HighAvailableNetworkCallback;
import com.netease.nim.highavailable.HighAvailableNetworkCommunicator;
import com.netease.nim.highavailable.HighAvailableObject;
import com.netease.nim.highavailable.HighAvailableObjectSettings;
import com.netease.nim.highavailable.HighAvailableVoidCallback;
import com.netease.nim.highavailable.enums.HAvailableAuthState;
import com.netease.nim.highavailable.enums.HAvailableFCSChannelFunID;
import com.netease.nimlib.c;
import com.netease.nimlib.d.g;
import com.netease.nimlib.e;
import com.netease.nimlib.o.f;
import com.netease.nimlib.o.p;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    private static final b d = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile boolean f15081a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile boolean f15082b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f15083c = false;
    private HighAvailableObject e;
    private HighAvailableNetworkCommunicator f;
    private HighAvailableFCSService g;
    private HighAvailableLBSService h;

    private String h() {
        FileOutputStream fileOutputStream;
        Context contextB = c.b();
        if (contextB != null) {
            try {
                File file = new File(contextB.getFilesDir(), "nim");
                File file2 = new File(file, "cacert");
                if (file2.exists()) {
                    return file2.getPath();
                }
                if (!file.exists()) {
                    file.mkdirs();
                }
                try {
                    InputStream inputStreamOpen = contextB.getAssets().open("nim/cacert");
                    try {
                        fileOutputStream = new FileOutputStream(file2);
                    } finally {
                    }
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i = inputStreamOpen.read(bArr);
                            if (i == -1) {
                                fileOutputStream.flush();
                                String path = file2.getPath();
                                fileOutputStream.close();
                                inputStreamOpen.close();
                                return path;
                            }
                            a(bArr, i);
                            fileOutputStream.write(bArr, 0, i);
                        }
                    } finally {
                    }
                } catch (Exception e) {
                    com.netease.nimlib.log.c.b.a.f("HighAvailableObjectManager", "loadCaFile exception = " + e);
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public HighAvailableLBSService d() {
        return this.h;
    }

    public boolean e() {
        return this.f15083c;
    }

    public void f() {
        this.f15083c = false;
        HighAvailableObject highAvailableObject = this.e;
        if (highAvailableObject != null) {
            highAvailableObject.releaseFCSBusinessService();
        }
    }

    public HighAvailableFCSService g() {
        return this.g;
    }

    public boolean c() {
        return this.f15082b;
    }

    public HighAvailableObject b() {
        return this.e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final HighAvailableLBSCallback highAvailableLBSCallback) {
        String strA = g.a();
        List listB = g.b();
        if (f.c((Collection) listB)) {
            if (listB == null) {
                listB = new ArrayList();
            }
            listB.add(strA);
        }
        List list = listB;
        String strE = g.e();
        List listF = g.f();
        if (f.c((Collection) listF)) {
            if (listF == null) {
                listF = new ArrayList();
            }
            listF.add(strE);
        }
        List list2 = listF;
        String strG = g.g();
        HighAvailableLBSService.AddressFamily addressFamily = com.netease.nimlib.push.net.lbs.a.a().toAddressFamily();
        HighAvailableLBSService.LinkVersionType linkVersionType = c.n() ? HighAvailableLBSService.LinkVersionType.Mix : HighAvailableLBSService.LinkVersionType.Normal;
        com.netease.nimlib.log.c.b.a.d("HighAvailableObjectManager", "usePrivate = true");
        com.netease.nimlib.log.c.b.a.d("HighAvailableObjectManager", "lbsMain = " + strA);
        com.netease.nimlib.log.c.b.a.d("HighAvailableObjectManager", "lbsBackup = " + list);
        com.netease.nimlib.log.c.b.a.d("HighAvailableObjectManager", "defaultLink = " + strE);
        com.netease.nimlib.log.c.b.a.d("HighAvailableObjectManager", "defaultLinkIpv6 = " + strG);
        com.netease.nimlib.log.c.b.a.d("HighAvailableObjectManager", "linkBackup = " + list2);
        com.netease.nimlib.log.c.b.a.d("HighAvailableObjectManager", "addressFamily = " + addressFamily);
        com.netease.nimlib.log.c.b.a.d("HighAvailableObjectManager", "linkVersionType = " + linkVersionType);
        HighAvailableLBSService highAvailableLBSService = this.e.getHighAvailableLBSService();
        this.h = highAvailableLBSService;
        highAvailableLBSService.init(new HighAvailableLBSService.HighAvailableLBSSettings(true, strA, list, strE, strG, list2, addressFamily, linkVersionType), new HighAvailableLBSCallback() { // from class: com.netease.nimlib.h.b.3
            @Override // com.netease.nim.highavailable.HighAvailableLBSCallback
            public String getAccid() {
                HighAvailableLBSCallback highAvailableLBSCallback2 = highAvailableLBSCallback;
                return highAvailableLBSCallback2 != null ? highAvailableLBSCallback2.getAccid() : "";
            }

            @Override // com.netease.nim.highavailable.HighAvailableLBSCallback
            public HAvailableAuthState getAuthState() {
                HighAvailableLBSCallback highAvailableLBSCallback2 = highAvailableLBSCallback;
                return highAvailableLBSCallback2 != null ? highAvailableLBSCallback2.getAuthState() : HAvailableAuthState.kAuthState_UnLogin;
            }

            @Override // com.netease.nim.highavailable.HighAvailableLBSCallback
            public void onInitCallback(boolean z) {
                b.this.f15082b = true;
                HighAvailableLBSCallback highAvailableLBSCallback2 = highAvailableLBSCallback;
                if (highAvailableLBSCallback2 != null) {
                    highAvailableLBSCallback2.onInitCallback(z);
                }
            }

            @Override // com.netease.nim.highavailable.HighAvailableLBSCallback
            public void onRequestError(int i, String str, String str2, String str3, long j, long j2) {
                HighAvailableLBSCallback highAvailableLBSCallback2 = highAvailableLBSCallback;
                if (highAvailableLBSCallback2 != null) {
                    highAvailableLBSCallback2.onRequestError(i, str, str2, str3, j, j2);
                }
            }

            @Override // com.netease.nim.highavailable.HighAvailableLBSCallback
            public void onSingleRequestTrackerReport(String str) {
                HighAvailableLBSCallback highAvailableLBSCallback2 = highAvailableLBSCallback;
                if (highAvailableLBSCallback2 != null) {
                    highAvailableLBSCallback2.onSingleRequestTrackerReport(str);
                }
            }

            @Override // com.netease.nim.highavailable.HighAvailableLBSCallback
            public void onUpdate(int i, String str) {
                HighAvailableLBSCallback highAvailableLBSCallback2 = highAvailableLBSCallback;
                if (highAvailableLBSCallback2 != null) {
                    highAvailableLBSCallback2.onUpdate(i, str);
                }
            }
        });
    }

    public static b a() {
        return d;
    }

    private synchronized void a(final HighAvailableVoidCallback highAvailableVoidCallback) {
        if (this.f15081a) {
            highAvailableVoidCallback.onCallBack();
        } else {
            a.a(new HighAvailableVoidCallback() { // from class: com.netease.nimlib.h.b.1
                @Override // com.netease.nim.highavailable.HighAvailableVoidCallback
                public void onCallBack() {
                    b.this.f15081a = true;
                    com.netease.nimlib.log.c.b.a.c("HighAvailableObjectManager", "startHighAvailableEnvironment onCallBack,createHAvailableObject,SDKCache.getAppKey() = " + c.d());
                    b.this.e = HighAvailableObject.createHAvailableObject(new HighAvailableObjectSettings(c.d(), "10.2.6-beta", 100206, 1, 1));
                    b bVar = b.this;
                    bVar.f = bVar.e.getHighAvailableNetworkCommunicator();
                    b.this.f.setConnectionTypeQuery(new HighAvailableNetworkCallback() { // from class: com.netease.nimlib.h.b.1.1
                        @Override // com.netease.nim.highavailable.HighAvailableNetworkCallback
                        public int queryConnectionType() {
                            HighAvailableNetworkCommunicator.ConnectionType connectionType = HighAvailableNetworkCommunicator.ConnectionType.CONNECTION_UNKNOWN;
                            if (p.f(c.b())) {
                                connectionType = HighAvailableNetworkCommunicator.ConnectionType.CONNECTION_WIFI;
                            } else if (p.e(c.b())) {
                                connectionType = HighAvailableNetworkCommunicator.ConnectionType.CONNECTION_XG;
                            } else if (!p.c(c.b())) {
                                connectionType = HighAvailableNetworkCommunicator.ConnectionType.CONNECTION_NONE;
                            }
                            return connectionType.ordinal();
                        }
                    });
                    HighAvailableVoidCallback highAvailableVoidCallback2 = highAvailableVoidCallback;
                    if (highAvailableVoidCallback2 != null) {
                        highAvailableVoidCallback2.onCallBack();
                    }
                }
            });
        }
    }

    public void a(final HighAvailableLBSCallback highAvailableLBSCallback) {
        if (!this.f15081a) {
            a(new HighAvailableVoidCallback() { // from class: com.netease.nimlib.h.b.2
                @Override // com.netease.nim.highavailable.HighAvailableVoidCallback
                public void onCallBack() {
                    com.netease.nimlib.log.c.b.a.d("HighAvailableObjectManager", "init success,initLBSService");
                    b.this.b(highAvailableLBSCallback);
                }
            });
        } else {
            b(highAvailableLBSCallback);
        }
    }

    public void a(final HighAvailableFCSCallback highAvailableFCSCallback) {
        if (!this.f15081a) {
            com.netease.nimlib.log.c.b.a.d("HighAvailableObjectManager", "initFCSService isInit = false");
            a(new HighAvailableVoidCallback() { // from class: com.netease.nimlib.h.b.4
                @Override // com.netease.nim.highavailable.HighAvailableVoidCallback
                public void onCallBack() {
                    com.netease.nimlib.log.c.b.a.d("HighAvailableObjectManager", "init success,initFCSService");
                    b.this.b(highAvailableFCSCallback);
                }
            });
        } else {
            b(highAvailableFCSCallback);
        }
    }

    private void a(byte[] bArr, int i) {
        if (bArr == null || bArr.length == 0) {
            return;
        }
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) (bArr[i2] ^ 101);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final HighAvailableFCSCallback highAvailableFCSCallback) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, Long> entry : e.q().getNosTokenScene().entrySet()) {
            arrayList.add(new HighAvailableFCSService.HighAvailableUploadTag(entry.getKey(), entry.getValue().longValue()));
        }
        String strH = h();
        com.netease.nimlib.log.c.b.a.c("HighAvailableObjectManager", " loadCaFile caFile = " + strH);
        String strB = com.netease.nimlib.o.b.c.b(com.netease.nimlib.o.b.b.TYPE_LOG);
        HighAvailableFCSService highAvailableFCSService = this.e.getHighAvailableFCSService();
        this.g = highAvailableFCSService;
        highAvailableFCSService.init(new HighAvailableFCSService.HighAvailableFCSSettings(strH, "png", strB + "high_available", arrayList, g.h(), null, null, com.netease.nimlib.net.a.b.d.a.f15736a ? HighAvailableFCSService.Scheme.kHTTPS : HighAvailableFCSService.Scheme.kHTTP), new HighAvailableFCSCallback() { // from class: com.netease.nimlib.h.b.5
            @Override // com.netease.nim.highavailable.HighAvailableFCSCallback
            public void fcsChannelRequest(HAvailableFCSChannelFunID hAvailableFCSChannelFunID, int i, long j, byte[] bArr, FCSChannelResponseCallback fCSChannelResponseCallback) {
                HighAvailableFCSCallback highAvailableFCSCallback2 = highAvailableFCSCallback;
                if (highAvailableFCSCallback2 != null) {
                    highAvailableFCSCallback2.fcsChannelRequest(hAvailableFCSChannelFunID, i, j, bArr, fCSChannelResponseCallback);
                }
            }

            @Override // com.netease.nim.highavailable.HighAvailableFCSCallback
            public void getCustomAuthToken(String str, FCSCustomAuthTokenCallback fCSCustomAuthTokenCallback) {
                HighAvailableFCSCallback highAvailableFCSCallback2 = highAvailableFCSCallback;
                if (highAvailableFCSCallback2 != null) {
                    highAvailableFCSCallback2.getCustomAuthToken(str, fCSCustomAuthTokenCallback);
                }
            }

            @Override // com.netease.nim.highavailable.HighAvailableFCSCallback
            public void onInitCallback(boolean z) {
                b.this.f15083c = true;
                HighAvailableFCSCallback highAvailableFCSCallback2 = highAvailableFCSCallback;
                if (highAvailableFCSCallback2 != null) {
                    highAvailableFCSCallback2.onInitCallback(z);
                }
            }
        });
    }
}
