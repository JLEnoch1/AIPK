package org.android.agoo.control;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.text.TextUtils;
import android.util.Log;
import anet.channel.appmonitor.AppMonitor;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.AdapterGlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.ut.monitor.NetPerformanceMonitor;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.OrangeAdapter;
import com.taobao.accs.utl.UTMini;
import com.taobao.accs.utl.Utils;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.common.Config;
import org.android.agoo.common.MsgDO;
import org.android.agoo.message.MessageService;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseIntentService extends Service {
    private static final String TAG = "BaseIntentService";
    private static final String msgStatus = "4";
    private AgooFactory agooFactory;
    private MessageService messageService;
    private NotifManager notifyManager;
    private Context mContext = null;
    private Messenger messenger = new Messenger(new h(this));

    private String getTrace(long j) {
        return "appkey|" + j + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + System.currentTimeMillis() + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + (TextUtils.isEmpty(null) ? "unknow" : null) + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + (TextUtils.isEmpty(null) ? "unknow" : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0167 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c1 A[Catch: all -> 0x031b, TryCatch #16 {all -> 0x031b, blocks: (B:33:0x00b1, B:35:0x00c1, B:36:0x0100, B:38:0x0129, B:40:0x0133, B:42:0x0145, B:44:0x014f, B:47:0x0161, B:52:0x0179, B:50:0x0170, B:32:0x00a9), top: B:145:0x00a9 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0129 A[Catch: all -> 0x031b, TryCatch #16 {all -> 0x031b, blocks: (B:33:0x00b1, B:35:0x00c1, B:36:0x0100, B:38:0x0129, B:40:0x0133, B:42:0x0145, B:44:0x014f, B:47:0x0161, B:52:0x0179, B:50:0x0170, B:32:0x00a9), top: B:145:0x00a9 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0179 A[Catch: all -> 0x031b, TRY_LEAVE, TryCatch #16 {all -> 0x031b, blocks: (B:33:0x00b1, B:35:0x00c1, B:36:0x0100, B:38:0x0129, B:40:0x0133, B:42:0x0145, B:44:0x014f, B:47:0x0161, B:52:0x0179, B:50:0x0170, B:32:0x00a9), top: B:145:0x00a9 }] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v4 */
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
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void handleRemoteMessage(Context context, Intent intent) {
        String str;
        String str2;
        String str3;
        String stringExtra;
        String str4;
        String string;
        Object[] objArr;
        String str5;
        TaoBaseService.ExtraInfo extraInfo;
        String str6;
        String str7;
        int i;
        String strIsEmpty;
        Bundle bundleExtra;
        String stringExtra2;
        try {
            String stringExtra3 = intent.getStringExtra("id");
            String stringExtra4 = intent.getStringExtra(AgooConstants.MESSAGE_BODY);
            String stringExtra5 = intent.getStringExtra("type");
            String stringExtra6 = intent.getStringExtra(AgooConstants.MESSAGE_SOURCE);
            String stringExtra7 = intent.getStringExtra(AgooConstants.MESSAGE_REPORT);
            String stringExtra8 = intent.getStringExtra(AgooConstants.MESSAGE_ENCRYPTED);
            String stringExtra9 = intent.getStringExtra("extData");
            try {
                String stringExtra10 = intent.getStringExtra(AgooConstants.MESSAGE_ORI);
                try {
                    getTrace(intent.getLongExtra(AgooConstants.MESSAGE_TRACE, -1L));
                    bundleExtra = intent.getBundleExtra(AgooConstants.MESSAGE_AGOO_BUNDLE);
                    stringExtra = intent.getStringExtra("source");
                    try {
                        if (TextUtils.isEmpty(stringExtra)) {
                            stringExtra = "oldsdk";
                        }
                        try {
                            stringExtra2 = intent.getStringExtra(AgooConstants.MESSAGE_FROM_APPKEY);
                        } catch (Throwable th) {
                            th = th;
                            try {
                                StringBuilder sb = new StringBuilder();
                                str4 = stringExtra;
                                sb.append("_trace,t=");
                                sb.append(th);
                                string = sb.toString();
                                objArr = new Object[0];
                                str3 = TAG;
                            } catch (Throwable th2) {
                                th = th2;
                                str = BaseMonitor.COUNT_AGOO_ARRIVE;
                                str2 = "accs";
                                str3 = TAG;
                            }
                            try {
                                ALog.e(str3, string, objArr);
                                str5 = "messageId=";
                                extraInfo = null;
                                str6 = null;
                            } catch (Throwable th3) {
                                th = th3;
                                str = BaseMonitor.COUNT_AGOO_ARRIVE;
                                str2 = "accs";
                                AppMonitorAdapter.commitCount(str2, str, "arrive_exception" + th.toString(), 0.0d);
                                Log.d(str3, "handleRemoteMessage error: " + Log.getStackTraceString(th));
                                return;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    stringExtra = null;
                }
                if (bundleExtra != null) {
                    str4 = stringExtra;
                    try {
                        extraInfo = (TaoBaseService.ExtraInfo) bundleExtra.getSerializable(AgooConstants.MESSAGE_ACCS_EXTRA);
                    } catch (Throwable unused) {
                        extraInfo = null;
                    }
                    str3 = TAG;
                    str5 = "messageId=";
                    str6 = stringExtra2;
                    String str8 = str4;
                    if (ALog.isPrintLog(ALog.Level.I)) {
                        ALog.i(str3, "handleRemoteMessage", "message", stringExtra4, "source", stringExtra6, "msgId", stringExtra3, "utdid", AdapterUtilityImpl.getDeviceId(context), "fromPkg", str8, AgooConstants.MESSAGE_FROM_APPKEY, str6);
                    }
                    MsgDO msgDO = new MsgDO();
                    msgDO.msgIds = stringExtra3;
                    msgDO.extData = stringExtra9;
                    msgDO.messageSource = stringExtra6;
                    msgDO.msgStatus = "4";
                    msgDO.reportStr = stringExtra7;
                    msgDO.fromPkg = str8;
                    msgDO.fromAppkey = str6;
                    msgDO.isStartProc = AdapterGlobalClientInfo.isFirstStartProc();
                    msgDO.notifyEnable = AdapterUtilityImpl.isNotificationEnabled(this.mContext);
                    if (!TextUtils.isEmpty(stringExtra4)) {
                        if (!Integer.toString(4).equals(stringExtra8)) {
                            ALog.e(str3, "msg encrypted flag not exist~~", new Object[0]);
                            try {
                                msgDO.errorCode = AgooConstants.REPORT_NOT_ENCRYPT;
                                this.notifyManager.report(msgDO, extraInfo);
                                return;
                            } catch (Throwable unused2) {
                                return;
                            }
                        }
                        ALog.i(str3, "message is encrypted, attempt to decrypt msg", new Object[0]);
                        stringExtra4 = AgooFactory.parseEncryptedMsg(stringExtra4);
                        if (TextUtils.isEmpty(stringExtra4)) {
                            msgDO.errorCode = AgooConstants.REPORT_ENCRYPT_FAIL;
                            this.notifyManager.handlerACKMessage(msgDO, extraInfo);
                            return;
                        }
                    }
                    if (!TextUtils.isEmpty(stringExtra4)) {
                        try {
                            msgDO.errorCode = AgooConstants.REPORT_MESSAGE_NULL;
                            this.notifyManager.report(msgDO, extraInfo);
                        } catch (Throwable unused3) {
                        }
                        ALog.e(str3, "handleMessage--->[null]", new Object[0]);
                        return;
                    }
                    intent.putExtra(AgooConstants.MESSAGE_BODY, stringExtra4);
                    try {
                        this.notifyManager.report(msgDO, extraInfo);
                        this.messageService.a(stringExtra3, stringExtra10, "0");
                        UTMini uTMini = UTMini.getInstance();
                        String[] strArr = new String[2];
                        strArr[0] = null;
                        StringBuilder sb2 = new StringBuilder();
                        str7 = str5;
                        try {
                            sb2.append(str7);
                            sb2.append(msgDO.msgIds);
                            strArr[1] = sb2.toString();
                            uTMini.commitEvent(19999, UTMini.PAGE_AGOO, BaseMonitor.COUNT_AGOO_ARRIVE_ID, (Object) null, (Object) null, strArr);
                            str = BaseMonitor.COUNT_AGOO_ARRIVE;
                            str2 = "accs";
                            try {
                                AppMonitorAdapter.commitCount(str2, str, "arrive", 0.0d);
                            } catch (Throwable th6) {
                                th = th6;
                                try {
                                    ALog.e(str3, "report message Throwable--->t=" + th.toString(), new Object[0]);
                                } catch (Throwable th7) {
                                    th = th7;
                                    AppMonitorAdapter.commitCount(str2, str, "arrive_exception" + th.toString(), 0.0d);
                                    Log.d(str3, "handleRemoteMessage error: " + Log.getStackTraceString(th));
                                    return;
                                }
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            str = BaseMonitor.COUNT_AGOO_ARRIVE;
                            str2 = "accs";
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        str = BaseMonitor.COUNT_AGOO_ARRIVE;
                        str2 = "accs";
                        str7 = str5;
                    }
                    if (this.messageService.a(stringExtra3)) {
                        if (ALog.isPrintLog(ALog.Level.I)) {
                            ALog.i(str3, "handleRemoteMessage hasMessageDuplicate,messageId=" + stringExtra3 + ",utdid=" + AdapterUtilityImpl.getDeviceId(context), new Object[0]);
                        }
                        AppMonitorAdapter.commitCount(str2, str, "arrive_dup", 0.0d);
                        return;
                    }
                    if (ALog.isPrintLog(ALog.Level.I)) {
                        ALog.i(str3, "handleMessage--->[" + stringExtra4 + "],[" + stringExtra6 + "]", new Object[0]);
                    }
                    try {
                        i = Integer.parseInt(intent.getStringExtra(AgooConstants.MESSAGE_NOTIFICATION));
                    } catch (Throwable unused4) {
                        i = -1;
                    }
                    String name = "";
                    try {
                        String stringExtra11 = intent.getStringExtra(AgooConstants.MESSAGE_HAS_TEST);
                        strIsEmpty = TextUtils.isEmpty(stringExtra11);
                        try {
                            if (strIsEmpty == 0 && TextUtils.equals(stringExtra11, "1")) {
                                this.messageService.a(stringExtra3, stringExtra4, stringExtra5, i);
                                AppMonitorAdapter.commitCount(str2, str, "arrive_test", 0.0d);
                                Log.d(str3, "message has test returned, messageId: " + stringExtra3);
                                return;
                            }
                            strIsEmpty = stringExtra5;
                            name = getClass().getName();
                        } catch (Throwable unused5) {
                        }
                    } catch (Throwable unused6) {
                        strIsEmpty = stringExtra5;
                    }
                    if (AgooFactory.getInstance(this.mContext).isCacheMessageEnabled()) {
                        this.messageService.a(stringExtra3, stringExtra4, strIsEmpty, i);
                    }
                    UTMini.getInstance().commitEvent(19999, UTMini.PAGE_AGOO, BaseMonitor.COUNT_AGOO_ARRIVE_REAL_ID, (Object) null, (Object) null, null, str7 + msgDO.msgIds);
                    AppMonitorAdapter.commitCount(str2, str, "arrive_real_" + name, 0.0d);
                    NetPerformanceMonitor netPerformanceMonitor = (NetPerformanceMonitor) intent.getSerializableExtra(Constants.KEY_MONIROT);
                    if (netPerformanceMonitor != null) {
                        netPerformanceMonitor.onToAgooTime();
                        AppMonitor.getInstance().commitStat(netPerformanceMonitor);
                    }
                    Log.d(str3, "before onMessage");
                    onMessage(context, intent);
                    return;
                }
                str4 = stringExtra;
                extraInfo = null;
                str3 = TAG;
                str5 = "messageId=";
                str6 = stringExtra2;
                String str82 = str4;
                if (ALog.isPrintLog(ALog.Level.I)) {
                }
                MsgDO msgDO2 = new MsgDO();
                msgDO2.msgIds = stringExtra3;
                msgDO2.extData = stringExtra9;
                msgDO2.messageSource = stringExtra6;
                msgDO2.msgStatus = "4";
                msgDO2.reportStr = stringExtra7;
                msgDO2.fromPkg = str82;
                msgDO2.fromAppkey = str6;
                msgDO2.isStartProc = AdapterGlobalClientInfo.isFirstStartProc();
                msgDO2.notifyEnable = AdapterUtilityImpl.isNotificationEnabled(this.mContext);
                if (!TextUtils.isEmpty(stringExtra4)) {
                }
                if (!TextUtils.isEmpty(stringExtra4)) {
                }
            } catch (Throwable th10) {
                th = th10;
                str2 = "accs";
                str3 = TAG;
                str = BaseMonitor.COUNT_AGOO_ARRIVE;
            }
        } catch (Throwable th11) {
            th = th11;
            str = BaseMonitor.COUNT_AGOO_ARRIVE;
            str2 = "accs";
            str3 = TAG;
        }
    }

    private void handleRemovePackage(Context context, Intent intent) {
        if (intent == null || context == null) {
            return;
        }
        Uri data = intent.getData();
        String schemeSpecificPart = data != null ? data.getSchemeSpecificPart() : null;
        if (TextUtils.isEmpty(schemeSpecificPart)) {
            return;
        }
        boolean booleanExtra = intent.getBooleanExtra("android.intent.extra.REPLACING", false);
        if (ALog.isPrintLog(ALog.Level.D)) {
            ALog.d(TAG, "handleRemovePackage---->[replacing:" + booleanExtra + "],uninstallPack=" + schemeSpecificPart, new Object[0]);
        }
        if (booleanExtra) {
            return;
        }
        this.notifyManager.doUninstall(schemeSpecificPart, booleanExtra);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        if (OrangeAdapter.isBindService(this) && Utils.isTarget26(this)) {
            getApplicationContext().bindService(new Intent(this, getClass()), new j(this), 1);
        }
        return this.messenger.getBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        ThreadPoolExecutorFactory.execute(new k(this));
    }

    @Deprecated
    protected abstract void onError(Context context, String str);

    protected void onHandleIntent(Intent intent) {
        this.mContext = getApplicationContext();
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            return;
        }
        ALog.i(TAG, "onHandleIntent,action=" + action, new Object[0]);
        try {
            if (action.equals("org.agoo.android.intent.action.RECEIVE")) {
                handleRemoteMessage(this.mContext, intent);
            } else if (TextUtils.equals(action, "org.agoo.android.intent.action.REPORT")) {
                try {
                    ALog.i(TAG, "is report cache msg,Config.isReportCacheMsg(mContext)=" + Config.e(this.mContext), new Object[0]);
                    if (Config.e(this.mContext) && AdapterUtilityImpl.isNetworkConnected(this.mContext)) {
                        Config.f(this.mContext);
                        this.agooFactory.reportCacheMsg();
                        this.messageService.deleteCacheMessage();
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (ALog.isPrintLog(ALog.Level.I)) {
                        ALog.i(TAG, "is clear all msg=" + Config.b(this.mContext, jCurrentTimeMillis), new Object[0]);
                    }
                    if (Config.b(this.mContext, jCurrentTimeMillis)) {
                        Config.a(this.mContext, jCurrentTimeMillis);
                        this.messageService.deleteCacheMessage();
                    }
                } catch (Throwable th) {
                    ALog.e(TAG, "reportCacheMsg", th, new Object[0]);
                }
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    protected abstract void onMessage(Context context, Intent intent);

    @Deprecated
    protected abstract void onRegistered(Context context, String str);

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        ThreadPoolExecutorFactory.execute(new l(this, intent));
        return 2;
    }
}
