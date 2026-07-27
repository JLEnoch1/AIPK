package com.vivo.push.d;

import com.baidu.mapapi.UIMsg;
import com.baidu.platform.comapi.UIMsg;

/* JADX INFO: loaded from: classes5.dex */
public final class ag {
    public static com.vivo.push.l a(com.vivo.push.o oVar) {
        com.vivo.push.l afVar;
        int iB = oVar.b();
        if (iB == 20) {
            afVar = new af(oVar);
        } else if (iB == 100) {
            afVar = new b(oVar);
        } else if (iB != 101) {
            switch (iB) {
                case 0:
                    break;
                case 1:
                    afVar = new aa(oVar);
                    break;
                case 2:
                    afVar = new h(oVar);
                    break;
                case 3:
                    afVar = new p(oVar);
                    break;
                case 4:
                    afVar = new r(oVar);
                    break;
                case 5:
                    afVar = new u(oVar);
                    break;
                case 6:
                    afVar = new x(oVar);
                    break;
                case 7:
                    afVar = new n(oVar);
                    break;
                case 8:
                    afVar = new l(oVar);
                    break;
                case 9:
                    afVar = new g(oVar);
                    break;
                case 10:
                    afVar = new d(oVar);
                    break;
                case 11:
                    afVar = new ad(oVar);
                    break;
                case 12:
                    afVar = new f(oVar);
                    break;
                default:
                    switch (iB) {
                        case 2000:
                        case 2001:
                        case 2002:
                        case 2003:
                        case 2004:
                        case 2005:
                        case 2008:
                        case UIMsg.m_AppUI.MSG_APP_VERSION_COMMEND_NAV_MODULE /* 2009 */:
                        case UIMsg.m_AppUI.V_WM_PERMCHECK /* 2010 */:
                        case 2011:
                        case UIMsg.MsgDefine.MSG_ONLINE_UPDATA /* 2012 */:
                        case UIMsg.MsgDefine.MSG_ONLINE_DOWNLOAD /* 2013 */:
                        case 2014:
                        case 2015:
                            break;
                        case 2006:
                            afVar = new a(oVar);
                            break;
                        case 2007:
                            afVar = new ai(oVar);
                            break;
                        default:
                            return null;
                    }
                    break;
            }
            afVar = new ah(oVar);
        } else {
            afVar = new c(oVar);
        }
        return afVar;
    }

    public static z b(com.vivo.push.o oVar) {
        z afVar;
        int iB = oVar.b();
        if (iB == 20) {
            afVar = new af(oVar);
        } else if (iB != 2016) {
            switch (iB) {
                case 1:
                    afVar = new aa(oVar);
                    break;
                case 2:
                    afVar = new h(oVar);
                    break;
                case 3:
                    afVar = new p(oVar);
                    break;
                case 4:
                    afVar = new r(oVar);
                    break;
                case 5:
                    afVar = new u(oVar);
                    break;
                case 6:
                    afVar = new x(oVar);
                    break;
                case 7:
                    afVar = new n(oVar);
                    break;
                case 8:
                    afVar = new l(oVar);
                    break;
                case 9:
                    afVar = new g(oVar);
                    break;
                case 10:
                    afVar = new d(oVar);
                    break;
                case 11:
                    afVar = new ad(oVar);
                    break;
                default:
                    return null;
            }
        } else {
            afVar = new k(oVar);
        }
        return afVar;
    }
}
