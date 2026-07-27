package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.Cdo;
import com.umeng.analytics.pro.bt;
import com.umeng.analytics.pro.cz;
import com.umeng.analytics.pro.dc;
import com.umeng.analytics.pro.di;
import com.umeng.analytics.pro.dj;
import com.umeng.analytics.pro.dp;
import com.umeng.analytics.pro.dt;
import com.umeng.analytics.pro.dv;
import com.umeng.analytics.pro.dw;
import com.umeng.analytics.pro.eb;
import com.umeng.analytics.pro.ec;
import com.umeng.analytics.pro.ee;
import com.umeng.analytics.pro.eg;
import com.umeng.analytics.pro.eh;
import com.umeng.analytics.pro.ej;
import com.umeng.analytics.pro.ek;
import com.umeng.analytics.pro.el;
import com.umeng.analytics.pro.em;
import com.umeng.analytics.pro.en;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class Response implements dc<Response, e>, Serializable, Cloneable {
    private static final int __RESP_CODE_ISSET_ID = 0;
    public static final Map<e, Cdo> metaDataMap;
    private static final Map<Class<? extends ej>, ek> schemes;
    private static final long serialVersionUID = -4549277923241195391L;
    private byte __isset_bitfield;
    public com.umeng.commonsdk.statistics.proto.d imprint;
    public String msg;
    private e[] optionals;
    public int resp_code;
    private static final eg STRUCT_DESC = new eg("Response");
    private static final dw RESP_CODE_FIELD_DESC = new dw("resp_code", (byte) 8, 1);
    private static final dw MSG_FIELD_DESC = new dw("msg", (byte) 11, 2);
    private static final dw IMPRINT_FIELD_DESC = new dw(bt.X, (byte) 12, 3);

    private static class a extends el<Response> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.ej
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(eb ebVar, Response response) throws di {
            ebVar.j();
            while (true) {
                dw dwVarL = ebVar.l();
                byte b2 = dwVarL.f18445b;
                if (b2 == 0) {
                    break;
                }
                short s = dwVarL.f18446c;
                if (s != 1) {
                    if (s != 2) {
                        if (s != 3) {
                            ee.a(ebVar, b2);
                        } else if (b2 == 12) {
                            com.umeng.commonsdk.statistics.proto.d dVar = new com.umeng.commonsdk.statistics.proto.d();
                            response.imprint = dVar;
                            dVar.read(ebVar);
                            response.setImprintIsSet(true);
                        } else {
                            ee.a(ebVar, b2);
                        }
                    } else if (b2 == 11) {
                        response.msg = ebVar.z();
                        response.setMsgIsSet(true);
                    } else {
                        ee.a(ebVar, b2);
                    }
                } else if (b2 == 8) {
                    response.resp_code = ebVar.w();
                    response.setResp_codeIsSet(true);
                } else {
                    ee.a(ebVar, b2);
                }
                ebVar.m();
            }
            ebVar.k();
            if (response.isSetResp_code()) {
                response.validate();
                return;
            }
            throw new ec("Required field 'resp_code' was not found in serialized data! Struct: " + toString());
        }

        @Override // com.umeng.analytics.pro.ej
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(eb ebVar, Response response) throws di {
            response.validate();
            ebVar.a(Response.STRUCT_DESC);
            ebVar.a(Response.RESP_CODE_FIELD_DESC);
            ebVar.a(response.resp_code);
            ebVar.c();
            if (response.msg != null && response.isSetMsg()) {
                ebVar.a(Response.MSG_FIELD_DESC);
                ebVar.a(response.msg);
                ebVar.c();
            }
            if (response.imprint != null && response.isSetImprint()) {
                ebVar.a(Response.IMPRINT_FIELD_DESC);
                response.imprint.write(ebVar);
                ebVar.c();
            }
            ebVar.d();
            ebVar.b();
        }
    }

    private static class b implements ek {
        private b() {
        }

        @Override // com.umeng.analytics.pro.ek
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a b() {
            return new a();
        }
    }

    private static class c extends em<Response> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.ej
        public void a(eb ebVar, Response response) throws di {
            eh ehVar = (eh) ebVar;
            ehVar.a(response.resp_code);
            BitSet bitSet = new BitSet();
            if (response.isSetMsg()) {
                bitSet.set(0);
            }
            if (response.isSetImprint()) {
                bitSet.set(1);
            }
            ehVar.a(bitSet, 2);
            if (response.isSetMsg()) {
                ehVar.a(response.msg);
            }
            if (response.isSetImprint()) {
                response.imprint.write(ehVar);
            }
        }

        @Override // com.umeng.analytics.pro.ej
        public void b(eb ebVar, Response response) throws di {
            eh ehVar = (eh) ebVar;
            response.resp_code = ehVar.w();
            response.setResp_codeIsSet(true);
            BitSet bitSetB = ehVar.b(2);
            if (bitSetB.get(0)) {
                response.msg = ehVar.z();
                response.setMsgIsSet(true);
            }
            if (bitSetB.get(1)) {
                com.umeng.commonsdk.statistics.proto.d dVar = new com.umeng.commonsdk.statistics.proto.d();
                response.imprint = dVar;
                dVar.read(ehVar);
                response.setImprintIsSet(true);
            }
        }
    }

    private static class d implements ek {
        private d() {
        }

        @Override // com.umeng.analytics.pro.ek
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c b() {
            return new c();
        }
    }

    static {
        HashMap map = new HashMap();
        schemes = map;
        map.put(el.class, new b());
        map.put(em.class, new d());
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.RESP_CODE, new Cdo("resp_code", (byte) 1, new dp((byte) 8)));
        enumMap.put(e.MSG, new Cdo("msg", (byte) 2, new dp((byte) 11)));
        enumMap.put(e.IMPRINT, new Cdo(bt.X, (byte) 2, new dt((byte) 12, com.umeng.commonsdk.statistics.proto.d.class)));
        Map<e, Cdo> mapUnmodifiableMap = Collections.unmodifiableMap(enumMap);
        metaDataMap = mapUnmodifiableMap;
        Cdo.a(Response.class, mapUnmodifiableMap);
    }

    public Response() {
        this.__isset_bitfield = (byte) 0;
        this.optionals = new e[]{e.MSG, e.IMPRINT};
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.__isset_bitfield = (byte) 0;
            read(new dv(new en(objectInputStream)));
        } catch (di e2) {
            throw new IOException(e2.getMessage());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new dv(new en(objectOutputStream)));
        } catch (di e2) {
            throw new IOException(e2.getMessage());
        }
    }

    @Override // com.umeng.analytics.pro.dc
    public void clear() {
        setResp_codeIsSet(false);
        this.resp_code = 0;
        this.msg = null;
        this.imprint = null;
    }

    public com.umeng.commonsdk.statistics.proto.d getImprint() {
        return this.imprint;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getResp_code() {
        return this.resp_code;
    }

    public boolean isSetImprint() {
        return this.imprint != null;
    }

    public boolean isSetMsg() {
        return this.msg != null;
    }

    public boolean isSetResp_code() {
        return cz.a(this.__isset_bitfield, 0);
    }

    @Override // com.umeng.analytics.pro.dc
    public void read(eb ebVar) throws di {
        schemes.get(ebVar.D()).b().b(ebVar, this);
    }

    public Response setImprint(com.umeng.commonsdk.statistics.proto.d dVar) {
        this.imprint = dVar;
        return this;
    }

    public void setImprintIsSet(boolean z) {
        if (z) {
            return;
        }
        this.imprint = null;
    }

    public Response setMsg(String str) {
        this.msg = str;
        return this;
    }

    public void setMsgIsSet(boolean z) {
        if (z) {
            return;
        }
        this.msg = null;
    }

    public Response setResp_code(int i) {
        this.resp_code = i;
        setResp_codeIsSet(true);
        return this;
    }

    public void setResp_codeIsSet(boolean z) {
        this.__isset_bitfield = cz.a(this.__isset_bitfield, 0, z);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Response(");
        sb.append("resp_code:");
        sb.append(this.resp_code);
        if (isSetMsg()) {
            sb.append(", ");
            sb.append("msg:");
            String str = this.msg;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
        }
        if (isSetImprint()) {
            sb.append(", ");
            sb.append("imprint:");
            com.umeng.commonsdk.statistics.proto.d dVar = this.imprint;
            if (dVar == null) {
                sb.append("null");
            } else {
                sb.append(dVar);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public void unsetImprint() {
        this.imprint = null;
    }

    public void unsetMsg() {
        this.msg = null;
    }

    public void unsetResp_code() {
        this.__isset_bitfield = cz.b(this.__isset_bitfield, 0);
    }

    public void validate() throws di {
        com.umeng.commonsdk.statistics.proto.d dVar = this.imprint;
        if (dVar != null) {
            dVar.l();
        }
    }

    @Override // com.umeng.analytics.pro.dc
    public void write(eb ebVar) throws di {
        schemes.get(ebVar.D()).b().a(ebVar, this);
    }

    public enum e implements dj {
        RESP_CODE(1, "resp_code"),
        MSG(2, "msg"),
        IMPRINT(3, bt.X);

        private static final Map<String, e> d = new HashMap();
        private final short e;
        private final String f;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                d.put(eVar.b(), eVar);
            }
        }

        e(short s, String str) {
            this.e = s;
            this.f = str;
        }

        public static e a(int i) {
            if (i == 1) {
                return RESP_CODE;
            }
            if (i == 2) {
                return MSG;
            }
            if (i != 3) {
                return null;
            }
            return IMPRINT;
        }

        public static e b(int i) {
            e eVarA = a(i);
            if (eVarA != null) {
                return eVarA;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        @Override // com.umeng.analytics.pro.dj
        public String b() {
            return this.f;
        }

        public static e a(String str) {
            return d.get(str);
        }

        @Override // com.umeng.analytics.pro.dj
        public short a() {
            return this.e;
        }
    }

    @Override // com.umeng.analytics.pro.dc
    public Response deepCopy() {
        return new Response(this);
    }

    @Override // com.umeng.analytics.pro.dc
    public e fieldForId(int i) {
        return e.a(i);
    }

    public Response(int i) {
        this();
        this.resp_code = i;
        setResp_codeIsSet(true);
    }

    public Response(Response response) {
        this.__isset_bitfield = (byte) 0;
        this.optionals = new e[]{e.MSG, e.IMPRINT};
        this.__isset_bitfield = response.__isset_bitfield;
        this.resp_code = response.resp_code;
        if (response.isSetMsg()) {
            this.msg = response.msg;
        }
        if (response.isSetImprint()) {
            this.imprint = new com.umeng.commonsdk.statistics.proto.d(response.imprint);
        }
    }
}
