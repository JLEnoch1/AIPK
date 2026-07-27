package com.netease.nimlib.v2;

import com.netease.nimlib.sdk.v2.auth.enums.V2NIMLoginClientChange;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final d f17119a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private V2NIMLoginClientChange f17120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.v2.a.b.d f17121c;
    private final Map<String, com.netease.nimlib.v2.a.b.d> d = new HashMap();

    public static d a() {
        return f17119a;
    }

    private void f() {
        com.netease.nimlib.i.c.a(b());
    }

    public synchronized void b(com.netease.nimlib.v2.a.b.d dVar) {
        if (dVar == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(dVar);
        b(arrayList);
    }

    public com.netease.nimlib.v2.a.b.d c() {
        return this.f17121c;
    }

    public List<com.netease.nimlib.v2.a.b.d> d() {
        return new ArrayList(this.d.values());
    }

    public void e() {
        this.f17120b = V2NIMLoginClientChange.V2NIM_LOGIN_CLIENT_CHANGE_LIST;
        this.f17121c = null;
        this.d.clear();
    }

    public synchronized void a(V2NIMLoginClientChange v2NIMLoginClientChange, com.netease.nimlib.v2.a.b.d dVar, List<com.netease.nimlib.v2.a.b.d> list) {
        this.f17120b = v2NIMLoginClientChange;
        this.f17121c = dVar;
        this.d.clear();
        if (list != null) {
            for (com.netease.nimlib.v2.a.b.d dVar2 : list) {
                this.d.put(dVar2.getClientId(), dVar2);
            }
        }
        f();
    }

    public synchronized void b(List<com.netease.nimlib.v2.a.b.d> list) {
        if (list == null) {
            return;
        }
        boolean z = false;
        for (com.netease.nimlib.v2.a.b.d dVar : list) {
            if (dVar != null) {
                if (this.d.containsKey(dVar.getClientId())) {
                    com.netease.nimlib.v2.a.b.d dVar2 = this.d.get(dVar.getClientId());
                    if (dVar2 == null) {
                        this.d.put(dVar.getClientId(), dVar);
                        com.netease.nimlib.log.c.b.a.e("V2LoginClientCache", String.format("add %s when otherClient in map == null", dVar));
                    } else {
                        int iH = dVar2.h();
                        int iH2 = dVar.h();
                        if (iH != 1) {
                            if (iH != 2) {
                                if (iH == 3 || iH == 100) {
                                    com.netease.nimlib.log.c.b.a.e("V2LoginClientCache", String.format("add a client with %s but now %s", Integer.valueOf(iH2), Integer.valueOf(iH)));
                                }
                            } else if (iH2 == 1) {
                                dVar2.a(100);
                            } else {
                                com.netease.nimlib.log.c.b.a.e("V2LoginClientCache", String.format("add a client with %s but now %s", Integer.valueOf(iH2), Integer.valueOf(iH)));
                            }
                        } else if (iH2 == 2) {
                            dVar2.a(100);
                        } else {
                            com.netease.nimlib.log.c.b.a.e("V2LoginClientCache", String.format("add a client with %s but now %s", Integer.valueOf(iH2), Integer.valueOf(iH)));
                        }
                    }
                } else {
                    this.d.put(dVar.getClientId(), dVar);
                }
                z = true;
            }
        }
        this.f17120b = V2NIMLoginClientChange.V2NIM_LOGIN_CLIENT_CHANGE_LOGIN;
        if (z) {
            f();
        }
    }

    public synchronized void a(com.netease.nimlib.v2.a.b.d dVar) {
        if (dVar == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(dVar);
        a(arrayList);
    }

    public synchronized void a(List<com.netease.nimlib.v2.a.b.d> list) {
        if (list == null) {
            return;
        }
        boolean z = false;
        for (com.netease.nimlib.v2.a.b.d dVar : list) {
            if (dVar != null) {
                if (this.d.containsKey(dVar.getClientId())) {
                    com.netease.nimlib.v2.a.b.d dVar2 = this.d.get(dVar.getClientId());
                    if (dVar2 == null) {
                        this.d.remove(dVar.getClientId());
                        com.netease.nimlib.log.c.b.a.e("V2LoginClientCache", String.format("remove %s but otherClient in map null", dVar));
                    } else {
                        int iH = dVar2.h();
                        int iH2 = dVar.h();
                        if (iH != 1) {
                            if (iH != 2) {
                                if (iH != 3) {
                                    if (iH == 100) {
                                        if (iH2 == 1) {
                                            dVar2.a(2);
                                        } else if (iH2 == 2) {
                                            dVar2.a(1);
                                        } else {
                                            com.netease.nimlib.log.c.b.a.e("V2LoginClientCache", String.format("remove a client with %s but now %s", Integer.valueOf(iH2), Integer.valueOf(iH)));
                                        }
                                    }
                                } else if (iH2 == 3) {
                                    this.d.remove(dVar.getClientId());
                                    z = true;
                                } else {
                                    com.netease.nimlib.log.c.b.a.e("V2LoginClientCache", String.format("remove a client with %s but now %s", Integer.valueOf(iH2), Integer.valueOf(iH)));
                                }
                            } else if (iH2 == 2) {
                                this.d.remove(dVar.getClientId());
                                z = true;
                            } else {
                                com.netease.nimlib.log.c.b.a.e("V2LoginClientCache", String.format("remove a client with %s but now %s", Integer.valueOf(iH2), Integer.valueOf(iH)));
                            }
                        } else if (iH2 == 1) {
                            this.d.remove(dVar.getClientId());
                            z = true;
                        } else {
                            com.netease.nimlib.log.c.b.a.e("V2LoginClientCache", String.format("remove a client with %s but now %s", Integer.valueOf(iH2), Integer.valueOf(iH)));
                        }
                    }
                } else {
                    com.netease.nimlib.log.c.b.a.e("V2LoginClientCache", String.format("remove %s but map not contains", dVar));
                }
            }
        }
        this.f17120b = V2NIMLoginClientChange.V2NIM_LOGIN_CLIENT_CHANGE_LOGOUT;
        if (z) {
            f();
        }
    }

    public com.netease.nimlib.v2.a.a.a b() {
        return new com.netease.nimlib.v2.a.b.c(this.f17120b, this.f17121c, new ArrayList(this.d.values()));
    }
}
