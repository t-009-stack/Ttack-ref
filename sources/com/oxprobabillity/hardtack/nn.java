package com.oxprobabillity.hardtack;

import android.content.res.Configuration;
import android.text.format.DateFormat;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.github.luben.zstd.BuildConfig;
import java.text.Collator;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.TimeZone;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class nn {

    /* renamed from: a, reason: collision with root package name */
    public static rn f1969a;

    public static final y2.r A(float f10, float f11, float f12, int i10) {
        ArrayList arrayList = vo.f2320b;
        Object obj = arrayList.get(i10);
        s8.j.e("get(...)", obj);
        float intBitsToFloat = Float.intBitsToFloat((int) (((e3.b) obj).f3041a >> 32)) * f10;
        float f13 = f12 / 2;
        float f14 = intBitsToFloat - f13;
        Object obj2 = arrayList.get(i10);
        s8.j.e("get(...)", obj2);
        return j1.u1.m(j1.d.x(y2.o.f9663a, f14, (Float.intBitsToFloat((int) (((e3.b) obj2).f3041a & 4294967295L)) * f11) - f13), f12);
    }

    public static final String B(int i10) {
        if (i10 != 5) {
            if (i10 != 15) {
                if (i10 != 33) {
                    return e9.F1("Street corner", new Object[0], null, null, 28);
                }
                return e9.F1("Shelter", new Object[0], null, null, 28);
            }
            return e9.F1("Drinking water", new Object[0], null, null, 28);
        }
        return e9.F1("Hospital", new Object[0], null, null, 28);
    }

    public static final void C(d9.x xVar, k2.z0 z0Var, k2.z0 z0Var2, k2.z0 z0Var3, k2.z0 z0Var4, b1.d dVar) {
        ka.a(2);
        Boolean bool = Boolean.FALSE;
        z0Var.setValue(bool);
        List n9 = n(z0Var2);
        if (n9.size() < 2) {
            ka.a(5);
            z0Var3.setValue(Boolean.TRUE);
        } else {
            z0Var3.setValue(bool);
            z0Var4.setValue(Boolean.TRUE);
            d9.z.r(xVar, null, null, new b1.f(dVar, n9, z0Var4, z0Var, (h8.c) null), 3);
        }
    }

    public static final String D(long j7) {
        String str;
        List list = jb.f1817a;
        if (jb.b()) {
            str = "Hmm";
        } else {
            str = "hmm";
        }
        return E(j7, str);
    }

    public static final String E(long j7, String str) {
        List list = jb.f1817a;
        String format = new SimpleDateFormat(DateFormat.getBestDateTimePattern(jb.f().f1658b, str), jb.f().f1658b).format(new Date(j7));
        s8.j.e("format(...)", format);
        return format;
    }

    public static final long F(h3.e eVar, int i10) {
        List list = vo.f2319a;
        ArrayList arrayList = vo.f2320b;
        Object obj = arrayList.get(i10);
        s8.j.e("get(...)", obj);
        float intBitsToFloat = Float.intBitsToFloat((int) (eVar.c() >> 32)) * Float.intBitsToFloat((int) (((e3.b) obj).f3041a >> 32));
        Object obj2 = arrayList.get(i10);
        s8.j.e("get(...)", obj2);
        float intBitsToFloat2 = Float.intBitsToFloat((int) (eVar.c() & 4294967295L)) * Float.intBitsToFloat((int) (((e3.b) obj2).f3041a & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }

    public static final long G(long j7) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j7);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static final void a(int i10, k2.r rVar) {
        boolean z3;
        rVar.d0(1745975779);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            List K = z.c.K(new qo(e9.F1("How long do I boil water?", new Object[0], null, null, 28), e9.F1("Keep it at a rolling boil for 1 minute. Above 2,000 m (6,500 ft), boil it for 3 minutes.", new Object[0], null, null, 28), "make-water-safe"), new qo(e9.F1("Someone is bleeding badly!", new Object[0], null, null, 28), e9.F1("Press hard on the wound with both hands and the cleanest cloth you have. Lean your weight on it, and call for help.", new Object[0], null, null, 28), "severe-bleeding"));
            Object Q = rVar.Q();
            Object obj = k2.m.f5607a;
            if (Q == obj) {
                Q = k2.s.x(null);
                rVar.m0(Q);
            }
            k2.z0 z0Var = (k2.z0) Q;
            Object Q2 = rVar.Q();
            if (Q2 == obj) {
                Q2 = new k2.g1(0);
                rVar.m0(Q2);
            }
            k2.g1 g1Var = (k2.g1) Q2;
            Integer num = (Integer) z0Var.getValue();
            boolean g5 = rVar.g(K);
            Object Q3 = rVar.Q();
            if (g5 || Q3 == obj) {
                Q3 = new qc(K, z0Var, g1Var, (h8.c) null);
                rVar.m0(Q3);
            }
            k2.s.h(num, rVar, (r8.e) Q3);
            o(s2.i.c(-355348188, new c6(z0Var, K, g1Var), rVar), rVar, 6);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new xk(i10, 13);
        }
    }

    public static final void b(int i10, k2.r rVar) {
        boolean z3;
        k2.r rVar2;
        float f10;
        rVar.d0(-1193280267);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            Object Q = rVar.Q();
            if (Q == k2.m.f5607a) {
                Q = k2.s.x(Boolean.FALSE);
                rVar.m0(Q);
            }
            k2.z0 z0Var = (k2.z0) Q;
            if (((Boolean) z0Var.getValue()).booleanValue()) {
                f10 = 1.0f;
            } else {
                f10 = 0.0f;
            }
            rVar2 = rVar;
            o(s2.i.c(-760674732, new e(21, b1.h.b(f10, b1.e.p(1600, 2, b1.a0.f562b), "dark", rVar2, 3072, 20), z0Var), rVar2), rVar2, 6);
        } else {
            rVar2 = rVar;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new xk(i10, 15);
        }
    }

    public static final void c(final float f10, k2.r rVar, final int i10) {
        int i11;
        boolean z3;
        rVar.d0(1637252937);
        if (rVar.d(f10)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i12 = i11 | i10;
        boolean z10 = false;
        if ((i12 & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i12 & 1, z3)) {
            j1.d0 d0Var = j1.u1.f5064c;
            if ((i12 & 14) == 4) {
                z10 = true;
            }
            Object Q = rVar.Q();
            if (z10 || Q == k2.m.f5607a) {
                Q = new c5(f10, 1);
                rVar.m0(Q);
            }
            d1.n.a(d0Var, (r8.c) Q, rVar, 6);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new r8.e(f10, i10) { // from class: com.oxprobabillity.hardtack.mo
                public final /* synthetic */ float P;

                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int G = k2.s.G(1);
                    nn.c(this.P, (k2.r) obj, G);
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static final void d(h3.e eVar, float f10, long j7, double d10, double d11, double d12, double d13, double d14) {
        float f11 = ((float) d14) * f10;
        h3.e.p0(eVar, j7, (Float.floatToRawIntBits(((float) d10) * f10) << 32) | (Float.floatToRawIntBits(((float) d11) * f10) & 4294967295L), (Float.floatToRawIntBits(((float) d12) * f10) << 32) | (Float.floatToRawIntBits(((float) d13) * f10) & 4294967295L), (Float.floatToRawIntBits(f11) << 32) | (Float.floatToRawIntBits(f11) & 4294967295L), null, 240);
    }

    public static final void e(final long j7, boolean z3, final r8.a aVar, final r8.c cVar, k2.r rVar, int i10) {
        int i11;
        boolean z10;
        boolean z11;
        Object[] objArr;
        s8.j.f("close", aVar);
        s8.j.f("pick", cVar);
        rVar.d0(-805201616);
        if (rVar.f(j7)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i12 = i10 | i11;
        if ((i12 & 1171) != 1170) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar.T(i12 & 1, z10)) {
            Object Q = rVar.Q();
            k2.f fVar = k2.m.f5607a;
            if (Q == fVar) {
                Q = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
                rVar.m0(Q);
            }
            final Calendar calendar = (Calendar) Q;
            Object Q2 = rVar.Q();
            if (Q2 == fVar) {
                Q2 = Calendar.getInstance();
                rVar.m0(Q2);
            }
            final Calendar calendar2 = (Calendar) Q2;
            Object Q3 = rVar.Q();
            if (Q3 == fVar) {
                calendar2.setTimeInMillis(j7);
                calendar.clear();
                calendar.set(calendar2.get(1), calendar2.get(2), calendar2.get(5));
                Q3 = Long.valueOf(calendar.getTimeInMillis());
                rVar.m0(Q3);
            }
            Long valueOf = Long.valueOf(((Number) Q3).longValue());
            z11 = z3;
            ao aoVar = new ao(z11);
            float f10 = h2.q2.f4324a;
            x8.d dVar = h2.c1.f4102b;
            rVar.c0(2088426481);
            Locale locale = ((Configuration) rVar.k(y3.k0.f9745a)).getLocales().get(0);
            rVar.q(false);
            Object[] objArr2 = new Object[0];
            l0.a b10 = v2.m.b(new xk(27), new d2.d0(8, aoVar, locale));
            boolean g5 = rVar.g(valueOf) | rVar.i(dVar) | rVar.e(0) | rVar.g(aoVar) | rVar.i(locale);
            Object Q4 = rVar.Q();
            if (!g5 && Q4 != fVar) {
                objArr = objArr2;
            } else {
                objArr = objArr2;
                kn knVar = new kn(valueOf, valueOf, dVar, aoVar, locale, 2);
                rVar.m0(knVar);
                Q4 = knVar;
            }
            final h2.r2 r2Var = (h2.r2) v2.m.e(objArr, b10, (r8.a) Q4, rVar, 0);
            r2Var.f4334d.setValue(aoVar);
            s2.d c10 = s2.i.c(-1636605246, new r8.e() { // from class: com.oxprobabillity.hardtack.vn
                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    boolean z12;
                    k2.r rVar2 = (k2.r) obj;
                    int intValue = ((Integer) obj2).intValue();
                    if ((intValue & 3) != 2) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (rVar2.T(intValue & 1, z12)) {
                        final h2.r2 r2Var2 = r2Var;
                        boolean g10 = rVar2.g(r2Var2);
                        final Calendar calendar3 = calendar;
                        boolean i13 = g10 | rVar2.i(calendar3);
                        final Calendar calendar4 = calendar2;
                        boolean i14 = i13 | rVar2.i(calendar4);
                        final long j9 = j7;
                        boolean f11 = i14 | rVar2.f(j9);
                        final r8.c cVar2 = cVar;
                        boolean g11 = f11 | rVar2.g(cVar2);
                        final r8.a aVar2 = aVar;
                        boolean g12 = rVar2.g(aVar2) | g11;
                        Object Q5 = rVar2.Q();
                        if (g12 || Q5 == k2.m.f5607a) {
                            r8.a aVar3 = new r8.a() { // from class: com.oxprobabillity.hardtack.xn
                                @Override // r8.a
                                public final Object a() {
                                    Long b11 = r2Var2.b();
                                    if (b11 != null) {
                                        long longValue = b11.longValue();
                                        Calendar calendar5 = calendar3;
                                        calendar5.setTimeInMillis(longValue);
                                        Calendar calendar6 = calendar4;
                                        calendar6.setTimeInMillis(j9);
                                        calendar6.set(calendar5.get(1), calendar5.get(2), calendar5.get(5));
                                        cVar2.g(Long.valueOf(calendar6.getTimeInMillis()));
                                    }
                                    aVar2.a();
                                    return c8.a0.f1343a;
                                }
                            };
                            rVar2.m0(aVar3);
                            Q5 = aVar3;
                        }
                        h2.g5.g((r8.a) Q5, null, false, null, null, null, x5.U, rVar2, 805306368, 510);
                    } else {
                        rVar2.W();
                    }
                    return c8.a0.f1343a;
                }
            }, rVar);
            s2.d c11 = s2.i.c(1951765444, new a1(4, aVar), rVar);
            h2.c1 c1Var = h2.c1.f4101a;
            h2.g1.a(aVar, c10, null, c11, null, 0.0f, h2.c1.c(pn.b().f1924b, rVar), null, s2.i.c(933541337, new b2.k(9, r2Var), rVar), rVar, 100666422);
        } else {
            z11 = z3;
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new wn(j7, z11, aVar, cVar, i10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r4v30, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v9 */
    public static final void f(int i10, int i11, k2.r rVar, boolean z3) {
        int i12;
        int i13;
        boolean z10;
        int i14;
        boolean z11;
        k2.r rVar2;
        boolean z12;
        y2.i iVar;
        float f10;
        ?? arrayList;
        c8.j jVar;
        char c10;
        String str;
        k2.z0 z0Var;
        Object obj;
        int i15;
        boolean z13;
        k2.r rVar3;
        long j7;
        boolean z14;
        Object obj2;
        k2.r rVar4 = rVar;
        y2.i iVar2 = y2.c.Z;
        rVar4.d0(1020958208);
        int i16 = i11 & 1;
        if (i16 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            if (rVar.h(z3)) {
                i13 = 4;
            } else {
                i13 = 2;
            }
            i12 = i10 | i13;
        } else {
            i12 = i10;
        }
        if ((i12 & 3) != 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar4.T(i12 & 1, z10)) {
            if (i16 != 0) {
                z12 = false;
            } else {
                z12 = z3;
            }
            float f11 = 8;
            j1.x a10 = j1.w.a(j1.j.g(f11), y2.c.f9650b0, rVar4, 6);
            int hashCode = Long.hashCode(rVar4.T);
            k2.o1 m10 = rVar4.m();
            y2.o oVar = y2.o.f9663a;
            y2.r c11 = y2.a.c(rVar4, oVar);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar4.f0();
            if (rVar4.S) {
                rVar4.l(fVar);
            } else {
                rVar4.p0();
            }
            k2.s.D(a10, rVar4, x3.g.f9320f);
            k2.s.D(m10, rVar4, x3.g.e);
            k2.s.u(rVar4, Integer.valueOf(hashCode), x3.g.f9321g);
            k2.s.z(rVar4, x3.g.f9322h);
            k2.s.D(c11, rVar4, x3.g.f9319d);
            Map map = (Map) g8.f1656a.getValue();
            uk.f2252a.getClass();
            f8 f8Var = (f8) map.get(uk.d());
            if (f8Var == null) {
                f8Var = new f8();
            }
            String str2 = f8Var.f1622b;
            String str3 = f8Var.f1621a;
            Object Q = rVar4.Q();
            k2.f fVar2 = k2.m.f5607a;
            Object obj3 = Q;
            if (Q == fVar2) {
                k2.j1 x10 = k2.s.x(Boolean.FALSE);
                rVar4.m0(x10);
                obj3 = x10;
            }
            k2.z0 z0Var2 = (k2.z0) obj3;
            if (str3 != null) {
                arrayList = z.c.J(new c8.j(e9.F1("Call {0}", new Object[]{str3}, null, null, 28), str3));
                iVar = iVar2;
                f10 = f11;
            } else {
                iVar = iVar2;
                f10 = f11;
                List<c8.j> K = z.c.K(new c8.j(e9.F1("Ambulance", new Object[0], null, null, 28), str2), new c8.j(e9.F1("Police", new Object[0], null, null, 28), f8Var.f1623c), new c8.j(e9.F1("Fire", new Object[0], "fire brigade", null, 24), f8Var.f1624d));
                arrayList = new ArrayList();
                for (c8.j jVar2 : K) {
                    String str4 = (String) jVar2.P;
                    String str5 = (String) jVar2.Q;
                    if (str5 != null) {
                        jVar = new c8.j(str4, str5);
                    } else {
                        jVar = null;
                    }
                    if (jVar != null) {
                        arrayList.add(jVar);
                    }
                }
            }
            int i17 = 6;
            j1.p1 a11 = j1.n1.a(j1.j.g(10), y2.c.Y, rVar4, 6);
            List<c8.j> list = arrayList;
            int hashCode2 = Long.hashCode(rVar4.T);
            k2.o1 m11 = rVar4.m();
            y2.r c12 = y2.a.c(rVar4, oVar);
            x3.h.O.getClass();
            x3.f fVar3 = x3.g.f9317b;
            rVar4.f0();
            if (rVar4.S) {
                rVar4.l(fVar3);
            } else {
                rVar4.p0();
            }
            k2.s.D(a11, rVar4, x3.g.f9320f);
            k2.s.D(m11, rVar4, x3.g.e);
            k2.s.u(rVar4, Integer.valueOf(hashCode2), x3.g.f9321g);
            k2.s.z(rVar4, x3.g.f9322h);
            k2.s.D(c12, rVar4, x3.g.f9319d);
            rVar4.c0(-511521036);
            k2.r rVar5 = rVar4;
            for (c8.j jVar3 : list) {
                String str6 = (String) jVar3.P;
                String str7 = (String) jVar3.Q;
                int i18 = 16;
                if (str3 != null) {
                    rVar5.c0(-511520644);
                    long j9 = pn.b().f1931j;
                    String str8 = str3;
                    long j10 = pn.b().f1932k;
                    y2.o oVar2 = oVar;
                    y2.r a12 = j1.q1.a();
                    boolean g5 = rVar5.g(str7);
                    Object Q2 = rVar5.Q();
                    if (!g5 && Q2 != fVar2) {
                        j7 = j9;
                        z14 = false;
                        obj2 = Q2;
                    } else {
                        j7 = j9;
                        z14 = false;
                        v vVar = new v(i18, str7, z14);
                        rVar5.m0(vVar);
                        obj2 = vVar;
                    }
                    w5.d(str6, "phone.fill", j7, j10, false, false, false, null, a12, (r8.a) obj2, rVar, 48, 240);
                    rVar3 = rVar;
                    rVar3.q(z14);
                    fVar2 = fVar2;
                    str2 = str2;
                    str3 = str8;
                    z0Var2 = z0Var2;
                    oVar = oVar2;
                    i17 = 6;
                } else {
                    String str9 = str2;
                    String str10 = str3;
                    y2.o oVar3 = oVar;
                    k2.z0 z0Var3 = z0Var2;
                    k2.f fVar4 = fVar2;
                    int i19 = 0;
                    boolean z15 = false;
                    rVar5.c0(-511512821);
                    y2.r f12 = d1.n.f(c3.h.a(j1.q1.a(), r1.e.a(16)), pn.b().f1931j, f3.y.f3602b);
                    f4.j jVar4 = new f4.j(0);
                    boolean g10 = rVar5.g(str7);
                    Object Q3 = rVar5.Q();
                    Object obj4 = Q3;
                    if (g10 || Q3 == fVar4) {
                        v vVar2 = new v(17, str7, z15 ? 1 : 0);
                        rVar5.m0(vVar2);
                        obj4 = vVar2;
                    }
                    y2.r l10 = d1.n.l(f12, false, null, jVar4, (r8.a) obj4, 11);
                    boolean g11 = rVar5.g(str6) | rVar5.g(str7);
                    Object Q4 = rVar5.Q();
                    Object obj5 = Q4;
                    if (g11 || Q4 == fVar4) {
                        yn ynVar = new yn(str6, str7, i19);
                        rVar5.m0(ynVar);
                        obj5 = ynVar;
                    }
                    float f13 = f10;
                    y2.r A = j1.d.A(j1.u1.h(f4.p.a(l10, (r8.c) obj5), 54, 0.0f, 2), 6, f13);
                    j1.x a13 = j1.w.a(j1.j.e, y2.c.f9651c0, rVar5, 54);
                    int hashCode3 = Long.hashCode(rVar5.T);
                    k2.o1 m12 = rVar5.m();
                    y2.r c13 = y2.a.c(rVar5, A);
                    x3.h.O.getClass();
                    x3.f fVar5 = x3.g.f9317b;
                    rVar5.f0();
                    if (rVar5.S) {
                        rVar5.l(fVar5);
                    } else {
                        rVar5.p0();
                    }
                    x3.e eVar = x3.g.f9320f;
                    k2.s.D(a13, rVar5, eVar);
                    x3.e eVar2 = x3.g.e;
                    k2.s.D(m12, rVar5, eVar2);
                    Integer valueOf = Integer.valueOf(hashCode3);
                    x3.e eVar3 = x3.g.f9321g;
                    k2.s.u(rVar5, valueOf, eVar3);
                    x3.d dVar = x3.g.f9322h;
                    k2.s.z(rVar5, dVar);
                    x3.e eVar4 = x3.g.f9319d;
                    k2.s.D(c13, rVar5, eVar4);
                    y2.i iVar3 = iVar;
                    j1.p1 a14 = j1.n1.a(j1.j.g(5), iVar3, rVar5, 54);
                    f10 = f13;
                    int hashCode4 = Long.hashCode(rVar5.T);
                    k2.o1 m13 = rVar5.m();
                    y2.r c14 = y2.a.c(rVar5, oVar3);
                    rVar5.f0();
                    if (rVar5.S) {
                        rVar5.l(fVar5);
                    } else {
                        rVar5.p0();
                    }
                    k2.s.D(a14, rVar5, eVar);
                    k2.s.D(m13, rVar5, eVar2);
                    a1.a.q(hashCode4, rVar5, eVar3, rVar5, dVar);
                    k2.s.D(c14, rVar5, eVar4);
                    w5.J("phone.fill", pn.b().f1932k, 18, null, null, rVar, 390, 24);
                    m4.z zVar = q8.f2058a;
                    i4.p0 j11 = q8.j(24, q8.f2060c);
                    long j12 = pn.b().f1932k;
                    if (1.0f <= 0.0d) {
                        k1.a.a("invalid weight; must be greater than zero");
                    }
                    iVar = iVar3;
                    w5.Q(str7, j11, j12, new j1.b1(1.0f, false), 0, null, true, 0.4f, rVar, 14155776, 48);
                    rVar.q(true);
                    w5.Q(str6, i4.p0.a(q8.e(), 0L, 0L, q8.f2059b, null, 0L, null, 0, 0, 0L, null, 16777211), pn.b().f1932k, null, 0, new t4.k(3), true, 0.0f, rVar, 1572864, 152);
                    rVar3 = rVar;
                    rVar3.q(true);
                    rVar3.q(false);
                    fVar2 = fVar4;
                    oVar = oVar3;
                    i17 = 6;
                    str2 = str9;
                    str3 = str10;
                    z0Var2 = z0Var3;
                }
                rVar5 = rVar3;
            }
            String str11 = str2;
            String str12 = str3;
            y2.o oVar4 = oVar;
            k2.z0 z0Var4 = z0Var2;
            k2.f fVar6 = fVar2;
            rVar5.q(false);
            rVar5.q(true);
            j1.p1 a15 = j1.n1.a(j1.j.g(i17), iVar, rVar5, 54);
            int hashCode5 = Long.hashCode(rVar5.T);
            k2.o1 m14 = rVar5.m();
            y2.r c15 = y2.a.c(rVar5, oVar4);
            x3.h.O.getClass();
            x3.f fVar7 = x3.g.f9317b;
            rVar5.f0();
            if (rVar5.S) {
                rVar5.l(fVar7);
            } else {
                rVar5.p0();
            }
            x3.e eVar5 = x3.g.f9320f;
            k2.s.D(a15, rVar5, eVar5);
            x3.e eVar6 = x3.g.e;
            k2.s.D(m14, rVar5, eVar6);
            Integer valueOf2 = Integer.valueOf(hashCode5);
            x3.e eVar7 = x3.g.f9321g;
            k2.s.u(rVar5, valueOf2, eVar7);
            x3.d dVar2 = x3.g.f9322h;
            k2.s.z(rVar5, dVar2);
            x3.e eVar8 = x3.g.f9319d;
            k2.s.D(c15, rVar5, eVar8);
            c8.o oVar5 = g8.f1656a;
            uk.f2252a.getClass();
            String b10 = g8.b(uk.d());
            if (str12 != null && str11 != null && !str11.equals(str12)) {
                c10 = 28;
                str = e9.F1(", ambulance {0}", new Object[]{str11}, null, null, 28);
            } else {
                c10 = 28;
                str = BuildConfig.FLAVOR;
            }
            List list2 = jb.f1817a;
            String j13 = e2.a.j(b10, str, jb.i());
            m4.z zVar2 = q8.f2058a;
            w5.i(j13, null, q8.e(), 0, null, rVar5, 0, 26);
            Object Q5 = rVar5.Q();
            if (Q5 == fVar6) {
                z0Var = z0Var4;
                zn znVar = new zn(z0Var, 0);
                rVar5.m0(znVar);
                obj = znVar;
            } else {
                z0Var = z0Var4;
                obj = Q5;
            }
            k2.z0 z0Var5 = z0Var;
            k2.r rVar6 = rVar5;
            y2.r h6 = j1.u1.h(w5.X(oVar4, false, null, null, null, (r8.a) obj, rVar6, 15), 36, 0.0f, 2);
            v3.n0 d10 = j1.q.d(y2.c.T, false);
            int hashCode6 = Long.hashCode(rVar6.T);
            k2.o1 m15 = rVar6.m();
            y2.r c16 = y2.a.c(rVar6, h6);
            rVar6.f0();
            if (rVar6.S) {
                rVar6.l(fVar7);
            } else {
                rVar6.p0();
            }
            k2.s.D(d10, rVar6, eVar5);
            k2.s.D(m15, rVar6, eVar6);
            a1.a.q(hashCode6, rVar6, eVar7, rVar6, dVar2);
            k2.s.D(c16, rVar6, eVar8);
            int i20 = 5;
            w5.Q(e9.F1("Change country", new Object[0], null, null, 28), i4.p0.a(q8.e(), 0L, 0L, q8.f2059b, null, 0L, null, 0, 0, 0L, null, 16777211), pn.b().f1930i, null, 0, null, false, 0.0f, rVar, 0, 248);
            k2.r rVar7 = rVar;
            rVar7.q(true);
            rVar7.q(true);
            if (!z12) {
                rVar7.c0(-844205093);
                i15 = 0;
                w5.i(e9.F1("In most countries this works on any network, even without your own signal bars. Some newer phones can also reach help by satellite. Numbers change: check yours while things are calm.", new Object[0], null, null, 28), null, q8.e(), 0, null, rVar7, 0, 26);
            } else {
                i15 = 0;
                rVar7.c0(-400353256);
            }
            rVar7.q(i15);
            if (((Boolean) z0Var5.getValue()).booleanValue()) {
                rVar7.c0(-844197883);
                String F1 = e9.F1("Emergency numbers", new Object[i15], null, null, 28);
                List a16 = g8.a();
                String d11 = uk.d();
                Object Q6 = rVar7.Q();
                Object obj6 = Q6;
                if (Q6 == fVar6) {
                    zn znVar2 = new zn(z0Var5, 1);
                    rVar7.m0(znVar2);
                    obj6 = znVar2;
                }
                r8.a aVar = (r8.a) obj6;
                Object Q7 = rVar7.Q();
                Object obj7 = Q7;
                if (Q7 == fVar6) {
                    cm cmVar = new cm(i20);
                    rVar7.m0(cmVar);
                    obj7 = cmVar;
                }
                w5.h(F1, a16, d11, aVar, (r8.c) obj7, rVar7, 27648);
                z13 = false;
            } else {
                z13 = i15;
                rVar7.c0(-400212392);
            }
            rVar7.q(z13);
            i14 = 1;
            rVar7.q(true);
            z11 = z12;
            rVar2 = rVar7;
        } else {
            i14 = 1;
            rVar4.W();
            z11 = z3;
            rVar2 = rVar4;
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new sc(i10, i11, i14, z11);
        }
    }

    public static final void g(int i10, k2.r rVar) {
        boolean z3;
        rVar.d0(-132821891);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            Object Q = rVar.Q();
            if (Q == k2.m.f5607a) {
                Q = k2.s.x("severe-bleeding");
                rVar.m0(Q);
            }
            o(s2.i.c(-1526783588, new n3(6, (k2.z0) Q, false), rVar), rVar, 6);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new xk(i10, 17);
        }
    }

    public static final void h(uj ujVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        rVar.d0(-1288752599);
        if (rVar.i(ujVar)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i12 = i11 | i10;
        if ((i12 & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i12 & 1, z3)) {
            for (String str : d8.o.C0(ujVar.f2245c, 6)) {
                j1.p1 a10 = j1.n1.a(j1.j.g(10), y2.c.Y, rVar, 6);
                int hashCode = Long.hashCode(rVar.T);
                k2.o1 m10 = rVar.m();
                y2.r c10 = y2.a.c(rVar, y2.o.f9663a);
                x3.h.O.getClass();
                x3.f fVar = x3.g.f9317b;
                rVar.f0();
                if (rVar.S) {
                    rVar.l(fVar);
                } else {
                    rVar.p0();
                }
                k2.s.D(a10, rVar, x3.g.f9320f);
                k2.s.D(m10, rVar, x3.g.e);
                k2.s.u(rVar, Integer.valueOf(hashCode), x3.g.f9321g);
                k2.s.z(rVar, x3.g.f9322h);
                k2.s.D(c10, rVar, x3.g.f9319d);
                w5.i("•", null, null, 0, null, rVar, 6, 30);
                w5.i(str, null, null, 0, null, rVar, 0, 30);
                rVar.q(true);
            }
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new a9.v(ujVar, i10, 17);
        }
    }

    public static final void i(final float f10, final boolean z3, k2.r rVar, final int i10) {
        int i11;
        int i12;
        boolean z10;
        float f11;
        boolean z11;
        k2.r rVar2 = rVar;
        rVar2.d0(-1506993097);
        if (rVar2.d(f10)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i13 = i11 | i10;
        if (rVar2.h(z3)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i14 = i13 | i12;
        if ((i14 & 19) != 18) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar2.T(i14 & 1, z10)) {
            long j7 = pn.b().f1928g;
            r1.d a10 = r1.e.a(22);
            long d10 = f3.y.d(4294176479L);
            if (z3) {
                f11 = 1.0f;
            } else {
                f11 = 0.25f;
            }
            k2.u2 b10 = b1.h.b(f11, b1.e.p(1600, 6, null), "seen", rVar2, 3120, 20);
            float f12 = 14;
            y2.o oVar = y2.o.f9663a;
            y2.r D = j1.d.D(oVar, 0.0f, 0.0f, 0.0f, f12, 7);
            if ((14 & i14) == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean f13 = z11 | rVar2.f(j7);
            Object Q = rVar2.Q();
            k2.f fVar = k2.m.f5607a;
            if (f13 || Q == fVar) {
                Q = new jo(f10, 0, j7);
                rVar2.m0(Q);
            }
            float f14 = 13;
            y2.r A = j1.d.A(d1.n.h(d1.n.f(c3.h.a(j1.u1.q(c3.h.c(D, (r8.c) Q), 136), a10), f3.y.d(4278979851L), f3.y.f3602b), 2, f3.y.d(4283059778L), a10), 11, f14);
            Object Q2 = rVar2.Q();
            if (Q2 == fVar) {
                Q2 = new cm(10);
                rVar2.m0(Q2);
            }
            y2.r b11 = f4.p.b(A, true, (r8.c) Q2);
            j1.x a11 = j1.w.a(j1.j.g(7), y2.c.f9651c0, rVar2, 54);
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, b11);
            x3.h.O.getClass();
            x3.f fVar2 = x3.g.f9317b;
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar2);
            } else {
                rVar2.p0();
            }
            x3.e eVar = x3.g.f9320f;
            k2.s.D(a11, rVar2, eVar);
            x3.e eVar2 = x3.g.e;
            k2.s.D(m10, rVar2, eVar2);
            Integer valueOf = Integer.valueOf(hashCode);
            x3.e eVar3 = x3.g.f9321g;
            k2.s.u(rVar2, valueOf, eVar3);
            x3.d dVar = x3.g.f9322h;
            k2.s.z(rVar2, dVar);
            x3.e eVar4 = x3.g.f9319d;
            k2.s.D(c10, rVar2, eVar4);
            e9.e(pn.b().f1928g, f3.y.d(4278979851L), j1.u1.q(oVar, 34), rVar2, 432);
            rVar2 = rVar2;
            j1.x a12 = j1.w.a(j1.j.g(4), y2.c.f9650b0, rVar2, 6);
            int hashCode2 = Long.hashCode(rVar2.T);
            k2.o1 m11 = rVar2.m();
            y2.r c11 = y2.a.c(rVar2, oVar);
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar2);
            } else {
                rVar2.p0();
            }
            k2.s.D(a12, rVar2, eVar);
            k2.s.D(m11, rVar2, eVar2);
            a1.a.q(hashCode2, rVar2, eVar3, rVar2, dVar);
            k2.s.D(c11, rVar2, eVar4);
            rVar2.c0(-10172805);
            for (c8.j jVar : z.c.K(new c8.j("books.vertical.fill", e9.F1("Books", new Object[0], null, null, 28)), new c8.j("map.fill", e9.F1("Maps", new Object[0], null, null, 28)), new c8.j("text.bubble.fill", e9.F1("Answers", new Object[0], null, null, 28)), new c8.j("bubble.left.and.bubble.right.fill", e9.F1("Messages", new Object[0], null, null, 28)))) {
                String str = (String) jVar.P;
                String str2 = (String) jVar.Q;
                j1.p1 a13 = j1.n1.a(j1.j.g(6), y2.c.Z, rVar2, 54);
                int hashCode3 = Long.hashCode(rVar2.T);
                k2.o1 m12 = rVar2.m();
                y2.r c12 = y2.a.c(rVar2, oVar);
                x3.h.O.getClass();
                x3.f fVar3 = x3.g.f9317b;
                rVar2.f0();
                if (rVar2.S) {
                    rVar2.l(fVar3);
                } else {
                    rVar2.p0();
                }
                k2.s.D(a13, rVar2, x3.g.f9320f);
                k2.s.D(m12, rVar2, x3.g.e);
                k2.s.u(rVar2, Integer.valueOf(hashCode3), x3.g.f9321g);
                k2.s.z(rVar2, x3.g.f9322h);
                k2.s.D(c12, rVar2, x3.g.f9319d);
                long j9 = d10;
                w5.J(str, j9, f12, null, null, rVar2, 432, 24);
                if (1.0f <= 0.0d) {
                    k1.a.a("invalid weight; must be greater than zero");
                }
                q(str2, j9, new j1.b1(1.0f, true), rVar, 48);
                d10 = j9;
                rVar2 = rVar;
                w5.J("checkmark", f3.s.b(((Number) b10.getValue()).floatValue(), f3.y.d(4288465798L)), f14, null, null, rVar2, 390, 24);
                rVar2.q(true);
            }
            a1.a.y(rVar2, false, true, true);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new r8.e(f10, i10, z3) { // from class: com.oxprobabillity.hardtack.ko
                public final /* synthetic */ float P;
                public final /* synthetic */ boolean Q;

                {
                    this.Q = z3;
                }

                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int G = k2.s.G(1);
                    nn.i(this.P, this.Q, (k2.r) obj, G);
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static final void j(int i10, k2.r rVar) {
        boolean z3;
        k2.t1 u10;
        xk xkVar;
        Object obj;
        rVar.d0(1371212002);
        int i11 = 0;
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            Object Q = rVar.Q();
            Object obj2 = k2.m.f5607a;
            if (Q == obj2) {
                ji.Companion.getClass();
                Q = (ji) ji.f1836d.getValue();
                rVar.m0(Q);
            }
            ji jiVar = (ji) Q;
            ArrayList a10 = jiVar.a();
            int size = a10.size();
            while (true) {
                if (i11 < size) {
                    obj = a10.get(i11);
                    i11++;
                    String str = ((fi) obj).f1648a;
                    uk.f2252a.getClass();
                    String str2 = (String) uk.f2272v.u(uk.f2253b[19]);
                    if (str2.length() == 0) {
                        List list = jb.f1817a;
                        if (!jb.f().f1657a.equals("en")) {
                            str2 = "en";
                        } else {
                            str2 = "es";
                        }
                    }
                    if (s8.j.b(str, str2)) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            fi fiVar = (fi) obj;
            if (fiVar == null && (fiVar = (fi) d8.o.j0(jiVar.a())) == null) {
                u10 = rVar.u();
                if (u10 != null) {
                    xkVar = new xk(i10, 7);
                    u10.f5679d = xkVar;
                }
                return;
            }
            fi fiVar2 = fiVar;
            Object obj3 = nm.f1961a;
            boolean i12 = rVar.i(obj3);
            Object Q2 = rVar.Q();
            if (i12 || Q2 == obj2) {
                Object c1Var = new a8.c1(0, obj3, nm.class, "stop", "stop()V", 0, 0, 9);
                rVar.m0(c1Var);
                Q2 = c1Var;
            }
            r8.a aVar = (r8.a) ((s8.h) Q2);
            Object Q3 = rVar.Q();
            if (Q3 == obj2) {
                Q3 = new cn(4);
                rVar.m0(Q3);
            }
            w5.v(null, aVar, (r8.a) Q3, rVar, 384, 1);
            boolean h6 = rVar.h(nm.c()) | rVar.g(fiVar2);
            Object Q4 = rVar.Q();
            if (h6 || Q4 == obj2) {
                Q4 = Boolean.valueOf(nm.a(fiVar2.f1651d));
                rVar.m0(Q4);
            }
            w5.O(sn.f2190j0, 22, null, s2.i.c(605923785, new vi(jiVar, fiVar2, ((Boolean) Q4).booleanValue()), rVar), rVar, 3126, 4);
        } else {
            rVar.W();
        }
        u10 = rVar.u();
        if (u10 != null) {
            xkVar = new xk(i10, 9);
            u10.f5679d = xkVar;
        }
    }

    public static final void k(int i10, k2.r rVar) {
        boolean z3;
        rVar.d0(621865851);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            Object Q = rVar.Q();
            k2.f fVar = k2.m.f5607a;
            if (Q == fVar) {
                Q = k2.s.x(new e3.b((Float.floatToRawIntBits(0.82f) << 32) | (Float.floatToRawIntBits(0.34f) & 4294967295L)));
                rVar.m0(Q);
            }
            final k2.z0 z0Var = (k2.z0) Q;
            Object Q2 = rVar.Q();
            if (Q2 == fVar) {
                Q2 = b1.e.a(0.0f);
                rVar.m0(Q2);
            }
            final b1.d dVar = (b1.d) Q2;
            Object Q3 = rVar.Q();
            if (Q3 == fVar) {
                Q3 = k2.s.x(Boolean.FALSE);
                rVar.m0(Q3);
            }
            final k2.z0 z0Var2 = (k2.z0) Q3;
            Object Q4 = rVar.Q();
            if (Q4 == fVar) {
                Q4 = k2.s.x(Boolean.FALSE);
                rVar.m0(Q4);
            }
            final k2.z0 z0Var3 = (k2.z0) Q4;
            Object Q5 = rVar.Q();
            if (Q5 == fVar) {
                Q5 = k2.s.x(Boolean.FALSE);
                rVar.m0(Q5);
            }
            final k2.z0 z0Var4 = (k2.z0) Q5;
            Object Q6 = rVar.Q();
            if (Q6 == fVar) {
                Q6 = k2.s.n(rVar);
                rVar.m0(Q6);
            }
            final d9.x xVar = (d9.x) Q6;
            final List m10 = m(z0Var);
            final List n9 = n(z0Var);
            final int size = n9.size() - 2;
            o(s2.i.c(-115837316, new r8.f() { // from class: com.oxprobabillity.hardtack.po
                @Override // r8.f
                public final Object c(Object obj, Object obj2, Object obj3) {
                    boolean z10;
                    k2.f fVar2;
                    int i11;
                    String F1;
                    int i12;
                    final j1.y yVar = (j1.y) obj;
                    k2.r rVar2 = (k2.r) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    s8.j.f("$this$SceneCard", yVar);
                    if ((intValue & 6) == 0) {
                        if (rVar2.g(yVar)) {
                            i12 = 4;
                        } else {
                            i12 = 2;
                        }
                        intValue |= i12;
                    }
                    if ((intValue & 19) != 18) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (rVar2.T(intValue & 1, z10)) {
                        k2.s1 a10 = y3.e1.f9705n.a(u4.m.P);
                        final List list = n9;
                        final List list2 = m10;
                        final d9.x xVar2 = xVar;
                        final b1.d dVar2 = dVar;
                        final k2.z0 z0Var5 = z0Var;
                        final k2.z0 z0Var6 = z0Var2;
                        final k2.z0 z0Var7 = z0Var3;
                        final k2.z0 z0Var8 = z0Var4;
                        k2.s.a(a10, s2.i.c(1073904060, new r8.e() { // from class: com.oxprobabillity.hardtack.io
                            @Override // r8.e
                            public final Object e(Object obj4, Object obj5) {
                                boolean z11;
                                y2.r a11;
                                k2.r rVar3 = (k2.r) obj4;
                                int intValue2 = ((Integer) obj5).intValue();
                                if ((intValue2 & 3) != 2) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (rVar3.T(intValue2 & 1, z11)) {
                                    a11 = j1.y.this.a(true);
                                    y2.r e = a11.e(j1.u1.f5062a);
                                    final List list3 = list;
                                    final List list4 = list2;
                                    final d9.x xVar3 = xVar2;
                                    final b1.d dVar3 = dVar2;
                                    final k2.z0 z0Var9 = z0Var5;
                                    final k2.z0 z0Var10 = z0Var6;
                                    final k2.z0 z0Var11 = z0Var7;
                                    final k2.z0 z0Var12 = z0Var8;
                                    j1.d.a(e, null, s2.i.c(-273715290, new r8.f() { // from class: com.oxprobabillity.hardtack.lo
                                        /* JADX WARN: Multi-variable type inference failed */
                                        /* JADX WARN: Type inference failed for: r3v28 */
                                        /* JADX WARN: Type inference failed for: r3v43 */
                                        @Override // r8.f
                                        public final Object c(Object obj6, Object obj7, Object obj8) {
                                            boolean z12;
                                            List list5;
                                            List list6;
                                            f3.k0 k0Var;
                                            y2.o oVar;
                                            b1.d dVar4;
                                            k2.z0 z0Var13;
                                            float f10;
                                            float f11;
                                            k2.z0 z0Var14;
                                            y2.r g0Var;
                                            long j7;
                                            String str;
                                            long j9;
                                            float f12;
                                            Number number;
                                            int i13;
                                            boolean z13;
                                            String F12;
                                            float f13;
                                            int i14;
                                            lo loVar = this;
                                            j1.v vVar = (j1.v) obj6;
                                            k2.r rVar4 = (k2.r) obj7;
                                            int intValue3 = ((Integer) obj8).intValue();
                                            y2.j jVar = y2.c.T;
                                            s8.j.f("$this$BoxWithConstraints", vVar);
                                            int i15 = 4;
                                            if ((intValue3 & 6) == 0) {
                                                if (rVar4.g(vVar)) {
                                                    i14 = 4;
                                                } else {
                                                    i14 = 2;
                                                }
                                                intValue3 |= i14;
                                            }
                                            boolean z14 = false;
                                            if ((intValue3 & 19) != 18) {
                                                z12 = true;
                                            } else {
                                                z12 = false;
                                            }
                                            if (rVar4.T(intValue3 & 1, z12)) {
                                                float b10 = vVar.b();
                                                float a12 = vVar.a();
                                                long j10 = pn.b().f1928g;
                                                long j11 = pn.b().f1926d;
                                                j1.d0 d0Var = j1.u1.f5064c;
                                                List list7 = list3;
                                                boolean i16 = rVar4.i(list7);
                                                List list8 = list4;
                                                boolean i17 = i16 | rVar4.i(list8) | rVar4.f(j10) | rVar4.f(j11);
                                                Object Q7 = rVar4.Q();
                                                k2.f fVar3 = k2.m.f5607a;
                                                if (!i17 && Q7 != fVar3) {
                                                    list6 = list8;
                                                    list5 = list7;
                                                } else {
                                                    Q7 = new oo(list7, list8, j10, j11);
                                                    list5 = list7;
                                                    list6 = list8;
                                                    rVar4.m0(Q7);
                                                }
                                                d1.n.a(d0Var, (r8.c) Q7, rVar4, 6);
                                                rVar4.c0(-1047367358);
                                                int i18 = 0;
                                                while (true) {
                                                    k0Var = f3.y.f3602b;
                                                    oVar = y2.o.f9663a;
                                                    dVar4 = dVar3;
                                                    z0Var13 = z0Var10;
                                                    if (i18 >= i15) {
                                                        break;
                                                    }
                                                    k2.z0 z0Var15 = z0Var11;
                                                    if (i18 != 3) {
                                                        rVar4.c0(-1047366962);
                                                        rVar4.q(z14);
                                                        f10 = a12;
                                                        f11 = b10;
                                                        z0Var14 = z0Var15;
                                                        g0Var = oVar;
                                                    } else {
                                                        rVar4.c0(-1047365968);
                                                        u4.f fVar4 = new u4.f(b10);
                                                        u4.f fVar5 = new u4.f(a12);
                                                        boolean d10 = rVar4.d(b10) | rVar4.d(a12);
                                                        d9.x xVar4 = xVar3;
                                                        boolean i19 = d10 | rVar4.i(xVar4) | rVar4.i(dVar4);
                                                        f10 = a12;
                                                        Object Q8 = rVar4.Q();
                                                        if (!i19 && Q8 != fVar3) {
                                                            f11 = b10;
                                                            z0Var14 = z0Var15;
                                                        } else {
                                                            f11 = b10;
                                                            z0Var14 = z0Var15;
                                                            Q8 = new so(f11, f10, z0Var9, z0Var13, z0Var14, z0Var12, xVar4, dVar4);
                                                            rVar4.m0(Q8);
                                                        }
                                                        r3.l lVar = r3.h0.f7895a;
                                                        g0Var = new r3.g0(fVar4, fVar5, (PointerInputEventHandler) Q8, 4);
                                                        rVar4.q(false);
                                                    }
                                                    y2.r e10 = j1.u1.n(j1.d.x(oVar, (Float.intBitsToFloat((int) (((e3.b) list6.get(i18)).f3041a >> 32)) * f11) - 45, (Float.intBitsToFloat((int) (((e3.b) list6.get(i18)).f3041a & 4294967295L)) * f10) - 39), 90, 78).e(g0Var);
                                                    Object Q9 = rVar4.Q();
                                                    if (Q9 == fVar3) {
                                                        Q9 = new cm(13);
                                                        rVar4.m0(Q9);
                                                    }
                                                    y2.r V = w5.V(f4.p.b(e10, true, (r8.c) Q9), "tour-person-" + i18);
                                                    j1.x a13 = j1.w.a(j1.j.g((float) 1), y2.c.f9651c0, rVar4, 54);
                                                    int hashCode = Long.hashCode(rVar4.T);
                                                    k2.o1 m11 = rVar4.m();
                                                    y2.r c10 = y2.a.c(rVar4, V);
                                                    x3.h.O.getClass();
                                                    x3.f fVar6 = x3.g.f9317b;
                                                    rVar4.f0();
                                                    if (rVar4.S) {
                                                        rVar4.l(fVar6);
                                                    } else {
                                                        rVar4.p0();
                                                    }
                                                    x3.e eVar = x3.g.f9320f;
                                                    k2.s.D(a13, rVar4, eVar);
                                                    x3.e eVar2 = x3.g.e;
                                                    k2.s.D(m11, rVar4, eVar2);
                                                    Integer valueOf = Integer.valueOf(hashCode);
                                                    x3.e eVar3 = x3.g.f9321g;
                                                    k2.s.u(rVar4, valueOf, eVar3);
                                                    x3.d dVar5 = x3.g.f9322h;
                                                    k2.s.z(rVar4, dVar5);
                                                    x3.e eVar4 = x3.g.f9319d;
                                                    k2.s.D(c10, rVar4, eVar4);
                                                    v3.n0 d11 = j1.q.d(y2.c.P, false);
                                                    k2.f fVar7 = fVar3;
                                                    int hashCode2 = Long.hashCode(rVar4.T);
                                                    k2.o1 m12 = rVar4.m();
                                                    y2.r c11 = y2.a.c(rVar4, oVar);
                                                    rVar4.f0();
                                                    List list9 = list6;
                                                    if (rVar4.S) {
                                                        rVar4.l(fVar6);
                                                    } else {
                                                        rVar4.p0();
                                                    }
                                                    k2.s.D(d11, rVar4, eVar);
                                                    k2.s.D(m12, rVar4, eVar2);
                                                    a1.a.q(hashCode2, rVar4, eVar3, rVar4, dVar5);
                                                    k2.s.D(c11, rVar4, eVar4);
                                                    y2.r m13 = j1.u1.m(oVar, 50);
                                                    r1.d dVar6 = r1.e.f7867a;
                                                    y2.r a14 = c3.h.a(m13, dVar6);
                                                    if (i18 != 0) {
                                                        if (i18 != 3) {
                                                            j7 = pn.b().f1925c;
                                                        } else {
                                                            j7 = pn.b().f1928g;
                                                        }
                                                    } else {
                                                        j7 = pn.b().f1936o;
                                                    }
                                                    y2.r f14 = d1.n.f(a14, j7, k0Var);
                                                    v3.n0 d12 = j1.q.d(jVar, false);
                                                    List list10 = list5;
                                                    int i20 = i18;
                                                    int hashCode3 = Long.hashCode(rVar4.T);
                                                    k2.o1 m14 = rVar4.m();
                                                    y2.r c12 = y2.a.c(rVar4, f14);
                                                    rVar4.f0();
                                                    if (rVar4.S) {
                                                        rVar4.l(fVar6);
                                                    } else {
                                                        rVar4.p0();
                                                    }
                                                    k2.s.D(d12, rVar4, eVar);
                                                    k2.s.D(m14, rVar4, eVar2);
                                                    a1.a.q(hashCode3, rVar4, eVar3, rVar4, dVar5);
                                                    k2.s.D(c12, rVar4, eVar4);
                                                    if (i20 == 3) {
                                                        str = "hand.draw.fill";
                                                    } else {
                                                        str = "iphone";
                                                    }
                                                    if (i20 != 0 && i20 != 3) {
                                                        j9 = pn.b().e;
                                                    } else {
                                                        j9 = pn.b().f1929h;
                                                    }
                                                    w5.J(str, j9, 24, null, null, rVar4, 384, 24);
                                                    rVar4.q(true);
                                                    if (i20 == 3) {
                                                        rVar4.c0(-248615442);
                                                        if (((Boolean) z0Var14.getValue()).booleanValue()) {
                                                            f13 = 1.0f;
                                                        } else {
                                                            f13 = 0.0f;
                                                        }
                                                        k2.u2 b11 = b1.h.b(f13, b1.e.o(0.5f, 0.0f, null, 6), "said", rVar4, 3120, 20);
                                                        y2.r x10 = j1.d.x(j1.u.f5059b.e(oVar, y2.c.R), 6, -6);
                                                        float floatValue = ((Number) b11.getValue()).floatValue();
                                                        float f15 = 22;
                                                        y2.r f16 = d1.n.f(c3.h.a(j1.u1.m(c3.h.h(x10, floatValue, floatValue), f15), dVar6), f3.s.f3583c, k0Var);
                                                        v3.n0 d13 = j1.q.d(jVar, false);
                                                        int hashCode4 = Long.hashCode(rVar4.T);
                                                        k2.o1 m15 = rVar4.m();
                                                        y2.r c13 = y2.a.c(rVar4, f16);
                                                        rVar4.f0();
                                                        if (rVar4.S) {
                                                            rVar4.l(fVar6);
                                                        } else {
                                                            rVar4.p0();
                                                        }
                                                        k2.s.D(d13, rVar4, eVar);
                                                        k2.s.D(m15, rVar4, eVar2);
                                                        a1.a.q(hashCode4, rVar4, eVar3, rVar4, dVar5);
                                                        k2.s.D(c13, rVar4, eVar4);
                                                        number = null;
                                                        f12 = 0.0f;
                                                        w5.J("checkmark.circle.fill", pn.b().f1933l, f15, null, null, rVar4, 390, 24);
                                                        z13 = true;
                                                        rVar4.q(true);
                                                        i13 = 0;
                                                    } else {
                                                        f12 = 0.0f;
                                                        number = null;
                                                        i13 = 0;
                                                        z13 = true;
                                                        rVar4.c0(-248327142);
                                                    }
                                                    rVar4.q(i13);
                                                    rVar4.q(z13);
                                                    if (i20 != 0) {
                                                        if (i20 != z13) {
                                                            if (i20 != 2) {
                                                                F12 = e9.F1("Maya", new Object[i13], "a name", number, 24);
                                                            } else {
                                                                F12 = e9.F1("Leo", new Object[i13], "a name", number, 24);
                                                            }
                                                        } else {
                                                            F12 = e9.F1("Ben", new Object[i13], "a name", number, 24);
                                                        }
                                                    } else {
                                                        F12 = e9.F1("You", new Object[i13], "chat", number, 24);
                                                    }
                                                    m4.z zVar = q8.f2058a;
                                                    k2.r rVar5 = rVar4;
                                                    w5.Q(F12, i4.p0.a(q8.e(), 0L, 0L, q8.f2059b, null, 0L, null, 0, 0, 0L, null, 16777211), 0L, j1.d.B(d1.n.f(c3.h.a(oVar, dVar6), pn.b().f1924b, k0Var), 5, f12, 2), 1, null, false, 0.0f, rVar5, 24576, 228);
                                                    rVar4 = rVar5;
                                                    rVar4.q(z13);
                                                    i18 = i20 + 1;
                                                    z14 = i13;
                                                    list5 = list10;
                                                    b10 = f11;
                                                    a12 = f10;
                                                    fVar3 = fVar7;
                                                    list6 = list9;
                                                    i15 = 4;
                                                    loVar = this;
                                                }
                                                float f17 = a12;
                                                float f18 = b10;
                                                List list11 = list6;
                                                List list12 = list5;
                                                boolean z15 = z14;
                                                rVar4.q(z15);
                                                if (((Boolean) z0Var13.getValue()).booleanValue() && list12.size() > 1) {
                                                    rVar4.c0(1892904984);
                                                    float floatValue2 = ((Number) dVar4.d()).floatValue() * (list12.size() - 1);
                                                    int l10 = f2.e.l((int) floatValue2, z15 ? 1 : 0, list12.size() - 2);
                                                    long f19 = e3.b.f(((e3.b) list11.get(((Number) list12.get(l10)).intValue())).f3041a, e3.b.g(floatValue2 - l10, e3.b.e(((e3.b) list11.get(((Number) list12.get(l10 + 1)).intValue())).f3041a, ((e3.b) list11.get(((Number) list12.get(l10)).intValue())).f3041a)));
                                                    float f20 = 17;
                                                    y2.r f21 = d1.n.f(c3.h.a(j1.u1.m(j1.d.x(oVar, (Float.intBitsToFloat((int) (f19 >> 32)) * f18) - f20, (Float.intBitsToFloat((int) (f19 & 4294967295L)) * f17) - f20), 34), r1.e.f7867a), pn.b().f1928g, k0Var);
                                                    v3.n0 d14 = j1.q.d(jVar, z15);
                                                    int hashCode5 = Long.hashCode(rVar4.T);
                                                    k2.o1 m16 = rVar4.m();
                                                    y2.r c14 = y2.a.c(rVar4, f21);
                                                    x3.h.O.getClass();
                                                    x3.f fVar8 = x3.g.f9317b;
                                                    rVar4.f0();
                                                    if (rVar4.S) {
                                                        rVar4.l(fVar8);
                                                    } else {
                                                        rVar4.p0();
                                                    }
                                                    k2.s.D(d14, rVar4, x3.g.f9320f);
                                                    k2.s.D(m16, rVar4, x3.g.e);
                                                    k2.s.u(rVar4, Integer.valueOf(hashCode5), x3.g.f9321g);
                                                    k2.s.z(rVar4, x3.g.f9322h);
                                                    k2.s.D(c14, rVar4, x3.g.f9319d);
                                                    w5.J("envelope.fill", pn.b().f1929h, 19, null, null, rVar4, 390, 24);
                                                    rVar4.q(true);
                                                    rVar4.q(z15);
                                                } else {
                                                    rVar4.c0(1893216348);
                                                    rVar4.q(z15);
                                                }
                                            } else {
                                                rVar4.W();
                                            }
                                            return c8.a0.f1343a;
                                        }
                                    }, rVar3), rVar3, 3072, 6);
                                } else {
                                    rVar3.W();
                                }
                                return c8.a0.f1343a;
                            }
                        }, rVar2), rVar2, 56);
                        y2.r z11 = j1.d.z(d1.n.f(j1.u1.f5062a, pn.b().f1925c, f3.y.f3602b), 16);
                        j1.x a11 = j1.w.a(j1.j.g(10), y2.c.f9650b0, rVar2, 6);
                        int hashCode = Long.hashCode(rVar2.T);
                        k2.o1 m11 = rVar2.m();
                        y2.r c10 = y2.a.c(rVar2, z11);
                        x3.h.O.getClass();
                        x3.f fVar3 = x3.g.f9317b;
                        rVar2.f0();
                        if (rVar2.S) {
                            rVar2.l(fVar3);
                        } else {
                            rVar2.p0();
                        }
                        x3.e eVar = x3.g.f9320f;
                        k2.s.D(a11, rVar2, eVar);
                        x3.e eVar2 = x3.g.e;
                        k2.s.D(m11, rVar2, eVar2);
                        Integer valueOf = Integer.valueOf(hashCode);
                        x3.e eVar3 = x3.g.f9321g;
                        k2.s.u(rVar2, valueOf, eVar3);
                        x3.d dVar3 = x3.g.f9322h;
                        k2.s.z(rVar2, dVar3);
                        x3.e eVar4 = x3.g.f9319d;
                        k2.s.D(c10, rVar2, eVar4);
                        v3.n0 d10 = j1.q.d(y2.c.P, false);
                        int hashCode2 = Long.hashCode(rVar2.T);
                        k2.o1 m12 = rVar2.m();
                        y2.o oVar = y2.o.f9663a;
                        y2.r c11 = y2.a.c(rVar2, oVar);
                        rVar2.f0();
                        if (rVar2.S) {
                            rVar2.l(fVar3);
                        } else {
                            rVar2.p0();
                        }
                        k2.s.D(d10, rVar2, eVar);
                        k2.s.D(m12, rVar2, eVar2);
                        a1.a.q(hashCode2, rVar2, eVar3, rVar2, dVar3);
                        k2.s.D(c11, rVar2, eVar4);
                        String F12 = e9.F1("Waiting on your phone. Drag Maya closer.", new Object[0], null, null, 28);
                        String F13 = e9.F1("Maya is out of reach. The message waits and goes on when somebody walks by.", new Object[0], null, null, 28);
                        String F14 = e9.F1("Straight to Maya", new Object[0], null, null, 28);
                        int i13 = size;
                        List K = z.c.K(F12, F13, F14, e9.F1("{0} phones in between pass it on. Only Maya can read it.", new Object[]{Integer.valueOf(Math.max(1, i13))}, null, null, 28));
                        rVar2.c0(-1664678359);
                        Iterator it = K.iterator();
                        while (true) {
                            boolean hasNext = it.hasNext();
                            fVar2 = k2.m.f5607a;
                            if (!hasNext) {
                                break;
                            }
                            String str = (String) it.next();
                            y2.r T = w5.T(oVar, 0.0f);
                            Object Q7 = rVar2.Q();
                            if (Q7 == fVar2) {
                                Q7 = new cm(8);
                                rVar2.m0(Q7);
                            }
                            y2.r a12 = f4.p.a(T, (r8.c) Q7);
                            m4.z zVar = q8.f2058a;
                            k2.r rVar3 = rVar2;
                            w5.i(str, a12, q8.g(), 0, null, rVar3, 0, 24);
                            dVar2 = dVar2;
                            rVar2 = rVar3;
                        }
                        b1.d dVar4 = dVar2;
                        k2.r rVar4 = rVar2;
                        rVar4.q(false);
                        if (list.isEmpty()) {
                            if (((Boolean) z0Var8.getValue()).booleanValue()) {
                                i11 = 0;
                            } else {
                                i11 = 1;
                            }
                        } else if (i13 < 1) {
                            i11 = 2;
                        } else {
                            i11 = 3;
                        }
                        String str2 = (String) K.get(i11);
                        y2.r V = w5.V(oVar, "tour-relay-status");
                        m4.z zVar2 = q8.f2058a;
                        w5.i(str2, V, q8.g(), 0, null, rVar4, 0, 24);
                        rVar4.q(true);
                        if (((Boolean) z0Var7.getValue()).booleanValue()) {
                            F1 = e9.F1("Send again", new Object[0], null, null, 28);
                        } else {
                            F1 = e9.F1("Send “I'm safe” to Maya", new Object[0], null, null, 28);
                        }
                        String str3 = F1;
                        boolean z12 = !((Boolean) z0Var6.getValue()).booleanValue();
                        y2.r V2 = w5.V(oVar, "tour-send");
                        boolean i14 = rVar4.i(xVar2) | rVar4.i(dVar4);
                        Object Q8 = rVar4.Q();
                        if (i14 || Q8 == fVar2) {
                            Q8 = new to(xVar2, z0Var7, z0Var5, z0Var8, z0Var6, dVar4);
                            rVar4.m0(Q8);
                        }
                        w5.d(str3, "paperplane.fill", 0L, 0L, true, z12, false, null, V2, (r8.a) ((s8.h) Q8), rVar4, 24624, 204);
                        rVar4.q(true);
                    } else {
                        rVar2.W();
                    }
                    return c8.a0.f1343a;
                }
            }, rVar), rVar, 6);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new xk(i10, 16);
        }
    }

    public static final long l(h3.e eVar, long j7) {
        float intBitsToFloat = Float.intBitsToFloat((int) (eVar.c() >> 32)) * Float.intBitsToFloat((int) (j7 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (eVar.c() & 4294967295L)) * Float.intBitsToFloat((int) (j7 & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
    }

    public static final List m(k2.z0 z0Var) {
        return z.c.K(new e3.b((Float.floatToRawIntBits(0.16f) << 32) | (Float.floatToRawIntBits(0.74f) & 4294967295L)), new e3.b((Float.floatToRawIntBits(0.4f) << 32) | (Float.floatToRawIntBits(0.46f) & 4294967295L)), new e3.b((Float.floatToRawIntBits(0.66f) << 32) | (Float.floatToRawIntBits(0.68f) & 4294967295L)), new e3.b(((e3.b) z0Var.getValue()).f3041a));
    }

    public static final List n(k2.z0 z0Var) {
        int intValue;
        List m10 = m(z0Var);
        HashMap F = d8.c0.F(new c8.j(0, -1));
        d8.k kVar = new d8.k(z.c.J(0));
        while (!kVar.isEmpty() && (intValue = ((Number) kVar.removeFirst()).intValue()) != 3) {
            for (int i10 = 0; i10 < 4; i10++) {
                if (!F.containsKey(Integer.valueOf(i10)) && e3.b.d(e3.b.e(((e3.b) m10.get(intValue)).f3041a, ((e3.b) m10.get(i10)).f3041a)) < 0.4f) {
                    F.put(Integer.valueOf(i10), Integer.valueOf(intValue));
                    kVar.addLast(Integer.valueOf(i10));
                }
            }
        }
        if (!F.containsKey(3)) {
            return d8.v.P;
        }
        return d8.o.x0(z8.j.M(z8.j.I(3, new a8.m(18, F))));
    }

    public static final void o(s2.d dVar, k2.r rVar, int i10) {
        boolean z3;
        rVar.d0(503512622);
        if ((i10 & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            r1.d a10 = r1.e.a(28);
            y2.r h6 = d1.n.h(d1.n.f(c3.h.a(j1.u1.f5064c, a10), pn.b().f1924b, f3.y.f3602b), 1, pn.b().f1926d, a10);
            j1.x a11 = j1.w.a(j1.j.f5013c, y2.c.f9650b0, rVar, 0);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.r c10 = y2.a.c(rVar, h6);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar);
            } else {
                rVar.p0();
            }
            k2.s.D(a11, rVar, x3.g.f9320f);
            k2.s.D(m10, rVar, x3.g.e);
            k2.s.u(rVar, Integer.valueOf(hashCode), x3.g.f9321g);
            k2.s.z(rVar, x3.g.f9322h);
            k2.s.D(c10, rVar, x3.g.f9319d);
            dVar.c(j1.y.f5088a, rVar, 54);
            rVar.q(true);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new u4(dVar, i10, 3);
        }
    }

    public static final void p(String str, String str2, String str3, r8.a aVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        String str4;
        String str5;
        boolean z10;
        boolean z11;
        boolean z12;
        int i12;
        int i13;
        int i14;
        int i15;
        k2.r rVar2 = rVar;
        s8.j.f("text", str);
        s8.j.f("note", str2);
        s8.j.f("speech", str3);
        s8.j.f("close", aVar);
        rVar2.d0(803526780);
        if ((i10 & 6) == 0) {
            if (rVar2.g(str)) {
                i15 = 4;
            } else {
                i15 = 2;
            }
            i11 = i15 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar2.g(str2)) {
                i14 = 32;
            } else {
                i14 = 16;
            }
            i11 |= i14;
        }
        if ((i10 & 384) == 0) {
            if (rVar2.g(str3)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i11 |= i13;
        }
        if ((i10 & 3072) == 0) {
            if (rVar2.i(aVar)) {
                i12 = 2048;
            } else {
                i12 = 1024;
            }
            i11 |= i12;
        }
        if ((i11 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i11 & 1, z3)) {
            w5.o(0, 1, rVar2, false);
            nm nmVar = nm.f1961a;
            boolean i16 = rVar2.i(nmVar);
            Object Q = rVar2.Q();
            k2.f fVar = k2.m.f5607a;
            if (i16 || Q == fVar) {
                Q = new a8.c1(0, nmVar, nm.class, "stop", "stop()V", 0, 0, 10);
                rVar2.m0(Q);
            }
            r8.a aVar2 = (r8.a) ((s8.h) Q);
            Object Q2 = rVar2.Q();
            if (Q2 == fVar) {
                Q2 = new cn(5);
                rVar2.m0(Q2);
            }
            w5.v(null, aVar2, (r8.a) Q2, rVar2, 384, 1);
            long j7 = pn.b().f1929h;
            y2.r F = j1.d.F(d1.n.f(j1.u1.f5064c, pn.b().f1928g, f3.y.f3602b));
            j1.x a10 = j1.w.a(j1.j.f5013c, y2.c.f9651c0, rVar2, 48);
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, F);
            x3.h.O.getClass();
            x3.f fVar2 = x3.g.f9317b;
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar2);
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
            j1.d0 d0Var = j1.u1.f5062a;
            y2.r z13 = j1.d.z(d0Var, 6);
            v3.n0 d10 = j1.q.d(y2.c.U, false);
            int i17 = i11;
            int hashCode2 = Long.hashCode(rVar2.T);
            k2.o1 m11 = rVar2.m();
            y2.r c11 = y2.a.c(rVar2, z13);
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar2);
            } else {
                rVar2.p0();
            }
            k2.s.D(d10, rVar2, eVar);
            k2.s.D(m11, rVar2, eVar2);
            a1.a.q(hashCode2, rVar2, eVar3, rVar2, dVar);
            k2.s.D(c11, rVar2, eVar4);
            w5.n("xmark", e9.F1("Close", new Object[0], null, null, 28), j7, 54, 0L, false, 28, null, aVar, rVar2, ((i17 << 15) & 234881024) | 1575942, 176);
            rVar2.q(true);
            if (1.0f <= 0.0d) {
                k1.a.a("invalid weight; must be greater than zero");
            }
            float f10 = 20;
            y2.r B = j1.d.B(new j1.b1(1.0f, true).e(d0Var), f10, 0.0f, 2);
            v3.n0 d11 = j1.q.d(y2.c.T, false);
            int hashCode3 = Long.hashCode(rVar2.T);
            k2.o1 m12 = rVar2.m();
            y2.r c12 = y2.a.c(rVar2, B);
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar2);
            } else {
                rVar2.p0();
            }
            k2.s.D(d11, rVar2, eVar);
            k2.s.D(m12, rVar2, eVar2);
            a1.a.q(hashCode3, rVar2, eVar3, rVar2, dVar);
            k2.s.D(c12, rVar2, eVar4);
            int i18 = i17 & 14;
            s1.m0.b(str, null, new i4.p0(j7, 0L, m4.z.X, null, 0L, null, 3, f2.c.L((float) 1.12d, 8589934592L), null, 16547834), 0, false, 0, 0, new s1.d(f2.c.C(20), f2.c.C(84), f2.c.C(2)), rVar2, i18, 506);
            rVar2.q(true);
            m4.z zVar = q8.f2058a;
            i4.p0 h6 = q8.h();
            long b10 = f3.s.b(0.7f, j7);
            y2.o oVar = y2.o.f9663a;
            str5 = str;
            w5.Q(str2, h6, b10, j1.d.A(oVar, f10, 12), 4, new t4.k(3), false, 0.0f, rVar, ((i17 >> 3) & 14) | 27648, 192);
            rVar2 = rVar;
            if (nm.a(str3)) {
                rVar2.c0(51582490);
                String F1 = e9.F1("Say it", new Object[0], null, null, 28);
                long j9 = pn.b().f1928g;
                y2.r z14 = j1.d.z(oVar, 24);
                if (i18 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if ((i17 & 896) == 256) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean z15 = z12 | z11;
                Object Q3 = rVar2.Q();
                if (!z15 && Q3 != fVar) {
                    str4 = str3;
                } else {
                    str4 = str3;
                    Q3 = new mj(str5, str4, 2);
                    rVar2.m0(Q3);
                }
                z10 = false;
                w5.d(F1, "speaker.wave.3.fill", j7, j9, false, false, false, null, z14, (r8.a) Q3, rVar2, 100663344, 240);
            } else {
                str4 = str3;
                z10 = false;
                rVar2.c0(1599187888);
            }
            rVar2.q(z10);
            rVar2.q(true);
        } else {
            str4 = str3;
            str5 = str;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new z3(str5, str2, str4, aVar, i10);
        }
    }

    public static final void q(String str, long j7, j1.b1 b1Var, k2.r rVar, int i10) {
        int i11;
        int i12;
        boolean z3;
        rVar.d0(-1686341080);
        if (rVar.g(str)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i13 = i10 | i11;
        if (rVar.g(b1Var)) {
            i12 = 256;
        } else {
            i12 = 128;
        }
        int i14 = i13 | i12;
        if ((i14 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i14 & 1, z3)) {
            float j9 = ((u4.c) rVar.k(y3.e1.f9699h)).j();
            m4.z zVar = q8.f2058a;
            i4.p0 d10 = q8.d();
            long j10 = q8.d().f4787a.f4726b;
            f2.c.g(j10);
            w5.Q(str, i4.p0.a(d10, 0L, f2.c.L(u4.o.c(j10) * (0.95f / j9), 1095216660480L & j10), q8.f2059b, null, 0L, null, 0, 0, q8.d().f4788b.f4803c, null, 16646137), j7, b1Var, 1, null, false, 0.0f, rVar, (i14 & 14) | 24960 | ((i14 << 3) & 7168), 224);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new un(str, j7, b1Var, i10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v4, types: [java.lang.String, java.lang.Number] */
    public static final void r(int i10, k2.r rVar) {
        boolean z3;
        k2.r rVar2 = rVar;
        rVar2.d0(-224541307);
        boolean z10 = false;
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i10 & 1, z3)) {
            Object obj = null;
            int i11 = 28;
            List K = z.c.K(new c8.p("phone.fill", e9.F1("Call for help first", new Object[0], null, null, 28), e9.F1("If you can reach an emergency number, call it before anything else. Hardtack never calls for help by itself, and nobody watches what you write in it.", new Object[0], null, null, 28)), new c8.p("cross.case.fill", e9.F1("This is not medical care", new Object[0], null, null, 28), e9.F1("Hardtack gives general information. It is not a medical device, it does not diagnose or treat, and it does not replace a doctor, a first-aid course or emergency services. The guides follow the sources named on each of them, but no doctor or authority has approved them, and your situation can be different.", new Object[0], null, null, 28)), new c8.p("sparkles", e9.F1("The AI can be wrong", new Object[0], null, null, 28), e9.F1("The AI is a program on your phone that puts sentences together. It can make things up, mix up numbers or leave out a warning, and still sound sure. It has not been tested or approved for medical or emergency use. Never let it decide about health or life. Open the source under the answer and check it there.", new Object[0], null, null, 28)), new c8.p("map.fill", e9.F1("Maps and tools can be wrong", new Object[0], null, null, 28), e9.F1("Maps can be old or have mistakes, and a route is no promise that a road or path is safe, open or allowed. The compass, your position, and the weather, water, radiation and other tools depend on your phone and on what you enter. When a lot depends on it, check in another way too.", new Object[0], null, null, 28)), new c8.p("antenna.radiowaves.left.and.right", e9.F1("Messages and signals may not arrive", new Object[0], null, null, 28), e9.F1("A message to a phone nearby can come late or never. The SOS light, the whistle and Morse code only help if somebody notices them.", new Object[0], null, null, 28)), new c8.p("battery.25percent", e9.F1("Your phone can fail", new Object[0], null, null, 28), e9.F1("The battery can run out, files can get damaged, and this is a test version that still has bugs. Keep a first-aid kit, a paper map and important numbers on paper as well.", new Object[0], null, null, 28)), new c8.p("books.vertical.fill", e9.F1("Books and files from others", new Object[0], null, null, 28), e9.F1("Books, maps and AI models come from their publishers, and nobody at Hardtack checks every page. Some advice is old, and some may be dangerous or forbidden where you live. The same goes for files you add yourself.", new Object[0], null, null, 28)), new c8.p("hand.raised.fill", e9.F1("You decide, at your own risk", new Object[0], null, null, 28), e9.F1("What you do with this information is your decision, and you use Hardtack at your own risk. It comes as it is, with no guarantee that it is correct, complete or always works. As far as the law allows, the maker of Hardtack is not liable for injury, death, loss or damage that comes from using it, from relying on it, or from it not working.", new Object[0], null, null, 28)));
            String F1 = e9.F1("Hardtack gives you information and tools for times without internet. Please read this once, while everything is calm.", new Object[0], null, null, 28);
            m4.z zVar = q8.f2058a;
            w5.i(F1, null, q8.c(), 0, null, rVar2, 0, 26);
            rVar2.c0(-1035744456);
            Iterator it = K.iterator();
            while (it.hasNext()) {
                c8.p pVar = (c8.p) it.next();
                String str = (String) pVar.P;
                String str2 = (String) pVar.Q;
                String str3 = (String) pVar.R;
                j1.x a10 = j1.w.a(j1.j.g(6), y2.c.f9650b0, rVar2, 6);
                int hashCode = Long.hashCode(rVar2.T);
                k2.o1 m10 = rVar2.m();
                y2.o oVar = y2.o.f9663a;
                y2.r c10 = y2.a.c(rVar2, oVar);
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
                j1.p1 a11 = j1.n1.a(j1.j.g(10), y2.c.Z, rVar2, 54);
                int hashCode2 = Long.hashCode(rVar2.T);
                k2.o1 m11 = rVar2.m();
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
                w5.J(str, pn.b().f1930i, 0.0f, null, null, rVar, 0, 28);
                i4.p0 j7 = q8.j(24, q8.f2059b);
                Object Q = rVar.Q();
                if (Q == k2.m.f5607a) {
                    Q = new cm(4);
                    rVar.m0(Q);
                }
                w5.Q(str2, j7, 0L, f4.p.b(oVar, false, (r8.c) Q), 0, null, false, 0.0f, rVar, 0, 244);
                rVar.q(true);
                w5.Q(str3, null, 0L, null, 0, null, false, 0.0f, rVar, 0, 254);
                rVar2 = rVar;
                rVar2.q(true);
                obj = null;
                i11 = 28;
                it = it;
                z10 = false;
            }
            ?? r13 = obj;
            int i12 = z10;
            rVar2.q(i12);
            String F12 = e9.F1("Where the law gives you rights that a text like this can't take away, you keep them.", new Object[i12], r13, r13, i11);
            m4.z zVar2 = q8.f2058a;
            w5.i(F12, null, q8.e(), 0, null, rVar2, 0, 26);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new xk(i10, 11);
        }
    }

    public static final void s(int i10, k2.r rVar) {
        boolean z3;
        rVar.d0(1017115389);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            w5.w(e9.F1("Risks and responsibility", new Object[0], null, null, 28), false, 24, null, null, null, null, x5.S, rVar, 12583296, 122);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new xk(i10, 10);
        }
    }

    public static final void t(long j7, r8.a aVar, r8.c cVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        s8.j.f("close", aVar);
        s8.j.f("pick", cVar);
        rVar.d0(-1657396327);
        if (rVar.f(j7)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i12 = i10 | i11;
        int i13 = 0;
        if ((i12 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i12 & 1, z3)) {
            Object Q = rVar.Q();
            Object obj = k2.m.f5607a;
            Object obj2 = Q;
            if (Q == obj) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(j7);
                rVar.m0(calendar);
                obj2 = calendar;
            }
            Calendar calendar2 = (Calendar) obj2;
            final int i14 = calendar2.get(11);
            final int i15 = calendar2.get(12);
            List list = jb.f1817a;
            final boolean b10 = jb.b();
            float f10 = h2.y7.f4466a;
            Object[] objArr = new Object[0];
            l0.a aVar2 = new l0.a(25, new h2.z4(3), new h2.z(16));
            boolean e = rVar.e(i14) | rVar.e(i15) | rVar.h(b10);
            Object Q2 = rVar.Q();
            if (e || Q2 == obj) {
                Q2 = new r8.a() { // from class: h2.h7
                    @Override // r8.a
                    public final Object a() {
                        return new b8(i14, i15, b10);
                    }
                };
                rVar.m0(Q2);
            }
            h2.b8 b8Var = (h2.b8) v2.m.e(objArr, aVar2, (r8.a) Q2, rVar, 0);
            h2.g5.a(aVar, s2.i.c(1284268513, new se(calendar2, b8Var, cVar, aVar), rVar), null, s2.i.c(-1283553821, new a1(5, aVar), rVar), null, s2.i.c(-840320026, new tn(b8Var, i13), rVar), null, pn.b().f1924b, 0L, 0L, 0L, 0.0f, null, rVar, 1575990, 16052);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new un(j7, aVar, cVar, i10);
        }
    }

    public static final void u(int i10, k2.r rVar) {
        boolean z3;
        rVar.d0(-1535398587);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            Object Q = rVar.Q();
            Object obj = k2.m.f5607a;
            if (Q == obj) {
                Q = k2.s.x(sn.Y);
                rVar.m0(Q);
            }
            k2.z0 z0Var = (k2.z0) Q;
            Object Q2 = rVar.Q();
            if (Q2 == obj) {
                Q2 = b1.e.a(0.0f);
                rVar.m0(Q2);
            }
            b1.d dVar = (b1.d) Q2;
            boolean i11 = rVar.i(dVar);
            Object Q3 = rVar.Q();
            if (i11 || Q3 == obj) {
                Q3 = new va(dVar, null, 2);
                rVar.m0(Q3);
            }
            k2.s.h(c8.a0.f1343a, rVar, (r8.e) Q3);
            o(s2.i.c(2021865542, new e(22, z0Var, dVar), rVar), rVar, 6);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new xk(i10, 18);
        }
    }

    public static final void v(int i10, k2.r rVar) {
        boolean z3;
        rVar.d0(491476605);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            w5.w(e9.F1("Tools", new Object[0], null, null, 28), false, 26, null, null, null, null, x5.T, rVar, 12583296, 122);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new xk(i10, 12);
        }
    }

    public static final void w(int i10, k2.r rVar) {
        boolean z3;
        String F1;
        k2.r rVar2 = rVar;
        rVar2.d0(-821148974);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i11 = 8;
        if (rVar2.T(i10 & 1, z3)) {
            final ag agVar = (ag) rVar2.k(w5.f2323a);
            final d3.l lVar = (d3.l) rVar2.k(y3.e1.f9700i);
            Object[] objArr = new Object[0];
            Object Q = rVar2.Q();
            Object obj = k2.m.f5607a;
            if (Q == obj) {
                Q = new cn(6);
                rVar2.m0(Q);
            }
            final k2.z0 z0Var = (k2.z0) v2.m.c(objArr, (r8.a) Q, rVar2, 48);
            Object[] objArr2 = new Object[0];
            Object Q2 = rVar2.Q();
            if (Q2 == obj) {
                Q2 = new cn(7);
                rVar2.m0(Q2);
            }
            final k2.z0 z0Var2 = (k2.z0) v2.m.c(objArr2, (r8.a) Q2, rVar2, 48);
            Object Q3 = rVar2.Q();
            if (Q3 == obj) {
                Q3 = k2.s.x(null);
                rVar2.m0(Q3);
            }
            final k2.z0 z0Var3 = (k2.z0) Q3;
            Object Q4 = rVar2.Q();
            if (Q4 == obj) {
                Q4 = k2.s.x(BuildConfig.FLAVOR);
                rVar2.m0(Q4);
            }
            final k2.z0 z0Var4 = (k2.z0) Q4;
            Object Q5 = rVar2.Q();
            if (Q5 == obj) {
                Q5 = k2.s.x(null);
                rVar2.m0(Q5);
            }
            final k2.z0 z0Var5 = (k2.z0) Q5;
            uk.f2252a.getClass();
            cc.a aVar = uk.f2273w;
            y8.d[] dVarArr = uk.f2253b;
            String str = (String) aVar.u(dVarArr[20]);
            if (str.length() == 0) {
                str = wo.b();
            }
            final String str2 = str;
            String str3 = (String) uk.f2274x.u(dVarArr[21]);
            if (str3.length() == 0) {
                if (!wo.b().equals("en")) {
                    str3 = "en";
                } else {
                    str3 = "es";
                }
            }
            String str4 = str3;
            Object Q6 = rVar2.Q();
            int i12 = 28;
            if (Q6 == obj) {
                Q6 = new lg(z0Var5, i12);
                rVar2.m0(Q6);
            }
            r8.a aVar2 = (r8.a) Q6;
            Object Q7 = rVar2.Q();
            if (Q7 == obj) {
                Q7 = new cn(i11);
                rVar2.m0(Q7);
            }
            w5.v(null, aVar2, (r8.a) Q7, rVar2, 432, 1);
            final String str5 = str4;
            w5.O(sn.f2191k0, 14, null, s2.i.c(955279627, new r8.f() { // from class: com.oxprobabillity.hardtack.mn
                /* JADX WARN: Removed duplicated region for block: B:73:0x02e7  */
                /* JADX WARN: Removed duplicated region for block: B:78:0x02f7  */
                @Override // r8.f
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object c(java.lang.Object r47, java.lang.Object r48, java.lang.Object r49) {
                    /*
                        Method dump skipped, instructions count: 1121
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.mn.c(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
                }
            }, rVar2), rVar2, 3126, 4);
            rVar2 = rVar2;
            if (((String) z0Var4.getValue()).length() > 0) {
                rVar2.c0(1149931835);
                if (s8.j.b((String) z0Var4.getValue(), "from")) {
                    F1 = e9.F1("From", new Object[0], null, null, 28);
                } else {
                    F1 = e9.F1("To", new Object[0], null, null, 28);
                }
                List<String> list = wo.f2350a;
                ArrayList arrayList = new ArrayList(d8.p.T(list, 10));
                for (String str6 : list) {
                    arrayList.add(new c8.j(str6, wo.c(str6)));
                }
                List list2 = jb.f1817a;
                Collator collator = Collator.getInstance(jb.f().f1658b);
                s8.j.e("getInstance(...)", collator);
                List A0 = d8.o.A0(arrayList, new x0(collator, 3));
                if (s8.j.b((String) z0Var4.getValue(), "from")) {
                    str5 = str2;
                }
                Object Q8 = rVar2.Q();
                if (Q8 == obj) {
                    Q8 = new lg(z0Var4, 29);
                    rVar2.m0(Q8);
                }
                r8.a aVar3 = (r8.a) Q8;
                boolean g5 = rVar2.g(z0Var2);
                Object Q9 = rVar2.Q();
                if (g5 || Q9 == obj) {
                    Q9 = new dc(z0Var2, z0Var4, 2);
                    rVar2.m0(Q9);
                }
                w5.h(F1, A0, str5, aVar3, (r8.c) Q9, rVar2, 3072);
                rVar2 = rVar2;
            } else {
                rVar2.c0(1288372432);
            }
            rVar2.q(false);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new xk(i10, 8);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x01bf, code lost:
    
        if (r1 != null) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void x(int r17, k2.r r18) {
        /*
            Method dump skipped, instructions count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.nn.x(int, k2.r):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x005c, code lost:
    
        if (java.lang.Math.abs(java.lang.System.currentTimeMillis() - ((java.lang.Number) com.oxprobabillity.hardtack.uk.J.u(r5[33])).longValue()) <= 86400000) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void y(int r11, k2.r r12) {
        /*
            r0 = 569049288(0x21eb00c8, float:1.5924426E-18)
            r12.d0(r0)
            if (r11 == 0) goto La
            r0 = 1
            goto Lb
        La:
            r0 = 0
        Lb:
            r1 = r11 & 1
            boolean r0 = r12.T(r1, r0)
            if (r0 == 0) goto L95
            com.oxprobabillity.hardtack.uj r0 = com.oxprobabillity.hardtack.zo.b()
            r1 = 0
            if (r0 == 0) goto L5f
            int r2 = r0.f2243a
            long r2 = (long) r2
            com.oxprobabillity.hardtack.uk r4 = com.oxprobabillity.hardtack.uk.f2252a
            r4.getClass()
            cc.a r4 = com.oxprobabillity.hardtack.uk.I
            y8.d[] r5 = com.oxprobabillity.hardtack.uk.f2253b
            r6 = 32
            r6 = r5[r6]
            java.lang.Object r4 = r4.u(r6)
            java.lang.Number r4 = (java.lang.Number) r4
            long r6 = r4.longValue()
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 != 0) goto L60
            boolean r2 = com.oxprobabillity.hardtack.zo.d()
            if (r2 == 0) goto L5f
            long r2 = java.lang.System.currentTimeMillis()
            cc.a r4 = com.oxprobabillity.hardtack.uk.J
            r6 = 33
            r5 = r5[r6]
            java.lang.Object r4 = r4.u(r5)
            java.lang.Number r4 = (java.lang.Number) r4
            long r4 = r4.longValue()
            long r2 = r2 - r4
            long r2 = java.lang.Math.abs(r2)
            r4 = 86400000(0x5265c00, double:4.2687272E-316)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L5f
            goto L60
        L5f:
            r0 = r1
        L60:
            if (r0 != 0) goto L72
            k2.t1 r12 = r12.u()
            if (r12 == 0) goto La7
            com.oxprobabillity.hardtack.xk r0 = new com.oxprobabillity.hardtack.xk
            r1 = 19
            r0.<init>(r11, r1)
        L6f:
            r12.f5679d = r0
            return
        L72:
            y2.o r1 = y2.o.f9663a
            java.lang.String r2 = "update-card"
            y2.r r3 = com.oxprobabillity.hardtack.w5.V(r1, r2)
            r1 = 12
            float r6 = (float) r1
            b2.k r1 = new b2.k
            r2 = 10
            r1.<init>(r2, r0)
            r0 = 1903320664(0x71725e58, float:1.2001508E30)
            s2.d r7 = s2.i.c(r0, r1, r12)
            r9 = 3456(0xd80, float:4.843E-42)
            r10 = 2
            r4 = 0
            r8 = r12
            com.oxprobabillity.hardtack.w5.e(r3, r4, r6, r7, r8, r9, r10)
            goto L99
        L95:
            r8 = r12
            r8.W()
        L99:
            k2.t1 r12 = r8.u()
            if (r12 == 0) goto La7
            com.oxprobabillity.hardtack.xk r0 = new com.oxprobabillity.hardtack.xk
            r1 = 20
            r0.<init>(r11, r1)
            goto L6f
        La7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.nn.y(int, k2.r):void");
    }

    public static final void z(int i10, k2.r rVar) {
        boolean z3;
        rVar.d0(-2054373415);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            Object Q = rVar.Q();
            List list = null;
            k2.f fVar = k2.m.f5607a;
            if (Q == fVar) {
                Q = k2.s.x(null);
                rVar.m0(Q);
            }
            k2.z0 z0Var = (k2.z0) Q;
            Object Q2 = rVar.Q();
            if (Q2 == fVar) {
                Q2 = b1.e.a(0.0f);
                rVar.m0(Q2);
            }
            b1.d dVar = (b1.d) Q2;
            Object Q3 = rVar.Q();
            if (Q3 == fVar) {
                Q3 = k2.s.n(rVar);
                rVar.m0(Q3);
            }
            d9.x xVar = (d9.x) Q3;
            boolean g5 = rVar.g((Integer) z0Var.getValue());
            Object Q4 = rVar.Q();
            if (g5 || Q4 == fVar) {
                Integer num = (Integer) z0Var.getValue();
                d8.v vVar = d8.v.P;
                if (num != null) {
                    int intValue = num.intValue();
                    ArrayList arrayList = vo.f2320b;
                    int size = arrayList.size();
                    double[] dArr = new double[size];
                    for (int i11 = 0; i11 < size; i11++) {
                        dArr[i11] = Double.POSITIVE_INFINITY;
                    }
                    int size2 = arrayList.size();
                    int[] iArr = new int[size2];
                    for (int i12 = 0; i12 < size2; i12++) {
                        iArr[i12] = -1;
                    }
                    HashSet hashSet = new HashSet(d8.c0.G(1));
                    hashSet.add(new Integer[]{43}[0]);
                    dArr[43] = 0.0d;
                    while (!hashSet.isEmpty()) {
                        Iterator it = hashSet.iterator();
                        if (it.hasNext()) {
                            Object next = it.next();
                            if (it.hasNext()) {
                                double d10 = dArr[((Number) next).intValue()];
                                while (true) {
                                    Object next2 = it.next();
                                    Iterator it2 = it;
                                    Object obj = next;
                                    double d11 = dArr[((Number) next2).intValue()];
                                    if (Double.compare(d10, d11) > 0) {
                                        d10 = d11;
                                        next = next2;
                                    } else {
                                        next = obj;
                                    }
                                    if (!it2.hasNext()) {
                                        break;
                                    } else {
                                        it = it2;
                                    }
                                }
                            }
                            int intValue2 = ((Number) next).intValue();
                            hashSet.remove(Integer.valueOf(intValue2));
                            if (intValue2 == intValue) {
                                break;
                            }
                            Iterator it3 = ((ArrayList) vo.f2321c.get(intValue2)).iterator();
                            s8.j.e("iterator(...)", it3);
                            while (it3.hasNext()) {
                                Object next3 = it3.next();
                                s8.j.e("next(...)", next3);
                                int intValue3 = ((Number) next3).intValue();
                                double a10 = vo.a(intValue2, intValue3) + dArr[intValue2];
                                if (a10 < dArr[intValue3]) {
                                    dArr[intValue3] = a10;
                                    iArr[intValue3] = intValue2;
                                    hashSet.add(Integer.valueOf(intValue3));
                                }
                            }
                        } else {
                            throw new NoSuchElementException();
                        }
                    }
                    if (Double.isInfinite(dArr[intValue])) {
                        list = vVar;
                    } else {
                        list = d8.o.x0(z8.j.M(z8.j.I(Integer.valueOf(intValue), new a8.m(20, iArr))));
                    }
                }
                if (list == null) {
                    Q4 = vVar;
                } else {
                    Q4 = list;
                }
                rVar.m0(Q4);
            }
            k2.s.a(y3.e1.f9705n.a(u4.m.P), s2.i.c(674927769, new se(xVar, dVar, z0Var, (List) Q4, 3), rVar), rVar, 56);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new xk(i10, 14);
        }
    }
}
