package a8;

import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.bj;
import com.oxprobabillity.hardtack.e9;
import com.oxprobabillity.hardtack.fe;
import com.oxprobabillity.hardtack.h2;
import com.oxprobabillity.hardtack.h7;
import com.oxprobabillity.hardtack.ka;
import com.oxprobabillity.hardtack.n2;
import com.oxprobabillity.hardtack.va;
import h2.a8;
import h2.d4;
import h2.s5;
import h2.t5;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.UUID;
import org.maplibre.android.log.Logger;
import y7.o1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class r implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    public /* synthetic */ r(d1 d1Var, j0 j0Var, h0 h0Var, r8.c cVar) {
        this.P = 1;
        this.S = d1Var;
        this.Q = j0Var;
        this.T = h0Var;
        this.R = cVar;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0005. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // r8.a
    public final Object a() {
        b bVar;
        int length;
        boolean z3;
        j jVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        boolean z10 = true;
        char c10 = 1;
        int i10 = 0;
        switch (this.P) {
            case 0:
                j0 j0Var = (j0) this.Q;
                g1 g1Var = (g1) this.S;
                o0 o0Var = (o0) this.T;
                r8.c cVar = (r8.c) this.R;
                c cVar2 = (c) j0Var.f221j.get(g1Var);
                if (cVar2 != null) {
                    byte[] bArr = z0.f261a;
                    jVar = z0.c(new x0(o0Var), j0Var.f219h, j0Var.f220i, cVar2, ((Number) j0Var.f216d.a()).longValue());
                }
                if (jVar != null) {
                    j0Var.o(jVar, z.c.J((UUID) o0Var.f242b));
                }
                if (jVar == null) {
                    z10 = false;
                }
                cVar.g(Boolean.valueOf(z10));
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                d1 d1Var = (d1) this.S;
                j0 j0Var2 = (j0) this.Q;
                h0 h0Var = (h0) this.T;
                r8.c cVar3 = (r8.c) this.R;
                u0 u0Var = d1Var.f175g;
                if (u0Var != null && cVar3 != null) {
                    cVar3.g((b) u0Var.R);
                }
                d1 d1Var2 = h0Var.f204a;
                u0 u0Var2 = d1Var2.f175g;
                if (u0Var2 != null) {
                    Iterator it = d8.o.H0(j0Var2.f228q).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            h0 h0Var2 = (h0) it.next();
                            if (h0Var2 != h0Var) {
                                d1 d1Var3 = h0Var2.f204a;
                                if (d1Var3.f171b != d1Var2.f171b) {
                                    continue;
                                } else {
                                    u0 u0Var3 = d1Var3.f175g;
                                    if (u0Var3 != null) {
                                        bVar = (b) u0Var3.R;
                                    } else {
                                        bVar = null;
                                    }
                                    if (s8.j.b(bVar, (b) u0Var2.R)) {
                                        if (j0.q(j0Var2, u0Var2, d1Var2) != j0.q(j0Var2, u0Var2, d1Var3)) {
                                            z3 = j0.q(j0Var2, u0Var2, d1Var2);
                                        } else {
                                            SecureRandom secureRandom = f.f189a;
                                            byte[] c11 = f.c(d1Var2.f182n);
                                            Arrays.hashCode(c11);
                                            b bVar2 = new b(f.c(d1Var3.f182n));
                                            int length2 = c11.length;
                                            byte[] bArr2 = bVar2.P;
                                            int min = Math.min(length2, bArr2.length);
                                            int i11 = 0;
                                            while (true) {
                                                if (i11 < min) {
                                                    length = (c11[i11] & 255) - (bArr2[i11] & 255);
                                                    if (length == 0) {
                                                        i11++;
                                                    }
                                                } else {
                                                    length = c11.length - bArr2.length;
                                                }
                                            }
                                            if (length < 0) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                        }
                                        if (d1Var2.f176h - d1Var3.f176h > 10000000000L || z3) {
                                            d1Var3.c();
                                        } else {
                                            d1Var2.c();
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                        } else {
                            j0Var2.c();
                        }
                    }
                }
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                Float f10 = (Float) this.Q;
                b1.h0 h0Var3 = (b1.h0) this.S;
                Float f11 = (Float) this.T;
                b1.g0 g0Var = (b1.g0) this.R;
                if (!f10.equals(h0Var3.P) || !f11.equals(h0Var3.Q)) {
                    h0Var3.P = f10;
                    h0Var3.Q = f11;
                    h0Var3.S = new b1.h1(g0Var, b1.e.f585j, f10, f11, null);
                    h0Var3.W.f622b.setValue(Boolean.TRUE);
                    h0Var3.T = false;
                    h0Var3.U = true;
                }
                return c8.a0.f1343a;
            case Logger.DEBUG /* 3 */:
                k2.z0 z0Var = (k2.z0) this.Q;
                k2.z0 z0Var2 = (k2.z0) this.S;
                h2 h2Var = h2.f1698a;
                String str = (String) this.T;
                k2.z0 z0Var3 = (k2.z0) this.R;
                z0Var.setValue(Boolean.TRUE);
                e9.y1(z.c.K("android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"), new b1.a(z0Var, z0Var2, str, z0Var3));
                return c8.a0.f1343a;
            case Logger.INFO /* 4 */:
                y7.g gVar = (y7.g) this.Q;
                r8.a aVar = (r8.a) this.S;
                k2.z0 z0Var4 = (k2.z0) this.T;
                k2.z0 z0Var5 = (k2.z0) this.R;
                try {
                    fe feVar = fe.f1630a;
                    o1 o1Var = (o1) z0Var4.getValue();
                    s8.j.c(o1Var);
                    fe.e(gVar, o1Var);
                    ka.a(0);
                    aVar.a();
                } catch (bj e) {
                    z0Var5.setValue(h7.i(e));
                }
                return c8.a0.f1343a;
            case 5:
                Calendar calendar = (Calendar) this.Q;
                a8 a8Var = (a8) this.S;
                r8.c cVar4 = (r8.c) this.R;
                r8.a aVar2 = (r8.a) this.T;
                calendar.set(11, a8Var.e());
                calendar.set(12, a8Var.f());
                cVar4.g(Long.valueOf(calendar.getTimeInMillis()));
                aVar2.a();
                return c8.a0.f1343a;
            case 6:
                s5 s5Var = (s5) this.Q;
                d9.x xVar = (d9.x) this.S;
                b1.d dVar = (b1.d) this.T;
                r8.a aVar3 = (r8.a) this.R;
                if (((t5) s5Var.f4360d.f4610g.getValue()) == t5.Q) {
                    if (s5Var.f4360d.d().f4619a.containsKey(t5.R)) {
                        d9.z.r(xVar, null, null, new va(dVar, objArr3 == true ? 1 : 0, 4), 3);
                        d9.z.r(xVar, null, null, new d4(s5Var, objArr2 == true ? 1 : 0, i10), 3);
                        return c8.a0.f1343a;
                    }
                }
                d9.z.r(xVar, null, null, new d4(s5Var, objArr == true ? 1 : 0, c10 == true ? 1 : 0), 3).m(new n2(5, aVar3));
                return c8.a0.f1343a;
            default:
                s5 s5Var2 = (s5) this.Q;
                b1.y0 y0Var = (b1.y0) this.S;
                b1.y0 y0Var2 = (b1.y0) this.T;
                b1.y0 y0Var3 = (b1.y0) this.R;
                s5Var2.e = y0Var;
                s5Var2.f4361f = y0Var2;
                s5Var2.f4359c = y0Var3;
                return c8.a0.f1343a;
        }
    }

    public /* synthetic */ r(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.P = i10;
        this.Q = obj;
        this.S = obj2;
        this.T = obj3;
        this.R = obj4;
    }

    public /* synthetic */ r(Calendar calendar, a8 a8Var, r8.c cVar, r8.a aVar) {
        this.P = 5;
        this.Q = calendar;
        this.S = a8Var;
        this.R = cVar;
        this.T = aVar;
    }

    public /* synthetic */ r(k2.z0 z0Var, k2.z0 z0Var2, String str, k2.z0 z0Var3) {
        this.P = 3;
        h2 h2Var = h2.f1698a;
        this.Q = z0Var;
        this.S = z0Var2;
        this.T = str;
        this.R = z0Var3;
    }
}
