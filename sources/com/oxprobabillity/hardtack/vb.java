package com.oxprobabillity.hardtack;

import android.graphics.Bitmap;
import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class vb implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    public /* synthetic */ vb(sh shVar, int i10, k2.f1 f1Var, k2.f1 f1Var2) {
        this.P = 0;
        this.R = shVar;
        this.Q = i10;
        this.S = f1Var;
        this.T = f1Var2;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0002. Please report as an issue. */
    @Override // r8.c
    public final Object g(Object obj) {
        int i10;
        i4.l0 l0Var;
        boolean z3;
        switch (this.P) {
            case 0:
                final sh shVar = (sh) this.R;
                final k2.f1 f1Var = (k2.f1) this.S;
                final k2.f1 f1Var2 = (k2.f1) this.T;
                l1.i iVar = (l1.i) obj;
                s8.j.f("$this$LazyColumn", iVar);
                int size = shVar.S.size();
                final int i11 = this.Q;
                l1.i.r(iVar, size, new s2.d(new r8.g() { // from class: com.oxprobabillity.hardtack.zb
                    @Override // r8.g
                    public final Object j(Object obj2, Object obj3, Object obj4, Object obj5) {
                        boolean z10;
                        int i12;
                        int i13;
                        final int intValue = ((Integer) obj3).intValue();
                        k2.r rVar = (k2.r) obj4;
                        int intValue2 = ((Integer) obj5).intValue();
                        s8.j.f("$this$items", (l1.d) obj2);
                        if ((intValue2 & 48) == 0) {
                            if (rVar.e(intValue)) {
                                i13 = 32;
                            } else {
                                i13 = 16;
                            }
                            intValue2 |= i13;
                        }
                        if ((intValue2 & 145) != 144) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (rVar.T(intValue2 & 1, z10)) {
                            boolean z11 = false;
                            sh shVar2 = sh.this;
                            c8.j jVar = (c8.j) shVar2.S.get(intValue);
                            final int intValue3 = ((Number) jVar.P).intValue();
                            final int intValue4 = ((Number) jVar.Q).intValue();
                            Object Q = rVar.Q();
                            Object obj6 = k2.m.f5607a;
                            if (Q == obj6) {
                                Q = k2.s.x(null);
                                rVar.m0(Q);
                            }
                            final k2.z0 z0Var = (k2.z0) Q;
                            k2.f1 f1Var3 = f1Var;
                            if (f1Var3.h() > 1.4f) {
                                i12 = 2;
                            } else {
                                i12 = 1;
                            }
                            Integer valueOf = Integer.valueOf(i12);
                            boolean i14 = rVar.i(shVar2);
                            if ((intValue2 & 112) == 32) {
                                z11 = true;
                            }
                            int i15 = i11;
                            boolean e = z11 | i14 | rVar.e(i15) | rVar.e(i12);
                            Object Q2 = rVar.Q();
                            if (e || Q2 == obj6) {
                                Object lcVar = new lc(shVar2, intValue, i15, i12, z0Var, null);
                                rVar.m0(lcVar);
                                Q2 = lcVar;
                            }
                            k2.s.h(valueOf, rVar, (r8.e) Q2);
                            e9.S(f1Var3.h(), f1Var2.h(), s2.i.c(-1074986037, new r8.e() { // from class: com.oxprobabillity.hardtack.bc
                                @Override // r8.e
                                public final Object e(Object obj7, Object obj8) {
                                    boolean z12;
                                    k2.r rVar2 = (k2.r) obj7;
                                    int intValue5 = ((Integer) obj8).intValue();
                                    if ((intValue5 & 3) != 2) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    if (rVar2.T(intValue5 & 1, z12)) {
                                        y2.r f10 = d1.n.f(j1.d.j(j1.d.B(j1.u1.f5062a, 0.0f, 4, 1), intValue3 / intValue4), f3.s.f3583c, f3.y.f3602b);
                                        v3.n0 d10 = j1.q.d(y2.c.P, false);
                                        int hashCode = Long.hashCode(rVar2.T);
                                        k2.o1 m10 = rVar2.m();
                                        y2.r c10 = y2.a.c(rVar2, f10);
                                        x3.h.O.getClass();
                                        x3.f fVar = x3.g.f9317b;
                                        rVar2.f0();
                                        if (rVar2.S) {
                                            rVar2.l(fVar);
                                        } else {
                                            rVar2.p0();
                                        }
                                        k2.s.D(d10, rVar2, x3.g.f9320f);
                                        k2.s.D(m10, rVar2, x3.g.e);
                                        k2.s.u(rVar2, Integer.valueOf(hashCode), x3.g.f9321g);
                                        k2.s.z(rVar2, x3.g.f9322h);
                                        k2.s.D(c10, rVar2, x3.g.f9319d);
                                        Bitmap bitmap = (Bitmap) z0Var.getValue();
                                        if (bitmap == null) {
                                            rVar2.c0(-1303369224);
                                        } else {
                                            rVar2.c0(-1303369223);
                                            d1.n.c(new f3.f(bitmap), e9.F1("Page {0}", new Object[]{Integer.valueOf(intValue + 1)}, null, null, 28), j1.u1.f5064c, v3.h.f9029c, rVar2, 24960, 232);
                                        }
                                        rVar2.q(false);
                                        rVar2.q(true);
                                    } else {
                                        rVar2.W();
                                    }
                                    return c8.a0.f1343a;
                                }
                            }, rVar), rVar, 384);
                        } else {
                            rVar.W();
                        }
                        return c8.a0.f1343a;
                    }
                }, true, -2000985416));
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                k2.f0 f0Var = (k2.f0) this.R;
                s2.e eVar = (s2.e) this.S;
                y0.c0 c0Var = (y0.c0) this.T;
                if (obj != f0Var) {
                    if (obj instanceof w2.y) {
                        int i12 = eVar.f8472a - this.Q;
                        int d10 = c0Var.d(obj);
                        if (d10 >= 0) {
                            i10 = c0Var.f9556c[d10];
                        } else {
                            i10 = Integer.MAX_VALUE;
                        }
                        c0Var.g(Math.min(i12, i10), obj);
                    }
                    return c8.a0.f1343a;
                }
                throw new IllegalStateException("A derived state calculation cannot read itself");
            default:
                s1.h0 h0Var = (s1.h0) this.R;
                v3.p0 p0Var = (v3.p0) this.S;
                v3.c1 c1Var = (v3.c1) this.T;
                v3.b1 b1Var = (v3.b1) obj;
                int i13 = h0Var.f8320b;
                s1.f1 f1Var3 = h0Var.f8319a;
                n4.b0 b0Var = h0Var.f8321c;
                s1.h1 h1Var = (s1.h1) h0Var.f8322d.a();
                if (h1Var != null) {
                    l0Var = h1Var.f8323a;
                } else {
                    l0Var = null;
                }
                i4.l0 l0Var2 = l0Var;
                if (p0Var.getLayoutDirection() == u4.m.Q) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                f1Var3.a(f1.n1.Q, s1.m0.l(b1Var, i13, b0Var, l0Var2, z3, c1Var.P), this.Q, c1Var.P);
                v3.b1.l(b1Var, c1Var, Math.round(-f1Var3.f8305a.h()), 0);
                return c8.a0.f1343a;
        }
    }

    public /* synthetic */ vb(Object obj, Object obj2, Object obj3, int i10, int i11) {
        this.P = i11;
        this.R = obj;
        this.S = obj2;
        this.T = obj3;
        this.Q = i10;
    }
}
