package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class wn implements r8.e {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ long Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    public /* synthetic */ wn(long j7, boolean z3, r8.a aVar, r8.c cVar, int i10) {
        this.Q = j7;
        this.R = z3;
        this.S = aVar;
        this.T = cVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        j1.u uVar;
        switch (this.P) {
            case 0:
                ((Integer) obj2).getClass();
                nn.e(this.Q, this.R, (r8.a) this.S, (r8.c) this.T, (k2.r) obj, k2.s.G(3505));
                return c8.a0.f1343a;
            default:
                y2.r rVar = (y2.r) this.S;
                final d2.p pVar = (d2.p) this.T;
                k2.r rVar2 = (k2.r) obj;
                int intValue = ((Integer) obj2).intValue();
                if ((intValue & 3) != 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar2.T(intValue & 1, z3)) {
                    long j7 = this.Q;
                    boolean z10 = this.R;
                    k2.f fVar = k2.m.f5607a;
                    if (j7 != 9205357640488583168L) {
                        rVar2.c0(3458246);
                        if (z10) {
                            uVar = j1.d.f4945b;
                        } else {
                            uVar = j1.d.f4944a;
                        }
                        y2.r k10 = j1.u1.k(rVar, u4.h.b(j7), u4.h.a(j7), 0.0f, 0.0f, 12);
                        j1.p1 a10 = j1.n1.a(uVar, y2.c.Y, rVar2, 0);
                        int hashCode = Long.hashCode(rVar2.T);
                        k2.o1 m10 = rVar2.m();
                        y2.r c10 = y2.a.c(rVar2, k10);
                        x3.h.O.getClass();
                        x3.f fVar2 = x3.g.f9317b;
                        rVar2.f0();
                        if (rVar2.S) {
                            rVar2.l(fVar2);
                        } else {
                            rVar2.p0();
                        }
                        k2.s.D(a10, rVar2, x3.g.f9320f);
                        k2.s.D(m10, rVar2, x3.g.e);
                        k2.s.u(rVar2, Integer.valueOf(hashCode), x3.g.f9321g);
                        k2.s.z(rVar2, x3.g.f9322h);
                        k2.s.D(c10, rVar2, x3.g.f9319d);
                        boolean i10 = rVar2.i(pVar);
                        Object Q = rVar2.Q();
                        if (i10 || Q == fVar) {
                            final int i11 = 0;
                            Q = new r8.a() { // from class: d2.e
                                @Override // r8.a
                                public final Object a() {
                                    boolean z11;
                                    boolean z12;
                                    int i12 = i11;
                                    p pVar2 = pVar;
                                    switch (i12) {
                                        case 0:
                                            if ((pVar2.a() & 9223372034707292159L) != 9205357640488583168L) {
                                                z11 = true;
                                            } else {
                                                z11 = false;
                                            }
                                            return Boolean.valueOf(z11);
                                        default:
                                            if ((pVar2.a() & 9223372034707292159L) != 9205357640488583168L) {
                                                z12 = true;
                                            } else {
                                                z12 = false;
                                            }
                                            return Boolean.valueOf(z12);
                                    }
                                }
                            };
                            rVar2.m0(Q);
                        }
                        d2.f1.e(y2.o.f9663a, (r8.a) Q, z10, rVar2, 6);
                        rVar2.q(true);
                        rVar2.q(false);
                    } else {
                        rVar2.c0(4389176);
                        boolean i12 = rVar2.i(pVar);
                        Object Q2 = rVar2.Q();
                        if (i12 || Q2 == fVar) {
                            final int i13 = 1;
                            Q2 = new r8.a() { // from class: d2.e
                                @Override // r8.a
                                public final Object a() {
                                    boolean z11;
                                    boolean z12;
                                    int i122 = i13;
                                    p pVar2 = pVar;
                                    switch (i122) {
                                        case 0:
                                            if ((pVar2.a() & 9223372034707292159L) != 9205357640488583168L) {
                                                z11 = true;
                                            } else {
                                                z11 = false;
                                            }
                                            return Boolean.valueOf(z11);
                                        default:
                                            if ((pVar2.a() & 9223372034707292159L) != 9205357640488583168L) {
                                                z12 = true;
                                            } else {
                                                z12 = false;
                                            }
                                            return Boolean.valueOf(z12);
                                    }
                                }
                            };
                            rVar2.m0(Q2);
                        }
                        d2.f1.e(rVar, (r8.a) Q2, z10, rVar2, 0);
                        rVar2.q(false);
                    }
                } else {
                    rVar2.W();
                }
                return c8.a0.f1343a;
        }
    }

    public /* synthetic */ wn(long j7, boolean z3, y2.r rVar, d2.p pVar) {
        this.Q = j7;
        this.R = z3;
        this.S = rVar;
        this.T = pVar;
    }
}
