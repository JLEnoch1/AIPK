package com.netease.nimlib.chatroom.b;

import android.text.TextUtils;
import com.netease.nimlib.chatroom.d.ab;
import com.netease.nimlib.chatroom.d.ac;
import com.netease.nimlib.chatroom.d.ad;
import com.netease.nimlib.chatroom.d.af;
import com.netease.nimlib.chatroom.d.v;
import com.netease.nimlib.chatroom.d.y;
import com.netease.nimlib.chatroom.d.z;
import com.netease.nimlib.chatroom.model.ChatRoomMessageImpl;
import com.netease.nimlib.sdk.chatroom.model.ChatRoomMember;
import com.netease.nimlib.session.IMMessageImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class o extends e {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
            return;
        }
        byte bQ = aVar.q();
        if (bQ == 3) {
            a((com.netease.nimlib.chatroom.d.s) aVar);
            return;
        }
        if (bQ != 19) {
            if (bQ == 36) {
                a((com.netease.nimlib.chatroom.d.o) aVar);
                return;
            }
            if (bQ != 8) {
                if (bQ == 9) {
                    a((com.netease.nimlib.chatroom.d.p) aVar);
                    return;
                }
                switch (bQ) {
                    case 11:
                        a((y) aVar);
                        break;
                    case 12:
                        a((com.netease.nimlib.chatroom.d.i) aVar);
                        break;
                    case 13:
                        a((com.netease.nimlib.chatroom.d.q) aVar);
                        break;
                    case 14:
                        a((af) aVar);
                        break;
                    case 15:
                        a((ad) aVar);
                        break;
                    case 16:
                        a((com.netease.nimlib.chatroom.d.n) aVar);
                        break;
                    case 17:
                        a((com.netease.nimlib.chatroom.d.r) aVar);
                        break;
                    default:
                        switch (bQ) {
                            case 32:
                                a((v) aVar);
                                break;
                            case 33:
                                a((ac) aVar);
                                break;
                            case 34:
                                a((ab) aVar);
                                break;
                        }
                        break;
                }
                return;
            }
            a((com.netease.nimlib.chatroom.d.m) aVar);
            return;
        }
        a((z) aVar);
    }

    private void a(com.netease.nimlib.chatroom.d.s sVar) {
        if (sVar.t()) {
            com.netease.nimlib.v2.chatroom.a aVarE = e(sVar);
            if (aVarE == null) {
                return;
            }
            aVarE.a(sVar);
            return;
        }
        com.netease.nimlib.chatroom.d.e().a(sVar);
    }

    private void a(com.netease.nimlib.chatroom.d.i iVar) {
        if (iVar.n()) {
            if (iVar.t()) {
                com.netease.nimlib.v2.chatroom.a aVarE = e(iVar);
                if (aVarE == null) {
                    return;
                } else {
                    aVarE.b(iVar);
                }
            } else {
                com.netease.nimlib.chatroom.d.e().a(iVar.j().p(), iVar);
            }
        }
        a(iVar, null);
    }

    private void a(com.netease.nimlib.chatroom.d.m mVar) {
        List<com.netease.nimlib.push.packet.b.c> listA = mVar.a();
        if (b(mVar).m()) {
            ArrayList arrayList = new ArrayList(listA.size());
            Iterator<com.netease.nimlib.push.packet.b.c> it = listA.iterator();
            while (it.hasNext()) {
                com.netease.nimlib.v2.chatroom.g.e eVarA = com.netease.nimlib.v2.chatroom.g.e.a(it.next());
                if (TextUtils.isEmpty(eVarA.getRoomId())) {
                    eVarA.a(mVar.j().p());
                }
                arrayList.add(eVarA);
            }
            a(mVar, arrayList);
            return;
        }
        ArrayList arrayList2 = new ArrayList(listA.size());
        Iterator<com.netease.nimlib.push.packet.b.c> it2 = listA.iterator();
        while (it2.hasNext()) {
            ChatRoomMember chatRoomMemberA = com.netease.nimlib.chatroom.e.a(it2.next());
            if (TextUtils.isEmpty(chatRoomMemberA.getRoomId())) {
                chatRoomMemberA.setRoomId(mVar.j().p());
            }
            arrayList2.add(chatRoomMemberA);
        }
        a(mVar, arrayList2);
    }

    private void a(com.netease.nimlib.chatroom.d.p pVar) {
        boolean zM = b(pVar).m();
        List<com.netease.nimlib.push.packet.b.c> listA = pVar.a();
        ArrayList arrayList = new ArrayList(listA.size());
        ArrayList arrayList2 = new ArrayList(listA.size());
        ArrayList arrayList3 = new ArrayList(listA.size());
        String strD = d(pVar);
        Iterator<com.netease.nimlib.push.packet.b.c> it = listA.iterator();
        while (it.hasNext()) {
            ChatRoomMessageImpl chatRoomMessageImplA = com.netease.nimlib.chatroom.g.a(it.next(), strD, false);
            if (chatRoomMessageImplA != null) {
                arrayList.add(chatRoomMessageImplA);
                arrayList2.add(chatRoomMessageImplA);
                if (zM) {
                    arrayList3.add(com.netease.nimlib.v2.chatroom.d.a.a(strD, chatRoomMessageImplA));
                }
            }
        }
        if (zM) {
            a(pVar, arrayList3);
        } else {
            com.netease.nimlib.chatroom.g.a((ArrayList<IMMessageImpl>) arrayList2);
            a(pVar, arrayList);
        }
    }

    private void a(y yVar) {
        if (b(yVar).m()) {
            a(yVar, null);
        } else {
            a(yVar, com.netease.nimlib.chatroom.e.a(yVar.a()));
        }
    }

    private void a(com.netease.nimlib.chatroom.d.q qVar) {
        a(qVar, com.netease.nimlib.chatroom.e.b(qVar.a()));
    }

    private void a(com.netease.nimlib.chatroom.d.n nVar) {
        List<com.netease.nimlib.push.packet.b.c> listA = nVar.a();
        if (b(nVar).m()) {
            ArrayList arrayList = new ArrayList(listA.size());
            Iterator<com.netease.nimlib.push.packet.b.c> it = listA.iterator();
            while (it.hasNext()) {
                com.netease.nimlib.v2.chatroom.g.e eVarA = com.netease.nimlib.v2.chatroom.g.e.a(it.next());
                if (TextUtils.isEmpty(eVarA.getRoomId())) {
                    eVarA.a(nVar.j().p());
                }
                arrayList.add(eVarA);
            }
            a(nVar, arrayList);
            return;
        }
        ArrayList arrayList2 = new ArrayList(listA.size());
        Iterator<com.netease.nimlib.push.packet.b.c> it2 = listA.iterator();
        while (it2.hasNext()) {
            ChatRoomMember chatRoomMemberA = com.netease.nimlib.chatroom.e.a(it2.next());
            if (TextUtils.isEmpty(chatRoomMemberA.getRoomId())) {
                chatRoomMemberA.setRoomId(nVar.j().p());
            }
            arrayList2.add(chatRoomMemberA);
        }
        a(nVar, arrayList2);
    }

    private void a(com.netease.nimlib.chatroom.d.r rVar) {
        a(rVar, null);
    }

    private void a(z zVar) {
        a(zVar, null);
    }

    private void a(af afVar) {
        a(afVar, null);
    }

    private void a(ac acVar) {
        a(acVar, null);
    }

    private void a(ab abVar) {
        a(abVar, null);
    }

    private void a(ad adVar) {
        a(adVar, null);
    }

    private void a(v vVar) {
        if (vVar.n()) {
            a(vVar, Long.valueOf(vVar.a()));
        } else {
            a(vVar, null);
        }
    }

    private void a(com.netease.nimlib.chatroom.d.o oVar) {
        boolean zM = b(oVar).m();
        List<com.netease.nimlib.push.packet.b.c> listA = oVar.a();
        ArrayList arrayList = new ArrayList(listA.size());
        ArrayList arrayList2 = new ArrayList(listA.size());
        ArrayList arrayList3 = new ArrayList(listA.size());
        String strD = d(oVar);
        Iterator<com.netease.nimlib.push.packet.b.c> it = listA.iterator();
        while (it.hasNext()) {
            ChatRoomMessageImpl chatRoomMessageImplA = com.netease.nimlib.chatroom.g.a(it.next(), strD, false);
            if (chatRoomMessageImplA != null) {
                arrayList.add(chatRoomMessageImplA);
                arrayList2.add(chatRoomMessageImplA);
                if (zM) {
                    arrayList3.add(com.netease.nimlib.v2.chatroom.d.a.a(strD, chatRoomMessageImplA));
                }
            }
        }
        if (zM) {
            a(oVar, arrayList3);
        } else {
            com.netease.nimlib.chatroom.g.a((ArrayList<IMMessageImpl>) arrayList2);
            a(oVar, arrayList);
        }
    }
}
