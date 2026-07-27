package freemarker.core;

import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.icinfo.fastjson.asm.Label;
import com.icinfo.fastjson.asm.Opcodes;
import com.uc.crashsdk.export.LogType;
import defpackage.ap2;
import defpackage.bc1;
import defpackage.du3;
import defpackage.fq2;
import defpackage.ga0;
import defpackage.iq3;
import defpackage.j12;
import defpackage.nu3;
import defpackage.pl3;
import defpackage.qz;
import defpackage.vt3;
import defpackage.wg4;
import freemarker.core.r6;
import freemarker.template.SimpleScalar;
import freemarker.template.Template;
import freemarker.template.TemplateModelException;
import freemarker.template.utility.ClassUtil;
import freemarker.template.utility.NullArgumentException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.StringTokenizer;
import xyz.adscope.common.v2.dev.info.ResIdentify;

/* JADX INFO: loaded from: classes5.dex */
public class FMParser implements h5 {
    private static int[] I;
    private static int[] J;
    private static int[] K;
    private static int[] L;
    private static int[] M;
    private boolean A;
    private int B;
    private final LookaheadSuccess C;
    private List<int[]> D;
    private int[] E;
    private int F;
    private int[] G;
    private int H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Template f20978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f20979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f20980c;
    private boolean d;
    private int e;
    private ap2 f;
    private int g;
    private boolean h;
    private fq2 i;
    private List<c> j;
    private int k;
    private int l;
    private boolean m;
    private boolean n;
    private LinkedList o;
    private int p;
    public i5 q;
    public Token r;
    public Token s;
    private int t;
    private Token u;
    private Token v;
    private int w;
    private int x;
    private final int[] y;
    private final b[] z;

    private static final class LookaheadSuccess extends Error {
        private LookaheadSuccess() {
        }
    }

    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f20981a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Token f20982b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f20983c;
        b d;

        b() {
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f20984a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f20985b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f20986c;
        private boolean d;

        private c() {
        }
    }

    static {
        j3();
        k3();
        l3();
        m3();
        n3();
    }

    public FMParser(Template template, Reader reader, fq2 fq2Var) {
        this(template, true, B3(reader, fq2Var), fq2Var);
    }

    private boolean A1() {
        Token token = this.u;
        if (G1()) {
            this.u = token;
            if (H1()) {
                return true;
            }
        }
        return z1();
    }

    private boolean A2() {
        return r3(MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET) || x1() || r3(MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH);
    }

    private c A3() {
        if (this.j == null) {
            this.j = new ArrayList(4);
        }
        c cVar = new c();
        this.j.add(cVar);
        return cVar;
    }

    private boolean B1() {
        Token token;
        if (I1()) {
            return true;
        }
        do {
            token = this.u;
        } while (!J1());
        this.u = token;
        return false;
    }

    private boolean B2() {
        return r3(99) || r3(MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO);
    }

    private static i5 B3(Reader reader, fq2 fq2Var) {
        pl3 pl3Var = new pl3(reader, 1, 1);
        pl3Var.m(fq2Var.i());
        return new i5(pl3Var);
    }

    private boolean C1() {
        if (r3(MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET)) {
            return true;
        }
        Token token = this.u;
        if (K1()) {
            this.u = token;
        }
        return r3(MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH);
    }

    private boolean C2() {
        if (r3(99)) {
            return true;
        }
        Token token = this.u;
        if (!r3(MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO)) {
            return false;
        }
        this.u = token;
        if (!r3(122)) {
            return false;
        }
        this.u = token;
        if (!r3(123)) {
            return false;
        }
        this.u = token;
        return P2();
    }

    private void C3() {
        ap2 ap2Var = this.f;
        if (!(ap2Var instanceof j12)) {
            this.h = false;
            return;
        }
        int i = this.g;
        if (i == 21) {
            this.h = ((j12) ap2Var).k();
            return;
        }
        if (i == 22) {
            this.h = true;
        } else {
            if (i == 20) {
                this.h = false;
                return;
            }
            throw new IllegalStateException("Unhandled autoEscaping ENUM: " + this.g);
        }
    }

    private boolean D1() {
        return L1();
    }

    private boolean D2() {
        return r3(MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START) || x1() || r3(MediaPlayer.MEDIA_PLAYER_OPTION_SET_MAX_FPS);
    }

    private boolean E1() {
        Token token = this.u;
        if (!M1()) {
            return false;
        }
        this.u = token;
        if (!N1()) {
            return false;
        }
        this.u = token;
        return O1();
    }

    private boolean E2() {
        return r3(MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET) || O2() || r3(MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH);
    }

    private void F0(f5 f5Var) throws ParseException {
        w3(f5Var, "boolean (true/false)");
        u3(f5Var, "boolean (true/false)");
        t3(f5Var, "boolean (true/false)");
        v3(f5Var, "boolean (true/false)");
    }

    private boolean F1() {
        Token token = this.u;
        if (P1()) {
            this.u = token;
            if (Q1()) {
                this.u = token;
                if (R1()) {
                    return true;
                }
            }
        }
        return E1();
    }

    private boolean F2() {
        if (r3(103) || r3(MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO)) {
            return true;
        }
        Token token = this.u;
        if (f1()) {
            this.u = token;
        }
        Token token2 = this.u;
        if (g1()) {
            this.u = token2;
        }
        Token token3 = this.u;
        if (!h1()) {
            return false;
        }
        this.u = token3;
        return false;
    }

    private void F3(f5 f5Var) throws ParseException {
        v3(f5Var, ResIdentify.RES_TYPE_STRING);
        u3(f5Var, ResIdentify.RES_TYPE_STRING);
        t3(f5Var, ResIdentify.RES_TYPE_STRING);
        s3(f5Var, ResIdentify.RES_TYPE_STRING);
    }

    private boolean G1() {
        return r3(120);
    }

    private boolean G2() {
        Token token = this.u;
        if (!r3(153)) {
            return false;
        }
        this.u = token;
        return i1();
    }

    private void H0(String str, f5 f5Var, Token token) throws ParseException {
        c cVar;
        List<c> list = this.j;
        int size = list != null ? list.size() : 0;
        do {
            size--;
            if (size < 0) {
                throw new ParseException("The left hand operand of ?" + token.image + " must be a loop variable, but there's no loop variable in scope with this name: " + str, f5Var);
            }
            cVar = this.j.get(size);
            if (str.equals(cVar.f20984a)) {
                break;
            }
        } while (!str.equals(cVar.f20985b));
        if (cVar.f20986c != 3) {
            return;
        }
        throw new ParseException("The left hand operand of ?" + token.image + " can't be the loop variable of an user defined directive: " + str, f5Var);
    }

    private boolean H1() {
        return r3(121);
    }

    private boolean H2() {
        return r3(104);
    }

    private f5 I0(f5 f5Var) {
        return !this.o.isEmpty() ? ((c5) this.o.getFirst()).p0(f5Var) : f5Var;
    }

    private boolean I1() {
        Token token;
        if (S1()) {
            return true;
        }
        do {
            token = this.u;
        } while (!T1());
        this.u = token;
        return false;
    }

    private boolean I2() {
        Token token = this.u;
        if (j1()) {
            this.u = token;
            if (k1()) {
                return true;
            }
        }
        return w1();
    }

    private String J0() {
        return this.q.o == 12 ? "#forEach" : "#foreach";
    }

    private boolean J1() {
        return r3(128) || I1();
    }

    private boolean J2() {
        if (r3(100)) {
            return true;
        }
        Token token = this.u;
        if (!l1()) {
            return false;
        }
        this.u = token;
        return false;
    }

    private boolean K1() {
        Token token;
        if (L1()) {
            return true;
        }
        do {
            token = this.u;
        } while (!U1());
        this.u = token;
        return false;
    }

    private boolean K2() {
        Token token;
        if (x1()) {
            return true;
        }
        Token token2 = this.u;
        if (r3(130)) {
            this.u = token2;
            if (r3(MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA)) {
                return true;
            }
        }
        if (x1()) {
            return true;
        }
        do {
            token = this.u;
        } while (!m1());
        this.u = token;
        return false;
    }

    private boolean L0(f5 f5Var, boolean z) throws ParseException {
        try {
            freemarker.template.l lVarK = f5Var.K(null);
            if (lVarK instanceof freemarker.template.j) {
                try {
                    return ((freemarker.template.j) lVarK).getAsBoolean();
                } catch (TemplateModelException unused) {
                }
            }
            if (!z || !(lVarK instanceof nu3)) {
                throw new ParseException("Expecting boolean (true/false) parameter", f5Var);
            }
            try {
                return iq3.y(((nu3) lVarK).getAsString());
            } catch (Exception e) {
                throw new ParseException(e.getMessage() + "\nExpecting boolean (true/false), found: " + f5Var.n(), f5Var);
            }
        } catch (Exception e2) {
            throw new ParseException(e2.getMessage() + "\nCould not evaluate expression: " + f5Var.n(), f5Var, e2);
        }
    }

    private boolean L1() {
        return r3(MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO);
    }

    private boolean L2() {
        return r3(94);
    }

    private ap2 M0() {
        int length;
        String strD2 = this.f20978a.d2();
        if (strD2 == null || (length = strD2.length()) < 5 || strD2.charAt(length - 5) != '.') {
            return null;
        }
        char cCharAt = strD2.charAt(length - 4);
        if (cCharAt != 'f' && cCharAt != 'F') {
            return null;
        }
        char cCharAt2 = strD2.charAt(length - 3);
        if (cCharAt2 != 't' && cCharAt2 != 'T') {
            return null;
        }
        char cCharAt3 = strD2.charAt(length - 2);
        if (cCharAt3 != 'l' && cCharAt3 != 'L') {
            return null;
        }
        char cCharAt4 = strD2.charAt(length - 1);
        try {
            if (cCharAt4 == 'h' || cCharAt4 == 'H') {
                return this.f20978a.R1().o2(bc1.f2065a.b());
            }
            if (cCharAt4 == 'x' || cCharAt4 == 'X') {
                return this.f20978a.R1().o2(wg4.f27412a.b());
            }
            return null;
        } catch (UnregisteredOutputFormatException e) {
            throw new BugException("Unregistered std format", e);
        }
    }

    private boolean M1() {
        return V1();
    }

    private boolean M2() {
        return r3(95);
    }

    private boolean N1() {
        return W1();
    }

    private boolean N2() {
        return r3(96);
    }

    private boolean O0(int i) {
        this.w = i;
        Token token = this.r;
        this.u = token;
        this.v = token;
        try {
            return true ^ Q2();
        } catch (LookaheadSuccess unused) {
            return true;
        } finally {
            q3(0, i);
        }
    }

    private boolean O1() {
        return X1();
    }

    private boolean O2() {
        Token token = this.u;
        if (!n1()) {
            return false;
        }
        this.u = token;
        return false;
    }

    private boolean P0(int i) {
        this.w = i;
        Token token = this.r;
        this.u = token;
        this.v = token;
        try {
            return true ^ R2();
        } catch (LookaheadSuccess unused) {
            return true;
        } finally {
            q3(9, i);
        }
    }

    private boolean P1() {
        return r3(122);
    }

    private boolean P2() {
        Token token = this.u;
        if (!r3(115)) {
            return false;
        }
        this.u = token;
        if (!r3(116)) {
            return false;
        }
        this.u = token;
        if (!r3(117)) {
            return false;
        }
        this.u = token;
        if (!r3(118)) {
            return false;
        }
        this.u = token;
        if (!r3(95)) {
            return false;
        }
        this.u = token;
        if (!r3(96)) {
            return false;
        }
        this.u = token;
        if (!r3(MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE)) {
            return false;
        }
        this.u = token;
        if (!r3(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CODEC_ID)) {
            return false;
        }
        this.u = token;
        return r3(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CODEC_ID);
    }

    private boolean Q0(int i) {
        this.w = i;
        Token token = this.r;
        this.u = token;
        this.v = token;
        try {
            return true ^ S2();
        } catch (LookaheadSuccess unused) {
            return true;
        } finally {
            q3(10, i);
        }
    }

    private boolean Q1() {
        return r3(125);
    }

    private boolean Q2() {
        Token token = this.u;
        if (!r3(120)) {
            return false;
        }
        this.u = token;
        return r3(121);
    }

    private boolean R0(int i) {
        this.w = i;
        Token token = this.r;
        this.u = token;
        this.v = token;
        try {
            return true ^ T2();
        } catch (LookaheadSuccess unused) {
            return true;
        } finally {
            q3(11, i);
        }
    }

    private boolean R1() {
        return r3(126);
    }

    private boolean R2() {
        return y1() || r3(119);
    }

    private boolean S0(int i) {
        this.w = i;
        Token token = this.r;
        this.u = token;
        this.v = token;
        try {
            return true ^ U2();
        } catch (LookaheadSuccess unused) {
            return true;
        } finally {
            q3(12, i);
        }
    }

    private boolean S1() {
        if (Y1()) {
            return true;
        }
        Token token = this.u;
        if (!Z1()) {
            return false;
        }
        this.u = token;
        return false;
    }

    private boolean S2() {
        Token token = this.u;
        if (r3(130)) {
            this.u = token;
        }
        Token token2 = this.u;
        if (r3(MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO)) {
            this.u = token2;
            if (r3(93)) {
                return true;
            }
        }
        Token token3 = this.u;
        if (!r3(105)) {
            return false;
        }
        this.u = token3;
        if (!r3(108)) {
            return false;
        }
        this.u = token3;
        if (!r3(109)) {
            return false;
        }
        this.u = token3;
        if (!r3(110)) {
            return false;
        }
        this.u = token3;
        if (!r3(111)) {
            return false;
        }
        this.u = token3;
        if (!r3(112)) {
            return false;
        }
        this.u = token3;
        if (!r3(113)) {
            return false;
        }
        this.u = token3;
        return r3(114);
    }

    private boolean T0(int i) {
        this.w = i;
        Token token = this.r;
        this.u = token;
        this.v = token;
        try {
            return true ^ V2();
        } catch (LookaheadSuccess unused) {
            return true;
        } finally {
            q3(13, i);
        }
    }

    private boolean T1() {
        return r3(127) || S1();
    }

    private boolean T2() {
        return r3(MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO) || r3(105);
    }

    private boolean U0(int i) {
        this.w = i;
        Token token = this.r;
        this.u = token;
        this.v = token;
        try {
            return true ^ W2();
        } catch (LookaheadSuccess unused) {
            return true;
        } finally {
            q3(14, i);
        }
    }

    private boolean U1() {
        return r3(130) || L1();
    }

    private boolean U2() {
        return r3(MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET);
    }

    private boolean V0(int i) {
        this.w = i;
        Token token = this.r;
        this.u = token;
        this.v = token;
        try {
            return true ^ X2();
        } catch (LookaheadSuccess unused) {
            return true;
        } finally {
            q3(15, i);
        }
    }

    private boolean V1() {
        Token token = this.u;
        if (r3(120)) {
            this.u = token;
            if (a2()) {
                return true;
            }
        }
        return X1();
    }

    private boolean V2() {
        return r3(MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO) || r3(105);
    }

    private boolean W0(int i) {
        this.w = i;
        Token token = this.r;
        this.u = token;
        this.v = token;
        try {
            return true ^ Y2();
        } catch (LookaheadSuccess unused) {
            return true;
        } finally {
            q3(16, i);
        }
    }

    private boolean W1() {
        Token token;
        if (b2()) {
            return true;
        }
        do {
            token = this.u;
        } while (!b2());
        this.u = token;
        return X1();
    }

    private boolean W2() {
        Token token = this.u;
        if (!r3(82)) {
            return false;
        }
        this.u = token;
        return r3(84);
    }

    private boolean X0(int i) {
        this.w = i;
        Token token = this.r;
        this.u = token;
        this.v = token;
        try {
            return !Z2();
        } catch (LookaheadSuccess unused) {
            return true;
        } finally {
            q3(1, i);
        }
    }

    private boolean X1() {
        Token token;
        if (c2()) {
            return true;
        }
        do {
            token = this.u;
        } while (!d2());
        this.u = token;
        return false;
    }

    private boolean X2() {
        return r3(83);
    }

    private boolean Y0(int i) {
        this.w = i;
        Token token = this.r;
        this.u = token;
        this.v = token;
        try {
            return true ^ a3();
        } catch (LookaheadSuccess unused) {
            return true;
        } finally {
            q3(2, i);
        }
    }

    private boolean Y1() {
        if (e2()) {
            return true;
        }
        Token token = this.u;
        if (!f2()) {
            return false;
        }
        this.u = token;
        return false;
    }

    private boolean Y2() {
        Token token = this.u;
        if (r3(79)) {
            this.u = token;
        }
        Token token2 = this.u;
        if (!r3(77)) {
            return false;
        }
        this.u = token2;
        return r3(76);
    }

    private boolean Z0(int i) {
        this.w = i;
        Token token = this.r;
        this.u = token;
        this.v = token;
        try {
            return true ^ b3();
        } catch (LookaheadSuccess unused) {
            return true;
        } finally {
            q3(3, i);
        }
    }

    private boolean Z1() {
        Token token = this.u;
        if (r3(107)) {
            this.u = token;
            if (r3(105)) {
                this.u = token;
                if (r3(106)) {
                    return true;
                }
            }
        }
        return Y1();
    }

    private boolean Z2() {
        Token token = this.u;
        if (!r3(122)) {
            return false;
        }
        this.u = token;
        if (!r3(125)) {
            return false;
        }
        this.u = token;
        return r3(126);
    }

    private boolean a1(int i) {
        this.w = i;
        Token token = this.r;
        this.u = token;
        this.v = token;
        try {
            return true ^ c3();
        } catch (LookaheadSuccess unused) {
            return true;
        } finally {
            q3(4, i);
        }
    }

    private boolean a2() {
        return r3(121);
    }

    private boolean a3() {
        Token token = this.u;
        if (!r3(107)) {
            return false;
        }
        this.u = token;
        if (!r3(105)) {
            return false;
        }
        this.u = token;
        return r3(106);
    }

    private boolean b1(int i) {
        this.w = i;
        Token token = this.r;
        this.u = token;
        this.v = token;
        try {
            return true ^ d3();
        } catch (LookaheadSuccess unused) {
            return true;
        } finally {
            q3(5, i);
        }
    }

    private boolean b2() {
        return r3(129);
    }

    private boolean b3() {
        Token token = this.u;
        if (!r3(151)) {
            return false;
        }
        this.u = token;
        if (!r3(118)) {
            return false;
        }
        this.u = token;
        if (!r3(MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_OUTPUT_FPS)) {
            return false;
        }
        this.u = token;
        if (!r3(117)) {
            return false;
        }
        this.u = token;
        if (!r3(116)) {
            return false;
        }
        this.u = token;
        if (!r3(116)) {
            return false;
        }
        this.u = token;
        return r3(115);
    }

    private boolean c1(int i) {
        this.w = i;
        Token token = this.r;
        this.u = token;
        this.v = token;
        try {
            return true ^ e3();
        } catch (LookaheadSuccess unused) {
            return true;
        } finally {
            q3(6, i);
        }
    }

    private boolean c2() {
        Token token = this.u;
        if (!g2()) {
            return false;
        }
        this.u = token;
        if (!h2()) {
            return false;
        }
        this.u = token;
        if (!i2()) {
            return false;
        }
        this.u = token;
        if (!j2()) {
            return false;
        }
        this.u = token;
        if (!k2()) {
            return false;
        }
        this.u = token;
        if (!l2()) {
            return false;
        }
        this.u = token;
        if (!m2()) {
            return false;
        }
        this.u = token;
        return n2();
    }

    private boolean c3() {
        return w1();
    }

    private boolean d1(int i) {
        this.w = i;
        Token token = this.r;
        this.u = token;
        this.v = token;
        try {
            return true ^ f3();
        } catch (LookaheadSuccess unused) {
            return true;
        } finally {
            q3(7, i);
        }
    }

    private boolean d2() {
        Token token = this.u;
        if (!o2()) {
            return false;
        }
        this.u = token;
        if (!p2()) {
            return false;
        }
        this.u = token;
        if (!q2()) {
            return false;
        }
        this.u = token;
        if (!r2()) {
            return false;
        }
        this.u = token;
        if (!s2()) {
            return false;
        }
        this.u = token;
        return t2();
    }

    private boolean d3() {
        return r3(127);
    }

    private boolean e1(int i) {
        this.w = i;
        Token token = this.r;
        this.u = token;
        this.v = token;
        try {
            return true ^ g3();
        } catch (LookaheadSuccess unused) {
            return true;
        } finally {
            q3(8, i);
        }
    }

    private boolean e2() {
        if (w1()) {
            return true;
        }
        Token token = this.u;
        if (!u2()) {
            return false;
        }
        this.u = token;
        return false;
    }

    private boolean e3() {
        return r3(128);
    }

    private boolean f1() {
        return r3(MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET) || O2() || r3(MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH);
    }

    private boolean f2() {
        Token token = this.u;
        if (r3(151)) {
            this.u = token;
            if (r3(118)) {
                this.u = token;
                if (r3(MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_OUTPUT_FPS)) {
                    this.u = token;
                    if (r3(117)) {
                        this.u = token;
                        if (r3(116)) {
                            this.u = token;
                            if (r3(115)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return e2();
    }

    private boolean f3() {
        return x1();
    }

    private boolean g1() {
        return r3(MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET) || o1() || r3(MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH);
    }

    private boolean g2() {
        return v2();
    }

    private boolean g3() {
        return r3(MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET);
    }

    private boolean h1() {
        return E2();
    }

    private boolean h2() {
        return w2();
    }

    private void h3(int i, int i2) {
        int[] iArr;
        boolean z;
        if (i2 >= 100) {
            return;
        }
        int i3 = this.H;
        if (i2 == i3 + 1) {
            int[] iArr2 = this.G;
            this.H = i3 + 1;
            iArr2[i3] = i;
            return;
        }
        if (i3 != 0) {
            this.E = new int[i3];
            for (int i4 = 0; i4 < this.H; i4++) {
                this.E[i4] = this.G[i4];
            }
            Iterator<int[]> it = this.D.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                int[] next = it.next();
                if (next.length == this.E.length) {
                    int i5 = 0;
                    while (true) {
                        iArr = this.E;
                        if (i5 >= iArr.length) {
                            z = true;
                            break;
                        } else {
                            if (next[i5] != iArr[i5]) {
                                z = false;
                                break;
                            }
                            i5++;
                        }
                    }
                    if (z) {
                        this.D.add(iArr);
                        break;
                    }
                }
            }
            if (i2 != 0) {
                int[] iArr3 = this.G;
                this.H = i2;
                iArr3[i2 - 1] = i;
            }
        }
    }

    private boolean i1() {
        if (r3(129)) {
            return true;
        }
        Token token = this.u;
        if (!p1()) {
            return false;
        }
        this.u = token;
        return false;
    }

    private boolean i2() {
        return x2();
    }

    private Token i3(int i) throws ParseException {
        Token token = this.r;
        Token token2 = token.next;
        if (token2 != null) {
            this.r = token2;
        } else {
            Token tokenJ = this.q.j();
            token.next = tokenJ;
            this.r = tokenJ;
        }
        this.t = -1;
        if (this.r.kind != i) {
            this.r = token;
            this.F = i;
            throw K0();
        }
        this.x++;
        int i2 = this.B + 1;
        this.B = i2;
        if (i2 > 100) {
            int i3 = 0;
            this.B = 0;
            while (true) {
                b[] bVarArr = this.z;
                if (i3 >= bVarArr.length) {
                    break;
                }
                for (b bVar = bVarArr[i3]; bVar != null; bVar = bVar.d) {
                    if (bVar.f20981a < this.x) {
                        bVar.f20982b = null;
                    }
                }
                i3++;
            }
        }
        return this.r;
    }

    private boolean j1() {
        return r3(101);
    }

    private boolean j2() {
        return y2();
    }

    private static void j3() {
        I = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 512, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, TTAdConstant.KEY_CLICK_AREA, 33554432, 0, 0, 458752, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, BmLocated.ALIGN_LEFT_BOTTOM, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32768, 0, 32768, 32768, 0, -33472, 0, 0, 0, 0, -33472, -33472, -33472, -33472, -33472, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
    }

    private boolean k1() {
        return r3(102);
    }

    private boolean k2() {
        return z2();
    }

    private static void k3() {
        J = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4194304, LogType.UNEXP_OTHER, 0, 0, 4194304, 0, 128, 0, 0, 0, 0, 33554432, TTAdConstant.KEY_CLICK_AREA, 0, Label.FORWARD_REFERENCE_TYPE_MASK, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 14336, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 49152, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 6, 0, 0, 0, 6, 0, 0, 0, 0, 0, -8388593, 0, 0, 0, 0, -8388593, -8388593, -8388593, -8388593, -8388593, 0, 0, 6, 6, 0, 0, 0, 0, 0, 0, 0, 0};
    }

    private boolean l1() {
        return w1();
    }

    private boolean l2() {
        return L1();
    }

    private static void l3() {
        K = new int[]{0, 0, -536870912, -536870912, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1610612736, 0, -536870912, 0, 0, 0, Integer.MIN_VALUE, Integer.MIN_VALUE, 1610612736, Integer.MIN_VALUE, 0, 0, 0, -536870912, 1310720, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -536870912, 0, 24, 0, 0, 6, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -536870912, 0, -536870912, -536870912, 0, -536870912, 0, 0, 0, 0, 32768, 1, 32768, 1, 1, 0, 1406, 229376, 229376, 0, 0, 2065790, 2065790, 2065790, 2065790, 2065790, 2064384, 2064384, 32768, 32768, 32768, 0, 12288, 0, 0, 2064384, 229376, 2064384};
    }

    private boolean m1() {
        if (r3(130) || x1()) {
            return true;
        }
        Token token = this.u;
        if (r3(130)) {
            this.u = token;
            if (r3(MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA)) {
                return true;
            }
        }
        return x1();
    }

    private boolean m2() {
        return A2();
    }

    private static void m3() {
        L = new int[]{MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_RETRANSMISSION_TIME_MS, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_RETRANSMISSION_TIME_MS, 15, 50331663, 0, 50331648, 50331648, 1677721600, 3584, 7864320, 96, 112, 112, 6, 0, 0, 50331663, 0, 0, 0, 7864321, 209190913, 0, 1, 0, 0, 0, 50331663, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 50331663, 0, 0, 0, 0, 0, 0, 0, 127488, 393216, 520704, 0, 127488, 393216, 520704, 0, 0, 0, 520704, 0, 0, 0, 0, 0, 268435456, 512, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 50331663, 0, 50331663, 50331663, 0, 50331663, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
    }

    private boolean n1() {
        Token token;
        if (x1()) {
            return true;
        }
        do {
            token = this.u;
        } while (!q1());
        this.u = token;
        return false;
    }

    private boolean n2() {
        return B2();
    }

    private static void n3() {
        M = new int[]{33554594, 33554594, 17056, 17058, 2, 0, 0, 0, 0, 12582912, 0, 0, 0, 0, 16384, 33554434, 17058, 4, 16384, 16512, 14336, 30720, 0, 0, 20, 4, 20, 17058, 0, 8, 0, 0, 0, 4, 4096, 0, 4, 0, 8192, 17058, 8192, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4, 0, 0, 0, 2048, 2048, 0, 1050624, 8, 16384, 0, 128, 16384, 0, 0, 4, 256, 0, 16777216, 16777216, 16777220, 16777216, 16777216, 16793600, 8, 3145728, 256, 16384, 17062, 4, 17058, 17062, 4, 17058, 0, 8, 16384, 3145728, 0, 0, 0, 0, 0, 3145728, 0, 0, 0, 1006632960, 1006632960, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16384, 0, 4, 16384, 0, 0, 0};
    }

    private boolean o1() {
        Token token = this.u;
        if (!r1()) {
            return false;
        }
        this.u = token;
        return false;
    }

    private boolean o2() {
        return C2();
    }

    private int o3() {
        Token token = this.r;
        Token token2 = token.next;
        this.s = token2;
        if (token2 != null) {
            int i = token2.kind;
            this.t = i;
            return i;
        }
        Token tokenJ = this.q.j();
        token.next = tokenJ;
        int i2 = tokenJ.kind;
        this.t = i2;
        return i2;
    }

    private boolean p1() {
        return x1();
    }

    private boolean p2() {
        return D2();
    }

    private void p3() {
        this.A = true;
        for (int i = 0; i < 17; i++) {
            try {
                b bVar = this.z[i];
                do {
                    if (bVar.f20981a > this.x) {
                        this.w = bVar.f20983c;
                        Token token = bVar.f20982b;
                        this.u = token;
                        this.v = token;
                        switch (i) {
                            case 0:
                                Q2();
                                break;
                            case 1:
                                Z2();
                                break;
                            case 2:
                                a3();
                                break;
                            case 3:
                                b3();
                                break;
                            case 4:
                                c3();
                                break;
                            case 5:
                                d3();
                                break;
                            case 6:
                                e3();
                                break;
                            case 7:
                                f3();
                                break;
                            case 8:
                                g3();
                                break;
                            case 9:
                                R2();
                                break;
                            case 10:
                                S2();
                                break;
                            case 11:
                                T2();
                                break;
                            case 12:
                                U2();
                                break;
                            case 13:
                                V2();
                                break;
                            case 14:
                                W2();
                                break;
                            case 15:
                                X2();
                                break;
                            case 16:
                                Y2();
                                break;
                        }
                    }
                    bVar = bVar.d;
                } while (bVar != null);
            } catch (LookaheadSuccess unused) {
            }
        }
        this.A = false;
    }

    private boolean q1() {
        Token token = this.u;
        if (r3(130)) {
            this.u = token;
        }
        return x1();
    }

    private boolean q2() {
        return E2();
    }

    private void q3(int i, int i2) {
        b bVar = this.z[i];
        while (true) {
            if (bVar.f20981a <= this.x) {
                break;
            }
            b bVar2 = bVar.d;
            if (bVar2 == null) {
                b bVar3 = new b();
                bVar.d = bVar3;
                bVar = bVar3;
                break;
            }
            bVar = bVar2;
        }
        bVar.f20981a = (this.x + i2) - this.w;
        bVar.f20982b = this.r;
        bVar.f20983c = i2;
    }

    private boolean r1() {
        Token token;
        if (s1()) {
            return true;
        }
        do {
            token = this.u;
        } while (!t1());
        this.u = token;
        return false;
    }

    private boolean r2() {
        return F2();
    }

    private boolean r3(int i) {
        Token token = this.u;
        if (token == this.v) {
            this.w--;
            Token token2 = token.next;
            if (token2 == null) {
                Token tokenJ = this.q.j();
                token.next = tokenJ;
                this.u = tokenJ;
                this.v = tokenJ;
            } else {
                this.u = token2;
                this.v = token2;
            }
        } else {
            this.u = token.next;
        }
        if (this.A) {
            Token token3 = this.r;
            int i2 = 0;
            while (token3 != null && token3 != this.u) {
                i2++;
                token3 = token3.next;
            }
            if (token3 != null) {
                h3(i, i2);
            }
        }
        Token token4 = this.u;
        if (token4.kind != i) {
            return true;
        }
        if (this.w == 0 && token4 == this.v) {
            throw this.C;
        }
        return false;
    }

    private boolean s1() {
        Token token = this.u;
        if (!u1()) {
            return false;
        }
        this.u = token;
        return v1();
    }

    private boolean s2() {
        return G2();
    }

    private void s3(f5 f5Var, String str) throws ParseException {
        if (f5Var instanceof m) {
            throw new ParseException("Found: " + f5Var.n() + ". Expecting " + str, f5Var);
        }
    }

    private boolean t1() {
        Token token = this.u;
        if (r3(130)) {
            this.u = token;
        }
        return s1();
    }

    private boolean t2() {
        return H2();
    }

    private void t3(f5 f5Var, String str) throws ParseException {
        if (f5Var instanceof m5) {
            throw new ParseException("Found hash literal: " + f5Var.n() + ". Expecting " + str, f5Var);
        }
    }

    private boolean u1() {
        return y1() || r3(119) || B1();
    }

    private boolean u2() {
        Token token = this.u;
        if (!I2()) {
            return false;
        }
        this.u = token;
        return J2();
    }

    private void u3(f5 f5Var, String str) throws ParseException {
        if (f5Var instanceof p6) {
            throw new ParseException("Found list literal: " + f5Var.n() + ". Expecting " + str, f5Var);
        }
    }

    private boolean v1() {
        return B1();
    }

    private boolean v2() {
        Token token = this.u;
        if (!r3(97)) {
            return false;
        }
        this.u = token;
        return r3(98);
    }

    private void v3(f5 f5Var, String str) throws ParseException {
        if (f5Var instanceof c7) {
            throw new ParseException("Found number literal: " + f5Var.n() + ". Expecting " + str, f5Var);
        }
    }

    private boolean w1() {
        Token token;
        if (z1()) {
            return true;
        }
        do {
            token = this.u;
        } while (!A1());
        this.u = token;
        return false;
    }

    private boolean w2() {
        if (r3(MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME)) {
            return true;
        }
        Token token = this.u;
        if (K2()) {
            this.u = token;
        }
        return r3(MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME);
    }

    private void w3(f5 f5Var, String str) throws ParseException {
        if (f5Var instanceof t7) {
            throw new ParseException("Found string literal: " + f5Var + ". Expecting: " + str, f5Var);
        }
    }

    private boolean x1() {
        return B1();
    }

    private boolean x2() {
        Token token = this.u;
        if (!r3(93)) {
            return false;
        }
        this.u = token;
        return L2();
    }

    private void x3(f5 f5Var) throws ParseException {
        w3(f5Var, "number");
        u3(f5Var, "number");
        t3(f5Var, "number");
        s3(f5Var, "number");
    }

    private boolean y1() {
        Token token = this.u;
        if (!C1()) {
            return false;
        }
        this.u = token;
        return D1();
    }

    private boolean y2() {
        Token token = this.u;
        if (!M2()) {
            return false;
        }
        this.u = token;
        return N2();
    }

    private c y3() {
        List<c> list = this.j;
        int size = list != null ? list.size() : 0;
        if (size != 0) {
            return this.j.get(size - 1);
        }
        return null;
    }

    private boolean z1() {
        Token token;
        if (E1()) {
            return true;
        }
        do {
            token = this.u;
        } while (!F1());
        this.u = token;
        return false;
    }

    private boolean z2() {
        return r3(MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START) || O2() || r3(MediaPlayer.MEDIA_PLAYER_OPTION_SET_MAX_FPS);
    }

    private void z3() {
        this.j.remove(r0.size() - 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final w7 A() throws ParseException {
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        if (iO3 == 6) {
            return e();
        }
        if (iO3 == 8) {
            return F();
        }
        if (iO3 == 72) {
            return V();
        }
        if (iO3 == 74) {
            return y0();
        }
        switch (iO3) {
            case 10:
                return K();
            case 11:
                return I();
            case 12:
                return n0();
            case 13:
                return z();
            case 14:
                return t0();
            default:
                switch (iO3) {
                    case 16:
                    case 17:
                    case 18:
                        return c();
                    case 19:
                        return H();
                    case 20:
                        return G();
                    case 21:
                    case 22:
                        return O();
                    case 23:
                        return u0();
                    case 24:
                        return A0();
                    case 25:
                        return q0();
                    case 26:
                        return l0();
                    case 27:
                        return k();
                    case 28:
                        return o0();
                    case 29:
                        return b0();
                    case 30:
                        return f();
                    case 31:
                        return U();
                    case 32:
                        return n();
                    case 33:
                    case 34:
                        return m();
                    case 35:
                        return W();
                    default:
                        switch (iO3) {
                            case 55:
                                return h();
                            case 56:
                                return o();
                            case 57:
                                break;
                            case 58:
                                break;
                            case 59:
                                return y();
                            case 60:
                            case 61:
                            case 62:
                            case 63:
                                return v0();
                            default:
                                switch (iO3) {
                                    case 65:
                                    case 66:
                                        return T();
                                    case 67:
                                    case 68:
                                        return j0();
                                    case 69:
                                        return x();
                                    case 70:
                                        return u();
                                    default:
                                        this.y[94] = this.x;
                                        i3(-1);
                                        throw new ParseException();
                                }
                        }
                        break;
                }
                break;
        }
    }

    public final f8 A0() throws ParseException {
        f5 f5VarW;
        Token tokenI3 = i3(24);
        f5 f5VarW2 = w();
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        if (iO3 != 141) {
            this.y[38] = this.x;
            f5VarW = null;
        } else {
            i3(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CODEC_ID);
            f5VarW = w();
        }
        Token tokenN = N();
        f8 f8Var = new f8(f5VarW2, f5VarW);
        f8Var.D(this.f20978a, tokenI3, tokenN);
        return f8Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final m5 B() throws ParseException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Token tokenI3 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME);
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        if (iO3 != 120 && iO3 != 121 && iO3 != 129 && iO3 != 133 && iO3 != 135 && iO3 != 137 && iO3 != 142) {
            switch (iO3) {
                case 93:
                case 94:
                case 95:
                case 96:
                case 97:
                case 98:
                case 99:
                    break;
                default:
                    this.y[27] = this.x;
                    break;
            }
        } else {
            f5 f5VarW = w();
            int iO32 = this.t;
            if (iO32 == -1) {
                iO32 = o3();
            }
            if (iO32 == 130) {
                i3(130);
            } else {
                if (iO32 != 132) {
                    this.y[24] = this.x;
                    i3(-1);
                    throw new ParseException();
                }
                i3(MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA);
            }
            f5 f5VarW2 = w();
            F3(f5VarW);
            arrayList.add(f5VarW);
            arrayList2.add(f5VarW2);
            while (true) {
                int iO33 = this.t;
                if (iO33 == -1) {
                    iO33 = o3();
                }
                if (iO33 != 130) {
                    this.y[25] = this.x;
                } else {
                    i3(130);
                    f5 f5VarW3 = w();
                    int iO34 = this.t;
                    if (iO34 == -1) {
                        iO34 = o3();
                    }
                    if (iO34 == 130) {
                        i3(130);
                    } else {
                        if (iO34 != 132) {
                            this.y[26] = this.x;
                            i3(-1);
                            throw new ParseException();
                        }
                        i3(MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA);
                    }
                    f5 f5VarW4 = w();
                    F3(f5VarW3);
                    arrayList.add(f5VarW3);
                    arrayList2.add(f5VarW4);
                }
            }
        }
        Token tokenI32 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME);
        m5 m5Var = new m5(arrayList, arrayList2);
        m5Var.D(this.f20978a, tokenI3, tokenI32);
        return m5Var;
    }

    public final w6 B0() throws ParseException {
        w7 w7VarM;
        w6 w6Var = new w6();
        w7 w7Var = null;
        while (true) {
            int iO3 = this.t;
            if (iO3 == -1) {
                iO3 = o3();
            }
            if (iO3 == 33 || iO3 == 34) {
                w7VarM = m();
            } else {
                if (iO3 != 79) {
                    this.y[106] = this.x;
                    i3(-1);
                    throw new ParseException();
                }
                w7VarM = C0();
            }
            if (w7VarM != null) {
                if (w7Var == null) {
                    w7Var = w7VarM;
                }
                w6Var.H(w7VarM);
            }
            int iO32 = this.t;
            if (iO32 == -1) {
                iO32 = o3();
            }
            if (iO32 != 33 && iO32 != 34 && iO32 != 79) {
                this.y[107] = this.x;
                if (w7Var == null || (this.f20979b && !this.d && w6Var.M() == 1 && (w6Var.K(0) instanceof a8))) {
                    return null;
                }
                w6Var.A(this.f20978a, w7Var, w7VarM);
                return w6Var;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void C() throws ParseException {
        String asString;
        String str;
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        if (iO3 != 79) {
            this.y[108] = this.x;
        } else {
            i3(79);
        }
        int iO32 = this.t;
        if (iO32 == -1) {
            iO32 = o3();
        }
        if (iO32 != 76) {
            if (iO32 == 77) {
                i3(77);
                return;
            } else {
                this.y[110] = this.x;
                i3(-1);
                throw new ParseException();
            }
        }
        i3(76);
        String str2 = null;
        Token token = null;
        while (true) {
            int iO33 = this.t;
            if (iO33 == -1) {
                iO33 = o3();
            }
            if (iO33 != 142) {
                this.y[109] = this.x;
                if (token != null) {
                    G0(token);
                }
                N();
                return;
            }
            Token tokenI3 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO);
            i3(105);
            f5 f5VarW = w();
            this.q.e(tokenI3);
            String str3 = tokenI3.image;
            try {
                freemarker.template.l lVarK = f5VarW.K(null);
                if (lVarK instanceof nu3) {
                    try {
                        asString = ((nu3) f5VarW).getAsString();
                    } catch (TemplateModelException unused) {
                        asString = null;
                    }
                } else {
                    asString = null;
                }
                if (this.f20978a != null) {
                    if (str3.equalsIgnoreCase("encoding")) {
                        if (asString == null) {
                            throw new ParseException("Expected a string constant for \"" + str3 + "\".", f5VarW);
                        }
                        String strU1 = this.f20978a.U1();
                        if (strU1 != null && !strU1.equalsIgnoreCase(asString)) {
                            throw new Template.WrongEncodingException(asString, strU1);
                        }
                    } else if (str3.equalsIgnoreCase("STRIP_WHITESPACE") || str3.equals("stripWhitespace")) {
                        this.f20979b = L0(f5VarW, true);
                    } else if (str3.equalsIgnoreCase("STRIP_TEXT") || str3.equals("stripText")) {
                        this.f20980c = L0(f5VarW, true);
                    } else if (str3.equalsIgnoreCase("STRICT_SYNTAX") || str3.equals("strictSyntax")) {
                        this.q.h = L0(f5VarW, true);
                    } else if (str3.equalsIgnoreCase("auto_esc") || str3.equals("autoEsc")) {
                        if (L0(f5VarW, false)) {
                            this.g = 22;
                            token = tokenI3;
                        } else {
                            this.g = 20;
                        }
                        C3();
                        freemarker.template.n.l(this.f20978a, this.h);
                    } else if (str3.equalsIgnoreCase("output_format") || str3.equals("outputFormat")) {
                        if (asString == null) {
                            throw new ParseException("Expected a string constant for \"" + str3 + "\".", f5VarW);
                        }
                        try {
                            this.f = this.f20978a.R1().o2(asString);
                            C3();
                            freemarker.template.n.m(this.f20978a, this.f);
                            freemarker.template.n.l(this.f20978a, this.h);
                        } catch (UnregisteredOutputFormatException e) {
                            throw new ParseException(e.getMessage(), f5VarW, e.getCause());
                        } catch (IllegalArgumentException e2) {
                            throw new ParseException("Invalid format name: " + e2.getMessage(), f5VarW, e2.getCause());
                        }
                    } else if (str3.equalsIgnoreCase("ns_prefixes") || str3.equals("nsPrefixes")) {
                        if (!(lVarK instanceof vt3)) {
                            throw new ParseException("Expecting a hash of prefixes to namespace URI's.", f5VarW);
                        }
                        vt3 vt3Var = (vt3) lVarK;
                        du3 it = vt3Var.keys().iterator();
                        while (it.hasNext()) {
                            String asString2 = ((nu3) it.next()).getAsString();
                            freemarker.template.l lVar = vt3Var.get(asString2);
                            if (!(lVar instanceof nu3)) {
                                throw new ParseException("Non-string value in prefix to namespace hash.", f5VarW);
                            }
                            try {
                                this.f20978a.O1(asString2, ((nu3) lVar).getAsString());
                            } catch (IllegalArgumentException e3) {
                                throw new ParseException(e3.getMessage(), f5VarW);
                            }
                        }
                    } else {
                        if (!str3.equalsIgnoreCase("attributes")) {
                            if (str3.equals("charset")) {
                                str2 = "encoding";
                            } else if (str3.equals("xmlns")) {
                                str2 = this.q.o == 12 ? "nsPrefixes" : "ns_prefixes";
                            } else if (str3.equals("auto_escape") || str3.equals("auto_escaping") || str3.equals("autoesc")) {
                                str2 = "auto_esc";
                            } else if (str3.equals("autoEscape") || str3.equals("autoEscaping")) {
                                str2 = "autoEsc";
                            }
                            StringBuilder sb = new StringBuilder();
                            sb.append("Unknown FTL header parameter: ");
                            sb.append(tokenI3.image);
                            if (str2 == null) {
                                str = "";
                            } else {
                                str = ". You may meant: " + str2;
                            }
                            sb.append(str);
                            throw new ParseException(sb.toString(), this.f20978a, tokenI3);
                        }
                        if (!(lVarK instanceof vt3)) {
                            throw new ParseException("Expecting a hash of attribute names to values.", f5VarW);
                        }
                        vt3 vt3Var2 = (vt3) lVarK;
                        try {
                            du3 it2 = vt3Var2.keys().iterator();
                            while (it2.hasNext()) {
                                String asString3 = ((nu3) it2.next()).getAsString();
                                this.f20978a.k1(asString3, ga0.a(vt3Var2.get(asString3)));
                            }
                        } catch (TemplateModelException unused2) {
                        }
                    }
                }
            } catch (Exception e4) {
                throw new ParseException("Could not evaluate expression (on parse-time): " + f5VarW.n() + " \nUnderlying cause: " + e4, f5VarW, e4);
            }
        }
    }

    public final a8 C0() throws ParseException {
        Token tokenI3 = i3(79);
        if (this.f20980c && this.p == 1 && !this.d) {
            return null;
        }
        a8 a8Var = new a8(tokenI3.image, false);
        a8Var.D(this.f20978a, tokenI3, tokenI3);
        return a8Var;
    }

    public final s5 D() throws ParseException {
        Token tokenI3 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO);
        s5 s5Var = new s5(tokenI3.image);
        s5Var.D(this.f20978a, tokenI3, tokenI3);
        return s5Var;
    }

    public int D0() {
        return this.q.o;
    }

    void D3(boolean z) {
        this.d = z;
    }

    public final f5 E() throws ParseException {
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        if (iO3 == 93 || iO3 == 94) {
            return r0(false);
        }
        if (iO3 == 142) {
            return D();
        }
        this.y[14] = this.x;
        i3(-1);
        throw new ParseException();
    }

    public int E0() {
        return this.q.i ? 2 : 1;
    }

    void E3(FMParser fMParser, ap2 ap2Var) {
        i5 i5Var = fMParser.q;
        i5 i5Var2 = this.q;
        i5Var2.n = i5Var.n;
        i5Var2.o = i5Var.o;
        i5Var2.p = i5Var.p;
        i5Var2.c(1);
        this.f = ap2Var;
        C3();
        if (this.e < freemarker.template.n.g) {
            this.e = freemarker.template.n.f21330a;
        }
        this.j = fMParser.j;
    }

    public final w7 F() throws ParseException {
        Token tokenI3 = i3(8);
        f5 f5VarW = w();
        Token tokenI32 = i3(148);
        x7 x7VarQ = Q();
        t4 t4Var = new t4(f5VarW, x7VarQ, 0);
        t4Var.E(this.f20978a, tokenI3, tokenI32, x7VarQ);
        t5 t5Var = new t5(t4Var);
        while (true) {
            int iO3 = this.t;
            if (iO3 == -1) {
                iO3 = o3();
            }
            if (iO3 != 9) {
                break;
            }
            Token tokenI33 = i3(9);
            f5 f5VarW2 = w();
            Token tokenN = N();
            x7 x7VarQ2 = Q();
            t4 t4Var2 = new t4(f5VarW2, x7VarQ2, 2);
            t4Var2.E(this.f20978a, tokenI33, tokenN, x7VarQ2);
            t5Var.p0(t4Var2);
        }
        this.y[30] = this.x;
        int iO32 = this.t;
        if (iO32 == -1) {
            iO32 = o3();
        }
        if (iO32 != 54) {
            this.y[31] = this.x;
        } else {
            Token tokenI34 = i3(54);
            x7 x7VarQ3 = Q();
            t4 t4Var3 = new t4(null, x7VarQ3, 1);
            t4Var3.E(this.f20978a, tokenI34, tokenI34, x7VarQ3);
            t5Var.p0(t4Var3);
        }
        t5Var.D(this.f20978a, tokenI3, i3(36));
        return t5Var;
    }

    public final n6 G() throws ParseException {
        Token tokenI3 = i3(20);
        f5 f5VarW = w();
        i3(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CODEC_ID);
        Token tokenI32 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO);
        Token tokenN = N();
        n6 n6Var = new n6(this.f20978a, f5VarW, tokenI32.image);
        n6Var.D(this.f20978a, tokenI3, tokenN);
        this.f20978a.M1(n6Var);
        return n6Var;
    }

    void G0(Token token) throws ParseException {
        if (this.f instanceof j12) {
            return;
        }
        throw new ParseException("The current output format can't do escaping: " + this.f, this.f20978a, token);
    }

    void G3(FMParser fMParser) {
        i5 i5Var = fMParser.q;
        i5 i5Var2 = this.q;
        i5Var.o = i5Var2.o;
        i5Var.p = i5Var2.p;
    }

    public final u5 H() throws ParseException {
        Token tokenI3 = i3(19);
        f5 f5VarW = w();
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        if (iO3 != 131) {
            this.y[58] = this.x;
        } else {
            i3(131);
        }
        f5 f5Var = null;
        f5 f5Var2 = null;
        f5 f5Var3 = null;
        while (true) {
            int iO32 = this.t;
            if (iO32 == -1) {
                iO32 = o3();
            }
            if (iO32 != 142) {
                this.y[59] = this.x;
                Token tokenN = N();
                u5 u5Var = new u5(this.f20978a, f5VarW, f5Var, f5Var2, f5Var3);
                u5Var.D(this.f20978a, tokenI3, tokenN);
                return u5Var;
            }
            Token tokenI32 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO);
            i3(105);
            f5 f5VarW2 = w();
            String str = tokenI32.image;
            if (str.equalsIgnoreCase("parse")) {
                f5Var2 = f5VarW2;
            } else if (str.equalsIgnoreCase("encoding")) {
                f5Var = f5VarW2;
            } else {
                if (!str.equalsIgnoreCase("ignore_missing") && !str.equals("ignoreMissing")) {
                    String str2 = str.equals("ignoreMissing") ? "ignore_missing" : null;
                    StringBuilder sb = new StringBuilder();
                    sb.append("Unsupported named #include parameter: \"");
                    sb.append(str);
                    sb.append("\". Supported parameters are: \"parse\", \"encoding\", \"ignore_missing\".");
                    sb.append(str2 == null ? "" : " Supporting camelCase parameter names is planned for FreeMarker 2.4.0; check if an update is available, and if it indeed supports camel case.");
                    throw new ParseException(sb.toString(), this.f20978a, tokenI32);
                }
                this.q.e(tokenI32);
                f5Var3 = f5VarW2;
            }
        }
    }

    public final y5 I() throws ParseException {
        Token tokenI3;
        String str;
        Token tokenI32 = i3(11);
        Token tokenI33 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO);
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        if (iO3 != 130) {
            this.y[36] = this.x;
            tokenI3 = null;
        } else {
            i3(130);
            tokenI3 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO);
        }
        i3(148);
        c cVarY3 = y3();
        if (cVarY3 == null) {
            throw new ParseException("#items must be inside a #list block.", this.f20978a, tokenI32);
        }
        if (cVarY3.f20984a != null) {
            if (cVarY3.f20986c != 1) {
                str = cVarY3.f20986c == 2 ? "Can't nest #items into each other when they belong to the same #list." : "The parent #list of the #items must not have \"as loopVar\" parameter.";
            } else {
                str = J0() + " doesn't support nested #items.";
            }
            throw new ParseException(str, this.f20978a, tokenI32);
        }
        cVarY3.f20986c = 2;
        cVarY3.f20984a = tokenI33.image;
        if (tokenI3 != null) {
            cVarY3.f20985b = tokenI3.image;
            cVarY3.d = true;
            if (cVarY3.f20985b.equals(cVarY3.f20984a)) {
                throw new ParseException("The key and value loop variable names must differ, but both were: " + cVarY3.f20984a, this.f20978a, tokenI32);
            }
        }
        this.k++;
        this.l++;
        x7 x7VarQ = Q();
        Token tokenI34 = i3(38);
        this.k--;
        this.l--;
        cVarY3.f20984a = null;
        cVarY3.f20985b = null;
        y5 y5Var = new y5(tokenI33.image, tokenI3 != null ? tokenI3.image : null, x7VarQ);
        y5Var.D(this.f20978a, tokenI32, tokenI34);
        return y5Var;
    }

    public final r6.a J() throws ParseException {
        Token tokenI3;
        List listEmptyList;
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        ArrayList arrayList = null;
        Token token = null;
        if (iO3 == 135) {
            Token tokenI32 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET);
            int iO32 = this.t;
            if (iO32 == -1) {
                iO32 = o3();
            }
            if (iO32 != 142) {
                this.y[18] = this.x;
            } else {
                s5 s5VarD = D();
                arrayList = new ArrayList(4);
                arrayList.add(s5VarD);
                while (true) {
                    int iO33 = this.t;
                    if (iO33 == -1) {
                        iO33 = o3();
                    }
                    if (iO33 != 130) {
                        break;
                    }
                    i3(130);
                    arrayList.add(D());
                }
                this.y[17] = this.x;
            }
            tokenI3 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH);
            ArrayList arrayList2 = arrayList;
            token = tokenI32;
            listEmptyList = arrayList2;
        } else {
            if (iO3 != 142) {
                this.y[19] = this.x;
                i3(-1);
                throw new ParseException();
            }
            listEmptyList = Collections.singletonList(D());
            tokenI3 = null;
        }
        if (listEmptyList == null) {
            listEmptyList = Collections.emptyList();
        }
        return new r6.a(token, listEmptyList, tokenI3);
    }

    public final w7 K() throws ParseException {
        Token tokenI3;
        Token tokenI32;
        b5 b5VarS;
        Token tokenI33 = i3(10);
        f5 f5VarW = w();
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        if (iO3 != 140) {
            this.y[34] = this.x;
            tokenI32 = null;
            tokenI3 = null;
        } else {
            i3(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CODEC_ID);
            tokenI3 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO);
            int iO32 = this.t;
            if (iO32 == -1) {
                iO32 = o3();
            }
            if (iO32 != 130) {
                this.y[33] = this.x;
                tokenI32 = null;
            } else {
                i3(130);
                tokenI32 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO);
            }
        }
        i3(148);
        c cVarA3 = A3();
        if (tokenI3 != null) {
            cVarA3.f20984a = tokenI3.image;
            this.k++;
            this.l++;
            if (tokenI32 != null) {
                cVarA3.f20985b = tokenI32.image;
                cVarA3.d = true;
                if (cVarA3.f20985b.equals(cVarA3.f20984a)) {
                    throw new ParseException("The key and value loop variable names must differ, but both were: " + cVarA3.f20984a, this.f20978a, tokenI33);
                }
            }
        }
        x7 x7VarQ = Q();
        if (tokenI3 != null) {
            this.k--;
            this.l--;
        } else if (cVarA3.f20986c != 2) {
            throw new ParseException("#list must have either \"as loopVar\" parameter or nested #items that belongs to it.", this.f20978a, tokenI33);
        }
        z3();
        int iO33 = this.t;
        if (iO33 == -1) {
            iO33 = o3();
        }
        if (iO33 != 54) {
            this.y[35] = this.x;
            b5VarS = null;
        } else {
            b5VarS = s();
        }
        Token tokenI34 = i3(37);
        z5 z5Var = new z5(f5VarW, tokenI3 != null ? tokenI3.image : null, tokenI32 != null ? tokenI32.image : null, x7VarQ, cVarA3.d, false);
        z5Var.D(this.f20978a, tokenI33, tokenI34);
        if (b5VarS == null) {
            return z5Var;
        }
        o6 o6Var = new o6(z5Var, b5VarS);
        o6Var.D(this.f20978a, tokenI33, tokenI34);
        return o6Var;
    }

    public ParseException K0() {
        this.D.clear();
        boolean[] zArr = new boolean[158];
        int i = this.F;
        if (i >= 0) {
            zArr[i] = true;
            this.F = -1;
        }
        for (int i2 = 0; i2 < 116; i2++) {
            if (this.y[i2] == this.x) {
                for (int i3 = 0; i3 < 32; i3++) {
                    int i4 = 1 << i3;
                    if ((I[i2] & i4) != 0) {
                        zArr[i3] = true;
                    }
                    if ((J[i2] & i4) != 0) {
                        zArr[i3 + 32] = true;
                    }
                    if ((K[i2] & i4) != 0) {
                        zArr[i3 + 64] = true;
                    }
                    if ((L[i2] & i4) != 0) {
                        zArr[i3 + 96] = true;
                    }
                    if ((M[i2] & i4) != 0) {
                        zArr[i3 + 128] = true;
                    }
                }
            }
        }
        for (int i5 = 0; i5 < 158; i5++) {
            if (zArr[i5]) {
                int[] iArr = {i5};
                this.E = iArr;
                this.D.add(iArr);
            }
        }
        this.H = 0;
        p3();
        h3(0, 0);
        int[][] iArr2 = new int[this.D.size()][];
        for (int i6 = 0; i6 < this.D.size(); i6++) {
            iArr2[i6] = this.D.get(i6);
        }
        return new ParseException(this.r, iArr2, h5.i0);
    }

    public final p6 L() throws ParseException {
        new ArrayList();
        Token tokenI3 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START);
        ArrayList arrayListE0 = e0();
        Token tokenI32 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_SET_MAX_FPS);
        p6 p6Var = new p6(arrayListE0);
        p6Var.D(this.f20978a, tokenI3, tokenI32);
        return p6Var;
    }

    public final f5 M() throws ParseException {
        if (P0(Integer.MAX_VALUE)) {
            r6.a aVarJ = J();
            i3(119);
            f5 f5VarA0 = a0();
            r6 r6Var = new r6(aVarJ, f5VarA0);
            if (aVarJ.b() != null) {
                r6Var.C(this.f20978a, aVarJ.b(), f5VarA0);
                return r6Var;
            }
            r6Var.A(this.f20978a, aVarJ.c().get(0), f5VarA0);
            return r6Var;
        }
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        if (iO3 != 120 && iO3 != 121 && iO3 != 129 && iO3 != 133 && iO3 != 135 && iO3 != 137 && iO3 != 142) {
            switch (iO3) {
                case 93:
                case 94:
                case 95:
                case 96:
                case 97:
                case 98:
                case 99:
                    break;
                default:
                    this.y[16] = this.x;
                    i3(-1);
                    throw new ParseException();
            }
        }
        return a0();
    }

    public final Token N() throws ParseException {
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        if (iO3 == 148) {
            return i3(148);
        }
        if (iO3 == 149) {
            return i3(Opcodes.FCMPL);
        }
        this.y[93] = this.x;
        i3(-1);
        throw new ParseException();
    }

    j12 N0() {
        ap2 ap2Var = this.f;
        if (ap2Var instanceof j12) {
            return (j12) ap2Var;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v7 */
    public final s6 O() throws ParseException {
        Token tokenI3;
        boolean z;
        int i;
        int i2;
        Token tokenI32;
        f5 f5VarW;
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        int iO3 = this.t;
        int i3 = -1;
        if (iO3 == -1) {
            iO3 = o3();
        }
        ?? r8 = 0;
        if (iO3 == 21) {
            tokenI3 = i3(21);
            z = true;
        } else {
            if (iO3 != 22) {
                this.y[60] = this.x;
                i3(-1);
                throw new ParseException();
            }
            tokenI3 = i3(22);
            z = false;
        }
        if (this.m || this.n) {
            throw new ParseException("Macro or function definitions can't be nested into each other.", this.f20978a, tokenI3);
        }
        if (z) {
            this.n = true;
        } else {
            this.m = true;
        }
        f5 f5VarE = E();
        String asString = f5VarE instanceof t7 ? ((t7) f5VarE).getAsString() : ((s5) f5VarE).d0();
        int iO32 = this.t;
        if (iO32 == -1) {
            iO32 = o3();
        }
        if (iO32 != 135) {
            this.y[61] = this.x;
        } else {
            i3(MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET);
        }
        String str = null;
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            int iO33 = this.t;
            if (iO33 == i3) {
                iO33 = o3();
            }
            if (iO33 != 142) {
                this.y[62] = this.x;
                int iO34 = this.t;
                if (iO34 == i3) {
                    iO34 = o3();
                }
                if (iO34 != 136) {
                    this.y[66] = this.x;
                } else {
                    i3(MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH);
                }
                i3(148);
                List<c> list = this.j;
                this.j = null;
                int i4 = this.e;
                int i5 = freemarker.template.n.f;
                if (i4 >= i5) {
                    i = this.k;
                    i2 = this.l;
                    this.k = r8;
                    this.l = r8;
                } else {
                    i = 0;
                    i2 = 0;
                }
                x7 x7VarQ = Q();
                int iO35 = this.t;
                if (iO35 == i3) {
                    iO35 = o3();
                }
                if (iO35 == 46) {
                    tokenI32 = i3(46);
                    if (!z) {
                        throw new ParseException("Expected macro end tag here.", this.f20978a, tokenI32);
                    }
                } else {
                    if (iO35 != 47) {
                        this.y[67] = this.x;
                        i3(i3);
                        throw new ParseException();
                    }
                    tokenI32 = i3(47);
                    if (z) {
                        throw new ParseException("Expected function end tag here.", this.f20978a, tokenI32);
                    }
                }
                Token token = tokenI32;
                this.j = list;
                if (this.e >= i5) {
                    this.k = i;
                    this.l = i2;
                }
                this.n = r8;
                this.m = r8;
                s6 s6Var = new s6(asString, arrayList, map, str, z, x7VarQ);
                s6Var.D(this.f20978a, tokenI3, token);
                this.f20978a.N1(s6Var);
                return s6Var;
            }
            Token tokenI33 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO);
            int iO36 = this.t;
            if (iO36 == i3) {
                iO36 = o3();
            }
            if (iO36 != 124) {
                this.y[63] = this.x;
            } else {
                i3(124);
                z2 = true;
            }
            int iO37 = this.t;
            if (iO37 == i3) {
                iO37 = o3();
            }
            if (iO37 != 105) {
                this.y[64] = this.x;
                f5VarW = null;
            } else {
                i3(105);
                f5VarW = w();
                arrayList2.add(tokenI33.image);
                z3 = true;
            }
            int iO38 = this.t;
            if (iO38 == i3) {
                iO38 = o3();
            }
            if (iO38 != 130) {
                this.y[65] = this.x;
            } else {
                i3(130);
            }
            if (str != null) {
                throw new ParseException("There may only be one \"catch-all\" parameter in a macro declaration, and it must be the last parameter.", this.f20978a, tokenI33);
            }
            if (!z2) {
                arrayList.add(tokenI33.image);
                if (z3 && f5VarW == null) {
                    throw new ParseException("In a macro declaration, parameters without a default value must all occur before the parameters with default values.", this.f20978a, tokenI33);
                }
                map.put(tokenI33.image, f5VarW);
            } else {
                if (f5VarW != null) {
                    throw new ParseException("\"Catch-all\" macro parameter may not have a default value.", this.f20978a, tokenI33);
                }
                str = tokenI33.image;
            }
            i3 = -1;
            r8 = 0;
        }
    }

    public final u6 P(f5 f5Var) throws ParseException {
        new ArrayList();
        i3(MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET);
        ArrayList arrayListE0 = e0();
        Token tokenI3 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH);
        arrayListE0.trimToSize();
        u6 u6Var = new u6(f5Var, arrayListE0);
        u6Var.B(this.f20978a, f5Var, tokenI3);
        return u6Var;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.calcSwitchOut(SwitchRegionMaker.java:217)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:68)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:71)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:71)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:71)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:71)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:282)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:65)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final freemarker.core.x7 Q() throws freemarker.core.ParseException {
        /*
            Method dump skipped, instruction units count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.FMParser.Q():freemarker.core.x7");
    }

    public final f5 R() throws ParseException {
        int i;
        f5 f5VarW0 = w0();
        while (X0(Integer.MAX_VALUE)) {
            int iO3 = this.t;
            if (iO3 == -1) {
                iO3 = o3();
            }
            if (iO3 == 122) {
                i3(122);
                i = 1;
            } else if (iO3 == 125) {
                i3(125);
                i = 2;
            } else {
                if (iO3 != 126) {
                    this.y[7] = this.x;
                    i3(-1);
                    throw new ParseException();
                }
                i3(126);
                i = 3;
            }
            f5 f5VarW02 = w0();
            x3(f5VarW0);
            x3(f5VarW02);
            f5 dVar = new d(f5VarW0, f5VarW02, i);
            dVar.A(this.f20978a, f5VarW0, f5VarW02);
            f5VarW0 = dVar;
        }
        return f5VarW0;
    }

    public final HashMap S() throws ParseException {
        int iO3;
        HashMap map = new HashMap();
        do {
            Token tokenI3 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO);
            i3(105);
            this.q.c(4);
            this.q.l = true;
            map.put(tokenI3.image, w());
            iO3 = this.t;
            if (iO3 == -1) {
                iO3 = o3();
            }
        } while (iO3 == 142);
        this.y[77] = this.x;
        this.q.l = false;
        return map;
    }

    public final w7 T() throws ParseException {
        Token tokenI3;
        k kVar;
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        if (iO3 == 65) {
            tokenI3 = i3(65);
            kVar = new k(null);
            kVar.D(this.f20978a, tokenI3, tokenI3);
        } else {
            if (iO3 != 66) {
                this.y[44] = this.x;
                i3(-1);
                throw new ParseException();
            }
            tokenI3 = i3(66);
            ArrayList arrayListE0 = e0();
            Token tokenN = N();
            kVar = new k(arrayListE0);
            kVar.D(this.f20978a, tokenI3, tokenN);
        }
        if (this.m) {
            return kVar;
        }
        throw new ParseException("Cannot use a " + tokenI3.image + " instruction outside a macro.", this.f20978a, tokenI3);
    }

    public final y6 U() throws ParseException {
        Token tokenI3 = i3(31);
        int i = this.g;
        this.g = 20;
        C3();
        x7 x7VarQ = Q();
        Token tokenI32 = i3(50);
        y6 y6Var = new y6(x7VarQ);
        y6Var.D(this.f20978a, tokenI3, tokenI32);
        this.g = i;
        C3();
        return y6Var;
    }

    public final z6 V() throws ParseException {
        Token tokenI3 = i3(72);
        if (this.o.isEmpty()) {
            throw new ParseException("#noescape with no matching #escape encountered.", this.f20978a, tokenI3);
        }
        Object objRemoveFirst = this.o.removeFirst();
        x7 x7VarQ = Q();
        Token tokenI32 = i3(73);
        this.o.addFirst(objRemoveFirst);
        z6 z6Var = new z6(x7VarQ);
        z6Var.D(this.f20978a, tokenI3, tokenI32);
        return z6Var;
    }

    public final a8 W() throws ParseException {
        StringBuilder sb = new StringBuilder();
        Token tokenI3 = i3(35);
        Token tokenZ0 = z0(tokenI3, sb);
        a8 a8Var = new a8(sb.toString(), true);
        a8Var.D(this.f20978a, tokenI3, tokenZ0);
        return a8Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [freemarker.core.f5, freemarker.core.z7] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [freemarker.core.f5] */
    /* JADX WARN: Type inference failed for: r2v6, types: [freemarker.core.a7, freemarker.core.z7] */
    /* JADX WARN: Type inference failed for: r2v8 */
    public final f5 X() throws ParseException {
        int iO3;
        ArrayList arrayList = new ArrayList();
        do {
            arrayList.add(i3(129));
            iO3 = this.t;
            if (iO3 == -1) {
                iO3 = o3();
            }
        } while (iO3 == 129);
        this.y[4] = this.x;
        ?? r2 = 0;
        int i = 0;
        ?? G0 = g0();
        while (i < arrayList.size()) {
            ?? a7Var = new a7(G0);
            a7Var.C(this.f20978a, (Token) arrayList.get((arrayList.size() - i) - 1), G0);
            i++;
            G0 = a7Var;
            r2 = a7Var;
        }
        return r2;
    }

    public final f5 Y() throws ParseException {
        Token tokenI3;
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        if (iO3 == 97) {
            tokenI3 = i3(97);
        } else {
            if (iO3 != 98) {
                this.y[13] = this.x;
                i3(-1);
                throw new ParseException();
            }
            tokenI3 = i3(98);
        }
        c7 c7Var = new c7(this.i.q().k(tokenI3.image));
        c7Var.D(this.f20978a, tokenI3, tokenI3);
        return c7Var;
    }

    public final d7 Z() throws ParseException {
        Token tokenI3;
        d7 d7Var;
        Token tokenI32 = i3(83);
        f5 f5VarW = w();
        x3(f5VarW);
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        j12 j12Var = null;
        if (iO3 != 131) {
            this.y[29] = this.x;
            tokenI3 = null;
        } else {
            i3(131);
            tokenI3 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO);
        }
        Token tokenI33 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME);
        if (this.h) {
            ap2 ap2Var = this.f;
            if (ap2Var instanceof j12) {
                j12Var = (j12) ap2Var;
            }
        }
        if (tokenI3 != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(tokenI3.image, "mM", true);
            int i = -1;
            int i2 = -1;
            while (true) {
                char c2 = '-';
                while (stringTokenizer.hasMoreTokens()) {
                    String strNextToken = stringTokenizer.nextToken();
                    if (c2 != '-') {
                        if (c2 != 'M') {
                            if (c2 != 'm') {
                                throw new ParseException("Invalid formatting string", this.f20978a, tokenI3);
                            }
                            if (i2 != -1) {
                                throw new ParseException("Invalid formatting string", this.f20978a, tokenI3);
                            }
                            try {
                                i2 = Integer.parseInt(strNextToken);
                            } catch (ParseException unused) {
                                throw new ParseException("Invalid format specifier " + tokenI3.image, this.f20978a, tokenI3);
                            } catch (NumberFormatException unused2) {
                                throw new ParseException("Invalid number in the format specifier " + tokenI3.image, this.f20978a, tokenI3);
                            }
                        } else {
                            if (i != -1) {
                                throw new ParseException("Invalid formatting string", this.f20978a, tokenI3);
                            }
                            i = Integer.parseInt(strNextToken);
                        }
                    } else if (strNextToken.equals("m")) {
                        c2 = 'm';
                    } else {
                        if (!strNextToken.equals("M")) {
                            throw new ParseException();
                        }
                        c2 = 'M';
                    }
                }
                if (i == -1) {
                    if (i2 == -1) {
                        throw new ParseException("Invalid format specification, at least one of m and M must be specified!", this.f20978a, tokenI3);
                    }
                    i = i2;
                } else if (i2 == -1) {
                    i2 = 0;
                }
                if (i2 > i) {
                    throw new ParseException("Invalid format specification, min cannot be greater than max!", this.f20978a, tokenI3);
                }
                if (i2 > 50 || i > 50) {
                    throw new ParseException("Cannot specify more than 50 fraction digits", this.f20978a, tokenI3);
                }
                d7Var = new d7(f5VarW, i2, i, j12Var);
            }
        } else {
            d7Var = new d7(f5VarW, j12Var);
        }
        d7Var.D(this.f20978a, tokenI32, tokenI33);
        return d7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [freemarker.core.f5, freemarker.core.z7] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [freemarker.core.d] */
    /* JADX WARN: Type inference failed for: r1v7, types: [freemarker.core.z7] */
    /* JADX WARN: Type inference failed for: r1v8, types: [freemarker.core.a] */
    /* JADX WARN: Type inference failed for: r5v0, types: [freemarker.core.FMParser] */
    public final f5 a() throws ParseException {
        boolean z;
        ?? dVar;
        ?? R = R();
        while (O0(Integer.MAX_VALUE)) {
            int iO3 = this.t;
            if (iO3 == -1) {
                iO3 = o3();
            }
            if (iO3 == 120) {
                i3(120);
                z = true;
            } else {
                if (iO3 != 121) {
                    this.y[6] = this.x;
                    i3(-1);
                    throw new ParseException();
                }
                i3(121);
                z = false;
            }
            f5 f5VarR = R();
            if (z) {
                dVar = new freemarker.core.a(R, f5VarR);
            } else {
                x3(R);
                x3(f5VarR);
                dVar = new d(R, f5VarR, 0);
            }
            dVar.A(this.f20978a, R, f5VarR);
            R = dVar;
        }
        return R;
    }

    public final f5 a0() throws ParseException {
        f5 f5VarB = b();
        while (c1(Integer.MAX_VALUE)) {
            i3(128);
            f5 f5VarB2 = b();
            F0(f5VarB);
            F0(f5VarB2);
            f5 e7Var = new e7(f5VarB, f5VarB2);
            e7Var.A(this.f20978a, f5VarB, f5VarB2);
            f5VarB = e7Var;
        }
        return f5VarB;
    }

    public final f5 b() throws ParseException {
        f5 f5VarT = t();
        while (b1(Integer.MAX_VALUE)) {
            i3(127);
            f5 f5VarT2 = t();
            F0(f5VarT);
            F0(f5VarT2);
            f5 bVar = new freemarker.core.b(f5VarT, f5VarT2);
            bVar.A(this.f20978a, f5VarT, f5VarT2);
            f5VarT = bVar;
        }
        return f5VarT;
    }

    public final f7 b0() throws ParseException {
        Token tokenI3 = i3(29);
        f5 f5VarW = w();
        i3(148);
        if (!f5VarW.Y()) {
            throw new ParseException("Parameter expression must be parse-time evaluable (constant): " + f5VarW.n(), f5VarW);
        }
        try {
            freemarker.template.l lVarK = f5VarW.K(null);
            if (!(lVarK instanceof nu3)) {
                throw new ParseException("Parameter must be a string, but was: " + ClassUtil.e(lVarK), f5VarW);
            }
            try {
                String asString = ((nu3) lVarK).getAsString();
                ap2 ap2Var = this.f;
                try {
                    if (!asString.startsWith("{")) {
                        this.f = this.f20978a.R1().o2(asString);
                    } else {
                        if (!asString.endsWith("}")) {
                            throw new ParseException("Output format name that starts with '{' must end with '}': " + asString, this.f20978a, tokenI3);
                        }
                        ap2 ap2VarO2 = this.f20978a.R1().o2(asString.substring(1, asString.length() - 1));
                        if (!(ap2VarO2 instanceof j12)) {
                            throw new ParseException("The output format inside the {...} must be a markup format, but was: " + ap2VarO2, this.f20978a, tokenI3);
                        }
                        ap2 ap2Var2 = this.f;
                        if (!(ap2Var2 instanceof j12)) {
                            throw new ParseException("The current output format must be a markup format when using {...}, but was: " + this.f, this.f20978a, tokenI3);
                        }
                        this.f = new qz((j12) ap2Var2, (j12) ap2VarO2);
                    }
                    C3();
                    x7 x7VarQ = Q();
                    Token tokenI32 = i3(48);
                    f7 f7Var = new f7(x7VarQ, f5VarW);
                    f7Var.D(this.f20978a, tokenI3, tokenI32);
                    this.f = ap2Var;
                    C3();
                    return f7Var;
                } catch (UnregisteredOutputFormatException e) {
                    throw new ParseException(e.getMessage(), this.f20978a, tokenI3, e.getCause());
                } catch (IllegalArgumentException e2) {
                    throw new ParseException("Invalid format name: " + e2.getMessage(), this.f20978a, tokenI3, e2.getCause());
                }
            } catch (TemplateModelException e3) {
                throw new ParseException("Could not evaluate expression (on parse-time): " + f5VarW.n() + "\nUnderlying cause: " + e3, f5VarW, e3);
            }
        } catch (Exception e4) {
            throw new ParseException("Could not evaluate expression (on parse-time): " + f5VarW.n() + "\nUnderlying cause: " + e4, f5VarW, e4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0175  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final w7 c() throws ParseException {
        Token tokenI3;
        int i;
        Token token;
        f5 f5VarW;
        f5 f5VarW2;
        int i2;
        Token token2;
        f5 f5VarW3;
        f5 f5Var;
        Token tokenI32;
        ArrayList arrayList = new ArrayList();
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        switch (iO3) {
            case 16:
                tokenI3 = i3(16);
                i = 1;
                break;
            case 17:
                tokenI3 = i3(17);
                i = 3;
                break;
            case 18:
                tokenI3 = i3(18);
                if (!this.m && !this.n) {
                    throw new ParseException("Local variable assigned outside a macro.", this.f20978a, tokenI3);
                }
                i = 2;
                break;
                break;
            default:
                this.y[46] = this.x;
                i3(-1);
                throw new ParseException();
        }
        f5 f5VarE = E();
        String asString = f5VarE instanceof t7 ? ((t7) f5VarE).getAsString() : ((s5) f5VarE).d0();
        int iO32 = this.t;
        if (iO32 == -1) {
            iO32 = o3();
        }
        if (iO32 != 105) {
            if (iO32 == 139 || iO32 == 148) {
                int iO33 = this.t;
                if (iO33 == -1) {
                    iO33 = o3();
                }
                if (iO33 != 139) {
                    this.y[55] = this.x;
                    f5Var = null;
                } else {
                    Token tokenI33 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE);
                    f5 f5VarW4 = w();
                    if (i != 1) {
                        throw new ParseException("Cannot assign to namespace here.", this.f20978a, tokenI33);
                    }
                    f5Var = f5VarW4;
                }
                i3(148);
                x7 x7VarQ = Q();
                int iO34 = this.t;
                if (iO34 == -1) {
                    iO34 = o3();
                }
                switch (iO34) {
                    case 43:
                        tokenI32 = i3(43);
                        if (i != 2) {
                            throw new ParseException("Mismatched assignment tags.", this.f20978a, tokenI32);
                        }
                        break;
                    case 44:
                        tokenI32 = i3(44);
                        if (i != 3) {
                            throw new ParseException("Mismatched assignment tags", this.f20978a, tokenI32);
                        }
                        break;
                    case 45:
                        tokenI32 = i3(45);
                        if (i != 1) {
                            throw new ParseException("Mismatched assignment tags.", this.f20978a, tokenI32);
                        }
                        break;
                    default:
                        this.y[56] = this.x;
                        i3(-1);
                        throw new ParseException();
                }
                j jVar = new j(x7VarQ, asString, i, f5Var, N0());
                jVar.D(this.f20978a, tokenI3, tokenI32);
                return jVar;
            }
            switch (iO32) {
                case 108:
                case 109:
                case 110:
                case 111:
                case 112:
                case 113:
                case 114:
                    break;
                default:
                    this.y[57] = this.x;
                    i3(-1);
                    throw new ParseException();
            }
        }
        int iO35 = this.t;
        if (iO35 == -1) {
            iO35 = o3();
        }
        int i3 = 112;
        int i4 = 113;
        if (iO35 != 105) {
            switch (iO35) {
                case 108:
                case 109:
                case 110:
                case 111:
                case 112:
                    int iO36 = this.t;
                    if (iO36 == -1) {
                        iO36 = o3();
                    }
                    if (iO36 != 105) {
                        switch (iO36) {
                            case 108:
                                i3(108);
                                break;
                            case 109:
                                i3(109);
                                break;
                            case 110:
                                i3(110);
                                break;
                            case 111:
                                i3(111);
                                break;
                            case 112:
                                i3(112);
                                break;
                            default:
                                this.y[47] = this.x;
                                i3(-1);
                                throw new ParseException();
                        }
                    } else {
                        i3(105);
                    }
                    token = this.r;
                    f5VarW = w();
                    break;
                case 113:
                case 114:
                    int iO37 = this.t;
                    if (iO37 == -1) {
                        iO37 = o3();
                    }
                    if (iO37 == 113) {
                        i3(113);
                    } else {
                        if (iO37 != 114) {
                            this.y[48] = this.x;
                            i3(-1);
                            throw new ParseException();
                        }
                        i3(114);
                    }
                    token = this.r;
                    f5VarW = null;
                    break;
                default:
                    this.y[49] = this.x;
                    i3(-1);
                    throw new ParseException();
            }
        }
        e eVar = new e(asString, token.kind, f5VarW, i);
        if (f5VarW != null) {
            eVar.A(this.f20978a, f5VarE, f5VarW);
        } else {
            eVar.B(this.f20978a, f5VarE, token);
        }
        arrayList.add(eVar);
        while (Q0(Integer.MAX_VALUE)) {
            int iO38 = this.t;
            if (iO38 == -1) {
                iO38 = o3();
            }
            if (iO38 != 130) {
                this.y[50] = this.x;
            } else {
                i3(130);
            }
            f5 f5VarE2 = E();
            String asString2 = f5VarE2 instanceof t7 ? ((t7) f5VarE2).getAsString() : ((s5) f5VarE2).d0();
            int iO39 = this.t;
            if (iO39 == -1) {
                iO39 = o3();
            }
            if (iO39 != 105) {
                switch (iO39) {
                    case 108:
                    case 109:
                    case 110:
                    case 111:
                    case 112:
                        int iO310 = this.t;
                        if (iO310 == -1) {
                            iO310 = o3();
                        }
                        if (iO310 != 105) {
                            switch (iO310) {
                                case 108:
                                    i3(108);
                                    break;
                                case 109:
                                    i3(109);
                                    break;
                                case 110:
                                    i3(110);
                                    break;
                                case 111:
                                    i3(111);
                                    break;
                                case 112:
                                    i3(i3);
                                    break;
                                default:
                                    this.y[51] = this.x;
                                    i3(-1);
                                    throw new ParseException();
                            }
                        } else {
                            i3(105);
                        }
                        token2 = this.r;
                        f5VarW3 = w();
                        break;
                    case 113:
                    case 114:
                        int iO311 = this.t;
                        if (iO311 == -1) {
                            iO311 = o3();
                        }
                        if (iO311 == i4) {
                            i3(i4);
                        } else {
                            if (iO311 != 114) {
                                this.y[52] = this.x;
                                i3(-1);
                                throw new ParseException();
                            }
                            i3(114);
                        }
                        token2 = this.r;
                        f5VarW3 = null;
                        break;
                    default:
                        this.y[53] = this.x;
                        i3(-1);
                        throw new ParseException();
                }
            }
            e eVar2 = new e(asString2, token2.kind, f5VarW3, i);
            if (f5VarW3 != null) {
                eVar2.A(this.f20978a, f5VarE2, f5VarW3);
            } else {
                eVar2.B(this.f20978a, f5VarE2, token2);
            }
            arrayList.add(eVar2);
            i3 = 112;
            i4 = 113;
        }
        int iO312 = this.t;
        if (iO312 == -1) {
            iO312 = o3();
        }
        if (iO312 != 139) {
            this.y[54] = this.x;
            i2 = 1;
            f5VarW2 = null;
        } else {
            Token tokenI34 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE);
            f5VarW2 = w();
            i2 = 1;
            if (i != 1) {
                throw new ParseException("Cannot assign to namespace here.", this.f20978a, tokenI34);
            }
        }
        Token tokenN = N();
        if (arrayList.size() == i2) {
            e eVar3 = (e) arrayList.get(0);
            eVar3.s0(f5VarW2);
            eVar3.D(this.f20978a, tokenI3, tokenN);
            return eVar3;
        }
        f fVar = new f(i);
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            fVar.p0((e) arrayList.get(i5));
        }
        fVar.q0(f5VarW2);
        fVar.D(this.f20978a, tokenI3, tokenN);
        return fVar;
    }

    public final a8 c0() throws ParseException {
        Token tokenI3;
        StringBuilder sb = new StringBuilder();
        Token token = null;
        Token token2 = null;
        while (true) {
            int iO3 = this.t;
            if (iO3 == -1) {
                iO3 = o3();
            }
            switch (iO3) {
                case 79:
                    tokenI3 = i3(79);
                    break;
                case 80:
                    tokenI3 = i3(80);
                    break;
                case 81:
                    tokenI3 = i3(81);
                    break;
                default:
                    this.y[95] = this.x;
                    i3(-1);
                    throw new ParseException();
            }
            sb.append(tokenI3.image);
            if (token == null) {
                token = tokenI3;
            }
            if (token2 != null) {
                token2.next = null;
            }
            int iO32 = this.t;
            if (iO32 == -1) {
                iO32 = o3();
            }
            switch (iO32) {
                case 79:
                case 80:
                case 81:
                    token2 = tokenI3;
                    break;
                default:
                    this.y[96] = this.x;
                    if (this.f20980c && this.p == 1 && !this.d) {
                        return null;
                    }
                    a8 a8Var = new a8(sb.toString(), false);
                    a8Var.D(this.f20978a, token, tokenI3);
                    return a8Var;
            }
        }
    }

    public final f5 d() throws ParseException {
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        if (iO3 == 133) {
            return L();
        }
        if (iO3 == 135) {
            return d0();
        }
        if (iO3 == 137) {
            return B();
        }
        if (iO3 == 142) {
            return D();
        }
        switch (iO3) {
            case 93:
            case 94:
                return r0(true);
            case 95:
            case 96:
                return g();
            case 97:
            case 98:
                return Y();
            case 99:
                return j();
            default:
                this.y[2] = this.x;
                i3(-1);
                throw new ParseException();
        }
    }

    public final f5 d0() throws ParseException {
        Token tokenI3 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET);
        f5 f5VarW = w();
        Token tokenI32 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH);
        i7 i7Var = new i7(f5VarW);
        i7Var.D(this.f20978a, tokenI3, tokenI32);
        return i7Var;
    }

    public final g e() throws ParseException {
        Token tokenI3;
        Token tokenI32 = i3(6);
        x7 x7VarQ = Q();
        l7 l7VarI0 = i0();
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        if (iO3 == 40) {
            tokenI3 = i3(40);
        } else {
            if (iO3 != 41) {
                this.y[32] = this.x;
                i3(-1);
                throw new ParseException();
            }
            tokenI3 = i3(41);
        }
        g gVar = new g(x7VarQ, l7VarI0);
        gVar.D(this.f20978a, tokenI32, tokenI3);
        return gVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList e0() throws ParseException {
        ArrayList arrayList = new ArrayList();
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        if (iO3 != 120 && iO3 != 121 && iO3 != 129 && iO3 != 133 && iO3 != 135 && iO3 != 137 && iO3 != 142) {
            switch (iO3) {
                case 93:
                case 94:
                case 95:
                case 96:
                case 97:
                case 98:
                case 99:
                    break;
                default:
                    this.y[80] = this.x;
                    break;
            }
        } else {
            arrayList.add(w());
            while (true) {
                int iO32 = this.t;
                if (iO32 == -1) {
                    iO32 = o3();
                }
                if (iO32 != 120 && iO32 != 121 && iO32 != 129 && iO32 != 130 && iO32 != 133 && iO32 != 135 && iO32 != 137 && iO32 != 142) {
                    switch (iO32) {
                        case 93:
                        case 94:
                        case 95:
                        case 96:
                        case 97:
                        case 98:
                        case 99:
                            break;
                        default:
                            this.y[78] = this.x;
                            break;
                    }
                }
                int iO33 = this.t;
                if (iO33 == -1) {
                    iO33 = o3();
                }
                if (iO33 != 130) {
                    this.y[79] = this.x;
                } else {
                    i3(130);
                }
                arrayList.add(w());
            }
        }
        return arrayList;
    }

    public final h f() throws ParseException {
        Token tokenI3 = i3(30);
        G0(tokenI3);
        int i = this.g;
        this.g = 22;
        C3();
        x7 x7VarQ = Q();
        Token tokenI32 = i3(49);
        h hVar = new h(x7VarQ);
        hVar.D(this.f20978a, tokenI3, tokenI32);
        this.g = i;
        C3();
        return hVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList f0() throws ParseException {
        ArrayList arrayList = new ArrayList();
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        if (iO3 != 120 && iO3 != 121 && iO3 != 129 && iO3 != 133 && iO3 != 135 && iO3 != 137 && iO3 != 142) {
            switch (iO3) {
                case 93:
                case 94:
                case 95:
                case 96:
                case 97:
                case 98:
                case 99:
                    break;
                default:
                    this.y[83] = this.x;
                    break;
            }
        } else {
            arrayList.add(M());
            while (true) {
                int iO32 = this.t;
                if (iO32 == -1) {
                    iO32 = o3();
                }
                if (iO32 != 120 && iO32 != 121 && iO32 != 129 && iO32 != 130 && iO32 != 133 && iO32 != 135 && iO32 != 137 && iO32 != 142) {
                    switch (iO32) {
                        case 93:
                        case 94:
                        case 95:
                        case 96:
                        case 97:
                        case 98:
                        case 99:
                            break;
                        default:
                            this.y[81] = this.x;
                            break;
                    }
                }
                int iO33 = this.t;
                if (iO33 == -1) {
                    iO33 = o3();
                }
                if (iO33 != 130) {
                    this.y[82] = this.x;
                } else {
                    i3(130);
                }
                arrayList.add(M());
            }
        }
        return arrayList;
    }

    public final f5 g() throws ParseException {
        Token tokenI3;
        m mVar;
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        if (iO3 == 95) {
            tokenI3 = i3(95);
            mVar = new m(false);
        } else {
            if (iO3 != 96) {
                this.y[23] = this.x;
                i3(-1);
                throw new ParseException();
            }
            tokenI3 = i3(96);
            mVar = new m(true);
        }
        mVar.D(this.f20978a, tokenI3, tokenI3);
        return mVar;
    }

    public final f5 g0() throws ParseException {
        f5 f5VarD = d();
        while (true) {
            int iO3 = this.t;
            if (iO3 == -1) {
                iO3 = o3();
            }
            if (iO3 != 99 && iO3 != 129 && iO3 != 133 && iO3 != 135 && iO3 != 153 && iO3 != 103 && iO3 != 104) {
                this.y[0] = this.x;
                return f5VarD;
            }
            int iO32 = this.t;
            if (iO32 == -1) {
                iO32 = o3();
            }
            if (iO32 != 99) {
                if (iO32 != 129) {
                    if (iO32 == 133) {
                        f5VarD = r(f5VarD);
                    } else if (iO32 == 135) {
                        f5VarD = P(f5VarD);
                    } else if (iO32 != 153) {
                        if (iO32 == 103) {
                            f5VarD = i(f5VarD);
                        } else {
                            if (iO32 != 104) {
                                this.y[1] = this.x;
                                i3(-1);
                                throw new ParseException();
                            }
                            f5VarD = v(f5VarD);
                        }
                    }
                }
                f5VarD = p(f5VarD);
            } else {
                f5VarD = q(f5VarD);
            }
        }
    }

    public final n h() throws ParseException {
        Token tokenI3 = i3(55);
        if (this.k >= 1) {
            n nVar = new n();
            nVar.D(this.f20978a, tokenI3, tokenI3);
            return nVar;
        }
        throw new ParseException(tokenI3.image + " must be nested inside a directive that supports it:  #list with \"as\", #items, #switch (or the deprecated " + J0() + ")", this.f20978a, tokenI3);
    }

    public final f5 h0() throws ParseException {
        Token token;
        int i;
        f5 f5VarA = a();
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        switch (iO3) {
            case 100:
            case 101:
            case 102:
                int iO32 = this.t;
                if (iO32 == -1) {
                    iO32 = o3();
                }
                f5 f5VarA2 = null;
                switch (iO32) {
                    case 100:
                        Token tokenI3 = i3(100);
                        if (!a1(Integer.MAX_VALUE)) {
                            token = tokenI3;
                            i = 2;
                        } else {
                            f5VarA2 = a();
                            token = tokenI3;
                            i = 0;
                        }
                        break;
                    case 101:
                    case 102:
                        int iO33 = this.t;
                        if (iO33 == -1) {
                            iO33 = o3();
                        }
                        if (iO33 == 101) {
                            i3(101);
                            i = 1;
                        } else {
                            if (iO33 != 102) {
                                this.y[10] = this.x;
                                i3(-1);
                                throw new ParseException();
                            }
                            i3(102);
                            i = 3;
                        }
                        f5VarA2 = a();
                        token = null;
                        break;
                    default:
                        this.y[11] = this.x;
                        i3(-1);
                        throw new ParseException();
                }
                x3(f5VarA);
                if (f5VarA2 != null) {
                    x3(f5VarA2);
                }
                k7 k7Var = new k7(f5VarA, f5VarA2, i);
                if (f5VarA2 != null) {
                    k7Var.A(this.f20978a, f5VarA, f5VarA2);
                } else {
                    k7Var.B(this.f20978a, f5VarA, token);
                }
                return k7Var;
            default:
                this.y[12] = this.x;
                return f5VarA;
        }
    }

    public final f5 i(f5 f5Var) throws ParseException {
        i3(103);
        Token tokenI3 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO);
        this.q.e(tokenI3);
        o oVarL0 = o.l0(this.e, f5Var, tokenI3, this.q);
        oVarL0.B(this.f20978a, f5Var, tokenI3);
        if (!(oVarL0 instanceof r7)) {
            return oVarL0;
        }
        if (oVarL0 instanceof t) {
            if (f5Var instanceof s5) {
                String strD0 = ((s5) f5Var).d0();
                H0(strD0, f5Var, tokenI3);
                ((t) oVarL0).p0(strD0);
                return oVarL0;
            }
            throw new ParseException("Expression used as the left hand operand of ?" + tokenI3.image + " must be a simple loop variable name.", f5Var);
        }
        if (oVarL0 instanceof p) {
            if (!(this.f instanceof j12) || !this.h) {
                return oVarL0;
            }
            throw new ParseException("Using ?" + tokenI3.image + " (legacy escaping) is not allowed when auto-escaping is on with a markup output format (" + this.f.b() + "), to avoid double-escaping mistakes.", this.f20978a, tokenI3);
        }
        if (oVarL0 instanceof t6) {
            ap2 ap2Var = this.f;
            if (ap2Var instanceof j12) {
                ((t6) oVarL0).p0((j12) ap2Var);
                return oVarL0;
            }
            throw new ParseException("?" + tokenI3.image + " can't be used here, as the current output format isn't a markup (escaping) format: " + this.f, this.f20978a, tokenI3);
        }
        if (oVarL0 instanceof g7) {
            ((g7) oVarL0).p0(this.f, this.g);
            return oVarL0;
        }
        boolean z = oVarL0 instanceof b0;
        if (z) {
            b0 b0Var = (b0) oVarL0;
            if (!b0Var.v0()) {
                Token tokenI32 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET);
                ArrayList arrayListE0 = e0();
                Token tokenI33 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH);
                oVarL0.B(this.f20978a, f5Var, tokenI33);
                b0Var.p0(arrayListE0, tokenI32, tokenI33);
                return oVarL0;
            }
        }
        if (z) {
            b0 b0Var2 = (b0) oVarL0;
            if (b0Var2.v0()) {
                Token tokenI34 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET);
                ArrayList arrayListF0 = f0();
                Token tokenI35 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH);
                oVarL0.B(this.f20978a, f5Var, tokenI35);
                b0Var2.p0(arrayListF0, tokenI34, tokenI35);
                return oVarL0;
            }
        }
        if (e1(Integer.MAX_VALUE) && (oVarL0 instanceof a0)) {
            u6 u6VarP = P(oVarL0);
            ((a0) oVarL0).p0();
            return u6VarP;
        }
        if (oVarL0 instanceof a0) {
            return oVarL0;
        }
        throw new AssertionError("Unhandled " + r7.class.getName() + " subclass: " + oVarL0.getClass());
    }

    public final l7 i0() throws ParseException {
        Token tokenI3 = i3(7);
        x7 x7VarQ = Q();
        l7 l7Var = new l7(x7VarQ);
        l7Var.E(this.f20978a, tokenI3, tokenI3, x7VarQ);
        return l7Var;
    }

    public final o4 j() throws ParseException {
        Token tokenI3 = i3(99);
        Token tokenI32 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO);
        this.q.e(tokenI32);
        String str = tokenI32.image;
        o4 o4Var = new o4(tokenI32, this.q, (str.equals("output_format") || str.equals("outputFormat")) ? new SimpleScalar(this.f.b()) : (str.equals("auto_esc") || str.equals("autoEsc")) ? this.h ? freemarker.template.j.l0 : freemarker.template.j.j0 : null);
        o4Var.D(this.f20978a, tokenI3, tokenI32);
        return o4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final m7 j0() throws ParseException {
        Token tokenI3;
        f5 f5Var;
        f5 f5VarW;
        int iO3;
        int iO32 = this.t;
        if (iO32 == -1) {
            iO32 = o3();
        }
        Token tokenN = null;
        f5 f5VarW2 = null;
        if (iO32 == 67) {
            tokenI3 = i3(67);
            f5Var = null;
            f5VarW = null;
        } else {
            if (iO32 != 68) {
                this.y[41] = this.x;
                i3(-1);
                throw new ParseException();
            }
            tokenI3 = i3(68);
            int iO33 = this.t;
            if (iO33 == -1) {
                iO33 = o3();
            }
            if (iO33 == 120 || iO33 == 121 || iO33 == 129 || iO33 == 133 || iO33 == 135 || iO33 == 137 || iO33 == 142) {
                f5VarW = w();
                iO3 = this.t;
                if (iO3 == -1) {
                    iO3 = o3();
                }
                if (iO3 == 141) {
                    this.y[40] = this.x;
                } else {
                    i3(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CODEC_ID);
                    f5VarW2 = w();
                }
                f5 f5Var2 = f5VarW2;
                tokenN = N();
                f5Var = f5Var2;
            } else {
                switch (iO33) {
                    case 93:
                    case 94:
                    case 95:
                    case 96:
                    case 97:
                    case 98:
                    case 99:
                        break;
                    default:
                        this.y[39] = this.x;
                        f5VarW = null;
                        break;
                }
                iO3 = this.t;
                if (iO3 == -1) {
                }
                if (iO3 == 141) {
                }
                f5 f5Var22 = f5VarW2;
                tokenN = N();
                f5Var = f5Var22;
            }
        }
        if (tokenN == null) {
            tokenN = tokenI3;
        }
        m7 m7Var = new m7(f5VarW, f5Var);
        m7Var.D(this.f20978a, tokenI3, tokenN);
        return m7Var;
    }

    public final w7 k() throws ParseException {
        ArrayList arrayListE0;
        HashMap mapS;
        Token tokenI3 = i3(27);
        Token tokenI32 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO);
        s5 s5Var = new s5(tokenI32.image);
        s5Var.D(this.f20978a, tokenI32, tokenI32);
        if (T0(Integer.MAX_VALUE)) {
            mapS = S();
            arrayListE0 = null;
        } else {
            if (S0(Integer.MAX_VALUE)) {
                i3(MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET);
            }
            arrayListE0 = e0();
            int iO3 = this.t;
            if (iO3 == -1) {
                iO3 = o3();
            }
            if (iO3 != 136) {
                this.y[76] = this.x;
            } else {
                i3(MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH);
            }
            mapS = null;
        }
        Token tokenN = N();
        e8 e8Var = arrayListE0 != null ? new e8(s5Var, arrayListE0, x7.f21191c, (List) null) : new e8(s5Var, mapS, x7.f21191c, (List) null);
        e8Var.n = true;
        e8Var.D(this.f20978a, tokenI3, tokenN);
        return e8Var;
    }

    public final f5 k0() throws ParseException {
        Token tokenI3;
        f5 f5VarH0 = h0();
        if (!Z0(Integer.MAX_VALUE)) {
            return f5VarH0;
        }
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        if (iO3 == 150) {
            tokenI3 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_OUTPUT_FPS);
        } else if (iO3 != 151) {
            switch (iO3) {
                case 115:
                    tokenI3 = i3(115);
                    break;
                case 116:
                    tokenI3 = i3(116);
                    break;
                case 117:
                    tokenI3 = i3(117);
                    break;
                case 118:
                    tokenI3 = i3(118);
                    break;
                default:
                    this.y[9] = this.x;
                    i3(-1);
                    throw new ParseException();
            }
        } else {
            tokenI3 = i3(151);
        }
        f5 f5VarH02 = h0();
        t3(f5VarH0, "number");
        t3(f5VarH02, "number");
        u3(f5VarH0, "number");
        u3(f5VarH02, "number");
        w3(f5VarH0, "number");
        w3(f5VarH02, "number");
        r4 r4Var = new r4(f5VarH0, f5VarH02, tokenI3.image);
        r4Var.A(this.f20978a, f5VarH0, f5VarH02);
        return r4Var;
    }

    public final p4 l() throws ParseException {
        Token tokenI3;
        f5 f5VarW;
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        if (iO3 == 15) {
            tokenI3 = i3(15);
            f5VarW = w();
            i3(148);
        } else {
            if (iO3 != 64) {
                this.y[92] = this.x;
                i3(-1);
                throw new ParseException();
            }
            tokenI3 = i3(64);
            f5VarW = null;
        }
        x7 x7VarQ = Q();
        p4 p4Var = new p4(f5VarW, x7VarQ);
        p4Var.E(this.f20978a, tokenI3, tokenI3, x7VarQ);
        return p4Var;
    }

    public final ReturnInstruction l0() throws ParseException {
        Token tokenI3;
        f5 f5VarW;
        Token tokenN;
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        if (iO3 == 26) {
            tokenI3 = i3(26);
            f5VarW = w();
            tokenN = N();
        } else {
            if (iO3 != 57) {
                this.y[42] = this.x;
                i3(-1);
                throw new ParseException();
            }
            tokenI3 = i3(57);
            f5VarW = null;
            tokenN = tokenI3;
        }
        if (this.m) {
            if (f5VarW != null) {
                throw new ParseException("A macro cannot return a value", this.f20978a, tokenI3);
            }
        } else if (this.n) {
            if (f5VarW == null) {
                throw new ParseException("A function must return a value", this.f20978a, tokenI3);
            }
        } else if (f5VarW == null) {
            throw new ParseException("A return instruction can only occur inside a macro or function", this.f20978a, tokenI3);
        }
        ReturnInstruction returnInstruction = new ReturnInstruction(f5VarW);
        returnInstruction.D(this.f20978a, tokenI3, tokenN);
        return returnInstruction;
    }

    public final q4 m() throws ParseException {
        Token tokenI3;
        StringBuilder sb = new StringBuilder();
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        if (iO3 == 33) {
            tokenI3 = i3(33);
        } else {
            if (iO3 != 34) {
                this.y[84] = this.x;
                i3(-1);
                throw new ParseException();
            }
            tokenI3 = i3(34);
        }
        Token tokenZ0 = z0(tokenI3, sb);
        q4 q4Var = new q4(sb.toString());
        q4Var.D(this.f20978a, tokenI3, tokenZ0);
        return q4Var;
    }

    public final w7 m0() throws ParseException {
        if (W0(Integer.MAX_VALUE)) {
            C();
        }
        x7 x7VarQ = Q();
        i3(0);
        w7 w7VarA = x7VarQ.a();
        w7VarA.o0();
        if (!this.d) {
            w7VarA = w7VarA.i0(this.f20979b);
        }
        w7VarA.o0();
        return w7VarA;
    }

    public final s4 n() throws ParseException {
        Token tokenI3 = i3(32);
        x7 x7VarQ = Q();
        Token tokenI32 = i3(51);
        s4 s4Var = new s4(x7VarQ);
        s4Var.D(this.f20978a, tokenI3, tokenI32);
        return s4Var;
    }

    public final o7 n0() throws ParseException {
        Token tokenI3;
        Token tokenI32 = i3(12);
        if (y3() == null) {
            throw new ParseException("#sep must be inside a #list (or " + J0() + ") block.", this.f20978a, tokenI32);
        }
        x7 x7VarQ = Q();
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        if (iO3 != 39) {
            this.y[37] = this.x;
            tokenI3 = null;
        } else {
            tokenI3 = i3(39);
        }
        o7 o7Var = new o7(x7VarQ);
        if (tokenI3 != null) {
            o7Var.D(this.f20978a, tokenI32, tokenI3);
        } else {
            o7Var.E(this.f20978a, tokenI32, tokenI32, x7VarQ);
        }
        return o7Var;
    }

    public final u4 o() throws ParseException {
        Token tokenI3 = i3(56);
        if (this.l >= 1) {
            u4 u4Var = new u4();
            u4Var.D(this.f20978a, tokenI3, tokenI3);
            return u4Var;
        }
        throw new ParseException(tokenI3.image + " must be nested inside a directive that supports it:  #list with \"as\", #items (or the deprecated " + J0() + ")", this.f20978a, tokenI3);
    }

    public final j7 o0() throws ParseException {
        Token tokenI3 = i3(28);
        Token tokenI32 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO);
        i3(105);
        f5 f5VarW = w();
        Token tokenN = N();
        this.q.e(tokenI32);
        j7 j7Var = new j7(tokenI32, this.q, f5VarW, this.f20978a.R1());
        j7Var.D(this.f20978a, tokenI3, tokenN);
        return j7Var;
    }

    public final f5 p(f5 f5Var) throws ParseException {
        Token tokenI3;
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        f5 f5VarW = null;
        if (iO3 == 129) {
            tokenI3 = i3(129);
            if (d1(Integer.MAX_VALUE)) {
                f5VarW = w();
            }
        } else {
            if (iO3 != 153) {
                this.y[15] = this.x;
                i3(-1);
                throw new ParseException();
            }
            tokenI3 = i3(153);
        }
        x4 x4Var = new x4(f5Var, f5VarW);
        if (f5VarW == null) {
            x4Var.z(this.f20978a, f5Var.f21202b, f5Var.f21203c, tokenI3.beginColumn, tokenI3.beginLine);
        } else {
            x4Var.A(this.f20978a, f5Var, f5VarW);
        }
        return x4Var;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.calcSwitchOut(SwitchRegionMaker.java:217)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:68)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:282)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:65)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final java.util.List<java.lang.Object> p0() throws freemarker.core.ParseException {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.FMParser.p0():java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0049 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final f5 q(f5 f5Var) throws ParseException {
        Token tokenI3;
        i3(99);
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        if (iO3 == 95 || iO3 == 96) {
            int iO32 = this.t;
            if (iO32 == -1) {
                iO32 = o3();
            }
            if (iO32 == 95) {
                tokenI3 = i3(95);
            } else if (iO32 != 96) {
                switch (iO32) {
                    case 115:
                        tokenI3 = i3(115);
                        break;
                    case 116:
                        tokenI3 = i3(116);
                        break;
                    case 117:
                        tokenI3 = i3(117);
                        break;
                    case 118:
                        tokenI3 = i3(118);
                        break;
                    default:
                        switch (iO32) {
                            case MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE /* 139 */:
                                tokenI3 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE);
                                break;
                            case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CODEC_ID /* 140 */:
                                tokenI3 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CODEC_ID);
                                break;
                            case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CODEC_ID /* 141 */:
                                tokenI3 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CODEC_ID);
                                break;
                            default:
                                this.y[20] = this.x;
                                i3(-1);
                                throw new ParseException();
                        }
                        break;
                }
            } else {
                tokenI3 = i3(96);
            }
            if (!Character.isLetter(tokenI3.image.charAt(0))) {
                throw new ParseException(tokenI3.image + " is not a valid identifier.", this.f20978a, tokenI3);
            }
        } else if (iO3 == 122) {
            tokenI3 = i3(122);
        } else if (iO3 != 123) {
            switch (iO3) {
                default:
                    switch (iO3) {
                        case MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE /* 139 */:
                        case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CODEC_ID /* 140 */:
                        case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CODEC_ID /* 141 */:
                            break;
                        case MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO /* 142 */:
                            tokenI3 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO);
                            break;
                        default:
                            this.y[21] = this.x;
                            i3(-1);
                            throw new ParseException();
                    }
                case 115:
                case 116:
                case 117:
                case 118:
                    break;
            }
        } else {
            tokenI3 = i3(123);
        }
        u3(f5Var, "hash");
        w3(f5Var, "hash");
        s3(f5Var, "hash");
        z4 z4Var = new z4(f5Var, tokenI3.image);
        z4Var.B(this.f20978a, f5Var, tokenI3);
        return z4Var;
    }

    public final s7 q0() throws ParseException {
        Token tokenI3;
        f5 f5VarW;
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        if (iO3 == 25) {
            tokenI3 = i3(25);
            f5VarW = w();
            N();
        } else {
            if (iO3 != 58) {
                this.y[43] = this.x;
                i3(-1);
                throw new ParseException();
            }
            tokenI3 = i3(58);
            f5VarW = null;
        }
        s7 s7Var = new s7(f5VarW);
        s7Var.D(this.f20978a, tokenI3, tokenI3);
        return s7Var;
    }

    public final f5 r(f5 f5Var) throws ParseException {
        i3(MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START);
        f5 f5VarW = w();
        Token tokenI3 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_SET_MAX_FPS);
        s3(f5Var, "list or hash");
        v3(f5Var, "list or hash");
        a5 a5Var = new a5(f5Var, f5VarW);
        a5Var.B(this.f20978a, f5Var, tokenI3);
        return a5Var;
    }

    public final t7 r0(boolean z) throws ParseException {
        Token tokenI3;
        boolean z2;
        String strA;
        int iO;
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        if (iO3 == 93) {
            tokenI3 = i3(93);
            z2 = false;
        } else {
            if (iO3 != 94) {
                this.y[22] = this.x;
                i3(-1);
                throw new ParseException();
            }
            tokenI3 = i3(94);
            z2 = true;
        }
        if (z2) {
            String str = tokenI3.image;
            strA = str.substring(2, str.length() - 1);
        } else {
            try {
                String str2 = tokenI3.image;
                strA = iq3.a(str2.substring(1, str2.length() - 1));
            } catch (ParseException e) {
                e.lineNumber = tokenI3.beginLine;
                e.columnNumber = tokenI3.beginColumn;
                e.endLineNumber = tokenI3.endLine;
                e.endColumnNumber = tokenI3.endColumn;
                throw e;
            }
        }
        t7 t7Var = new t7(strA);
        t7Var.D(this.f20978a, tokenI3, tokenI3);
        if (z && !z2 && ((((iO = this.i.o()) == 20 || iO == 21) && tokenI3.image.indexOf("${") != -1) || ((iO == 20 && tokenI3.image.indexOf("#{") != -1) || (iO == 22 && tokenI3.image.indexOf("[=") != -1)))) {
            t7Var.f0(this, this.f);
        }
        return t7Var;
    }

    public final b5 s() throws ParseException {
        Token tokenI3 = i3(54);
        x7 x7VarQ = Q();
        b5 b5Var = new b5(x7VarQ);
        b5Var.E(this.f20978a, tokenI3, tokenI3, x7VarQ);
        return b5Var;
    }

    public final y4 s0() throws ParseException {
        Token tokenI3;
        f5 f5VarW;
        Token tokenI32;
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        if (iO3 == 82) {
            tokenI3 = i3(82);
            f5VarW = w();
            tokenI32 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME);
        } else {
            if (iO3 != 84) {
                this.y[28] = this.x;
                i3(-1);
                throw new ParseException();
            }
            tokenI3 = i3(84);
            f5VarW = w();
            tokenI32 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_SET_MAX_FPS);
        }
        t3(f5VarW, "string or something automatically convertible to string (number, date or boolean)");
        u3(f5VarW, "string or something automatically convertible to string (number, date or boolean)");
        y4 y4Var = new y4(f5VarW, I0(f5VarW), this.f, this.h);
        y4Var.D(this.f20978a, tokenI3, tokenI32);
        return y4Var;
    }

    public final f5 t() throws ParseException {
        Token tokenI3;
        f5 f5VarK0 = k0();
        if (!Y0(Integer.MAX_VALUE)) {
            return f5VarK0;
        }
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        switch (iO3) {
            case 105:
                tokenI3 = i3(105);
                break;
            case 106:
                tokenI3 = i3(106);
                break;
            case 107:
                tokenI3 = i3(107);
                break;
            default:
                this.y[8] = this.x;
                i3(-1);
                throw new ParseException();
        }
        f5 f5VarK02 = k0();
        t3(f5VarK0, ResIdentify.RES_TYPE_STRING);
        t3(f5VarK02, ResIdentify.RES_TYPE_STRING);
        u3(f5VarK0, ResIdentify.RES_TYPE_STRING);
        u3(f5VarK02, ResIdentify.RES_TYPE_STRING);
        r4 r4Var = new r4(f5VarK0, f5VarK02, tokenI3.image);
        r4Var.A(this.f20978a, f5VarK0, f5VarK02);
        return r4Var;
    }

    public final u7 t0() throws ParseException {
        w6 w6VarB0;
        Token tokenI3 = i3(14);
        f5 f5VarW = w();
        i3(148);
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        if (iO3 == 33 || iO3 == 34 || iO3 == 79) {
            w6VarB0 = B0();
        } else {
            this.y[88] = this.x;
            w6VarB0 = null;
        }
        this.k++;
        u7 u7Var = new u7(f5VarW, w6VarB0);
        int iO32 = this.t;
        if (iO32 == -1) {
            iO32 = o3();
        }
        if (iO32 == 15 || iO32 == 64) {
            boolean z = false;
            while (true) {
                p4 p4VarL = l();
                if (p4VarL.j == null) {
                    if (z) {
                        throw new ParseException("You can only have one default case in a switch statement", this.f20978a, tokenI3);
                    }
                    z = true;
                }
                u7Var.p0(p4VarL);
                int iO33 = this.t;
                if (iO33 == -1) {
                    iO33 = o3();
                }
                if (iO33 != 15 && iO33 != 64) {
                    this.y[89] = this.x;
                    int iO34 = this.t;
                    if (iO34 == -1) {
                        iO34 = o3();
                    }
                    if (iO34 != 79) {
                        this.y[90] = this.x;
                    } else {
                        i3(79);
                    }
                }
            }
        } else {
            this.y[91] = this.x;
        }
        Token tokenI32 = i3(53);
        this.k--;
        u7Var.D(this.f20978a, tokenI3, tokenI32);
        return u7Var;
    }

    public final c5 u() throws ParseException {
        Token tokenI3 = i3(70);
        if ((this.f instanceof j12) && this.h) {
            throw new ParseException("Using the \"escape\" directive (legacy escaping) is not allowed when auto-escaping is on with a markup output format (" + this.f.b() + "), to avoid confusion and double-escaping mistakes.", this.f20978a, tokenI3);
        }
        Token tokenI32 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO);
        i3(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CODEC_ID);
        f5 f5VarW = w();
        i3(148);
        c5 c5Var = new c5(tokenI32.image, f5VarW, I0(f5VarW));
        this.o.addFirst(c5Var);
        c5Var.q0(Q());
        this.o.removeFirst();
        c5Var.D(this.f20978a, tokenI3, i3(71));
        return c5Var;
    }

    public final b8 u0() throws ParseException {
        Token tokenI3;
        Token tokenI32 = i3(23);
        f5 f5VarW = w();
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        if (iO3 != 131) {
            this.y[85] = this.x;
        } else {
            i3(131);
        }
        x7 x7VarQ = null;
        HashMap map = null;
        while (true) {
            int iO32 = this.t;
            if (iO32 == -1) {
                iO32 = o3();
            }
            if (iO32 != 142) {
                break;
            }
            Token tokenI33 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO);
            i3(105);
            f5 f5VarW2 = w();
            if (map == null) {
                map = new HashMap();
            }
            map.put(tokenI33.image, f5VarW2);
        }
        this.y[86] = this.x;
        int iO33 = this.t;
        if (iO33 == -1) {
            iO33 = o3();
        }
        if (iO33 == 148) {
            i3(148);
            x7VarQ = Q();
            tokenI3 = i3(52);
        } else {
            if (iO33 != 149) {
                this.y[87] = this.x;
                i3(-1);
                throw new ParseException();
            }
            tokenI3 = i3(Opcodes.FCMPL);
        }
        b8 b8Var = new b8(f5VarW, map, x7VarQ);
        b8Var.D(this.f20978a, tokenI32, tokenI3);
        return b8Var;
    }

    public final f5 v(f5 f5Var) throws ParseException {
        Token tokenI3 = i3(104);
        e5 e5Var = new e5(f5Var);
        e5Var.B(this.f20978a, f5Var, tokenI3);
        return e5Var;
    }

    public final w7 v0() throws ParseException {
        Token tokenI3;
        c8 c8Var;
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        switch (iO3) {
            case 60:
                tokenI3 = i3(60);
                c8Var = new c8(true, true);
                break;
            case 61:
                tokenI3 = i3(61);
                c8Var = new c8(true, false);
                break;
            case 62:
                tokenI3 = i3(62);
                c8Var = new c8(false, true);
                break;
            case 63:
                tokenI3 = i3(63);
                c8Var = new c8(false, false);
                break;
            default:
                this.y[45] = this.x;
                i3(-1);
                throw new ParseException();
        }
        c8Var.D(this.f20978a, tokenI3, tokenI3);
        return c8Var;
    }

    public final f5 w() throws ParseException {
        return a0();
    }

    public final f5 w0() throws ParseException {
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        if (iO3 == 120 || iO3 == 121) {
            return x0();
        }
        if (iO3 == 129) {
            return X();
        }
        if (iO3 != 133 && iO3 != 135 && iO3 != 137 && iO3 != 142) {
            switch (iO3) {
                case 93:
                case 94:
                case 95:
                case 96:
                case 97:
                case 98:
                case 99:
                    break;
                default:
                    this.y[3] = this.x;
                    i3(-1);
                    throw new ParseException();
            }
        }
        return g0();
    }

    public final j5 x() throws ParseException {
        Token tokenI3 = i3(69);
        if (!this.m) {
            throw new ParseException("Cannot fall back outside a macro.", this.f20978a, tokenI3);
        }
        j5 j5Var = new j5();
        j5Var.D(this.f20978a, tokenI3, tokenI3);
        return j5Var;
    }

    public final f5 x0() throws ParseException {
        Token tokenI3;
        boolean z;
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        if (iO3 == 120) {
            tokenI3 = i3(120);
            z = false;
        } else {
            if (iO3 != 121) {
                this.y[5] = this.x;
                i3(-1);
                throw new ParseException();
            }
            tokenI3 = i3(121);
            z = true;
        }
        f5 f5VarG0 = g0();
        d8 d8Var = new d8(f5VarG0, z);
        d8Var.C(this.f20978a, tokenI3, f5VarG0);
        return d8Var;
    }

    public final w7 y() throws ParseException {
        Token tokenI3 = i3(59);
        k5 k5Var = new k5();
        k5Var.D(this.f20978a, tokenI3, tokenI3);
        return k5Var;
    }

    public final w7 y0() throws ParseException {
        ArrayList arrayListE0;
        HashMap mapS;
        int i;
        x7 x7Var;
        Token tokenI3;
        List<c> list;
        Token tokenI32 = i3(74);
        f5 f5VarW = w();
        ArrayList arrayList = null;
        f5 f5Var = ((f5VarW instanceof s5) || ((f5VarW instanceof z4) && ((z4) f5VarW).e0())) ? f5VarW : null;
        int iO3 = this.t;
        if (iO3 == -1) {
            iO3 = o3();
        }
        if (iO3 != 152) {
            this.y[68] = this.x;
        } else {
            i3(MediaPlayer.MEDIA_PLAYER_OPTION_GET_CLOCK_DIFF);
        }
        if (R0(Integer.MAX_VALUE)) {
            mapS = S();
            arrayListE0 = null;
        } else {
            arrayListE0 = e0();
            mapS = null;
        }
        int iO32 = this.t;
        if (iO32 == -1) {
            iO32 = o3();
        }
        if (iO32 != 131) {
            this.y[74] = this.x;
        } else {
            i3(131);
            arrayList = new ArrayList(4);
            int iO33 = this.t;
            if (iO33 == -1) {
                iO33 = o3();
            }
            if (iO33 == 142 || iO33 == 152) {
                int iO34 = this.t;
                if (iO34 == -1) {
                    iO34 = o3();
                }
                if (iO34 != 152) {
                    this.y[69] = this.x;
                } else {
                    i3(MediaPlayer.MEDIA_PLAYER_OPTION_GET_CLOCK_DIFF);
                }
                arrayList.add(i3(MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO).image);
                while (true) {
                    int iO35 = this.t;
                    if (iO35 == -1) {
                        iO35 = o3();
                    }
                    if (iO35 != 130 && iO35 != 152) {
                        break;
                    }
                    int iO36 = this.t;
                    if (iO36 == -1) {
                        iO36 = o3();
                    }
                    if (iO36 != 152) {
                        this.y[71] = this.x;
                    } else {
                        i3(MediaPlayer.MEDIA_PLAYER_OPTION_GET_CLOCK_DIFF);
                    }
                    i3(130);
                    int iO37 = this.t;
                    if (iO37 == -1) {
                        iO37 = o3();
                    }
                    if (iO37 != 152) {
                        this.y[72] = this.x;
                    } else {
                        i3(MediaPlayer.MEDIA_PLAYER_OPTION_GET_CLOCK_DIFF);
                    }
                    arrayList.add(i3(MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO).image);
                }
                this.y[70] = this.x;
            } else {
                this.y[73] = this.x;
            }
        }
        int iO38 = this.t;
        if (iO38 == -1) {
            iO38 = o3();
        }
        if (iO38 == 148) {
            i3(148);
            if (arrayList == null || (list = this.j) == null || list.isEmpty()) {
                i = 0;
            } else {
                int size = this.j.size();
                int size2 = arrayList.size();
                i = 0;
                for (int i2 = 0; i2 < size2; i2++) {
                    String str = (String) arrayList.get(i2);
                    int i3 = size - 1;
                    while (true) {
                        if (i3 >= 0) {
                            c cVar = this.j.get(i3);
                            if (cVar.f20984a == null || !cVar.f20984a.equals(str)) {
                                i3--;
                            } else if (cVar.f20986c != 3) {
                                c cVarA3 = A3();
                                cVarA3.f20984a = str;
                                cVarA3.f20986c = 3;
                                i++;
                            }
                        }
                    }
                }
            }
            x7 x7VarQ = Q();
            Token tokenI33 = i3(75);
            for (int i4 = 0; i4 < i; i4++) {
                z3();
            }
            String strTrim = tokenI33.image.substring(3, r10.length() - 1).trim();
            if (strTrim.length() > 0) {
                if (f5Var == null) {
                    throw new ParseException("Expecting </@>", this.f20978a, tokenI33);
                }
                String strN = f5Var.n();
                if (!strTrim.equals(strN)) {
                    throw new ParseException("Expecting </@> or </@" + strN + ">", this.f20978a, tokenI33);
                }
            }
            x7Var = x7VarQ;
            tokenI3 = tokenI33;
        } else {
            if (iO38 != 149) {
                this.y[75] = this.x;
                i3(-1);
                throw new ParseException();
            }
            tokenI3 = i3(Opcodes.FCMPL);
            x7Var = x7.f21191c;
        }
        e8 e8Var = arrayListE0 != null ? new e8(f5VarW, arrayListE0, x7Var, arrayList) : new e8(f5VarW, mapS, x7Var, arrayList);
        e8Var.D(this.f20978a, tokenI32, tokenI3);
        return e8Var;
    }

    public final z5 z() throws ParseException {
        Token tokenI3 = i3(13);
        Token tokenI32 = i3(MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO);
        i3(MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE);
        f5 f5VarW = w();
        i3(148);
        c cVarA3 = A3();
        cVarA3.f20984a = tokenI32.image;
        cVarA3.f20986c = 1;
        this.k++;
        this.l++;
        x7 x7VarQ = Q();
        Token tokenI33 = i3(42);
        this.k--;
        this.l--;
        z3();
        z5 z5Var = new z5(f5VarW, tokenI32.image, null, x7VarQ, false, true);
        z5Var.D(this.f20978a, tokenI3, tokenI33);
        return z5Var;
    }

    public final Token z0(Token token, StringBuilder sb) throws ParseException {
        Token tokenI3;
        while (true) {
            int iO3 = this.t;
            if (iO3 == -1) {
                iO3 = o3();
            }
            switch (iO3) {
                case 154:
                    tokenI3 = i3(154);
                    break;
                case 155:
                    tokenI3 = i3(155);
                    break;
                case 156:
                    tokenI3 = i3(156);
                    break;
                case 157:
                    tokenI3 = i3(157);
                    break;
                default:
                    this.y[97] = this.x;
                    i3(-1);
                    throw new ParseException();
            }
            sb.append(tokenI3.image);
            int iO32 = this.t;
            if (iO32 == -1) {
                iO32 = o3();
            }
            switch (iO32) {
                case 154:
                case 155:
                case 156:
                case 157:
                    break;
                default:
                    this.y[98] = this.x;
                    sb.setLength(sb.length() - tokenI3.image.length());
                    if (tokenI3.image.endsWith(";") || freemarker.template.n.k(this.f20978a) < freemarker.template.n.d) {
                        return tokenI3;
                    }
                    throw new ParseException("Unclosed \"" + token.image + "\"", this.f20978a, token);
            }
        }
    }

    public FMParser(Template template, boolean z, i5 i5Var, fq2 fq2Var) {
        ap2 ap2VarM0;
        this(i5Var);
        NullArgumentException.check(fq2Var);
        this.i = fq2Var;
        NullArgumentException.check(template);
        this.f20978a = template;
        if (fq2Var instanceof m6) {
            m6 m6Var = (m6) fq2Var;
            m6Var.a(template.q());
            m6Var.b(template.R1().l());
            m6Var.c(template.f());
            m6Var.d(template.Y1().g());
            m6Var.e(template.Y1().i());
        }
        int iIntValue = fq2Var.n().intValue();
        this.q.q = iIntValue;
        this.e = iIntValue;
        if (!fq2Var.g() || (ap2VarM0 = M0()) == null) {
            this.g = fq2Var.l();
            this.f = fq2Var.f();
        } else {
            this.g = 21;
            this.f = ap2VarM0;
        }
        C3();
        this.q.y0(this);
        this.q.h = fq2Var.k();
        int iS = fq2Var.s();
        if (iS == 0) {
            this.q.j = true;
        } else if (iS == 1) {
            this.q.i = false;
        } else {
            if (iS != 2) {
                throw new IllegalArgumentException("Illegal argument for tagSyntax: " + iS);
            }
            this.q.i = true;
        }
        this.q.m = fq2Var.o();
        int iP = fq2Var.p();
        switch (iP) {
            case 10:
            case 11:
            case 12:
                i5 i5Var2 = this.q;
                i5Var2.n = iP;
                i5Var2.o = iP;
                this.f20979b = fq2Var.h();
                if (z) {
                    freemarker.template.n.l(template, this.h);
                    freemarker.template.n.m(template, this.f);
                    return;
                }
                return;
            default:
                throw new IllegalArgumentException("Illegal argument for namingConvention: " + iP);
        }
    }

    public FMParser(i5 i5Var) {
        this.o = new LinkedList();
        this.y = new int[116];
        this.z = new b[17];
        int i = 0;
        this.A = false;
        this.B = 0;
        this.C = new LookaheadSuccess();
        this.D = new ArrayList();
        this.F = -1;
        this.G = new int[100];
        this.q = i5Var;
        this.r = new Token();
        this.t = -1;
        this.x = 0;
        for (int i2 = 0; i2 < 116; i2++) {
            this.y[i2] = -1;
        }
        while (true) {
            b[] bVarArr = this.z;
            if (i >= bVarArr.length) {
                return;
            }
            bVarArr[i] = new b();
            i++;
        }
    }
}
