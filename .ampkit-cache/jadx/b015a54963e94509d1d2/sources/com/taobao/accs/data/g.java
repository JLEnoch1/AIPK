package com.taobao.accs.data;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.sdk.android.error.ErrorCode;
import com.taobao.accs.AccsErrorCode;
import com.taobao.accs.IAppReceiver;
import com.taobao.accs.base.AccsAbstractDataListener;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.dispatch.IntentDispatch;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.UTMini;
import com.taobao.accs.utl.UtilityImpl;
import com.vivo.push.PushClientConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile g f17940a;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02b2  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(Context context, com.taobao.accs.net.b bVar, Intent intent) {
        String str;
        Object obj;
        String str2;
        Object obj2;
        char c2;
        String str3;
        String str4;
        char c3;
        int i;
        int i2;
        int intExtra;
        int i3;
        String stringExtra;
        String stringExtra2;
        ErrorCode errorCode;
        int i4;
        String stringExtra3 = intent.getStringExtra(Constants.KEY_DATA_ID);
        String stringExtra4 = intent.getStringExtra(Constants.KEY_SERVICE_ID);
        String action = intent.getAction();
        if (ALog.isPrintLog(ALog.Level.D)) {
            ALog.d("MsgDistribute", "distribute ready", com.umeng.ccg.a.z, action, Constants.KEY_DATA_ID, stringExtra3, Constants.KEY_SERVICE_ID, stringExtra4);
        }
        if (TextUtils.isEmpty(action)) {
            if (bVar != null) {
                bVar.b(Message.a(stringExtra3, stringExtra4, bVar.b((String) null), 3), true);
            }
            ALog.e("MsgDistribute", "action null", new Object[0]);
            UTMini.getInstance().commitEvent(66001, "MsgToBuss9", "action null", 222);
            return;
        }
        try {
        } catch (Throwable th) {
            th = th;
            str = stringExtra4;
            obj = Constants.KEY_SERVICE_ID;
            str2 = "accs";
            obj2 = Constants.KEY_DATA_ID;
            c2 = 2;
            str3 = "MsgDistribute";
            str4 = null;
            c3 = 0;
        }
        if (!TextUtils.equals(action, Constants.ACTION_RECEIVE)) {
            obj = Constants.KEY_SERVICE_ID;
            str2 = "accs";
            obj2 = Constants.KEY_DATA_ID;
            c2 = 2;
            str3 = "MsgDistribute";
            str4 = null;
            if (bVar != null) {
                try {
                    str = stringExtra4;
                    try {
                        bVar.b(Message.a(stringExtra3, str, bVar.b((String) null), 5), true);
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    str = stringExtra4;
                }
            } else {
                str = stringExtra4;
            }
            c3 = 0;
            try {
                ALog.e(str3, "distribMessage action error", new Object[0]);
                UTMini.getInstance().commitEvent(66001, "MsgToBuss10", action, 222);
                return;
            } catch (Throwable th4) {
                th = th4;
                i2 = 4;
                i = 0;
                Object[] objArr = new Object[i2];
                objArr[c3] = obj2;
                objArr[1] = stringExtra3;
                objArr[c2] = obj;
                objArr[3] = str;
                ALog.e(str3, "distribMessage", th, objArr);
                if (bVar != null) {
                }
                AppMonitorAdapter.commitAlarmFail(str2, BaseMonitor.ALARM_POINT_REQ_ERROR, str, "1", "distribute error " + i + UtilityImpl.a(th));
            }
        }
        try {
            intExtra = intent.getIntExtra("command", -1);
            try {
                stringExtra = intent.getStringExtra(Constants.KEY_USER_ID);
                ErrorCode errorCode2 = Constants.getErrorCode(intent);
                try {
                    String stringExtra5 = intent.getStringExtra(Constants.KEY_APP_KEY);
                    stringExtra2 = intent.getStringExtra(Constants.KEY_CONFIG_TAG);
                    if (intent.getPackage() == null) {
                        try {
                            intent.setPackage(context.getPackageName());
                        } catch (Throwable th5) {
                            th = th5;
                            i = intExtra;
                            str = stringExtra4;
                            obj = Constants.KEY_SERVICE_ID;
                            str2 = "accs";
                            obj2 = Constants.KEY_DATA_ID;
                            i2 = 4;
                            str4 = null;
                            c2 = 2;
                            str3 = "MsgDistribute";
                            c3 = 0;
                        }
                    }
                    if ("accs".equals(stringExtra4)) {
                        errorCode = errorCode2;
                        ALog.i("MsgDistribute", "distribute start", "appkey", stringExtra5, "config", stringExtra2);
                    } else {
                        errorCode = errorCode2;
                        ALog.d("MsgDistribute", "distribute start", "appkey", stringExtra5, "config", stringExtra2);
                    }
                } catch (Throwable th6) {
                    th = th6;
                    i3 = intExtra;
                    obj = Constants.KEY_SERVICE_ID;
                    str2 = "accs";
                    obj2 = Constants.KEY_DATA_ID;
                    str4 = null;
                    c2 = 2;
                    str3 = "MsgDistribute";
                }
            } catch (Throwable th7) {
                th = th7;
                i3 = intExtra;
                obj = Constants.KEY_SERVICE_ID;
                str2 = "accs";
                obj2 = Constants.KEY_DATA_ID;
                c2 = 2;
                str3 = "MsgDistribute";
                str4 = null;
            }
        } catch (Throwable th8) {
            th = th8;
            obj = Constants.KEY_SERVICE_ID;
            str2 = "accs";
            obj2 = Constants.KEY_DATA_ID;
            c2 = 2;
            str3 = "MsgDistribute";
            str4 = null;
            str = stringExtra4;
            i2 = 4;
            c3 = 0;
            i = 0;
        }
        if (a(intent)) {
            ALog.w("MsgDistribute", "routingMsgAck, should not happen!", new Object[0]);
            return;
        }
        if (intExtra < 0) {
            if (bVar != null) {
                try {
                    bVar.b(Message.a(stringExtra3, stringExtra4, bVar.b((String) null), 3), true);
                } catch (Throwable th9) {
                    th = th9;
                    i = intExtra;
                    str = stringExtra4;
                    obj = Constants.KEY_SERVICE_ID;
                    str2 = "accs";
                    obj2 = Constants.KEY_DATA_ID;
                    c2 = 2;
                    str4 = null;
                    str3 = "MsgDistribute";
                }
            }
            ALog.e("MsgDistribute", "command error:" + intExtra, Constants.KEY_SERVICE_ID, stringExtra4);
            return;
        }
        try {
            if (a(intExtra, stringExtra4)) {
                if (bVar != null) {
                    bVar.b(Message.a(stringExtra3, stringExtra4, bVar.b((String) null), 3), true);
                }
                ALog.e("MsgDistribute", "check space failed", new Object[0]);
                return;
            }
            try {
                if (b(context, intent)) {
                    ALog.w("MsgDistribute", "routingMsg, should not happen!", new Object[0]);
                    return;
                }
                ArrayList<IAppReceiver> arrayListA = !TextUtils.isEmpty(stringExtra2) ? com.taobao.accs.client.a.a().a(stringExtra2) : null;
                str2 = "accs";
                str3 = "MsgDistribute";
                obj2 = Constants.KEY_DATA_ID;
                c2 = 2;
                try {
                    if (a(context, stringExtra4, stringExtra3, intent, arrayListA)) {
                        return;
                    }
                    Log.d("ACCS_TEST", "handleControlMsg");
                    str4 = null;
                    ArrayList<IAppReceiver> arrayList = arrayListA;
                    obj = Constants.KEY_SERVICE_ID;
                    try {
                        a(intent, stringExtra2, intExtra, stringExtra, stringExtra4, stringExtra3, arrayList, errorCode);
                        if (!TextUtils.isEmpty(stringExtra4)) {
                            try {
                                a(context, bVar, arrayListA, intent, stringExtra4, stringExtra3, intExtra, errorCode);
                                return;
                            } catch (Throwable th10) {
                                th = th10;
                                i = intExtra;
                                str = stringExtra4;
                                i2 = 4;
                                c3 = 0;
                                Object[] objArr2 = new Object[i2];
                                objArr2[c3] = obj2;
                                objArr2[1] = stringExtra3;
                                objArr2[c2] = obj;
                                objArr2[3] = str;
                                ALog.e(str3, "distribMessage", th, objArr2);
                                if (bVar != null) {
                                }
                                AppMonitorAdapter.commitAlarmFail(str2, BaseMonitor.ALARM_POINT_REQ_ERROR, str, "1", "distribute error " + i + UtilityImpl.a(th));
                            }
                        }
                        i4 = intExtra;
                        try {
                            a(context, intent, i4, errorCode);
                            return;
                        } catch (Throwable th11) {
                            th = th11;
                            i = i4;
                            str = stringExtra4;
                            i2 = 4;
                            c3 = 0;
                            Object[] objArr22 = new Object[i2];
                            objArr22[c3] = obj2;
                            objArr22[1] = stringExtra3;
                            objArr22[c2] = obj;
                            objArr22[3] = str;
                            ALog.e(str3, "distribMessage", th, objArr22);
                            if (bVar != null) {
                            }
                            AppMonitorAdapter.commitAlarmFail(str2, BaseMonitor.ALARM_POINT_REQ_ERROR, str, "1", "distribute error " + i + UtilityImpl.a(th));
                        }
                    } catch (Throwable th12) {
                        th = th12;
                        i4 = intExtra;
                    }
                } catch (Throwable th13) {
                    th = th13;
                    str4 = null;
                    obj = Constants.KEY_SERVICE_ID;
                    i3 = intExtra;
                    i = i3;
                    str = stringExtra4;
                }
            } catch (Throwable th14) {
                th = th14;
                i3 = intExtra;
                obj = Constants.KEY_SERVICE_ID;
                str2 = "accs";
                obj2 = Constants.KEY_DATA_ID;
                c2 = 2;
                str3 = "MsgDistribute";
                str4 = null;
            }
        } catch (Throwable th15) {
            th = th15;
            obj = Constants.KEY_SERVICE_ID;
            str2 = "accs";
            obj2 = Constants.KEY_DATA_ID;
            i2 = 4;
            c2 = 2;
            str3 = "MsgDistribute";
            str4 = "distribute start";
            c3 = 0;
            i = intExtra;
            str = stringExtra4;
        }
        i2 = 4;
        c3 = 0;
        Object[] objArr222 = new Object[i2];
        objArr222[c3] = obj2;
        objArr222[1] = stringExtra3;
        objArr222[c2] = obj;
        objArr222[3] = str;
        ALog.e(str3, "distribMessage", th, objArr222);
        if (bVar != null) {
            bVar.b(Message.a(stringExtra3, str, bVar.b(str4), 3), true);
        }
        AppMonitorAdapter.commitAlarmFail(str2, BaseMonitor.ALARM_POINT_REQ_ERROR, str, "1", "distribute error " + i + UtilityImpl.a(th));
        i = i3;
        str = stringExtra4;
        i2 = 4;
        c3 = 0;
        Object[] objArr2222 = new Object[i2];
        objArr2222[c3] = obj2;
        objArr2222[1] = stringExtra3;
        objArr2222[c2] = obj;
        objArr2222[3] = str;
        ALog.e(str3, "distribMessage", th, objArr2222);
        if (bVar != null) {
        }
        AppMonitorAdapter.commitAlarmFail(str2, BaseMonitor.ALARM_POINT_REQ_ERROR, str, "1", "distribute error " + i + UtilityImpl.a(th));
        i2 = 4;
        c3 = 0;
        i = 0;
        Object[] objArr22222 = new Object[i2];
        objArr22222[c3] = obj2;
        objArr22222[1] = stringExtra3;
        objArr22222[c2] = obj;
        objArr22222[3] = str;
        ALog.e(str3, "distribMessage", th, objArr22222);
        if (bVar != null) {
        }
        AppMonitorAdapter.commitAlarmFail(str2, BaseMonitor.ALARM_POINT_REQ_ERROR, str, "1", "distribute error " + i + UtilityImpl.a(th));
    }

    public static g a() {
        if (f17940a == null) {
            synchronized (g.class) {
                if (f17940a == null) {
                    f17940a = new g();
                }
            }
        }
        return f17940a;
    }

    public static void a(Context context, Intent intent) {
        a(context, null, intent);
    }

    public static void a(Context context, com.taobao.accs.net.b bVar, Intent intent) {
        try {
            ThreadPoolExecutorFactory.getScheduledExecutor().execute(new h(context, bVar, intent));
        } catch (Throwable th) {
            if (bVar != null && intent != null) {
                String stringExtra = intent.getStringExtra(Constants.KEY_CONFIG_TAG);
                String stringExtra2 = intent.getStringExtra(Constants.KEY_DATA_ID);
                if (!TextUtils.isEmpty(stringExtra) && !TextUtils.isEmpty(stringExtra2)) {
                    bVar.b(Message.a(stringExtra2, intent.getStringExtra(Constants.KEY_SERVICE_ID), bVar.b((String) null), 3), true);
                }
            }
            ALog.e("MsgDistribute", "distribMessage", th, new Object[0]);
            UTMini.getInstance().commitEvent(66001, "MsgToBuss8", "distribMessage" + th.toString(), 222);
        }
    }

    protected boolean a(int i, String str) {
        if (i == 100 || GlobalClientInfo.AGOO_SERVICE_ID.equals(str)) {
            return false;
        }
        long jC = UtilityImpl.c();
        if (jC == -1 || jC > 5242880) {
            return false;
        }
        AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, str, "1", "space low " + jC);
        ALog.e("MsgDistribute", "user space low, don't distribute", "size", Long.valueOf(jC), Constants.KEY_SERVICE_ID, str);
        return true;
    }

    protected boolean a(Context context, String str, String str2, Intent intent, ArrayList<IAppReceiver> arrayList) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            String service = null;
            if (arrayList != null) {
                Iterator<IAppReceiver> it = arrayList.iterator();
                while (it.hasNext()) {
                    service = it.next().getService(str);
                    if (!TextUtils.isEmpty(service)) {
                        break;
                    }
                }
            }
            if (TextUtils.isEmpty(service)) {
                service = GlobalClientInfo.getInstance(context).getService(str);
            }
            if (!TextUtils.isEmpty(service) || AdapterUtilityImpl.isTargetProcess(context)) {
                return false;
            }
            if ("accs".equals(str)) {
                ALog.e("MsgDistribute", "start MsgDistributeService", Constants.KEY_DATA_ID, str2);
            } else {
                ALog.i("MsgDistribute", "start MsgDistributeService", Constants.KEY_DATA_ID, str2);
            }
            intent.setClassName(intent.getPackage(), b());
            IntentDispatch.dispatchIntent(context, intent, b());
            return true;
        } catch (Throwable th) {
            ALog.e("MsgDistribute", "handleMsgInChannelProcess", th, new Object[0]);
            return false;
        }
    }

    private void a(Intent intent, String str, int i, String str2, String str3, String str4, ArrayList<IAppReceiver> arrayList, ErrorCode errorCode) {
        int i2;
        int i3;
        if (ALog.isPrintLog(ALog.Level.D)) {
            ALog.d("MsgDistribute", "handleControlMsg", Constants.KEY_CONFIG_TAG, str, Constants.KEY_DATA_ID, str4, Constants.KEY_SERVICE_ID, str3, "command", Integer.valueOf(i), "errorCode", errorCode);
            if (arrayList != null) {
                Iterator<IAppReceiver> it = arrayList.iterator();
                while (it.hasNext()) {
                    IAppReceiver next = it.next();
                    Object[] objArr = new Object[2];
                    objArr[0] = "appReceiver";
                    objArr[1] = next == null ? null : next.getClass().getName();
                    ALog.d("MsgDistribute", "handleControlMsg", objArr);
                }
            }
        }
        if (errorCode.getCodeInt() == AccsErrorCode.SUCCESS.getCodeInt() || i == 103 || i == 101) {
            i2 = 2;
            i3 = 3;
        } else {
            i2 = 2;
            i3 = 3;
            ALog.e("MsgDistribute", "handleControlMsg", "command", Integer.valueOf(i), "errorCode", errorCode);
        }
        if (arrayList != null) {
            if (i == 1) {
                ALog.d("MsgDistribute", "onBindApp", "code", errorCode);
                Log.d("ACCS_TEST", "onBindApp code: " + errorCode);
                Iterator<IAppReceiver> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    com.taobao.accs.utl.c.a(errorCode, it2.next(), null);
                }
            } else if (i == i2) {
                ALog.d("MsgDistribute", "onUnbindApp", "code", errorCode);
                Iterator<IAppReceiver> it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    com.taobao.accs.utl.c.a(errorCode, it3.next());
                }
            } else if (i == i3) {
                ALog.d("MsgDistribute", "onBindUser", "code", errorCode);
                Iterator<IAppReceiver> it4 = arrayList.iterator();
                while (it4.hasNext()) {
                    com.taobao.accs.utl.c.b(errorCode, it4.next(), str2);
                }
            } else if (i == 4) {
                ALog.d("MsgDistribute", "onUnbindUser", "code", errorCode);
                Iterator<IAppReceiver> it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    com.taobao.accs.utl.c.b(errorCode, it5.next());
                }
            } else if (i != 100) {
                if (i == 101 && TextUtils.isEmpty(str3)) {
                    ALog.d("MsgDistribute", "handleControlMsg serviceId isEmpty", new Object[0]);
                    byte[] byteArrayExtra = intent.getByteArrayExtra("data");
                    if (byteArrayExtra != null) {
                        ALog.d("MsgDistribute", "onData", "code", errorCode);
                        Iterator<IAppReceiver> it6 = arrayList.iterator();
                        while (it6.hasNext()) {
                            it6.next().onData(str2, str4, byteArrayExtra);
                        }
                    }
                }
            } else if (TextUtils.isEmpty(str3)) {
                ALog.d("MsgDistribute", "handleControlMsg COMMAND_SEND_DATA serviceId isEmpty", new Object[0]);
                ALog.d("MsgDistribute", "onSendData", "code", errorCode);
                Iterator<IAppReceiver> it7 = arrayList.iterator();
                while (it7.hasNext()) {
                    it7.next().onSendData(str4, errorCode.getCodeInt());
                }
            }
        }
        if ((arrayList != null && arrayList.size() != 0) || i == 104 || i == 103) {
            return;
        }
        AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, str3, "1", "appReceiver null return");
        UTMini.getInstance().commitEvent(66001, "MsgToBuss7", "commandId=" + i, "serviceId=" + str3 + " errorCode=" + errorCode + " dataId=" + str4, 222);
    }

    protected String b() {
        return AdapterUtilityImpl.msgService;
    }

    private boolean b(Context context, Intent intent) {
        return !context.getPackageName().equals(intent.getPackage());
    }

    protected void a(Context context, com.taobao.accs.net.b bVar, ArrayList<IAppReceiver> arrayList, Intent intent, String str, String str2, int i, ErrorCode errorCode) {
        String service;
        ALog.i("MsgDistribute", "handleBusinessMsg start", Constants.KEY_DATA_ID, str2, Constants.KEY_SERVICE_ID, str, "command", Integer.valueOf(i));
        if (arrayList != null) {
            Iterator<IAppReceiver> it = arrayList.iterator();
            service = null;
            while (it.hasNext()) {
                service = it.next().getService(str);
                if (!TextUtils.isEmpty(service)) {
                    break;
                }
            }
        } else {
            service = null;
        }
        if (TextUtils.isEmpty(service)) {
            service = GlobalClientInfo.getInstance(context).getService(str);
        }
        if (!TextUtils.isEmpty(service)) {
            if (ALog.isPrintLog(ALog.Level.D)) {
                ALog.d("MsgDistribute", "handleBusinessMsg to start service", PushClientConstants.TAG_CLASS_NAME, service);
            }
            intent.setClassName(context, service);
            IntentDispatch.dispatchIntent(context, intent, service);
        } else {
            AccsAbstractDataListener listener = GlobalClientInfo.getInstance(context).getListener(str);
            if (listener != null) {
                if (ALog.isPrintLog(ALog.Level.D)) {
                    ALog.d("MsgDistribute", "handleBusinessMsg getListener not null", new Object[0]);
                }
                AccsAbstractDataListener.onReceiveData(context, intent, listener);
            } else {
                if (bVar != null) {
                    bVar.b(Message.a(str2, str, bVar.b((String) null), 0), true);
                }
                ALog.e("MsgDistribute", "handleBusinessMsg getListener also null", new Object[0]);
                AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, str, "1", "service is null");
            }
        }
        UTMini.getInstance().commitEvent(66001, "MsgToBuss", "commandId=" + i, "serviceId=" + str + " errorCode=" + errorCode + " dataId=" + str2, 222);
        StringBuilder sb = new StringBuilder();
        sb.append("2commandId=");
        sb.append(i);
        sb.append("serviceId=");
        sb.append(str);
        AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_TO_BUSS, sb.toString(), 0.0d);
    }

    protected void a(Context context, Intent intent, int i, ErrorCode errorCode) {
        TaoBaseService.ConnectInfo connectInfo;
        ALog.i("MsgDistribute", "handBroadCastMsg", "command", Integer.valueOf(i));
        HashMap map = new HashMap();
        ArrayList<IAppReceiver> arrayListB = com.taobao.accs.client.a.a().b();
        if (arrayListB != null) {
            Iterator<IAppReceiver> it = arrayListB.iterator();
            while (it.hasNext()) {
                Map<String, String> allServices = it.next().getAllServices();
                if (allServices != null) {
                    map.putAll(allServices);
                }
            }
        }
        if (i != 103) {
            if (i == 104) {
                for (String str : map.keySet()) {
                    String service = (String) map.get(str);
                    if (TextUtils.isEmpty(service)) {
                        service = GlobalClientInfo.getInstance(context).getService(str);
                    }
                    if (!TextUtils.isEmpty(service)) {
                        intent.setClassName(context, service);
                        IntentDispatch.dispatchIntent(context, intent, service);
                    }
                }
                return;
            }
            if (i != 1 && i != 2 && i != 3 && i != 4 && i != 5 && i != 6) {
                ALog.w("MsgDistribute", "handBroadCastMsg not handled command " + i, new Object[0]);
                return;
            }
            ALog.d("MsgDistribute", "handBroadCastMsg not handled command " + i, new Object[0]);
            return;
        }
        for (String str2 : map.keySet()) {
            if ("accs".equals(str2) || "windvane".equals(str2) || "motu-remote".equals(str2)) {
                String service2 = (String) map.get(str2);
                if (TextUtils.isEmpty(service2)) {
                    service2 = GlobalClientInfo.getInstance(context).getService(str2);
                }
                if (!TextUtils.isEmpty(service2)) {
                    intent.setClassName(context, service2);
                    IntentDispatch.dispatchIntent(context, intent, service2);
                }
            }
        }
        boolean booleanExtra = intent.getBooleanExtra(Constants.KEY_CONNECT_AVAILABLE, false);
        String stringExtra = intent.getStringExtra(Constants.KEY_HOST);
        boolean booleanExtra2 = intent.getBooleanExtra(Constants.KEY_TYPE_INAPP, false);
        boolean booleanExtra3 = intent.getBooleanExtra(Constants.KEY_CENTER_HOST, false);
        if (TextUtils.isEmpty(stringExtra)) {
            connectInfo = null;
        } else {
            if (booleanExtra) {
                connectInfo = new TaoBaseService.ConnectInfo(stringExtra, booleanExtra2, booleanExtra3);
            } else {
                ALog.e("MsgDistribute", "InAppConnection Not Available ", "error", errorCode);
                connectInfo = new TaoBaseService.ConnectInfo(stringExtra, booleanExtra2, booleanExtra3, errorCode.getCodeInt(), errorCode.getMsg());
            }
            connectInfo.connected = booleanExtra;
        }
        if (connectInfo != null) {
            ALog.d("MsgDistribute", "handBroadCastMsg ACTION_CONNECT_INFO", connectInfo);
            Intent intent2 = new Intent(Constants.ACTION_CONNECT_INFO);
            intent2.setPackage(context.getPackageName());
            intent2.putExtra(Constants.KEY_CONNECT_INFO, connectInfo);
            context.sendBroadcast(intent2, context.getPackageName() + ".ACCS");
            return;
        }
        ALog.e("MsgDistribute", "handBroadCastMsg connect info null, host empty", new Object[0]);
    }

    private boolean a(Intent intent) {
        boolean booleanExtra = intent.getBooleanExtra("routingAck", false);
        intent.getBooleanExtra("routingMsg", false);
        return booleanExtra;
    }
}
