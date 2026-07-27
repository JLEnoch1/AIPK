package com.taobao.accs.data;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.appmonitor.AppMonitor;
import com.alibaba.sdk.android.error.ErrorCode;
import com.baidu.mapapi.http.HttpClient;
import com.baidu.mapapi.http.wrapper.annotation.BodyData;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.taobao.accs.AccsErrorCode;
import com.taobao.accs.AccsState;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.data.Message;
import com.taobao.accs.flowcontrol.FlowControl;
import com.taobao.accs.ut.monitor.NetPerformanceMonitor;
import com.taobao.accs.ut.monitor.TrafficsMonitor;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.JsonUtility;
import com.taobao.accs.utl.UTMini;
import com.taobao.accs.utl.UtilityImpl;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ScheduledFuture;
import java.util.zip.GZIPInputStream;
import org.android.agoo.common.AgooConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected TrafficsMonitor f17936c;
    public FlowControl d;
    private Context h;
    private com.taobao.accs.ut.a.d i;
    private Message j;
    private com.taobao.accs.net.b k;
    private String l;
    private ConcurrentMap<Message.a, Message> f = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ConcurrentMap<String, ScheduledFuture<?>> f17934a = new ConcurrentHashMap();
    private boolean g = false;
    public String e = "";
    private LinkedHashMap<String, String> m = new LinkedHashMap<String, String>() { // from class: com.taobao.accs.data.MessageHandler$1
        @Override // java.util.LinkedHashMap
        protected boolean removeEldestEntry(Map.Entry<String, String> entry) {
            return size() > 50;
        }
    };
    private Map<String, a> n = new HashMap();
    private Runnable o = new f(this);

    public d(Context context, com.taobao.accs.net.b bVar) {
        String str;
        this.l = "MsgRecv_";
        this.h = context;
        this.k = bVar;
        this.f17936c = new TrafficsMonitor(context);
        this.d = new FlowControl(this.h);
        if (bVar == null) {
            str = this.l;
        } else {
            str = this.l + bVar.m;
        }
        this.l = str;
        i();
        h();
    }

    private boolean b(ErrorCode errorCode) {
        return errorCode.getCodeInt() == AccsErrorCode.SPDY_CONNECTION_DISCONNECTED_WHEN_SEND_DATA.getCodeInt() || errorCode.getCodeInt() == AccsErrorCode.REQ_TIME_OUT.getCodeInt() || errorCode.getCodeInt() == AccsErrorCode.SPDY_CON_DISCONNECTED.getCodeInt() || errorCode.getCodeInt() == AccsErrorCode.INAPP_CON_DISCONNECTED.getCodeInt() || errorCode.getCodeInt() == AccsErrorCode.SPDY_PING_TIME_OUT.getCodeInt() || errorCode.getCodeInt() == AccsErrorCode.NO_NETWORK.getCodeInt() || errorCode.getCodeInt() == AccsErrorCode.NETWORKSDK_SPDY_CLOSE_ERROR.getCodeInt() || errorCode.getCodeInt() == AccsErrorCode.NETWORK_INAPP_TIMEOUT.getCodeInt() || errorCode.getCodeInt() == AccsErrorCode.NETWORK_INAPP_CONNECT_FAIL.getCodeInt() || errorCode.getCodeInt() == AccsErrorCode.NETWORK_INAPP_NO_STRATEGY.getCodeInt() || errorCode.getCodeInt() == AccsErrorCode.NETWORK_INAPP_EXCEPTION.getCodeInt();
    }

    private void i() {
        try {
            File file = new File(this.h.getDir(Constants.SHARED_FOLDER, 0), "message" + this.k.i());
            if (!file.exists()) {
                ALog.d(this.l, "message file not exist", new Object[0]);
                return;
            }
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    bufferedReader.close();
                    return;
                }
                this.m.put(line, line);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void j() {
        try {
            FileWriter fileWriter = new FileWriter(new File(this.h.getDir(Constants.SHARED_FOLDER, 0), "message" + this.k.i()));
            fileWriter.write("");
            Iterator<String> it = this.m.keySet().iterator();
            while (it.hasNext()) {
                fileWriter.append((CharSequence) it.next()).append((CharSequence) HttpClient.NEWLINE);
            }
            fileWriter.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void a(byte[] bArr) throws IOException {
        a(bArr, (String) null);
    }

    public boolean c() {
        return this.g;
    }

    public int d() {
        return this.f.size();
    }

    public Collection<Message> e() {
        return this.f.values();
    }

    public Set<Message.a> f() {
        return this.f.keySet();
    }

    public com.taobao.accs.ut.a.d g() {
        return this.i;
    }

    public void h() {
        try {
            ThreadPoolExecutorFactory.getScheduledExecutor().execute(this.o);
        } catch (Throwable th) {
            ALog.e(this.l, "restoreTraffics", th, new Object[0]);
        }
    }

    private boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return this.m.containsKey(str);
    }

    private void d(String str) {
        if (TextUtils.isEmpty(str) || this.m.containsKey(str)) {
            return;
        }
        this.m.put(str, str);
        j();
    }

    public void a(byte[] bArr, String str) throws IOException {
        int i;
        int i2;
        int iB;
        int i3;
        if (ALog.isPrintLog(ALog.Level.I)) {
            ALog.i(this.l, "onMessage", Constants.KEY_HOST, str);
        }
        com.taobao.accs.utl.h hVar = new com.taobao.accs.utl.h(bArr);
        try {
            int iA = hVar.a();
            i = (iA & MediaPlayer.MEDIA_PLAYER_OPTION_GET_PLAY_WASTE_DATA) >> 4;
            ALog.Level level = ALog.Level.D;
            if (ALog.isPrintLog(level)) {
                ALog.d(this.l, "version:" + i, new Object[0]);
            }
            i2 = iA & 15;
            if (ALog.isPrintLog(level)) {
                ALog.d(this.l, "compress:" + i2, new Object[0]);
            }
            hVar.a();
            iB = hVar.b();
            if (ALog.isPrintLog(level)) {
                ALog.d(this.l, "totalLen:" + iB, new Object[0]);
            }
            i3 = 0;
        } finally {
            try {
            } finally {
            }
        }
        while (i3 < iB) {
            int iB2 = hVar.b();
            int i4 = i3 + 2;
            if (iB2 <= 0) {
                throw new IOException("data format error");
            }
            byte[] bArr2 = new byte[iB2];
            hVar.read(bArr2);
            if (ALog.isPrintLog(ALog.Level.D)) {
                ALog.d(this.l, "buf len:" + iB2, new Object[0]);
            }
            i3 = i4 + iB2;
            a(i2, bArr2, str, i);
        }
    }

    private Intent c(Message message) {
        Intent intent = new Intent(Constants.ACTION_RECEIVE);
        intent.setPackage(message.s);
        intent.putExtra("command", message.t);
        intent.putExtra(Constants.KEY_SERVICE_ID, message.H);
        intent.putExtra(Constants.KEY_USER_ID, message.G);
        Integer num = message.t;
        if (num != null && num.intValue() == 100) {
            intent.putExtra(Constants.KEY_DATA_ID, message.O);
        }
        return intent;
    }

    public void b() {
        ALog.d(this.l, "onRcvPing", new Object[0]);
        synchronized (d.class) {
            this.g = false;
        }
    }

    public void b(Message message) {
        if (this.f.keySet().size() > 0) {
            Iterator<Message.a> it = this.f.keySet().iterator();
            while (it.hasNext()) {
                Message message2 = this.f.get(it.next());
                if (message2 != null && message2.t != null && message2.f().equals(message.f())) {
                    switch (message.t.intValue()) {
                        case 1:
                        case 2:
                            if (message2.t.intValue() == 1 || message2.t.intValue() == 2) {
                                message2.e = true;
                            }
                            break;
                        case 3:
                        case 4:
                            if (message2.t.intValue() == 3 || message2.t.intValue() == 4) {
                                message2.e = true;
                            }
                            break;
                        case 5:
                        case 6:
                            if (message2.t.intValue() == 5 || message2.t.intValue() == 6) {
                                message2.e = true;
                            }
                            break;
                    }
                }
                if (message2 != null && message2.e) {
                    ALog.e(this.l, "cancelControlMessage", "command", message2.t);
                }
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:(2:204|(5:206|207|306|208|209)(2:212|(3:214|(1:216)|217)))|218|219|(3:327|220|221)|(3:(1:223)(20:224|(1:226)|228|(1:230)|231|(1:233)(1:234)|235|(3:237|321|238)(1:239)|240|241|323|242|(1:244)(1:245)|246|247|333|248|249|348|250)|348|250)|227|228|(0)|231|(0)(0)|235|(0)(0)|240|241|323|242|(0)(0)|246|247|333|248|249) */
    /* JADX WARN: Can't wrap try/catch for region: R(24:(2:204|(5:206|207|306|208|209)(2:212|(3:214|(1:216)|217)))|218|219|327|220|221|(3:(1:223)(20:224|(1:226)|228|(1:230)|231|(1:233)(1:234)|235|(3:237|321|238)(1:239)|240|241|323|242|(1:244)(1:245)|246|247|333|248|249|348|250)|348|250)|227|228|(0)|231|(0)(0)|235|(0)(0)|240|241|323|242|(0)(0)|246|247|333|248|249) */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0411, code lost:
    
        r1 = r24;
        r4 = r4;
        r5 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x078f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x0790, code lost:
    
        r4 = r5;
        r2 = r25;
        r5 = r12;
        r6 = r17;
        r43 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:275:0x0799, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x079a, code lost:
    
        r4 = r5;
        r5 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:281:0x07aa, code lost:
    
        r6 = r17;
        r43 = r18;
        r4 = r4;
        r5 = r5;
        r24 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x07f8, code lost:
    
        r1 = r24;
        r2 = r2;
        r4 = r4;
        r5 = r5;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02d0 A[PHI: r0
      0x02d0: PHI (r0v119 com.alibaba.sdk.android.error.ErrorCode) = (r0v103 com.alibaba.sdk.android.error.ErrorCode), (r0v109 com.alibaba.sdk.android.error.ErrorCode) binds: [B:91:0x025b, B:97:0x02ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x05d3 A[Catch: Exception -> 0x07a7, TryCatch #11 {Exception -> 0x07a7, blocks: (B:220:0x056c, B:223:0x0576, B:228:0x05bb, B:230:0x05d3, B:231:0x05d9, B:233:0x05dd, B:235:0x05e8, B:224:0x0594, B:226:0x059c), top: B:327:0x056c }] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x05dd A[Catch: Exception -> 0x07a7, TryCatch #11 {Exception -> 0x07a7, blocks: (B:220:0x056c, B:223:0x0576, B:228:0x05bb, B:230:0x05d3, B:231:0x05d9, B:233:0x05dd, B:235:0x05e8, B:224:0x0594, B:226:0x059c), top: B:327:0x056c }] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x05e6  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0638  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0644  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x06b2  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x06b4 A[Catch: Exception -> 0x0799, TryCatch #9 {Exception -> 0x0799, blocks: (B:242:0x0679, B:246:0x06b5, B:245:0x06b4), top: B:323:0x0679 }] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.taobao.accs.net.b] */
    /* JADX WARN: Type inference failed for: r1v55 */
    /* JADX WARN: Type inference failed for: r1v56 */
    /* JADX WARN: Type inference failed for: r1v57 */
    /* JADX WARN: Type inference failed for: r1v58 */
    /* JADX WARN: Type inference failed for: r1v59 */
    /* JADX WARN: Type inference failed for: r1v60 */
    /* JADX WARN: Type inference failed for: r1v61 */
    /* JADX WARN: Type inference failed for: r1v62 */
    /* JADX WARN: Type inference failed for: r1v63 */
    /* JADX WARN: Type inference failed for: r1v64 */
    /* JADX WARN: Type inference failed for: r1v65 */
    /* JADX WARN: Type inference failed for: r1v66 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r2v60 */
    /* JADX WARN: Type inference failed for: r2v63 */
    /* JADX WARN: Type inference failed for: r2v65 */
    /* JADX WARN: Type inference failed for: r2v68 */
    /* JADX WARN: Type inference failed for: r2v73 */
    /* JADX WARN: Type inference failed for: r2v88 */
    /* JADX WARN: Type inference failed for: r2v89 */
    /* JADX WARN: Type inference failed for: r2v90 */
    /* JADX WARN: Type inference failed for: r2v91 */
    /* JADX WARN: Type inference failed for: r2v92 */
    /* JADX WARN: Type inference failed for: r2v93 */
    /* JADX WARN: Type inference failed for: r2v94 */
    /* JADX WARN: Type inference failed for: r2v95 */
    /* JADX WARN: Type inference failed for: r2v96 */
    /* JADX WARN: Type inference failed for: r2v97 */
    /* JADX WARN: Type inference failed for: r2v98 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v16, types: [com.taobao.accs.utl.ALog$Level] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v24, types: [android.content.Intent] */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v71 */
    /* JADX WARN: Type inference failed for: r3v72 */
    /* JADX WARN: Type inference failed for: r3v73 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r45v0, types: [com.taobao.accs.data.d] */
    /* JADX WARN: Type inference failed for: r4v100 */
    /* JADX WARN: Type inference failed for: r4v101 */
    /* JADX WARN: Type inference failed for: r4v102 */
    /* JADX WARN: Type inference failed for: r4v103 */
    /* JADX WARN: Type inference failed for: r4v104 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v22, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v59 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r4v61 */
    /* JADX WARN: Type inference failed for: r4v62 */
    /* JADX WARN: Type inference failed for: r4v69 */
    /* JADX WARN: Type inference failed for: r4v70 */
    /* JADX WARN: Type inference failed for: r4v71 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v80 */
    /* JADX WARN: Type inference failed for: r4v89 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v59 */
    /* JADX WARN: Type inference failed for: r5v64 */
    /* JADX WARN: Type inference failed for: r5v71 */
    /* JADX WARN: Type inference failed for: r5v72 */
    /* JADX WARN: Type inference failed for: r5v73 */
    /* JADX WARN: Type inference failed for: r5v74 */
    /* JADX WARN: Type inference failed for: r5v75 */
    /* JADX WARN: Type inference failed for: r5v76 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Type update failed for variable: r12v6 ??, new type: java.lang.String
    jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 21921. Try increasing type updates limit count.
    	at jadx.core.dex.visitors.typeinference.TypeUpdateInfo.requestUpdate(TypeUpdateInfo.java:37)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:224)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:86)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:58)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.trySplitConstInsns(FixTypesVisitor.java:582)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Type update failed for variable: r12v6 ??, new type: java.lang.String
    jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 21921. Try increasing type updates limit count.
    	at jadx.core.dex.visitors.typeinference.TypeUpdateInfo.requestUpdate(TypeUpdateInfo.java:37)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:224)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:480)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.allSameListener(TypeUpdate.java:473)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:202)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.moveListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runListeners(TypeUpdate.java:241)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:225)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeForSsaVar(TypeUpdate.java:197)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.updateTypeChecked(TypeUpdate.java:119)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:86)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:58)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void a(int i, byte[] bArr, String str, int i2) throws IOException {
        String str2;
        String str3;
        String str4;
        byte[] bArr2;
        Map<Integer, String> map;
        boolean z;
        Object obj;
        ?? C;
        String str5;
        String str6;
        ?? r5;
        ?? r2;
        ?? r3;
        String str7;
        String str8;
        Map<Integer, String> map2;
        int iA;
        Message.ReqType reqTypeValueOf;
        int i3;
        int i4;
        String str9;
        boolean z2;
        String str10;
        String str11;
        ?? r1;
        String str12;
        long j;
        String str13;
        ?? r12;
        byte[] bArr3;
        int i5;
        long j2;
        String str14;
        Object obj2;
        boolean z3;
        Map<Integer, String> map3;
        String str15;
        Object obj3;
        String str16;
        String str17;
        Object obj4;
        String str18;
        String str19;
        String str20;
        String str21;
        boolean z4;
        String str22;
        long j3;
        String str23;
        long j4;
        String str24;
        String str25;
        String str26;
        boolean z5;
        String str27;
        int i6;
        int i7;
        String str28;
        Object[] objArr;
        Message messageRemove;
        Message message;
        Object obj5;
        Map<Integer, String> map4;
        boolean z6;
        byte[] bArrC;
        com.taobao.accs.utl.h hVar = new com.taobao.accs.utl.h(bArr);
        long jB = hVar.b();
        ALog.Level level = ALog.Level.D;
        if (ALog.isPrintLog(level)) {
            ALog.d(this.l, "flag:" + Integer.toHexString((int) jB), new Object[0]);
        }
        String strA = hVar.a(hVar.a());
        if (ALog.isPrintLog(level)) {
            str2 = BaseMonitor.ALARM_POINT_REQ_ERROR;
            ALog.d(this.l, "target:" + strA, new Object[0]);
        } else {
            str2 = BaseMonitor.ALARM_POINT_REQ_ERROR;
        }
        String strA2 = hVar.a(hVar.a());
        if (ALog.isPrintLog(level)) {
            str3 = "1";
            ALog.d(this.l, "source:" + strA2, new Object[0]);
        } else {
            str3 = "1";
        }
        try {
            String strA3 = hVar.a(hVar.a());
            if (ALog.isPrintLog(level)) {
                str4 = "accs";
                ALog.d(this.l, "dataId:" + strA3, new Object[0]);
            } else {
                str4 = "accs";
            }
            String str29 = strA2 + strA3;
            if (hVar.available() > 0) {
                if (i2 == 2) {
                    Map<Integer, String> mapA = a(hVar);
                    if (mapA != null && mapA.containsKey(16) && mapA.containsKey(17)) {
                        map = mapA;
                        z6 = true;
                    } else {
                        map = mapA;
                        z6 = false;
                    }
                } else {
                    z6 = false;
                    map = null;
                }
                if (i == 0 || z6) {
                    bArrC = hVar.c();
                } else if (i == 1) {
                    bArrC = a(hVar);
                } else {
                    z = z6;
                    bArr2 = null;
                }
                byte[] bArr4 = bArrC;
                z = z6;
                bArr2 = bArr4;
            } else {
                bArr2 = null;
                map = null;
                z = false;
            }
            hVar.close();
            ?? r13 = "handleMessage";
            try {
                if (bArr2 == null) {
                    map2 = map;
                    ALog.d(this.l, "oriData is null", new Object[0]);
                } else {
                    Map<Integer, String> map5 = map;
                    map2 = map5;
                    if (ALog.isPrintLog(level)) {
                        try {
                            str8 = new String(bArr2);
                        } catch (Exception unused) {
                            str8 = "binary " + bArr2.length;
                        }
                        ALog.d(this.l, "oriData:" + str8, new Object[0]);
                        map2 = map5;
                    }
                }
                iA = Message.c.a((int) ((jB >> 15) & 1));
            } catch (Exception e) {
                e = e;
                obj = "";
            }
            try {
                reqTypeValueOf = Message.ReqType.valueOf((int) ((jB >> 13) & 3));
                i3 = (int) ((jB >> 12) & 1);
                i4 = ((int) ((jB >> 11) & 1)) == 0 ? 0 : 1;
                str9 = strA3;
                z2 = ((int) ((jB >> 6) & 1)) == 1;
                try {
                    str12 = "";
                    if (ALog.isPrintLog(ALog.Level.I)) {
                        try {
                            j = jB;
                            ALog.i(this.l, "handleMessage", Constants.KEY_DATA_ID, str9, "type", Message.c.b(iA), "reqType", reqTypeValueOf.name(), "resType", Message.b.a(i4), "target", strA);
                        } catch (Exception e2) {
                            e = e2;
                            str5 = str2;
                            str6 = str3;
                            str13 = str4;
                            r12 = "handleMessage";
                            str10 = str12;
                            r1 = r12;
                            str11 = str13;
                            C = str9;
                            r13 = r1;
                            r2 = str10;
                            r5 = str11;
                            r3 = 1;
                            str7 = null;
                            ALog.e(this.l, r13, e, new Object[0]);
                            ?? r14 = this.k;
                            r14.b(Message.a((String) C, (String) r2, r14.b(str7), 5), r3);
                            AppMonitorAdapter.commitAlarmFail(r5, str5, r2, str6, this.f17935b + e.toString());
                        }
                    } else {
                        j = jB;
                    }
                    try {
                    } catch (Exception e3) {
                        e = e3;
                        String str30 = "target";
                        str5 = str2;
                        str6 = str3;
                        String str31 = str4;
                        Object obj6 = map2;
                    }
                } catch (Exception e4) {
                    e = e4;
                    str10 = "";
                    str5 = str2;
                    str6 = str3;
                    str11 = str4;
                    r1 = "handleMessage";
                }
            } catch (Exception e5) {
                e = e5;
                obj = "";
                C = strA3;
                str5 = str2;
                str6 = str3;
                r5 = str4;
                r13 = "handleMessage";
                r2 = obj;
                r3 = 1;
                str7 = null;
                ALog.e(this.l, r13, e, new Object[0]);
                ?? r142 = this.k;
                r142.b(Message.a((String) C, (String) r2, r142.b(str7), 5), r3);
                AppMonitorAdapter.commitAlarmFail(r5, str5, r2, str6, this.f17935b + e.toString());
            }
            if (iA == 1 && (reqTypeValueOf == Message.ReqType.ACK || reqTypeValueOf == Message.ReqType.RES)) {
                try {
                    messageRemove = this.f.remove(new Message.a(0, str9));
                } catch (Exception e6) {
                    e = e6;
                    String str32 = str9;
                    str5 = str2;
                    str6 = str3;
                    String str33 = str4;
                    ?? r15 = "handleMessage";
                    r2 = str12;
                    r13 = r15;
                    C = str32;
                    r5 = str33;
                    r3 = 1;
                    str7 = null;
                    ALog.e(this.l, r13, e, new Object[0]);
                    ?? r1422 = this.k;
                    r1422.b(Message.a((String) C, (String) r2, r1422.b(str7), 5), r3);
                    AppMonitorAdapter.commitAlarmFail(r5, str5, r2, str6, this.f17935b + e.toString());
                }
                if (messageRemove != null) {
                    if (ALog.isPrintLog(ALog.Level.D)) {
                        str9 = str9;
                        i5 = i4;
                        ALog.d(this.l, "handleMessage reqMessage not null", new Object[0]);
                    } else {
                        str9 = str9;
                        i5 = i4;
                    }
                    ErrorCode errorCodeBuild = AccsErrorCode.SUCCESS;
                    if (i3 == 1) {
                        try {
                            errorCodeBuild = AccsErrorCode.parseHttpCode(new JSONObject(new String(bArr2)).getInt("code"));
                        } catch (Throwable th) {
                            errorCodeBuild = AccsErrorCode.RESPONSE_PARSE_ERROR.copy().detail("data:" + new String(bArr2) + ", tr:" + th.getMessage()).build();
                        }
                        if (errorCodeBuild.getCodeInt() != AccsErrorCode.SUCCESS.getCodeInt()) {
                            String str34 = this.l;
                            Object[] objArr2 = new Object[2];
                            objArr2[0] = Integer.valueOf(i3);
                            r3 = 1;
                            try {
                                objArr2[1] = errorCodeBuild;
                                ALog.e(str34, "handleMessage", objArr2);
                            } catch (Exception e7) {
                                e = e7;
                                str5 = str2;
                                str6 = str3;
                                r5 = str4;
                                r2 = str12;
                                C = str9;
                                str7 = null;
                                ALog.e(this.l, r13, e, new Object[0]);
                                ?? r14222 = this.k;
                                r14222.b(Message.a((String) C, (String) r2, r14222.b(str7), 5), r3);
                                AppMonitorAdapter.commitAlarmFail(r5, str5, r2, str6, this.f17935b + e.toString());
                            }
                        }
                        ErrorCode errorCode = errorCodeBuild;
                        if (messageRemove.e() != null) {
                            messageRemove.e().onRecAck();
                        }
                        if (reqTypeValueOf == Message.ReqType.RES) {
                            Map<Integer, String> map6 = map2;
                            obj5 = "handleMessage";
                            str14 = strA;
                            bArr3 = bArr2;
                            j2 = j;
                            z3 = z2;
                            message = messageRemove;
                            obj2 = "target";
                            str15 = str9;
                            str16 = str29;
                            a(messageRemove, errorCode, reqTypeValueOf, bArr3, map6);
                            map4 = map6;
                        } else {
                            str14 = strA;
                            j2 = j;
                            bArr3 = bArr2;
                            obj2 = "target";
                            z3 = z2;
                            str15 = str9;
                            message = messageRemove;
                            str16 = str29;
                            Map<Integer, String> map7 = map2;
                            obj5 = "handleMessage";
                            a(message, errorCode, map7);
                            map4 = map7;
                        }
                        map3 = map4;
                        a(new TrafficsMonitor.a(message.H, GlobalAppRuntimeInfo.isAppBackground(), str, bArr.length));
                        obj3 = obj5;
                    }
                    ALog.e(this.l, r13, e, new Object[0]);
                    ?? r142222 = this.k;
                    r142222.b(Message.a((String) C, (String) r2, r142222.b(str7), 5), r3);
                    AppMonitorAdapter.commitAlarmFail(r5, str5, r2, str6, this.f17935b + e.toString());
                }
                str16 = str29;
                i5 = i4;
                str14 = strA;
                j2 = j;
                bArr3 = bArr2;
                obj2 = "target";
                z3 = z2;
                map3 = map2;
                obj3 = "handleMessage";
                str15 = str9;
                com.taobao.accs.net.b bVar = this.k;
                str17 = null;
                try {
                    bVar.b(Message.a(str15, str14, bVar.b((String) null), 5), true);
                    ALog.e(this.l, "handleMessage data ack/res reqMessage is null", Constants.KEY_DATA_ID, str15);
                    obj3 = obj3;
                } catch (Exception e8) {
                    e = e8;
                    str7 = str17;
                    obj4 = obj3;
                    C = str15;
                    str5 = str2;
                    str6 = str3;
                    r5 = str4;
                    r13 = obj4;
                    r2 = str12;
                    r3 = 1;
                    ALog.e(this.l, r13, e, new Object[0]);
                    ?? r1422222 = this.k;
                    r1422222.b(Message.a((String) C, (String) r2, r1422222.b(str7), 5), r3);
                    AppMonitorAdapter.commitAlarmFail(r5, str5, r2, str6, this.f17935b + e.toString());
                }
            } else {
                bArr3 = bArr2;
                i5 = i4;
                j2 = j;
                str14 = strA;
                obj2 = "target";
                z3 = z2;
                map3 = map2;
                str15 = str9;
                obj3 = "handleMessage";
                str16 = str29;
            }
            if (iA == 0 && reqTypeValueOf == Message.ReqType.RES) {
                Message messageRemove2 = this.f.remove(new Message.a(0, str15));
                if (messageRemove2 != null) {
                    a(messageRemove2, bArr3, bArr, str);
                    return;
                }
                byte[] bArr5 = bArr;
                str18 = str;
                byte[] bArr6 = bArr3;
                str19 = strA2;
                if (!str19.contains(Constants.TARGET_SERVICE_ST)) {
                    com.taobao.accs.net.b bVar2 = this.k;
                    try {
                        r3 = 1;
                    } catch (Exception e9) {
                        e = e9;
                        str7 = null;
                        obj4 = obj3;
                        C = str15;
                        str5 = str2;
                        str6 = str3;
                        r5 = str4;
                        r13 = obj4;
                        r2 = str12;
                        r3 = 1;
                        ALog.e(this.l, r13, e, new Object[0]);
                        ?? r14222222 = this.k;
                        r14222222.b(Message.a((String) C, (String) r2, r14222222.b(str7), 5), r3);
                        AppMonitorAdapter.commitAlarmFail(r5, str5, r2, str6, this.f17935b + e.toString());
                    }
                    try {
                        bVar2.b(Message.a(str15, str14, bVar2.b((String) null), 5), true);
                    } catch (Exception e10) {
                        e = e10;
                        C = str15;
                        str5 = str2;
                        str6 = str3;
                        r5 = str4;
                        r13 = obj3;
                        r2 = str12;
                        str7 = null;
                        ALog.e(this.l, r13, e, new Object[0]);
                        ?? r142222222 = this.k;
                        r142222222.b(Message.a((String) C, (String) r2, r142222222.b(str7), 5), r3);
                        AppMonitorAdapter.commitAlarmFail(r5, str5, r2, str6, this.f17935b + e.toString());
                    }
                }
                ALog.e(this.l, "handleMessage contorl ACK reqMessage is null", Constants.KEY_DATA_ID, str15);
                r13 = bArr5;
                r2 = bArr6;
                if (ALog.isPrintLog(ALog.Level.D)) {
                    ALog.d(this.l, "handleMessage not handled", AgooConstants.MESSAGE_BODY, new String(bArr6));
                    r13 = bArr5;
                    r2 = bArr6;
                }
            } else {
                r13 = bArr;
                str18 = str;
                r2 = bArr3;
                str19 = strA2;
            }
            r3 = 1;
            r3 = 1;
            if (iA == 1 && reqTypeValueOf == Message.ReqType.DATA) {
                if (str14 == null) {
                    com.taobao.accs.net.b bVar3 = this.k;
                    try {
                        try {
                            bVar3.b(Message.a(str15, str12, bVar3.b((String) null), 1), true);
                            return;
                        } catch (Exception e11) {
                            e = e11;
                            r2 = str12;
                            C = str15;
                            str5 = str2;
                            str6 = str3;
                            r5 = str4;
                            r13 = obj3;
                            str7 = null;
                            ALog.e(this.l, r13, e, new Object[0]);
                            ?? r1422222222 = this.k;
                            r1422222222.b(Message.a((String) C, (String) r2, r1422222222.b(str7), 5), r3);
                            AppMonitorAdapter.commitAlarmFail(r5, str5, r2, str6, this.f17935b + e.toString());
                        }
                    } catch (Exception e12) {
                        e = e12;
                        str7 = null;
                        C = str15;
                        str5 = str2;
                        str6 = str3;
                        r5 = str4;
                        r13 = obj3;
                        r2 = str12;
                    }
                } else {
                    try {
                        String[] strArrSplit = str14.split("\\|");
                        if (strArrSplit.length < 2) {
                            com.taobao.accs.net.b bVar4 = this.k;
                            try {
                                bVar4.b(Message.a(str15, str12, bVar4.b((String) null), 1), true);
                                return;
                            } catch (Exception e13) {
                                e = e13;
                                str7 = null;
                                r2 = str12;
                                C = str15;
                                str5 = str2;
                                str6 = str3;
                                r5 = str4;
                                r13 = obj3;
                            }
                        } else {
                            r3 = ALog.Level.D;
                            if (ALog.isPrintLog(r3)) {
                                ALog.d(this.l, "handleMessage onPush", "isBurstData", Boolean.valueOf(z));
                            }
                            com.taobao.accs.ut.a.d dVar = this.i;
                            if (dVar != null) {
                                dVar.a();
                            }
                            com.taobao.accs.ut.a.d dVar2 = new com.taobao.accs.ut.a.d();
                            this.i = dVar2;
                            dVar2.f18041c = String.valueOf(System.currentTimeMillis());
                            Context context = this.h;
                            r5 = 1;
                            str5 = strArrSplit[1];
                            C = UtilityImpl.c(context, str5);
                            try {
                                if (C != 0) {
                                    String str35 = strArrSplit.length >= 3 ? strArrSplit[2] : null;
                                    this.i.e = str35;
                                    String str36 = str16;
                                    str12 = str12;
                                    String str37 = str14;
                                    ?? r22 = r2;
                                    if (c(str36)) {
                                        com.taobao.accs.net.b bVar5 = this.k;
                                        str17 = null;
                                        bVar5.b(Message.a(str15, str35, bVar5.b((String) null), 2), true);
                                        ALog.e(this.l, "handleMessage msg duplicate", Constants.KEY_DATA_ID, str15);
                                        this.i.h = true;
                                        str23 = str19;
                                        str24 = str15;
                                        str20 = str4;
                                        str25 = str12;
                                        str26 = str37;
                                        z5 = z3;
                                        i6 = i5;
                                        j3 = j2;
                                        i7 = 1;
                                        j4 = 0;
                                        str27 = null;
                                    } else {
                                        if (z) {
                                            byte[] bArrA = a(str36, map3, r2);
                                            if (bArrA == null) {
                                                com.taobao.accs.net.b bVar6 = this.k;
                                                try {
                                                    bVar6.b(Message.a(str15, str35, bVar6.b((String) null), 1), true);
                                                    return;
                                                } catch (Exception e14) {
                                                    e = e14;
                                                    str7 = null;
                                                    obj4 = obj3;
                                                    C = str15;
                                                    str5 = str2;
                                                    str6 = str3;
                                                    r5 = str4;
                                                    r13 = obj4;
                                                    r2 = str12;
                                                    r3 = 1;
                                                    ALog.e(this.l, r13, e, new Object[0]);
                                                    ?? r14222222222 = this.k;
                                                    r14222222222.b(Message.a((String) C, (String) r2, r14222222222.b(str7), 5), r3);
                                                    AppMonitorAdapter.commitAlarmFail(r5, str5, r2, str6, this.f17935b + e.toString());
                                                }
                                            }
                                            r22 = bArrA;
                                            if (i == 1) {
                                                com.taobao.accs.utl.h hVar2 = new com.taobao.accs.utl.h(bArrA);
                                                byte[] bArrA2 = a(hVar2);
                                                if (ALog.isPrintLog(r3)) {
                                                    ALog.d(this.l, "handleMessage gzip completeOriData", Constants.KEY_DATA_ID, str36, "length", Integer.valueOf(bArrA2.length));
                                                }
                                                hVar2.close();
                                                r22 = bArrA2;
                                            }
                                        }
                                        d(str36);
                                        str20 = str4;
                                        try {
                                        } catch (Exception e15) {
                                            e = e15;
                                            String str38 = str20;
                                            String str39 = str15;
                                        }
                                        try {
                                            if (str20.equals(str35)) {
                                                ALog.e(this.l, "handleMessage try deliverMsg", Constants.KEY_DATA_ID, str15, obj2, strArrSplit[1], Constants.KEY_SERVICE_ID, str35);
                                            } else {
                                                if (ALog.isPrintLog(ALog.Level.I)) {
                                                    ALog.i(this.l, "handleMessage try deliverMsg", Constants.KEY_DATA_ID, str15, obj2, strArrSplit[1], Constants.KEY_SERVICE_ID, str35);
                                                }
                                                ?? intent = new Intent(Constants.ACTION_RECEIVE);
                                                intent.setPackage(strArrSplit[1]);
                                                intent.putExtra("command", 101);
                                                if (strArrSplit.length >= 3) {
                                                    intent.putExtra(Constants.KEY_SERVICE_ID, strArrSplit[2]);
                                                }
                                                if (strArrSplit.length < 4) {
                                                    str21 = strArrSplit[3];
                                                    intent.putExtra(Constants.KEY_USER_ID, str21);
                                                } else {
                                                    str21 = str12;
                                                }
                                                intent.putExtra("data", r22);
                                                intent.putExtra(Constants.KEY_DATA_ID, str15);
                                                intent.putExtra(Constants.KEY_PACKAGE_NAME, this.h.getPackageName());
                                                intent.putExtra(Constants.KEY_HOST, str18);
                                                intent.putExtra(Constants.KEY_CONN_TYPE, this.f17935b);
                                                z4 = z3;
                                                intent.putExtra(Constants.KEY_NEED_BUSINESS_ACK, z4);
                                                intent.putExtra(Constants.KEY_APP_KEY, this.k.i());
                                                intent.putExtra(Constants.KEY_CONFIG_TAG, this.k.m);
                                                NetPerformanceMonitor netPerformanceMonitor = new NetPerformanceMonitor();
                                                netPerformanceMonitor.setMsgType(4);
                                                netPerformanceMonitor.onReceiveData();
                                                intent.putExtra(Constants.KEY_MONIROT, netPerformanceMonitor);
                                                a(map3, intent);
                                                if (z4) {
                                                    str9 = str15;
                                                    str22 = str37;
                                                    j3 = j2;
                                                } else {
                                                    str9 = str15;
                                                    j3 = j2;
                                                    str22 = str37;
                                                    try {
                                                        a(intent, str19, str22, (short) j3);
                                                    } catch (Exception e16) {
                                                        e = e16;
                                                        str13 = str20;
                                                        str5 = str2;
                                                        str6 = str3;
                                                        r12 = obj3;
                                                        str10 = str12;
                                                        r1 = r12;
                                                        str11 = str13;
                                                        C = str9;
                                                        r13 = r1;
                                                        r2 = str10;
                                                        r5 = str11;
                                                        r3 = 1;
                                                        str7 = null;
                                                        ALog.e(this.l, r13, e, new Object[0]);
                                                        ?? r142222222222 = this.k;
                                                        r142222222222.b(Message.a((String) C, (String) r2, r142222222222.b(str7), 5), r3);
                                                        AppMonitorAdapter.commitAlarmFail(r5, str5, r2, str6, this.f17935b + e.toString());
                                                    }
                                                }
                                                Log.d("ACCS_TEST", "start to MsgDistribute.distribMessage");
                                                g.a(this.h, this.k, intent);
                                                UTMini uTMini = UTMini.getInstance();
                                                StringBuilder sb = new StringBuilder();
                                                sb.append("serviceId=");
                                                sb.append(str35);
                                                sb.append(" dataId=");
                                                String str40 = str9;
                                                sb.append(str40);
                                                uTMini.commitEvent(66001, "MsgToBussPush", "commandId=101", sb.toString(), 222);
                                                StringBuilder sb2 = new StringBuilder();
                                                String str41 = str22;
                                                sb2.append("1commandId=101serviceId=");
                                                sb2.append(str35);
                                                str23 = str19;
                                                j4 = 0;
                                                AppMonitorAdapter.commitCount(str20, BaseMonitor.COUNT_POINT_TO_BUSS, sb2.toString(), 0.0d);
                                                com.taobao.accs.ut.a.d dVar3 = this.i;
                                                dVar3.f18040b = str40;
                                                dVar3.i = str21;
                                                StringBuilder sb3 = new StringBuilder();
                                                sb3.append(r22 != 0 ? 0 : r22.length);
                                                sb3.append(str12);
                                                dVar3.f = sb3.toString();
                                                this.i.f18039a = UtilityImpl.getDeviceId(this.h);
                                                this.i.d = String.valueOf(System.currentTimeMillis());
                                                str24 = str40;
                                                str25 = str12;
                                                str26 = str41;
                                                z5 = z4;
                                                str27 = null;
                                                a(new TrafficsMonitor.a(str35, GlobalAppRuntimeInfo.isAppBackground(), str, r13.length));
                                                i6 = i5;
                                                i7 = 1;
                                            }
                                            a(new TrafficsMonitor.a(str35, GlobalAppRuntimeInfo.isAppBackground(), str, r13.length));
                                            i6 = i5;
                                            i7 = 1;
                                        } catch (Exception e17) {
                                            e = e17;
                                            r5 = str20;
                                            str5 = str2;
                                            str6 = str3;
                                            C = str24;
                                            r13 = obj3;
                                            r2 = str25;
                                            r3 = 1;
                                            str7 = str27;
                                            ALog.e(this.l, r13, e, new Object[0]);
                                            ?? r1422222222222 = this.k;
                                            r1422222222222.b(Message.a((String) C, (String) r2, r1422222222222.b(str7), 5), r3);
                                            AppMonitorAdapter.commitAlarmFail(r5, str5, r2, str6, this.f17935b + e.toString());
                                        }
                                        ?? intent2 = new Intent(Constants.ACTION_RECEIVE);
                                        intent2.setPackage(strArrSplit[1]);
                                        intent2.putExtra("command", 101);
                                        if (strArrSplit.length >= 3) {
                                        }
                                        if (strArrSplit.length < 4) {
                                        }
                                        intent2.putExtra("data", r22);
                                        intent2.putExtra(Constants.KEY_DATA_ID, str15);
                                        intent2.putExtra(Constants.KEY_PACKAGE_NAME, this.h.getPackageName());
                                        intent2.putExtra(Constants.KEY_HOST, str18);
                                        intent2.putExtra(Constants.KEY_CONN_TYPE, this.f17935b);
                                        z4 = z3;
                                        intent2.putExtra(Constants.KEY_NEED_BUSINESS_ACK, z4);
                                        intent2.putExtra(Constants.KEY_APP_KEY, this.k.i());
                                        intent2.putExtra(Constants.KEY_CONFIG_TAG, this.k.m);
                                        NetPerformanceMonitor netPerformanceMonitor2 = new NetPerformanceMonitor();
                                        netPerformanceMonitor2.setMsgType(4);
                                        netPerformanceMonitor2.onReceiveData();
                                        intent2.putExtra(Constants.KEY_MONIROT, netPerformanceMonitor2);
                                        a(map3, intent2);
                                        if (z4) {
                                        }
                                        Log.d("ACCS_TEST", "start to MsgDistribute.distribMessage");
                                        g.a(this.h, this.k, intent2);
                                        UTMini uTMini2 = UTMini.getInstance();
                                        StringBuilder sb4 = new StringBuilder();
                                        sb4.append("serviceId=");
                                        sb4.append(str35);
                                        sb4.append(" dataId=");
                                        String str402 = str9;
                                        sb4.append(str402);
                                        uTMini2.commitEvent(66001, "MsgToBussPush", "commandId=101", sb4.toString(), 222);
                                        StringBuilder sb22 = new StringBuilder();
                                        String str412 = str22;
                                        sb22.append("1commandId=101serviceId=");
                                        sb22.append(str35);
                                        str23 = str19;
                                        j4 = 0;
                                        AppMonitorAdapter.commitCount(str20, BaseMonitor.COUNT_POINT_TO_BUSS, sb22.toString(), 0.0d);
                                        com.taobao.accs.ut.a.d dVar32 = this.i;
                                        dVar32.f18040b = str402;
                                        dVar32.i = str21;
                                        StringBuilder sb32 = new StringBuilder();
                                        sb32.append(r22 != 0 ? 0 : r22.length);
                                        sb32.append(str12);
                                        dVar32.f = sb32.toString();
                                        this.i.f18039a = UtilityImpl.getDeviceId(this.h);
                                        this.i.d = String.valueOf(System.currentTimeMillis());
                                        str24 = str402;
                                        str25 = str12;
                                        str26 = str412;
                                        z5 = z4;
                                        str27 = null;
                                    }
                                    if (i6 == i7) {
                                        if (str20.equals(str35)) {
                                            try {
                                                str28 = this.l;
                                                objArr = new Object[2];
                                                objArr[0] = Constants.KEY_DATA_ID;
                                                r3 = 1;
                                            } catch (Exception e18) {
                                                e = e18;
                                                r5 = str20;
                                                str5 = str2;
                                                str6 = str3;
                                                C = str24;
                                                r13 = obj3;
                                                r2 = str25;
                                                str7 = str27;
                                            }
                                            try {
                                                objArr[1] = str24;
                                                ALog.e(str28, "handleMessage try sendAck dataId", objArr);
                                            } catch (Exception e19) {
                                                e = e19;
                                                r5 = str20;
                                                str5 = str2;
                                                str6 = str3;
                                                C = str24;
                                                r13 = obj3;
                                                r2 = str25;
                                                str7 = str27;
                                                ALog.e(this.l, r13, e, new Object[0]);
                                                ?? r14222222222222 = this.k;
                                                r14222222222222.b(Message.a((String) C, (String) r2, r14222222222222.b(str7), 5), r3);
                                                AppMonitorAdapter.commitAlarmFail(r5, str5, r2, str6, this.f17935b + e.toString());
                                            }
                                        } else {
                                            ALog.i(this.l, "handleMessage try sendAck dataId", Constants.KEY_DATA_ID, str24);
                                        }
                                        String str42 = str35;
                                        String str43 = str25;
                                        String str44 = str20;
                                        str5 = str2;
                                        Object obj7 = obj3;
                                        r3 = 1;
                                        r3 = 1;
                                        String str45 = str24;
                                        str6 = str3;
                                        boolean z7 = z5;
                                        Message messageA = Message.a(this.k, str26, str23, str24, false, (short) j3, str, map3);
                                        this.k.b(messageA, true);
                                        a(messageA.q, str42);
                                        r13 = obj7;
                                        r2 = str43;
                                        C = str45;
                                        r5 = str44;
                                        if (z7) {
                                            AppMonitorAdapter.commitCount(str44, BaseMonitor.COUNT_ACK, str43, 0.0d);
                                            r13 = obj7;
                                            r2 = str43;
                                            C = str45;
                                            r5 = str44;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                r2 = str12;
                                C = str15;
                                str5 = str2;
                                str6 = str3;
                                r5 = str4;
                                r13 = obj3;
                                r3 = 1;
                                r3 = 1;
                                ALog.e(this.l, "handleMessage not exist, unbind it", "package", strArrSplit[1]);
                                com.taobao.accs.net.b bVar7 = this.k;
                                str7 = null;
                                try {
                                    bVar7.b(Message.a((String) C, (String) r2, bVar7.b((String) null), 4), true);
                                    com.taobao.accs.net.b bVar8 = this.k;
                                    bVar8.b(Message.a(bVar8, strArrSplit[1]), true);
                                    r13 = r13;
                                    r2 = r2;
                                    C = C;
                                    r5 = r5;
                                    return;
                                } catch (Exception e20) {
                                    e = e20;
                                }
                            } catch (Exception e21) {
                                e = e21;
                                str7 = null;
                            }
                        }
                    } catch (Exception e22) {
                        e = e22;
                        String str46 = str12;
                        String str47 = str15;
                        str5 = str2;
                        str6 = str3;
                        String str48 = str4;
                    }
                    r3 = 1;
                }
                ALog.e(this.l, r13, e, new Object[0]);
                ?? r142222222222222 = this.k;
                r142222222222222.b(Message.a((String) C, (String) r2, r142222222222222.b(str7), 5), r3);
                AppMonitorAdapter.commitAlarmFail(r5, str5, r2, str6, this.f17935b + e.toString());
            }
        } catch (Exception e23) {
            ALog.e(this.l, "dataId read error " + e23.toString(), new Object[0]);
            hVar.close();
            AppMonitorAdapter.commitAlarmFail("accs", str2, "", str3, this.f17935b + "data id read error" + e23.toString());
        }
    }

    public Message b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f.remove(new Message.a(0, str));
    }

    private void b(Message message, ErrorCode errorCode) {
        if (message == null) {
            return;
        }
        String deviceId = UtilityImpl.getDeviceId(this.h);
        String str = System.currentTimeMillis() + "";
        boolean z = errorCode.getCodeInt() == AccsErrorCode.SUCCESS.getCodeInt();
        int iIntValue = message.t.intValue();
        if (iIntValue == 1) {
            com.taobao.accs.ut.a.a aVar = new com.taobao.accs.ut.a.a();
            aVar.f18030a = deviceId;
            aVar.f18031b = str;
            aVar.f18032c = z;
            aVar.a(errorCode);
            aVar.a();
            return;
        }
        if (iIntValue != 3) {
            return;
        }
        com.taobao.accs.ut.a.b bVar = new com.taobao.accs.ut.a.b();
        bVar.f18033a = deviceId;
        bVar.f18034b = str;
        bVar.f18035c = z;
        bVar.e = message.G;
        bVar.a(errorCode);
        bVar.a();
    }

    private byte[] a(InputStream inputStream) throws IOException {
        byte[] bArr;
        if (inputStream == null) {
            return null;
        }
        GZIPInputStream gZIPInputStream = new GZIPInputStream(inputStream);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                bArr = new byte[8192];
            } catch (Exception e) {
                ALog.e(this.l, "uncompress data error " + e.toString(), new Object[0]);
                AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, "", "1", this.f17935b + " uncompress data error " + e.toString());
                try {
                    gZIPInputStream.close();
                    byteArrayOutputStream.close();
                } catch (Exception unused) {
                }
                return null;
            }
        } finally {
            try {
                gZIPInputStream.close();
                byteArrayOutputStream.close();
            } catch (Exception unused2) {
            }
        }
        while (true) {
            int i = gZIPInputStream.read(bArr);
            if (i <= 0) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, i);
            gZIPInputStream.close();
            byteArrayOutputStream.close();
        }
        return byteArrayOutputStream.toByteArray();
    }

    private void a(Message message, byte[] bArr, byte[] bArr2, String str) {
        ErrorCode errorCode;
        JSONObject jSONObject;
        ErrorCode httpCode;
        JSONArray jSONArrayOptJSONArray;
        ErrorCode errorCode2 = AccsErrorCode.SUCCESS;
        try {
            try {
                jSONObject = new JSONObject(new String(bArr));
                if (ALog.isPrintLog(ALog.Level.D)) {
                    ALog.d(this.l, "handleControlMessage parse", BodyData.TYPE_JSON, jSONObject.toString());
                }
                httpCode = message.t.intValue() == 100 ? errorCode2 : AccsErrorCode.parseHttpCode(jSONObject.getInt("code"));
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            if (httpCode.getCodeInt() == errorCode2.getCodeInt()) {
                int iIntValue = message.t.intValue();
                if (iIntValue == 1) {
                    AccsState.getInstance().a(this.k.m, AccsState.BIND_APP_FROM_CACHE, Boolean.FALSE);
                    UtilityImpl.saveUtdid(Constants.SP_FILE_NAME, this.h);
                    try {
                        this.k.j().a(this.h.getPackageName());
                        JSONObject jSONObject2 = jSONObject.getJSONObject("data");
                        this.e = JsonUtility.getString(jSONObject2, Constants.KEY_DEVICE_TOKEN, null);
                        if (jSONObject2 != null && (jSONArrayOptJSONArray = jSONObject2.optJSONArray(Constants.KEY_PACKAGE_NAMES)) != null) {
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                String string = jSONArrayOptJSONArray.getString(i);
                                if (UtilityImpl.c(this.h, string)) {
                                    this.k.j().a(message.s);
                                } else {
                                    ALog.i(this.l, "unbind app", "pkg", string);
                                    com.taobao.accs.net.b bVar = this.k;
                                    bVar.b(Message.a(bVar, string), true);
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        ALog.i(this.l, "no token/invalid app", th3);
                    }
                } else if (iIntValue != 2) {
                    if (iIntValue == 100 && (this.k instanceof com.taobao.accs.net.j) && !message.n.equals(Constants.TARGET_SERVICE_ST)) {
                        ((com.taobao.accs.net.j) this.k).a(jSONObject);
                    }
                } else {
                    this.k.j().b(message.s);
                }
            } else if (httpCode.getCodeInt() == AccsErrorCode.APP_NOT_BIND.getCodeInt()) {
                this.k.j().b(message.s);
            }
            if (httpCode.getCodeInt() != AccsErrorCode.SUCCESS.getCodeInt()) {
                ALog.e(this.l, "handleControlMessage parse", BodyData.TYPE_JSON, jSONObject.toString());
            }
            errorCode = httpCode;
        } catch (Throwable th4) {
            th = th4;
            errorCode2 = httpCode;
            ALog.e(this.l, "handleControlMessage", th, new Object[0]);
            AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, "handleControlMessage", "", this.f17935b + th.toString());
            errorCode = errorCode2;
        }
        a(message, errorCode, null, bArr, null);
        a(new TrafficsMonitor.a(message.H, GlobalAppRuntimeInfo.isAppBackground(), str, bArr2.length));
    }

    private Map<Integer, String> a(com.taobao.accs.utl.h hVar) {
        HashMap map = null;
        if (hVar == null) {
            return null;
        }
        try {
            int iB = hVar.b();
            if (ALog.isPrintLog(ALog.Level.D)) {
                ALog.d(this.l, "extHeaderLen:" + iB, new Object[0]);
            }
            int i = 0;
            while (i < iB) {
                int iB2 = hVar.b();
                int i2 = (64512 & iB2) >> 10;
                int i3 = iB2 & Message.EXT_HEADER_VALUE_MAX_LEN;
                String strA = hVar.a(i3);
                i = i + 2 + i3;
                if (map == null) {
                    map = new HashMap();
                }
                map.put(Integer.valueOf(i2), strA);
                if (ALog.isPrintLog(ALog.Level.D)) {
                    ALog.d(this.l, "", "extHeaderType", Integer.valueOf(i2), "value", strA);
                }
            }
        } catch (Exception e) {
            ALog.e(this.l, "parseExtHeader", e, new Object[0]);
        }
        return map;
    }

    public void a(Message message, ErrorCode errorCode) {
        a(message, errorCode, null, null, null);
    }

    public void a(Message message, ErrorCode errorCode, Map<Integer, String> map) {
        a(message, errorCode, null, null, map);
    }

    public void a(Message message, ErrorCode errorCode, Message.ReqType reqType, byte[] bArr, Map<Integer, String> map) {
        ErrorCode errorCode2;
        byte[] bArr2;
        Map<Integer, String> map2;
        Message.ReqType reqType2;
        if (message.t != null && message.a() >= 0 && message.a() != 2) {
            String str = message.O;
            if (str != null) {
                this.f17934a.remove(str);
            }
            int iA = this.d.a(map, message.H);
            if (iA != 0) {
                if (iA == 2) {
                    errorCode2 = AccsErrorCode.SERVIER_HIGH_LIMIT;
                } else if (iA == 3) {
                    errorCode2 = AccsErrorCode.SERVIER_HIGH_LIMIT_BRUSH;
                } else {
                    errorCode2 = AccsErrorCode.SERVIER_LOW_LIMIT;
                }
                reqType2 = null;
                bArr2 = null;
                map2 = null;
            } else {
                errorCode2 = errorCode;
                bArr2 = bArr;
                map2 = map;
                reqType2 = reqType;
            }
            if (ALog.isPrintLog(ALog.Level.D)) {
                ALog.d(this.l, "onResult", "command", message.t, "erorcode", errorCode2);
            }
            if (message.t.intValue() == 102) {
                return;
            }
            if ((message.t.intValue() == 1 && errorCode2.getCodeInt() != AccsErrorCode.SUCCESS.getCodeInt()) || errorCode2.getCodeInt() == AccsErrorCode.APP_NOT_BIND.getCodeInt()) {
                this.k.j().b(message.s);
            }
            if (!message.e) {
                if (b(errorCode2) && message.t.intValue() != 100 && message.R <= Message.f17922a) {
                    message.T = System.currentTimeMillis();
                    int i = message.R + 1;
                    message.R = i;
                    ALog.d(this.l, "onResult", "retryTimes", Integer.valueOf(i));
                    this.k.b(message, true);
                } else {
                    Intent intentC = c(message);
                    intentC.putExtra(Constants.KEY_ERROR_OBJ, errorCode2);
                    Message.ReqType reqTypeValueOf = Message.ReqType.valueOf(3 & (message.k >> 13));
                    if (reqType2 == Message.ReqType.RES || reqTypeValueOf == Message.ReqType.REQ) {
                        intentC.putExtra(Constants.KEY_SEND_TYPE, Constants.SEND_TYPE_RES);
                    }
                    if (errorCode2.getCodeInt() == AccsErrorCode.SUCCESS.getCodeInt()) {
                        intentC.putExtra("data", bArr2);
                    }
                    intentC.putExtra(Constants.KEY_APP_KEY, this.k.f17984b);
                    intentC.putExtra(Constants.KEY_CONFIG_TAG, this.k.m);
                    a(map2, intentC);
                    g.a(this.h, this.k, intentC);
                    if (!TextUtils.isEmpty(message.H)) {
                        UTMini.getInstance().commitEvent(66001, "MsgToBuss0", "commandId=" + message.t, "serviceId=" + message.H + " errorCode=" + errorCode2 + " dataId=" + message.q, 222);
                        StringBuilder sb = new StringBuilder();
                        sb.append("1commandId=");
                        sb.append(message.t);
                        sb.append("serviceId=");
                        sb.append(message.H);
                        AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_TO_BUSS, sb.toString(), 0.0d);
                    }
                }
            } else {
                ALog.e(this.l, "onResult message is cancel", "command", message.t);
            }
            NetPerformanceMonitor netPerformanceMonitorE = message.e();
            if (netPerformanceMonitorE != null) {
                netPerformanceMonitorE.onToBizDate();
                URL url = message.f;
                String string = url == null ? null : url.toString();
                if (errorCode2.getCodeInt() == AccsErrorCode.SUCCESS.getCodeInt()) {
                    netPerformanceMonitorE.setRet(true);
                    if (message.R > 0) {
                        AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_RESEND, "succ", 0.0d);
                        AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_RESEND, "succ_" + message.R, 0.0d);
                    } else {
                        AppMonitorAdapter.commitAlarmSuccess("accs", BaseMonitor.ALARM_POINT_REQUEST, string);
                    }
                } else {
                    if (message.R > 0) {
                        AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_RESEND, "fail＿" + errorCode2, 0.0d);
                        AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_RESEND, "fail", 0.0d);
                    } else if (errorCode2.getCodeInt() != AccsErrorCode.NO_NETWORK.getCodeInt()) {
                        AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQUEST, string, UtilityImpl.a(errorCode2.getCodeInt()), this.f17935b + message.H + message.S);
                    }
                    netPerformanceMonitorE.setRet(false);
                    netPerformanceMonitorE.setFailReason(errorCode2);
                }
                AppMonitor.getInstance().commitStat(message.e());
            }
            b(message, errorCode2);
            return;
        }
        ALog.d(this.l, "onError, skip ping/ack", new Object[0]);
    }

    public void a() {
        ALog.d(this.l, "onSendPing", new Object[0]);
        synchronized (d.class) {
            this.g = true;
        }
    }

    public void a(Message message) {
        String str;
        Log.d("ACCS_TEST", "MessageHandler onSend");
        Message message2 = this.j;
        if (message2 != null && (str = message.O) != null && message.H != null && message2.O.equals(str) && this.j.H.equals(message.H)) {
            UTMini.getInstance().commitEvent(66001, "SEND_REPEAT", message.H, message.O, Long.valueOf(Thread.currentThread().getId()));
        }
        if (message.a() == -1 || message.a() == 2 || message.f17924c) {
            return;
        }
        this.f.put(message.d(), message);
    }

    public void a(ErrorCode errorCode) {
        this.g = false;
        Message.a[] aVarArr = (Message.a[]) this.f.keySet().toArray(new Message.a[0]);
        if (aVarArr.length > 0) {
            ALog.d(this.l, "onNetworkFail", new Object[0]);
            for (Message.a aVar : aVarArr) {
                Message messageRemove = this.f.remove(aVar);
                if (messageRemove != null) {
                    a(messageRemove, errorCode);
                }
            }
        }
    }

    public Message a(String str) {
        return this.f.get(new Message.a(0, str));
    }

    private byte[] a(String str, Map<Integer, String> map, byte[] bArr) {
        if (bArr != null) {
            try {
                if (bArr.length != 0) {
                    int i = Integer.parseInt(map.get(17));
                    int i2 = Integer.parseInt(map.get(16));
                    if (i2 <= 1) {
                        throw new RuntimeException("burstNums <= 1");
                    }
                    if (i >= 0 && i < i2) {
                        String str2 = map.get(18);
                        long j = 0;
                        try {
                            String str3 = map.get(15);
                            if (!TextUtils.isEmpty(str3)) {
                                j = Long.parseLong(str3);
                            }
                        } catch (Throwable th) {
                            ALog.w(this.l, "putBurstMessage", th, new Object[0]);
                        }
                        a aVar = this.n.get(str);
                        if (aVar == null) {
                            if (ALog.isPrintLog(ALog.Level.I)) {
                                ALog.i(this.l, "putBurstMessage", Constants.KEY_DATA_ID, str, "burstLength", Integer.valueOf(i2));
                            }
                            aVar = new a(str, i2, str2);
                            aVar.a(j);
                            this.n.put(str, aVar);
                        }
                        return aVar.a(i, i2, bArr);
                    }
                    throw new RuntimeException(String.format("burstNums:%s burstIndex:%s", Integer.valueOf(i2), Integer.valueOf(i)));
                }
            } catch (Throwable th2) {
                ALog.w(this.l, "putBurstMessage", th2, new Object[0]);
                return null;
            }
        }
        throw new RuntimeException("burstLength == 0");
    }

    private void a(Map<Integer, String> map, Intent intent) {
        if (map == null || intent == null) {
            return;
        }
        intent.putExtra(TaoBaseService.ExtraInfo.EXT_HEADER, (HashMap) map);
    }

    private void a(Intent intent, String str, String str2, short s) {
        if (intent != null) {
            if (!TextUtils.isEmpty(str)) {
                intent.putExtra("source", str);
            }
            if (!TextUtils.isEmpty(str2)) {
                intent.putExtra("target", str2);
            }
            intent.putExtra(Constants.KEY_FLAGS, s);
        }
    }

    private void a(String str, String str2) {
        com.taobao.accs.ut.a.e eVar = new com.taobao.accs.ut.a.e();
        eVar.f18042a = UtilityImpl.getDeviceId(this.h);
        eVar.f18044c = str;
        eVar.d = "" + System.currentTimeMillis();
        eVar.f = "";
        eVar.e = str2;
        eVar.f18043b = "";
        eVar.a();
    }

    public void a(TrafficsMonitor.a aVar) {
        try {
            ThreadPoolExecutorFactory.getScheduledExecutor().execute(new e(this, aVar));
        } catch (Throwable th) {
            ALog.e(this.l, "addTrafficsInfo", th, new Object[0]);
        }
    }
}
