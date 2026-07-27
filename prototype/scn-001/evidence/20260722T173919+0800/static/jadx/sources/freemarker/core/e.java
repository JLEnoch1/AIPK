package freemarker.core;

import com.baidu.mapapi.http.HttpClient;
import com.huawei.hms.framework.common.ContainerUtils;
import defpackage.lu3;
import defpackage.nu3;
import defpackage.yi4;
import freemarker.core.Environment;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
final class e extends w7 {
    private static final Number o = 1;
    private final int j;
    private final String k;
    private final int l;
    private final f5 m;
    private f5 n;

    e(String str, int i, f5 f5Var, int i2) {
        this.j = i2;
        this.k = str;
        if (i == 105) {
            this.l = 65536;
        } else {
            switch (i) {
                case 108:
                    this.l = 65537;
                    break;
                case 109:
                    this.l = 0;
                    break;
                case 110:
                    this.l = 1;
                    break;
                case 111:
                    this.l = 2;
                    break;
                case 112:
                    this.l = 3;
                    break;
                case 113:
                    this.l = 65538;
                    break;
                case 114:
                    this.l = 65539;
                    break;
                default:
                    throw new BugException();
            }
        }
        this.m = f5Var;
    }

    static String p0(int i) {
        return i == 2 ? "#local" : i == 3 ? "#global" : i == 1 ? "#assign" : "#{unknown_assignment_type}";
    }

    private String q0() {
        int i = this.l;
        if (i == 65536) {
            return ContainerUtils.KEY_VALUE_DELIMITER;
        }
        if (i == 65537) {
            return "+=";
        }
        if (i == 65538) {
            return "++";
        }
        if (i == 65539) {
            return HttpClient.ENDFLAG;
        }
        return d.e0(this.l) + ContainerUtils.KEY_VALUE_DELIMITER;
    }

    static String r0(int i) {
        if (i == 1) {
            return "template namespace";
        }
        if (i == 2) {
            return "local scope";
        }
        if (i == 3) {
            return "global scope";
        }
        throw new AssertionError("Unsupported scope: " + i);
    }

    @Override // freemarker.core.w7
    w7[] F(Environment environment) throws TemplateException {
        Environment.Namespace namespaceH2;
        freemarker.template.l lVarE0;
        f5 f5Var = this.n;
        if (f5Var == null) {
            int i = this.j;
            if (i == 1) {
                namespaceH2 = environment.h2();
            } else if (i == 2) {
                namespaceH2 = null;
            } else {
                if (i != 3) {
                    throw new BugException("Unexpected scope type: " + this.j);
                }
                namespaceH2 = environment.r2();
            }
        } else {
            freemarker.template.l lVarK = f5Var.K(environment);
            try {
                namespaceH2 = (Environment.Namespace) lVarK;
                if (namespaceH2 == null) {
                    throw InvalidReferenceException.getInstance(this.n, environment);
                }
            } catch (ClassCastException unused) {
                throw new NonNamespaceException(this.n, lVarK, environment);
            }
        }
        if (this.l == 65536) {
            lVarE0 = this.m.K(environment);
            if (lVarE0 == null) {
                if (!environment.z0()) {
                    throw InvalidReferenceException.getInstance(this.m, environment);
                }
                lVarE0 = nu3.g0;
            }
        } else {
            freemarker.template.l lVarB2 = namespaceH2 == null ? environment.B2(this.k) : namespaceH2.get(this.k);
            if (this.l == 65537) {
                if (lVarB2 == null) {
                    if (!environment.z0()) {
                        throw InvalidReferenceException.getInstance(this.j, this.k, q0(), environment);
                    }
                    lVarB2 = nu3.g0;
                }
                freemarker.template.l lVar = lVarB2;
                freemarker.template.l lVarK2 = this.m.K(environment);
                if (lVarK2 == null) {
                    if (!environment.z0()) {
                        throw InvalidReferenceException.getInstance(this.m, environment);
                    }
                    lVarK2 = nu3.g0;
                }
                lVarE0 = a.d0(environment, this.n, null, lVar, this.m, lVarK2);
            } else {
                if (!(lVarB2 instanceof lu3)) {
                    if (lVarB2 == null) {
                        throw InvalidReferenceException.getInstance(this.j, this.k, q0(), environment);
                    }
                    throw new NonNumericalException(this.k, lVarB2, (String[]) null, environment);
                }
                Number numberP = d5.p((lu3) lVarB2, null);
                int i2 = this.l;
                lVarE0 = i2 == 65538 ? a.e0(environment, Z(), numberP, o) : i2 == 65539 ? d.d0(environment, Z(), numberP, 0, o) : d.d0(environment, this, numberP, this.l, this.m.W(environment));
            }
        }
        if (namespaceH2 == null) {
            environment.P3(this.k, lVarE0);
        } else {
            namespaceH2.put(this.k, lVarE0);
        }
        return null;
    }

    @Override // freemarker.core.w7
    protected String J(boolean z) {
        StringBuilder sb = new StringBuilder();
        String strQ = Z() instanceof f ? null : q();
        if (strQ != null) {
            if (z) {
                sb.append("<");
            }
            sb.append(strQ);
            sb.append(' ');
        }
        sb.append(yi4.f(this.k));
        if (this.m != null) {
            sb.append(' ');
        }
        sb.append(q0());
        if (this.m != null) {
            sb.append(' ');
            sb.append(this.m.n());
        }
        if (strQ != null) {
            if (this.n != null) {
                sb.append(" in ");
                sb.append(this.n.n());
            }
            if (z) {
                sb.append(">");
            }
        }
        return sb.toString();
    }

    @Override // freemarker.core.z7
    String q() {
        return p0(this.j);
    }

    @Override // freemarker.core.z7
    int s() {
        return 5;
    }

    void s0(f5 f5Var) {
        if (this.j != 1 && f5Var != null) {
            throw new BugException();
        }
        this.n = f5Var;
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        if (i == 0) {
            return h7.h;
        }
        if (i == 1) {
            return h7.i;
        }
        if (i == 2) {
            return h7.j;
        }
        if (i == 3) {
            return h7.k;
        }
        if (i == 4) {
            return h7.l;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        if (i == 0) {
            return this.k;
        }
        if (i == 1) {
            return q0();
        }
        if (i == 2) {
            return this.m;
        }
        if (i == 3) {
            return Integer.valueOf(this.j);
        }
        if (i == 4) {
            return this.n;
        }
        throw new IndexOutOfBoundsException();
    }
}
