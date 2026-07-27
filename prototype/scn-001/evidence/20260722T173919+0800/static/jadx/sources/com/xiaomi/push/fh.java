package com.xiaomi.push;

import android.text.TextUtils;
import com.xiaomi.push.du;
import com.xiaomi.push.fl;
import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.av;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class fh extends fs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private fc f19477a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private fd f524a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Thread f525a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f526a;

    public fh(XMPushService xMPushService, fm fmVar) {
        super(xMPushService, fmVar);
    }

    private fa a(boolean z) {
        fg fgVar = new fg();
        if (z) {
            fgVar.a("1");
        }
        byte[] bArrM507a = gz.m507a();
        if (bArrM507a != null) {
            du.j jVar = new du.j();
            jVar.a(a.a(bArrM507a));
            fgVar.a(jVar.m410a(), (String) null);
        }
        return fgVar;
    }

    private void h() throws fw {
        try {
            this.f19477a = new fc(((fs) this).f554a.getInputStream(), this);
            this.f524a = new fd(((fs) this).f554a.getOutputStream(), this);
            fi fiVar = new fi(this, "Blob Reader (" + ((fl) this).f19484b + ")");
            this.f525a = fiVar;
            fiVar.start();
        } catch (Exception e) {
            throw new fw("Error to init reader and writer", e);
        }
    }

    @Override // com.xiaomi.push.fs
    /* JADX INFO: renamed from: a */
    protected synchronized void mo468a() {
        h();
        this.f524a.a();
    }

    @Override // com.xiaomi.push.fs
    protected synchronized void a(int i, Exception exc) {
        fc fcVar = this.f19477a;
        if (fcVar != null) {
            fcVar.b();
            this.f19477a = null;
        }
        fd fdVar = this.f524a;
        if (fdVar != null) {
            try {
                fdVar.b();
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
            }
            this.f524a = null;
            this.f526a = null;
            super.a(i, exc);
        } else {
            this.f526a = null;
            super.a(i, exc);
        }
    }

    void a(fa faVar) {
        if (faVar == null) {
            return;
        }
        if (faVar.m438a()) {
            com.xiaomi.channel.commonutils.logger.b.m148a("[Slim] RCV blob chid=" + faVar.a() + "; id=" + faVar.e() + "; errCode=" + faVar.b() + "; err=" + faVar.m442c());
        }
        if (faVar.a() == 0) {
            if ("PING".equals(faVar.m435a())) {
                com.xiaomi.channel.commonutils.logger.b.m148a("[Slim] RCV ping id=" + faVar.e());
                g();
            } else if ("CLOSE".equals(faVar.m435a())) {
                c(13, null);
            }
        }
        Iterator<fl.a> it = ((fl) this).f543a.values().iterator();
        while (it.hasNext()) {
            it.next().a(faVar);
        }
    }

    @Override // com.xiaomi.push.fl
    @Deprecated
    public void a(gc gcVar) throws fw {
        b(fa.a(gcVar, (String) null));
    }

    @Override // com.xiaomi.push.fl
    public synchronized void a(av.b bVar) {
        ez.a(bVar, c(), this);
    }

    @Override // com.xiaomi.push.fl
    public synchronized void a(String str, String str2) {
        ez.a(str, str2, this);
    }

    @Override // com.xiaomi.push.fs
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected void mo448a(boolean z) throws fw {
        if (this.f524a == null) {
            throw new fw("The BlobWriter is null.");
        }
        fa faVarA = a(z);
        com.xiaomi.channel.commonutils.logger.b.m148a("[Slim] SND ping id=" + faVarA.e());
        b(faVarA);
        f();
    }

    @Override // com.xiaomi.push.fs, com.xiaomi.push.fl
    public void a(fa[] faVarArr) throws fw {
        for (fa faVar : faVarArr) {
            b(faVar);
        }
    }

    @Override // com.xiaomi.push.fl
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean mo449a() {
        return true;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    synchronized byte[] m450a() {
        if (this.f526a == null && !TextUtils.isEmpty(((fl) this).f540a)) {
            String strM750a = com.xiaomi.push.service.bi.m750a();
            StringBuilder sb = new StringBuilder();
            String str = ((fl) this).f540a;
            sb.append(str.substring(str.length() / 2));
            sb.append(strM750a.substring(strM750a.length() / 2));
            this.f526a = com.xiaomi.push.service.be.a(((fl) this).f540a.getBytes(), sb.toString().getBytes());
        }
        return this.f526a;
    }

    @Override // com.xiaomi.push.fl
    public void b(fa faVar) throws fw {
        fd fdVar = this.f524a;
        if (fdVar == null) {
            throw new fw("the writer is null.");
        }
        try {
            int iA = fdVar.a(faVar);
            ((fl) this).d = System.currentTimeMillis();
            String strF = faVar.f();
            if (!TextUtils.isEmpty(strF)) {
                gq.a(((fl) this).f539a, strF, iA, false, true, System.currentTimeMillis());
            }
            Iterator<fl.a> it = ((fl) this).f546b.values().iterator();
            while (it.hasNext()) {
                it.next().a(faVar);
            }
        } catch (Exception e) {
            throw new fw(e);
        }
    }

    void b(gc gcVar) {
        if (gcVar == null) {
            return;
        }
        Iterator<fl.a> it = ((fl) this).f543a.values().iterator();
        while (it.hasNext()) {
            it.next().a(gcVar);
        }
    }
}
