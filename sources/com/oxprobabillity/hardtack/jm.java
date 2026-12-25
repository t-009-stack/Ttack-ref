package com.oxprobabillity.hardtack;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class jm {

    /* renamed from: a, reason: collision with root package name */
    public static final long f1857a = f3.y.d(4294176479L);

    /* renamed from: b, reason: collision with root package name */
    public static final long f1858b = f3.y.d(4286428364L);

    /* renamed from: c, reason: collision with root package name */
    public static final long f1859c = f3.y.d(4293511560L);

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f1860d = 0;

    public static final void a(String str, String str2, String str3, boolean z3, r8.a aVar, k2.r rVar, int i10) {
        int i11;
        int i12;
        boolean z10;
        long j7;
        boolean z11;
        boolean z12;
        long j9;
        int i13;
        int i14;
        int i15;
        k2.r rVar2 = rVar;
        rVar2.d0(1405566851);
        if ((i10 & 48) == 0) {
            if (rVar2.g(str)) {
                i15 = 32;
            } else {
                i15 = 16;
            }
            i11 = i15 | i10;
        } else {
            i11 = i10;
        }
        if (rVar2.g(str2)) {
            i12 = 256;
        } else {
            i12 = 128;
        }
        int i16 = i11 | i12;
        if ((i10 & 24576) == 0) {
            if (rVar2.h(z3)) {
                i14 = 16384;
            } else {
                i14 = 8192;
            }
            i16 |= i14;
        }
        if ((196608 & i10) == 0) {
            if (rVar2.i(aVar)) {
                i13 = 131072;
            } else {
                i13 = 65536;
            }
            i16 |= i13;
        }
        if ((74899 & i16) != 74898) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar2.T(i16 & 1, z10)) {
            mh b10 = pn.b();
            if (z3) {
                j7 = b10.f1929h;
            } else {
                j7 = b10.e;
            }
            long j10 = j7;
            y2.r a10 = j1.q1.a();
            f4.j jVar = new f4.j(0);
            if ((458752 & i16) == 131072) {
                z11 = true;
            } else {
                z11 = false;
            }
            Object Q = rVar2.Q();
            k2.f fVar = k2.m.f5607a;
            int i17 = 6;
            if (z11 || Q == fVar) {
                Q = new r4(i17, aVar);
                rVar2.m0(Q);
            }
            y2.r V = w5.V(w5.X(a10, false, null, jVar, null, (r8.a) Q, rVar2, 11), "sky-".concat(str));
            if ((57344 & i16) == 16384) {
                z12 = true;
            } else {
                z12 = false;
            }
            Object Q2 = rVar2.Q();
            if (z12 || Q2 == fVar) {
                Q2 = new h(8, z3);
                rVar2.m0(Q2);
            }
            y2.r b11 = f4.p.b(V, false, (r8.c) Q2);
            mh b12 = pn.b();
            if (z3) {
                j9 = b12.f1928g;
            } else {
                j9 = b12.f1924b;
            }
            y2.r B = j1.d.B(j1.u1.h(w5.S(b11, j9, 16), 58, 0.0f, 2), 0.0f, 6, 1);
            j1.x a11 = j1.w.a(j1.j.e, y2.c.f9651c0, rVar2, 54);
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, B);
            x3.h.O.getClass();
            x3.f fVar2 = x3.g.f9317b;
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar2);
            } else {
                rVar2.p0();
            }
            k2.s.D(a11, rVar2, x3.g.f9320f);
            k2.s.D(m10, rVar2, x3.g.e);
            k2.s.u(rVar2, Integer.valueOf(hashCode), x3.g.f9321g);
            k2.s.z(rVar2, x3.g.f9322h);
            k2.s.D(c10, rVar2, x3.g.f9319d);
            w5.J(str3, j10, 24, null, null, rVar2, 390, 24);
            j1.d.g(rVar2, j1.u1.f(y2.o.f9663a, 2));
            m4.z zVar = q8.f2058a;
            w5.Q(str2, q8.j(17, q8.f2058a), j10, null, 1, null, false, 0.0f, rVar, ((i16 >> 6) & 14) | 24576, 232);
            rVar2 = rVar;
            rVar2.q(true);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new yl(str, str2, str3, z3, aVar, i10);
        }
    }

    public static final void b(final hl hlVar, y2.r rVar, k2.r rVar2, int i10) {
        int i11;
        int i12;
        boolean z3;
        hl hlVar2;
        boolean z10;
        String F1;
        boolean z11;
        k2.r rVar3;
        int i13;
        k2.f fVar;
        int i14;
        final hl hlVar3;
        String F12;
        boolean z12;
        boolean z13;
        boolean z14;
        k2.r rVar4 = rVar2;
        rVar4.d0(-694165165);
        if (rVar4.g(hlVar)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i15 = i10 | i11;
        if (rVar4.g(rVar)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i16 = i15 | i12;
        if ((i16 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar4.T(i16 & 1, z3)) {
            y2.r z15 = j1.d.z(rVar.e(j1.u1.f5062a), 16);
            float f10 = 10;
            j1.x a10 = j1.w.a(j1.j.g(f10), y2.c.f9650b0, rVar4, 6);
            int hashCode = Long.hashCode(rVar4.T);
            k2.o1 m10 = rVar4.m();
            y2.r c10 = y2.a.c(rVar4, z15);
            x3.h.O.getClass();
            x3.f fVar2 = x3.g.f9317b;
            rVar4.f0();
            if (rVar4.S) {
                rVar4.l(fVar2);
            } else {
                rVar4.p0();
            }
            x3.e eVar = x3.g.f9320f;
            k2.s.D(a10, rVar4, eVar);
            x3.e eVar2 = x3.g.e;
            k2.s.D(m10, rVar4, eVar2);
            Integer valueOf = Integer.valueOf(hashCode);
            x3.e eVar3 = x3.g.f9321g;
            k2.s.u(rVar4, valueOf, eVar3);
            x3.d dVar = x3.g.f9322h;
            k2.s.z(rVar4, dVar);
            x3.e eVar4 = x3.g.f9319d;
            k2.s.D(c10, rVar4, eVar4);
            rVar4.c0(1274815438);
            il e = hlVar.e();
            if (e == null) {
                rVar4.q(false);
                hlVar2 = hlVar;
                z13 = true;
            } else {
                boolean g5 = rVar4.g(e);
                Object Q = rVar4.Q();
                k2.f fVar3 = k2.m.f5607a;
                if (g5 || Q == fVar3) {
                    Q = new jg(e);
                    rVar4.m0(Q);
                }
                jg jgVar = (jg) Q;
                int h6 = hlVar.f1747h.h();
                List list = jgVar.f1833h;
                final int min = Math.min(h6, z.c.v(list));
                j1.p1 a11 = j1.n1.a(j1.j.g(8), y2.c.Z, rVar4, 54);
                int hashCode2 = Long.hashCode(rVar4.T);
                k2.o1 m11 = rVar4.m();
                y2.o oVar = y2.o.f9663a;
                y2.r c11 = y2.a.c(rVar4, oVar);
                rVar4.f0();
                if (rVar4.S) {
                    rVar4.l(fVar2);
                } else {
                    rVar4.p0();
                }
                k2.s.D(a11, rVar4, eVar);
                k2.s.D(m11, rVar4, eVar2);
                a1.a.q(hashCode2, rVar4, eVar3, rVar4, dVar);
                k2.s.D(c11, rVar4, eVar4);
                if (jgVar.f1827a) {
                    z10 = false;
                    F1 = e9.F1("Find south", new Object[0], null, null, 28);
                } else {
                    z10 = false;
                    F1 = e9.F1("Find north", new Object[0], null, null, 28);
                }
                m4.z zVar = q8.f2058a;
                w5.Q(F1, q8.j(26, q8.f2060c), 0L, null, 0, null, false, 0.0f, rVar4, 0, 252);
                w5.Q(e9.F1("{0} of {1}", new Object[]{Integer.valueOf(min + 1), Integer.valueOf(list.size())}, null, null, 28), q8.j(20, q8.f2058a), pn.b().f1927f, j1.q1.a(), 0, null, false, 0.0f, rVar2, 0, 240);
                final int i17 = 0;
                String F13 = e9.F1("Close", new Object[0], null, null, 28);
                long j7 = pn.b().f1927f;
                float f11 = 40;
                int i18 = i16 & 14;
                if (i18 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                Object Q2 = rVar2.Q();
                if (z11 || Q2 == fVar3) {
                    Q2 = new sl(hlVar, 2);
                    rVar2.m0(Q2);
                }
                w5.n("xmark", F13, j7, f11, 0L, false, 0.0f, null, (r8.a) Q2, rVar2, 3078, 240);
                rVar2.q(true);
                w5.Q(((ig) list.get(min)).f1785a, null, 0L, null, 0, null, false, 0.0f, rVar2, 0, 254);
                j1.p1 a12 = j1.n1.a(j1.j.g(f10), y2.c.Y, rVar2, 6);
                int hashCode3 = Long.hashCode(rVar2.T);
                k2.o1 m12 = rVar2.m();
                y2.r c12 = y2.a.c(rVar2, oVar);
                rVar2.f0();
                if (rVar2.S) {
                    rVar2.l(fVar2);
                } else {
                    rVar2.p0();
                }
                k2.s.D(a12, rVar2, eVar);
                k2.s.D(m12, rVar2, eVar2);
                a1.a.q(hashCode3, rVar2, eVar3, rVar2, dVar);
                k2.s.D(c12, rVar2, eVar4);
                if (min > 0) {
                    rVar2.c0(-1889326304);
                    String F14 = e9.F1("Back", new Object[0], null, null, 28);
                    y2.r V = w5.V(j1.q1.a(), "sky-back");
                    i13 = i18;
                    i14 = 4;
                    if (i13 == 4) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    boolean e10 = rVar2.e(min) | z14;
                    Object Q3 = rVar2.Q();
                    fVar = fVar3;
                    if (e10 || Q3 == fVar) {
                        Q3 = new r8.a() { // from class: com.oxprobabillity.hardtack.vl
                            @Override // r8.a
                            public final Object a() {
                                switch (i17) {
                                    case 0:
                                        ka.a(2);
                                        hlVar.g(min - 1);
                                        break;
                                    default:
                                        ka.a(2);
                                        hlVar.g(min + 1);
                                        break;
                                }
                                return c8.a0.f1343a;
                            }
                        };
                        rVar2.m0(Q3);
                    }
                    rVar3 = rVar2;
                    hlVar3 = hlVar;
                    w5.y(F14, null, false, false, V, (r8.a) Q3, rVar3, 0, 14);
                } else {
                    rVar3 = rVar2;
                    i13 = i18;
                    fVar = fVar3;
                    i14 = 4;
                    hlVar3 = hlVar;
                    rVar3.c0(1560517056);
                }
                rVar3.q(false);
                if (min == z.c.v(list)) {
                    F12 = e9.F1("Done", new Object[0], null, null, 28);
                } else {
                    F12 = e9.F1("Next", new Object[0], null, null, 28);
                }
                y2.r V2 = w5.V(j1.q1.a(), "sky-next");
                if (i13 == i14) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean e11 = rVar3.e(min) | z12;
                Object Q4 = rVar3.Q();
                if (e11 || Q4 == fVar) {
                    final int i19 = 1;
                    Q4 = new r8.a() { // from class: com.oxprobabillity.hardtack.vl
                        @Override // r8.a
                        public final Object a() {
                            switch (i19) {
                                case 0:
                                    ka.a(2);
                                    hlVar3.g(min - 1);
                                    break;
                                default:
                                    ka.a(2);
                                    hlVar3.g(min + 1);
                                    break;
                            }
                            return c8.a0.f1343a;
                        }
                    };
                    rVar3.m0(Q4);
                }
                hlVar2 = hlVar;
                w5.d(F12, null, 0L, 0L, false, false, false, null, V2, (r8.a) Q4, rVar2, 0, 254);
                rVar4 = rVar2;
                z13 = true;
                rVar4.q(true);
                rVar4.q(false);
            }
            rVar4.q(z13);
        } else {
            hlVar2 = hlVar;
            rVar4.W();
        }
        k2.t1 u10 = rVar4.u();
        if (u10 != null) {
            u10.f5679d = new a8.t(hlVar2, rVar, i10, 20);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2, types: [y2.r, java.lang.String, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v8 */
    public static final void c(hl hlVar, r8.a aVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        k2.t1 u10;
        ul ulVar;
        double d10;
        k2.u2 u2Var;
        ?? r13;
        int i12;
        double d11;
        Object obj;
        boolean z10;
        Object obj2;
        boolean z11;
        rVar.d0(1902834276);
        if (rVar.g(hlVar)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i13 = i11 | i10;
        int i14 = 1;
        int i15 = 0;
        if ((i13 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i13 & 1, z3)) {
            il e = hlVar.e();
            if (e == null) {
                u10 = rVar.u();
                if (u10 != null) {
                    ulVar = new ul(hlVar, aVar, i10, i15);
                    u10.f5679d = ulVar;
                }
                return;
            }
            wc wcVar = wc.f2330a;
            Object Q = rVar.Q();
            Object obj3 = k2.m.f5607a;
            if (Q == obj3) {
                Q = k2.s.q(new sl(hlVar, i14));
                rVar.m0(Q);
            }
            k2.u2 u2Var2 = (k2.u2) Q;
            double d12 = 0.0d;
            if (!hlVar.d() && Math.asin(f2.e.j(e.a(e.e(), 0.0d).f1548c, -1.0d, 1.0d)) / 0.017453292519943295d > -6.0d) {
                rVar.c0(-1936899996);
                boolean g5 = rVar.g(e);
                Object Q2 = rVar.Q();
                if (!g5 && Q2 != obj3) {
                    u2Var = u2Var2;
                    d11 = 0.0d;
                } else {
                    Iterator it = new x8.b(0, 96, 1).iterator();
                    while (true) {
                        x8.c cVar = (x8.c) it;
                        if (cVar.R) {
                            obj = cVar.next();
                            u2Var = u2Var2;
                            il ilVar = new il((((Number) obj).intValue() * 900000) + e.f1796a, e.f1797b);
                            d11 = 0.0d;
                            if (Math.asin(f2.e.j(ilVar.a(ilVar.e(), 0.0d).f1548c, -1.0d, 1.0d)) / 0.017453292519943295d < -12.0d) {
                                break;
                            }
                            d12 = 0.0d;
                            u2Var2 = u2Var;
                        } else {
                            u2Var = u2Var2;
                            d11 = d12;
                            obj = null;
                            break;
                        }
                    }
                    if (((Integer) obj) != null) {
                        Q2 = Float.valueOf(r4.intValue() / 4.0f);
                    } else {
                        Q2 = null;
                    }
                    rVar.m0(Q2);
                }
                Float f10 = (Float) Q2;
                if (f10 != null && f10.floatValue() > 0.0f) {
                    rVar.c0(-1032304260);
                    String F1 = e9.F1("Too light for stars. Show tonight", new Object[0], null, null, 28);
                    f4.j jVar = new f4.j(0);
                    if ((i13 & 14) == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    boolean g10 = z11 | rVar.g(f10);
                    Object Q3 = rVar.Q();
                    if (g10 || Q3 == obj3) {
                        Q3 = new a8.e1(hlVar, f10, aVar, 9);
                        rVar.m0(Q3);
                    }
                    d10 = d11;
                    obj2 = null;
                    y2.r V = w5.V(w5.X(y2.o.f9663a, false, null, jVar, null, (r8.a) Q3, rVar, 11), "sky-tonight");
                    z10 = false;
                    d(F1, "sun.max.fill", V, rVar, 0);
                } else {
                    d10 = d11;
                    z10 = false;
                    obj2 = null;
                    rVar.c0(-1032299297);
                    d(e9.F1("The sun is up. Stars are hidden", new Object[0], null, null, 28), "sun.max.fill", null, rVar, 4);
                }
                rVar.q(z10);
                rVar.q(z10);
                r13 = obj2;
            } else {
                d10 = 0.0d;
                u2Var = u2Var2;
                r13 = 0;
                rVar.c0(-1936444482);
                rVar.q(false);
            }
            if (!hlVar.f() || (wc.g() <= 25.0d && wc.g() >= d10)) {
                i12 = 0;
                rVar.c0(-1936252034);
            } else {
                rVar.c0(-1032294044);
                i12 = 0;
                d(e9.F1("Compass is off. Move the phone in a figure of eight", new Object[0], r13, r13, 28), "exclamationmark.triangle.fill", r13, rVar, 4);
            }
            rVar.q(i12);
            if (hlVar.f() && ((Boolean) u2Var.getValue()).booleanValue()) {
                rVar.c0(-1032290120);
                d(e9.F1("Lift the phone up to the sky", new Object[i12], r13, r13, 28), "arrow.up", r13, rVar, 4);
            } else {
                rVar.c0(-1936172674);
            }
            rVar.q(i12);
        } else {
            rVar.W();
        }
        u10 = rVar.u();
        if (u10 != null) {
            ulVar = new ul(hlVar, aVar, i10, 1);
            u10.f5679d = ulVar;
        }
    }

    public static final void d(String str, String str2, y2.r rVar, k2.r rVar2, int i10) {
        y2.r rVar3;
        if ((i10 & 4) != 0) {
            rVar3 = y2.o.f9663a;
        } else {
            rVar3 = rVar;
        }
        y2.r A = j1.d.A(w5.S(rVar3, pn.b().f1924b, 20), 14, 9);
        j1.p1 a10 = j1.n1.a(j1.j.g(8), y2.c.Z, rVar2, 54);
        int hashCode = Long.hashCode(rVar2.T);
        k2.o1 m10 = rVar2.m();
        y2.r c10 = y2.a.c(rVar2, A);
        x3.h.O.getClass();
        x3.f fVar = x3.g.f9317b;
        x3.b2 b2Var = rVar2.f5632a;
        rVar2.f0();
        if (rVar2.S) {
            rVar2.l(fVar);
        } else {
            rVar2.p0();
        }
        k2.s.D(a10, rVar2, x3.g.f9320f);
        k2.s.D(m10, rVar2, x3.g.e);
        k2.s.u(rVar2, Integer.valueOf(hashCode), x3.g.f9321g);
        k2.s.z(rVar2, x3.g.f9322h);
        k2.s.D(c10, rVar2, x3.g.f9319d);
        w5.J(str2, pn.b().e, 18, null, null, rVar2, 390, 24);
        m4.z zVar = q8.f2058a;
        w5.Q(str, i4.p0.a(q8.g(), 0L, 0L, q8.f2058a, null, 0L, null, 0, 0, 0L, null, 16777211), 0L, null, 0, null, false, 0.0f, rVar2, 0, 252);
        rVar2.q(true);
    }

    public static final void e(final hl hlVar, final float f10, y2.r rVar, k2.r rVar2, int i10) {
        int i11;
        int i12;
        int i13;
        boolean z3;
        y2.r rVar3;
        k2.r rVar4;
        rVar2.d0(-30468481);
        if (rVar2.g(hlVar)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i14 = i11 | i10;
        if (rVar2.d(f10)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i15 = i14 | i12;
        if (rVar2.g(rVar)) {
            i13 = 256;
        } else {
            i13 = 128;
        }
        int i16 = i15 | i13;
        if ((i16 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i16 & 1, z3)) {
            rVar3 = rVar;
            rVar4 = rVar2;
            j1.d.a(rVar3, null, s2.i.c(1008644585, new r8.f() { // from class: com.oxprobabillity.hardtack.wl
                @Override // r8.f
                public final Object c(Object obj, Object obj2, Object obj3) {
                    boolean z10;
                    int i17;
                    j1.v vVar = (j1.v) obj;
                    k2.r rVar5 = (k2.r) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    s8.j.f("$this$BoxWithConstraints", vVar);
                    if ((intValue & 6) == 0) {
                        if (rVar5.g(vVar)) {
                            i17 = 4;
                        } else {
                            i17 = 2;
                        }
                        intValue |= i17;
                    }
                    if ((intValue & 19) != 18) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (rVar5.T(intValue & 1, z10)) {
                        Object Q = rVar5.Q();
                        Object obj4 = k2.m.f5607a;
                        if (Q == obj4) {
                            Q = new dl();
                            rVar5.m0(Q);
                        }
                        final dl dlVar = (dl) Q;
                        m4.o oVar = (m4.o) rVar5.k(y3.e1.f9702k);
                        u4.c cVar = (u4.c) rVar5.k(y3.e1.f9699h);
                        u4.m mVar = (u4.m) rVar5.k(y3.e1.f9705n);
                        boolean g5 = rVar5.g(oVar) | rVar5.g(cVar) | rVar5.e(mVar.ordinal());
                        Object Q2 = rVar5.Q();
                        if (g5 || Q2 == obj4) {
                            Q2 = new i4.n0(oVar, cVar, mVar);
                            rVar5.m0(Q2);
                        }
                        final i4.n0 n0Var = (i4.n0) Q2;
                        final long j7 = pn.b().f1931j;
                        float f11 = 4;
                        y2.r n9 = j1.u1.n(y2.o.f9663a, vVar.b() / f11, vVar.a() / f11);
                        Object Q3 = rVar5.Q();
                        if (Q3 == obj4) {
                            Q3 = new cm(0);
                            rVar5.m0(Q3);
                        }
                        y2.r n10 = f3.y.n(n9, (r8.c) Q3);
                        final hl hlVar2 = hl.this;
                        boolean g10 = rVar5.g(hlVar2) | rVar5.i(dlVar);
                        Object Q4 = rVar5.Q();
                        if (g10 || Q4 == obj4) {
                            Q4 = new b1.k0(23, hlVar2, dlVar);
                            rVar5.m0(Q4);
                        }
                        d1.n.a(n10, (r8.c) Q4, rVar5, 0);
                        j1.d0 d0Var = j1.u1.f5064c;
                        boolean g11 = rVar5.g(hlVar2) | rVar5.i(dlVar) | rVar5.g(n0Var);
                        final float f12 = f10;
                        boolean d10 = rVar5.d(f12) | g11 | rVar5.f(j7);
                        Object Q5 = rVar5.Q();
                        if (d10 || Q5 == obj4) {
                            Object obj5 = new r8.c() { // from class: com.oxprobabillity.hardtack.dm
                                /* JADX WARN: Removed duplicated region for block: B:100:0x02c0  */
                                /* JADX WARN: Removed duplicated region for block: B:106:0x02e9  */
                                /* JADX WARN: Removed duplicated region for block: B:109:0x0309  */
                                /* JADX WARN: Removed duplicated region for block: B:113:0x0317  */
                                /* JADX WARN: Removed duplicated region for block: B:158:0x03ff  */
                                /* JADX WARN: Removed duplicated region for block: B:160:0x03f6  */
                                /* JADX WARN: Removed duplicated region for block: B:162:0x02ed  */
                                /* JADX WARN: Type inference failed for: r5v6, types: [java.util.List, java.lang.Object] */
                                @Override // r8.c
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final java.lang.Object g(java.lang.Object r47) {
                                    /*
                                        Method dump skipped, instructions count: 1695
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.dm.g(java.lang.Object):java.lang.Object");
                                }
                            };
                            rVar5.m0(obj5);
                            Q5 = obj5;
                        }
                        d1.n.a(d0Var, (r8.c) Q5, rVar5, 6);
                    } else {
                        rVar5.W();
                    }
                    return c8.a0.f1343a;
                }
            }, rVar2), rVar4, ((i16 >> 6) & 14) | 3072, 6);
        } else {
            rVar3 = rVar;
            rVar4 = rVar2;
            rVar4.W();
        }
        k2.t1 u10 = rVar4.u();
        if (u10 != null) {
            u10.f5679d = new xl(hlVar, f10, rVar3, i10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v100 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v50 */
    public static final void f(hl hlVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        final hl hlVar2;
        k2.r rVar2;
        boolean z10;
        boolean z11;
        Object emVar;
        int i12;
        k2.j1 j1Var;
        boolean z12;
        k2.z0 z0Var;
        k2.z0 z0Var2;
        final k2.g1 g1Var;
        Object[] objArr;
        Object obj;
        final k2.g1 g1Var2;
        Object obj2;
        k2.g1 g1Var3;
        hl hlVar3;
        k2.g1 g1Var4;
        float f10;
        float f11;
        boolean z13;
        boolean z14;
        k2.g1 g1Var5;
        k2.z0 z0Var3;
        final ?? r02;
        boolean z15;
        Sensor sensor;
        boolean z16;
        boolean z17;
        boolean z18;
        k2.z0 z0Var4;
        y2.j jVar;
        int i13;
        j1.d0 d0Var;
        int i14;
        int i15;
        int i16;
        boolean z19;
        y2.r rVar3;
        hl hlVar4;
        boolean z20;
        int i17;
        int i18;
        k2.z0 z0Var5;
        double d10;
        boolean z21;
        String str;
        String F1;
        boolean z22;
        final k2.z0 z0Var6;
        final int i19;
        boolean z23;
        boolean z24;
        boolean z25;
        boolean z26;
        y7.u uVar;
        boolean z27;
        boolean z28;
        boolean z29;
        k2.j1 j1Var2 = hlVar.f1749j;
        rVar.d0(1886110556);
        if (rVar.g(hlVar)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i20 = i10 | i11;
        if ((i20 & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i20 & 1, z3)) {
            float b10 = ((u4.c) rVar.k(y3.e1.f9699h)).b();
            Object obj3 = wc.f2330a;
            Object Q = rVar.Q();
            Object obj4 = k2.m.f5607a;
            if (Q == obj4) {
                Q = new k2.g1(0);
                rVar.m0(Q);
            }
            k2.g1 g1Var6 = (k2.g1) Q;
            Object Q2 = rVar.Q();
            if (Q2 == obj4) {
                Q2 = new k2.g1(0);
                rVar.m0(Q2);
            }
            k2.g1 g1Var7 = (k2.g1) Q2;
            Object Q3 = rVar.Q();
            if (Q3 == obj4) {
                Q3 = new k2.g1(0);
                rVar.m0(Q3);
            }
            k2.g1 g1Var8 = (k2.g1) Q3;
            Object Q4 = rVar.Q();
            if (Q4 == obj4) {
                Q4 = new k2.g1(0);
                rVar.m0(Q4);
            }
            k2.g1 g1Var9 = (k2.g1) Q4;
            WeakHashMap weakHashMap = j1.f2.f4969w;
            float f12 = (j1.u.f(rVar).f4974f.e().f3068b / b10) + 54;
            if (g1Var6.h() > g1Var7.h()) {
                z10 = true;
            } else {
                z10 = false;
            }
            Object Q5 = rVar.Q();
            if (Q5 == obj4) {
                Q5 = k2.s.x(Boolean.FALSE);
                rVar.m0(Q5);
            }
            k2.z0 z0Var7 = (k2.z0) Q5;
            Object Q6 = rVar.Q();
            if (Q6 == obj4) {
                Q6 = k2.s.x(Boolean.FALSE);
                rVar.m0(Q6);
            }
            k2.z0 z0Var8 = (k2.z0) Q6;
            Object Q7 = rVar.Q();
            if (Q7 == obj4) {
                Q7 = k2.s.x(q.S);
                rVar.m0(Q7);
            }
            k2.z0 z0Var9 = (k2.z0) Q7;
            Object[] objArr2 = {Integer.valueOf(g1Var6.h()), Integer.valueOf(g1Var7.h()), Integer.valueOf(g1Var8.h()), Integer.valueOf(g1Var9.h()), Float.valueOf(f12)};
            int i21 = i20 & 14;
            if (i21 == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean d11 = z11 | rVar.d(b10) | rVar.d(f12);
            Object Q8 = rVar.Q();
            if (!d11 && Q8 != obj4) {
                hlVar3 = hlVar;
                i12 = i21;
                g1Var4 = g1Var9;
                j1Var = j1Var2;
                z12 = z10;
                z0Var = z0Var7;
                z0Var2 = z0Var9;
                objArr = objArr2;
                emVar = Q8;
                obj = obj4;
                g1Var3 = g1Var8;
                g1Var2 = g1Var7;
                g1Var = g1Var6;
                f10 = b10;
                f11 = f12;
                obj2 = obj3;
            } else {
                i12 = i21;
                j1Var = j1Var2;
                z12 = z10;
                z0Var = z0Var7;
                z0Var2 = z0Var9;
                g1Var = g1Var6;
                objArr = objArr2;
                obj = obj4;
                g1Var2 = g1Var7;
                obj2 = obj3;
                emVar = new em(hlVar, b10, f12, g1Var, g1Var2, g1Var8, g1Var9, null);
                g1Var3 = g1Var8;
                hlVar3 = hlVar;
                g1Var4 = g1Var9;
                f10 = b10;
                f11 = f12;
                rVar.m0(emVar);
            }
            r8.e eVar = (r8.e) emVar;
            h8.h hVar = rVar.R;
            final k2.g1 g1Var10 = g1Var4;
            Object[] copyOf = Arrays.copyOf(objArr, 5);
            int i22 = 0;
            boolean z30 = false;
            for (int length = copyOf.length; i22 < length; length = length) {
                z30 |= rVar.g(copyOf[i22]);
                i22++;
            }
            Object Q9 = rVar.Q();
            if (z30 || Q9 == obj) {
                rVar.m0(new k2.u0(hVar, eVar));
            }
            if (i12 == 4) {
                z13 = true;
            } else {
                z13 = false;
            }
            Object Q10 = rVar.Q();
            h8.c cVar = null;
            if (z13 || Q10 == obj) {
                Q10 = new xa(hlVar3, cVar, 5);
                rVar.m0(Q10);
            }
            c8.a0 a0Var = c8.a0.f1343a;
            k2.s.h(a0Var, rVar, (r8.e) Q10);
            Object Q11 = rVar.Q();
            if (Q11 == obj) {
                Q11 = (SensorManager) h7.g().getSystemService(SensorManager.class);
                rVar.m0(Q11);
            }
            SensorManager sensorManager = (SensorManager) Q11;
            Object Q12 = rVar.Q();
            if (Q12 == obj) {
                if (((SensorManager) wc.f2337i.getValue()).getDefaultSensor(2) != null) {
                    Q12 = sensorManager.getDefaultSensor(11);
                    if (Q12 == null) {
                        Q12 = sensorManager.getDefaultSensor(20);
                    }
                } else {
                    Q12 = null;
                }
                rVar.m0(Q12);
            }
            Sensor sensor2 = (Sensor) Q12;
            boolean i23 = rVar.i(sensor2);
            if (i12 == 4) {
                z14 = true;
            } else {
                z14 = false;
            }
            boolean z31 = i23 | z14;
            Object Q13 = rVar.Q();
            if (!z31 && Q13 != obj) {
                g1Var5 = g1Var3;
                z0Var3 = z0Var8;
            } else {
                g1Var5 = g1Var3;
                z0Var3 = z0Var8;
                Q13 = new b2.n(sensor2, hlVar3, null, 15);
                rVar.m0(Q13);
            }
            k2.s.h(a0Var, rVar, (r8.e) Q13);
            if (hlVar3.f() && sensor2 != null) {
                rVar.c0(76081803);
                if (i12 == 4) {
                    z29 = true;
                } else {
                    z29 = false;
                }
                boolean i24 = z29 | rVar.i(obj2) | rVar.i(sensorManager) | rVar.i(sensor2);
                Object Q14 = rVar.Q();
                if (i24 || Q14 == obj) {
                    Q14 = new q2(sensorManager, sensor2, hlVar3);
                    rVar.m0(Q14);
                }
                f2.d.b(null, (r8.c) Q14, rVar, 6);
                r02 = 0;
                rVar.q(false);
            } else {
                r02 = 0;
                rVar.c0(-1935986458);
                rVar.q(false);
            }
            j1.d0 d0Var2 = j1.u1.f5064c;
            y2.r f13 = d1.n.f(d0Var2, f3.y.d(4278453772L), f3.y.f3602b);
            Object Q15 = rVar.Q();
            if (Q15 == obj) {
                Q15 = new r8.c() { // from class: com.oxprobabillity.hardtack.ql
                    @Override // r8.c
                    public final Object g(Object obj5) {
                        u4.l lVar = (u4.l) obj5;
                        switch (r02) {
                            case 0:
                                g1Var.i((int) (lVar.f8678a >> 32));
                                g1Var2.i((int) (lVar.f8678a & 4294967295L));
                                break;
                            default:
                                g1Var.i((int) (lVar.f8678a >> 32));
                                g1Var2.i((int) (lVar.f8678a & 4294967295L));
                                break;
                        }
                        return c8.a0.f1343a;
                    }
                };
                rVar.m0(Q15);
            }
            y2.r n9 = v3.x.n(f13, (r8.c) Q15);
            v3.n0 d12 = j1.q.d(y2.c.P, r02);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.r c10 = y2.a.c(rVar, n9);
            x3.h.O.getClass();
            r8.a aVar = x3.g.f9317b;
            rVar.f0();
            if (rVar.S) {
                rVar.l(aVar);
            } else {
                rVar.p0();
            }
            x3.e eVar2 = x3.g.f9320f;
            k2.s.D(d12, rVar, eVar2);
            x3.e eVar3 = x3.g.e;
            k2.s.D(m10, rVar, eVar3);
            Integer valueOf = Integer.valueOf(hashCode);
            x3.e eVar4 = x3.g.f9321g;
            k2.s.u(rVar, valueOf, eVar4);
            x3.d dVar = x3.g.f9322h;
            k2.s.z(rVar, dVar);
            x3.e eVar5 = x3.g.f9319d;
            k2.s.D(c10, rVar, eVar5);
            y2.r V = w5.V(d0Var2, "sky");
            if (i12 == 4) {
                z15 = true;
            } else {
                z15 = false;
            }
            Object Q16 = rVar.Q();
            if (!z15 && Q16 != obj) {
                sensor = sensor2;
                z16 = false;
            } else {
                sensor = sensor2;
                z16 = false;
                Q16 = new rl(hlVar3, false ? 1 : 0);
                rVar.m0(Q16);
            }
            y2.r b11 = f4.p.b(V, z16, (r8.c) Q16);
            if (i12 == 4) {
                z17 = true;
            } else {
                z17 = false;
            }
            boolean d13 = z17 | rVar.d(f10);
            Object Q17 = rVar.Q();
            if (d13 || Q17 == obj) {
                Q17 = new gm(hlVar3, f10, 0);
                rVar.m0(Q17);
            }
            y2.r b12 = r3.h0.b(b11, hlVar3, (PointerInputEventHandler) Q17);
            if (i12 == 4) {
                z18 = true;
            } else {
                z18 = false;
            }
            boolean d14 = z18 | rVar.d(f10);
            Object Q18 = rVar.Q();
            if (d14 || Q18 == obj) {
                Q18 = new gm(hlVar3, f10, 1);
                rVar.m0(Q18);
            }
            e(hlVar3, f11, r3.h0.b(b12, hlVar3, (PointerInputEventHandler) Q18), rVar, i12);
            j1.d0 d0Var3 = j1.u1.f5062a;
            WeakHashMap weakHashMap2 = j1.f2.f4969w;
            j1.b bVar = j1.u.f(rVar).f4971b;
            int i25 = j1.d.f4950h;
            float f14 = f11;
            y2.r K = j1.d.K(d0Var3, new j1.d1(bVar, i25));
            j1.e eVar6 = j1.j.f5013c;
            float f15 = f10;
            y2.h hVar2 = y2.c.f9650b0;
            j1.x a10 = j1.w.a(eVar6, hVar2, rVar, 0);
            int hashCode2 = Long.hashCode(rVar.T);
            k2.o1 m11 = rVar.m();
            y2.r c11 = y2.a.c(rVar, K);
            rVar.f0();
            if (rVar.S) {
                rVar.l(aVar);
            } else {
                rVar.p0();
            }
            k2.s.D(a10, rVar, eVar2);
            k2.s.D(m11, rVar, eVar3);
            a1.a.q(hashCode2, rVar, eVar4, rVar, dVar);
            k2.s.D(c11, rVar, eVar5);
            w5.b(sn.f2181a0.b(), false, s2.i.c(1657976406, new n3(2, z0Var2, false), rVar), rVar, 384, 2);
            rVar2 = rVar;
            y2.r D = j1.d.D(d0Var3, z12 ? g1Var5.h() / f15 : 16, 6, 16, 0.0f, 8);
            float f16 = 8;
            j1.x a11 = j1.w.a(j1.j.g(f16), y2.c.f9651c0, rVar2, 54);
            int hashCode3 = Long.hashCode(rVar2.T);
            k2.o1 m12 = rVar2.m();
            y2.r c12 = y2.a.c(rVar2, D);
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(aVar);
            } else {
                rVar2.p0();
            }
            k2.s.D(a11, rVar2, eVar2);
            k2.s.D(m12, rVar2, eVar3);
            a1.a.q(hashCode3, rVar2, eVar4, rVar2, dVar);
            k2.s.D(c12, rVar2, eVar5);
            Object Q19 = rVar2.Q();
            if (Q19 == obj) {
                z0Var4 = z0Var3;
                Q19 = new lg(z0Var4, 17);
                rVar2.m0(Q19);
            } else {
                z0Var4 = z0Var3;
            }
            int i26 = i12 | 48;
            c(hlVar, (r8.a) Q19, rVar2, i26);
            rVar2.q(true);
            rVar2.q(true);
            if (z12) {
                jVar = y2.c.V;
            } else {
                jVar = y2.c.W;
            }
            j1.u uVar2 = j1.u.f5059b;
            k2.z0 z0Var10 = z0Var4;
            y2.o oVar = y2.o.f9663a;
            y2.r D2 = j1.d.D(uVar2.e(oVar, jVar), 0.0f, f14, 0.0f, 0.0f, 13);
            Object Q20 = rVar2.Q();
            if (Q20 == obj) {
                i13 = i26;
                d0Var = d0Var3;
                final k2.g1 g1Var11 = g1Var5;
                final int i27 = 1;
                Q20 = new r8.c() { // from class: com.oxprobabillity.hardtack.ql
                    @Override // r8.c
                    public final Object g(Object obj5) {
                        u4.l lVar = (u4.l) obj5;
                        switch (i27) {
                            case 0:
                                g1Var11.i((int) (lVar.f8678a >> 32));
                                g1Var10.i((int) (lVar.f8678a & 4294967295L));
                                break;
                            default:
                                g1Var11.i((int) (lVar.f8678a >> 32));
                                g1Var10.i((int) (lVar.f8678a & 4294967295L));
                                break;
                        }
                        return c8.a0.f1343a;
                    }
                };
                rVar2.m0(Q20);
            } else {
                i13 = i26;
                d0Var = d0Var3;
            }
            y2.r D3 = j1.d.D(j1.d.B(j1.d.K(v3.x.n(D2, (r8.c) Q20), new j1.d1(new j1.y1(j1.u.f(rVar2).e, j1.u.f(rVar2).f4971b), i25 | 32)), 12, 0.0f, 2), 0.0f, 0.0f, 0.0f, f16, 7);
            if (z12) {
                i14 = 350;
            } else {
                i14 = 560;
            }
            y2.r e = j1.u1.r(D3, 0.0f, i14, 1).e(d0Var);
            j1.x a12 = j1.w.a(j1.j.g(10), hVar2, rVar2, 6);
            int hashCode4 = Long.hashCode(rVar2.T);
            k2.o1 m13 = rVar2.m();
            y2.r c13 = y2.a.c(rVar2, e);
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(aVar);
            } else {
                rVar2.p0();
            }
            k2.s.D(a12, rVar2, eVar2);
            k2.s.D(m13, rVar2, eVar3);
            a1.a.q(hashCode4, rVar2, eVar4, rVar2, dVar);
            k2.s.D(c13, rVar2, eVar5);
            if (1.0f <= 0.0d) {
                k1.a.a("invalid weight; must be greater than zero");
            }
            y2.r r4 = d1.n.r(w5.S(new j1.b1(1.0f, false), pn.b().f1924b, jf.f1826b), d1.n.q(rVar2), true);
            pl plVar = (pl) j1Var.getValue();
            if (plVar == null) {
                plVar = (pl) hlVar.e.getValue();
            }
            if (hlVar.d()) {
                rVar2.c0(1290793409);
                b(hlVar, r4, rVar2, i12);
                z19 = false;
                rVar2.q(false);
                i15 = i12;
                i16 = i13;
                hlVar2 = hlVar;
            } else {
                if (plVar == null || (z12 && ((Boolean) z0Var10.getValue()).booleanValue())) {
                    i15 = i12;
                    i16 = i13;
                    z19 = false;
                    hlVar2 = hlVar;
                    rVar2.c0(1359987667);
                } else {
                    rVar2.c0(1290795350);
                    if (((pl) j1Var.getValue()) != null) {
                        rVar3 = r4;
                        hlVar4 = hlVar;
                        z20 = true;
                    } else {
                        rVar3 = r4;
                        hlVar4 = hlVar;
                        z20 = false;
                    }
                    int i28 = i12;
                    i16 = i13;
                    i(hlVar4, plVar, z20, rVar3, rVar2, i28);
                    hlVar2 = hlVar4;
                    i15 = i28;
                    z19 = false;
                    rVar2 = rVar2;
                }
                rVar2.q(z19);
            }
            if (((Boolean) z0Var10.getValue()).booleanValue()) {
                rVar2.c0(1290797370);
                j(hlVar2, rVar2, i15);
            } else {
                rVar2.c0(1360023379);
            }
            rVar2.q(z19);
            j1.p1 a13 = j1.n1.a(j1.j.g(f16), y2.c.Y, rVar2, 6);
            int hashCode5 = Long.hashCode(rVar2.T);
            k2.o1 m14 = rVar2.m();
            y2.r c14 = y2.a.c(rVar2, oVar);
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(aVar);
            } else {
                rVar2.p0();
            }
            k2.s.D(a13, rVar2, eVar2);
            k2.s.D(m14, rVar2, eVar3);
            a1.a.q(hashCode5, rVar2, eVar4, rVar2, dVar);
            k2.s.D(c14, rVar2, eVar5);
            if (sensor != null) {
                rVar2.c0(1400561048);
                String F12 = e9.F1("Point", new Object[0], "aim the phone at the sky", null, 24);
                boolean f17 = hlVar2.f();
                if (i15 == 4) {
                    z27 = true;
                } else {
                    z27 = false;
                }
                Object Q21 = rVar2.Q();
                if (!z27 && Q21 != obj) {
                    z28 = false;
                } else {
                    z28 = false;
                    Q21 = new sl(hlVar2, false ? 1 : 0);
                    rVar2.m0(Q21);
                }
                i17 = i15;
                a("point", F12, "iphone.gen3.radiowaves.left.and.right", f17, (r8.a) Q21, rVar2, 3126);
                i18 = z28;
            } else {
                i17 = i15;
                i18 = 0;
                rVar2.c0(467878095);
            }
            rVar2.q(i18);
            String F13 = e9.F1("Find", new Object[i18], null, null, 28);
            Object Q22 = rVar2.Q();
            if (Q22 == obj) {
                z0Var5 = z0Var;
                Q22 = new lg(z0Var5, 18);
                rVar2.m0(Q22);
            } else {
                z0Var5 = z0Var;
            }
            a("find", F13, "magnifyingglass", false, (r8.a) Q22, rVar2, 224310);
            il e10 = hlVar2.e();
            if (e10 != null && (uVar = e10.f1797b) != null) {
                d10 = uVar.f10210a;
            } else {
                d10 = 1.0d;
            }
            if (d10 < 0.0d) {
                z21 = true;
            } else {
                z21 = false;
            }
            if (z21) {
                str = "south";
            } else {
                str = "north";
            }
            if (z21) {
                F1 = e9.F1("South", new Object[0], null, null, 28);
            } else {
                F1 = e9.F1("North", new Object[0], null, null, 28);
            }
            boolean d15 = hlVar2.d();
            if (i17 == 4) {
                z22 = true;
            } else {
                z22 = false;
            }
            Object Q23 = rVar2.Q();
            if (!z22 && Q23 != obj) {
                z0Var6 = z0Var10;
                i19 = 0;
            } else {
                z0Var6 = z0Var10;
                i19 = 0;
                Q23 = new r8.a() { // from class: com.oxprobabillity.hardtack.tl
                    @Override // r8.a
                    public final Object a() {
                        switch (i19) {
                            case 0:
                                z0Var6.setValue(Boolean.FALSE);
                                hl hlVar5 = hlVar2;
                                hlVar5.l(!hlVar5.d());
                                if (hlVar5.d()) {
                                    hlVar5.m(null);
                                    hlVar5.g(0);
                                }
                                return c8.a0.f1343a;
                            default:
                                k2.z0 z0Var11 = z0Var6;
                                z0Var11.setValue(Boolean.valueOf(!((Boolean) z0Var11.getValue()).booleanValue()));
                                boolean booleanValue = ((Boolean) z0Var11.getValue()).booleanValue();
                                hl hlVar6 = hlVar2;
                                if (booleanValue) {
                                    hlVar6.l(false);
                                } else {
                                    hlVar6.f1750k.i(0.0f);
                                    hlVar6.k();
                                }
                                return c8.a0.f1343a;
                        }
                    }
                };
                rVar2.m0(Q23);
            }
            a(str, F1, "location.north.line.fill", d15, (r8.a) Q23, rVar2, 3078);
            String F14 = e9.F1("Time", new Object[i19], null, null, 28);
            if (!((Boolean) z0Var6.getValue()).booleanValue() && hlVar2.f1750k.h() == 0.0f) {
                z23 = false;
            } else {
                z23 = true;
            }
            if (i17 == 4) {
                z24 = true;
            } else {
                z24 = false;
            }
            Object Q24 = rVar2.Q();
            if (!z24 && Q24 != obj) {
                z25 = true;
            } else {
                z25 = true;
                final boolean z32 = true ? 1 : 0;
                Q24 = new r8.a() { // from class: com.oxprobabillity.hardtack.tl
                    @Override // r8.a
                    public final Object a() {
                        switch (z32) {
                            case 0:
                                z0Var6.setValue(Boolean.FALSE);
                                hl hlVar5 = hlVar2;
                                hlVar5.l(!hlVar5.d());
                                if (hlVar5.d()) {
                                    hlVar5.m(null);
                                    hlVar5.g(0);
                                }
                                return c8.a0.f1343a;
                            default:
                                k2.z0 z0Var11 = z0Var6;
                                z0Var11.setValue(Boolean.valueOf(!((Boolean) z0Var11.getValue()).booleanValue()));
                                boolean booleanValue = ((Boolean) z0Var11.getValue()).booleanValue();
                                hl hlVar6 = hlVar2;
                                if (booleanValue) {
                                    hlVar6.l(false);
                                } else {
                                    hlVar6.f1750k.i(0.0f);
                                    hlVar6.k();
                                }
                                return c8.a0.f1343a;
                        }
                    }
                };
                rVar2.m0(Q24);
            }
            a("time", F14, "clock.fill", z23, (r8.a) Q24, rVar2, 3126);
            rVar2.q(z25);
            rVar2.q(z25);
            rVar2.q(z25);
            if (((Boolean) z0Var5.getValue()).booleanValue()) {
                rVar2.c0(76216126);
                Object Q25 = rVar2.Q();
                if (Q25 == obj) {
                    Q25 = new lg(z0Var5, 19);
                    rVar2.m0(Q25);
                }
                g(hlVar2, (r8.a) Q25, rVar2, i16);
                z26 = false;
            } else {
                z26 = false;
                rVar2.c0(-1932234714);
            }
            rVar2.q(z26);
        } else {
            hlVar2 = hlVar;
            rVar2 = rVar;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new bm(hlVar2, i10, 1);
        }
    }

    public static final void g(hl hlVar, r8.a aVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        rVar.d0(-910945076);
        if (rVar.g(hlVar)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i12 = i11 | i10;
        if ((i12 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i12 & 1, z3)) {
            w5.D(aVar, false, s2.i.c(-1109564498, new e(19, hlVar, aVar), rVar), rVar, 390);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new ul(hlVar, aVar, i10, 2);
        }
    }

    public static final void h(int i10, k2.r rVar) {
        boolean z3;
        k2.t1 u10;
        xk xkVar;
        rVar.d0(29056573);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            rVar.c0(-2141403461);
            Object Q = rVar.Q();
            Object obj = k2.m.f5607a;
            if (Q == obj) {
                Q = k2.s.n(rVar);
                rVar.m0(Q);
            }
            d9.x xVar = (d9.x) Q;
            Object Q2 = rVar.Q();
            if (Q2 == obj) {
                Q2 = new hl(xVar);
                rVar.m0(Q2);
            }
            hl hlVar = (hl) Q2;
            rVar.q(false);
            Object obj2 = wc.f2330a;
            e9.U0(6, 0, rVar, true);
            w5.o(0, 1, rVar, false);
            boolean i11 = rVar.i(obj2);
            Object Q3 = rVar.Q();
            h8.c cVar = null;
            if (i11 || Q3 == obj) {
                Q3 = new a0(6, null);
                rVar.m0(Q3);
            }
            k2.s.h(c8.a0.f1343a, rVar, (r8.e) Q3);
            Object Q4 = rVar.Q();
            if (Q4 == obj) {
                Q4 = new rj(12);
                rVar.m0(Q4);
            }
            r8.a aVar = (r8.a) Q4;
            Object Q5 = rVar.Q();
            if (Q5 == obj) {
                Q5 = new rj(13);
                rVar.m0(Q5);
            }
            w5.v(null, aVar, (r8.a) Q5, rVar, 432, 1);
            Object Q6 = rVar.Q();
            if (Q6 == obj) {
                Q6 = k2.s.x(null);
                rVar.m0(Q6);
            }
            k2.z0 z0Var = (k2.z0) Q6;
            Object i12 = wc.i();
            if (i12 == null) {
                i12 = (y7.u) z0Var.getValue();
            }
            boolean g5 = rVar.g(hlVar) | rVar.i(i12);
            Object Q7 = rVar.Q();
            if (g5 || Q7 == obj) {
                Q7 = new b2.n(hlVar, i12, cVar, 16);
                rVar.m0(Q7);
            }
            k2.s.h(i12, rVar, (r8.e) Q7);
            if (hlVar.e() != null) {
                rVar.c0(-1958510963);
                f(hlVar, rVar, 0);
                rVar.q(false);
                u10 = rVar.u();
                if (u10 != null) {
                    xkVar = new xk(i10, 1);
                    u10.f5679d = xkVar;
                }
                return;
            }
            rVar.c0(-1958487899);
            rVar.q(false);
            w5.O(sn.f2181a0, 0.0f, null, s2.i.c(-1058501980, new n3(z0Var, 3), rVar), rVar, 3078, 6);
        } else {
            rVar.W();
        }
        u10 = rVar.u();
        if (u10 != null) {
            xkVar = new xk(i10, 2);
            u10.f5679d = xkVar;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:121:0x04db, code lost:
    
        if (r7 == r5) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0212, code lost:
    
        if (r6 == r5) goto L71;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v17, types: [java.lang.String, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v24 */
    /* JADX WARN: Type inference failed for: r15v25 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void i(final com.oxprobabillity.hardtack.hl r61, com.oxprobabillity.hardtack.pl r62, boolean r63, y2.r r64, k2.r r65, int r66) {
        /*
            Method dump skipped, instructions count: 1585
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.jm.i(com.oxprobabillity.hardtack.hl, com.oxprobabillity.hardtack.pl, boolean, y2.r, k2.r, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void j(hl hlVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        int i12;
        boolean z10;
        Object[] objArr;
        boolean z11;
        boolean z12;
        k2.r rVar2 = rVar;
        k2.f1 f1Var = hlVar.f1750k;
        rVar2.d0(-1254236024);
        if (rVar2.g(hlVar)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i13 = i10 | i11;
        if ((i13 & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i13 & 1, z3)) {
            j1.d0 d0Var = j1.u1.f5062a;
            long j7 = pn.b().f1924b;
            k2.v2 v2Var = w5.f2323a;
            float f10 = 16;
            y2.r C = j1.d.C(w5.S(d0Var, j7, jf.f1826b), f10, 12, f10, 6);
            j1.x a10 = j1.w.a(j1.j.f5013c, y2.c.f9650b0, rVar2, 0);
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, C);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar);
            } else {
                rVar2.p0();
            }
            x3.e eVar = x3.g.f9320f;
            k2.s.D(a10, rVar2, eVar);
            x3.e eVar2 = x3.g.e;
            k2.s.D(m10, rVar2, eVar2);
            Integer valueOf = Integer.valueOf(hashCode);
            x3.e eVar3 = x3.g.f9321g;
            k2.s.u(rVar2, valueOf, eVar3);
            x3.d dVar = x3.g.f9322h;
            k2.s.z(rVar2, dVar);
            x3.e eVar4 = x3.g.f9319d;
            k2.s.D(c10, rVar2, eVar4);
            rVar2.c0(-1375064083);
            hlVar.e();
            long currentTimeMillis = System.currentTimeMillis() + ((long) (f1Var.h() * 3600000.0d));
            j1.p1 a11 = j1.n1.a(j1.j.f5011a, y2.c.Z, rVar2, 48);
            int hashCode2 = Long.hashCode(rVar2.T);
            k2.o1 m11 = rVar2.m();
            y2.o oVar = y2.o.f9663a;
            y2.r c11 = y2.a.c(rVar2, oVar);
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar);
            } else {
                rVar2.p0();
            }
            k2.s.D(a11, rVar2, eVar);
            k2.s.D(m11, rVar2, eVar2);
            a1.a.q(hashCode2, rVar2, eVar3, rVar2, dVar);
            k2.s.D(c11, rVar2, eVar4);
            String j9 = e2.a.j(nn.E(currentTimeMillis, "EEE"), " ", nn.D(currentTimeMillis));
            m4.z zVar = q8.f2058a;
            i4.p0 a12 = i4.p0.a(q8.j(26, q8.f2060c), 0L, 0L, null, null, 0L, null, 0, 0, 0L, null, 16777151);
            if (1.0f <= 0.0d) {
                k1.a.a("invalid weight; must be greater than zero");
            }
            i12 = 0;
            int i14 = 6;
            w5.Q(j9, a12, 0L, new j1.b1(1.0f, true), 0, null, false, 0.0f, rVar, 0, 244);
            String F1 = e9.F1("Now", new Object[0], null, null, 28);
            if (f1Var.h() == 0.0f) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z13 = !z10;
            int i15 = i13 & 14;
            if (i15 == 4) {
                objArr = true;
            } else {
                objArr = false;
            }
            Object Q = rVar.Q();
            k2.f fVar2 = k2.m.f5607a;
            if (objArr != false || Q == fVar2) {
                Q = new sl(hlVar, i14);
                rVar.m0(Q);
            }
            w5.y(F1, null, true, z13, null, (r8.a) Q, rVar, 384, 18);
            rVar.q(true);
            rVar.q(false);
            float h6 = f1Var.h();
            x8.a aVar = new x8.a(-12.0f, 24.0f);
            String F12 = e9.F1("Time", new Object[0], null, null, 28);
            y2.r V = w5.V(oVar, "sky-slider");
            if (i15 == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            Object Q2 = rVar.Q();
            if (!z11 && Q2 != fVar2) {
                z12 = true;
            } else {
                z12 = true;
                Q2 = new rl(hlVar, 1 == true ? 1 : 0);
                rVar.m0(Q2);
            }
            w5.p(h6, aVar, F12, V, 0, false, (r8.c) Q2, rVar, 0, 48);
            rVar2 = rVar;
            rVar2.q(z12);
        } else {
            i12 = 0;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new bm(hlVar, i10, i12);
        }
    }
}
