package i2;

import android.content.Context;
import android.content.res.Resources;
import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import android.icu.util.TimeZone;
import android.view.accessibility.AccessibilityManager;
import com.oxprobabillity.hardtack.j2;
import com.oxprobabillity.hardtack.q2;
import com.oxprobabillity.hardtack.y2;
import com.oxprobabillity.hardtack.z3;
import com.oxprobabillity.hardtack.zl;
import f1.n1;
import h2.c7;
import h2.j8;
import h2.k1;
import java.time.format.DateTimeFormatter;
import java.time.format.DecimalStyle;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import k2.o1;
import k2.s1;
import k2.t1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final i4.y f4589a = new i4.y(null, new i4.w());

    /* renamed from: b, reason: collision with root package name */
    public static final StackTraceElement[] f4590b = new StackTraceElement[0];

    /* renamed from: c, reason: collision with root package name */
    public static k3.e f4591c;

    /* renamed from: d, reason: collision with root package name */
    public static k3.e f4592d;
    public static k3.e e;

    /* renamed from: f, reason: collision with root package name */
    public static k3.e f4593f;

    /* renamed from: g, reason: collision with root package name */
    public static k3.e f4594g;

    public static final void a(y4.y yVar, s2.d dVar, j8 j8Var, s2.d dVar2, k2.r rVar, int i10) {
        y4.y yVar2;
        int i11;
        boolean z3;
        k2.z0 z0Var;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean i18;
        int i19;
        int i20;
        int i21;
        rVar.d0(-1221877520);
        if ((i10 & 6) == 0) {
            yVar2 = yVar;
            if (rVar.g(yVar2)) {
                i21 = 4;
            } else {
                i21 = 2;
            }
            i11 = i21 | i10;
        } else {
            yVar2 = yVar;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar.i(dVar)) {
                i20 = 32;
            } else {
                i20 = 16;
            }
            i11 |= i20;
        }
        if ((i10 & 384) == 0) {
            if ((i10 & 512) == 0) {
                i18 = rVar.g(j8Var);
            } else {
                i18 = rVar.i(j8Var);
            }
            if (i18) {
                i19 = 256;
            } else {
                i19 = 128;
            }
            i11 |= i19;
        }
        int i22 = i10 & 3072;
        y2.o oVar = y2.o.f9663a;
        if (i22 == 0) {
            if (rVar.g(oVar)) {
                i17 = 2048;
            } else {
                i17 = 1024;
            }
            i11 |= i17;
        }
        if ((i10 & 24576) == 0) {
            if (rVar.i(null)) {
                i16 = 16384;
            } else {
                i16 = 8192;
            }
            i11 |= i16;
        }
        boolean z10 = false;
        if ((i10 & 196608) == 0) {
            if (rVar.h(false)) {
                i15 = 131072;
            } else {
                i15 = 65536;
            }
            i11 |= i15;
        }
        if ((1572864 & i10) == 0) {
            if (rVar.h(true)) {
                i14 = 1048576;
            } else {
                i14 = 524288;
            }
            i11 |= i14;
        }
        if ((12582912 & i10) == 0) {
            if (rVar.h(false)) {
                i13 = 8388608;
            } else {
                i13 = 4194304;
            }
            i11 |= i13;
        }
        if ((100663296 & i10) == 0) {
            if (rVar.i(dVar2)) {
                i12 = 67108864;
            } else {
                i12 = 33554432;
            }
            i11 |= i12;
        }
        int i23 = i11;
        if ((38347923 & i23) != 38347922) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i23 & 1, z3)) {
            Object Q = rVar.Q();
            Object obj = k2.m.f5607a;
            if (Q == obj) {
                Q = k2.s.n(rVar);
                rVar.m0(Q);
            }
            d9.x xVar = (d9.x) Q;
            Object Q2 = rVar.Q();
            if (Q2 == obj) {
                Q2 = k2.s.x(Boolean.FALSE);
                rVar.m0(Q2);
            }
            k2.z0 z0Var2 = (k2.z0) Q2;
            v3.n0 d10 = j1.q.d(y2.c.P, false);
            int hashCode = Long.hashCode(rVar.T);
            o1 m10 = rVar.m();
            y2.r c10 = y2.a.c(rVar, oVar);
            x3.h.O.getClass();
            r8.a aVar = x3.g.f9317b;
            rVar.f0();
            if (rVar.S) {
                rVar.l(aVar);
            } else {
                rVar.p0();
            }
            k2.s.D(d10, rVar, x3.g.f9320f);
            k2.s.D(m10, rVar, x3.g.e);
            x3.e eVar = x3.g.f9321g;
            if (rVar.S || !s8.j.b(rVar.Q(), Integer.valueOf(hashCode))) {
                e2.a.s(hashCode, rVar, hashCode, eVar);
            }
            k2.s.D(c10, rVar, x3.g.f9319d);
            if (j8Var.b()) {
                rVar.c0(-1891243071);
                z0Var = z0Var2;
                d(yVar2, j8Var, xVar, false, z0Var, dVar, rVar, (i23 & 14) | 196608 | ((i23 >> 3) & 112) | ((i23 >> 6) & 896) | ((i23 << 15) & 3670016));
                rVar.q(false);
            } else {
                z0Var = z0Var2;
                rVar.c0(-1890863476);
                rVar.q(false);
            }
            e(j8Var, z0Var, dVar2, rVar, ((i23 >> 18) & 14) | 384 | ((i23 >> 3) & 112) | ((i23 >> 12) & 7168) | (57344 & (i23 << 3)) | ((i23 >> 9) & 458752));
            rVar.q(true);
            if ((i23 & 896) == 256 || ((i23 & 512) != 0 && rVar.i(j8Var))) {
                z10 = true;
            }
            Object Q3 = rVar.Q();
            if (z10 || Q3 == obj) {
                Q3 = new k1(3, j8Var);
                rVar.m0(Q3);
            }
            k2.s.d(j8Var, (r8.c) Q3, rVar);
        } else {
            rVar.W();
        }
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new z3(yVar, dVar, j8Var, dVar2, i10);
        }
    }

    public static final void b(androidx.lifecycle.t tVar, r8.c cVar, r8.a aVar, k2.r rVar, int i10) {
        int i11;
        int i12;
        int i13;
        boolean z3;
        boolean z10;
        rVar.d0(-1868327245);
        if (rVar.i(tVar)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i14 = i11 | i10;
        if (rVar.i(cVar)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i15 = i14 | i12;
        if (rVar.i(aVar)) {
            i13 = 256;
        } else {
            i13 = 128;
        }
        int i16 = i15 | i13;
        boolean z11 = false;
        if ((i16 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i16 & 1, z3)) {
            if ((i16 & 112) == 32) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean i17 = z10 | rVar.i(tVar);
            if ((i16 & 896) == 256) {
                z11 = true;
            }
            boolean z12 = i17 | z11;
            Object Q = rVar.Q();
            if (z12 || Q == k2.m.f5607a) {
                Q = new q2(tVar, cVar, aVar, 14);
                rVar.m0(Q);
            }
            k2.s.d(tVar, (r8.c) Q, rVar);
        } else {
            rVar.W();
        }
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new com.oxprobabillity.hardtack.k(tVar, cVar, aVar, i10, 9);
        }
    }

    public static final void c(long j7, i4.p0 p0Var, r8.e eVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        int i12;
        int i13;
        int i14;
        rVar.d0(-684938728);
        if ((i10 & 6) == 0) {
            if (rVar.f(j7)) {
                i14 = 4;
            } else {
                i14 = 2;
            }
            i11 = i14 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar.g(p0Var)) {
                i13 = 32;
            } else {
                i13 = 16;
            }
            i11 |= i13;
        }
        if ((i10 & 384) == 0) {
            if (rVar.i(eVar)) {
                i12 = 256;
            } else {
                i12 = 128;
            }
            i11 |= i12;
        }
        if ((i11 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i11 & 1, z3)) {
            k2.c0 c0Var = c7.f4109a;
            k2.s.b(new s1[]{h2.s0.f4347a.a(new f3.s(j7)), c0Var.a(((i4.p0) rVar.k(c0Var)).d(p0Var))}, eVar, rVar, ((i11 >> 3) & 112) | 8);
        } else {
            rVar.W();
        }
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new v0(j7, p0Var, eVar, i10, 0);
        }
    }

    public static final void d(y4.y yVar, j8 j8Var, d9.x xVar, boolean z3, k2.z0 z0Var, s2.d dVar, k2.r rVar, int i10) {
        y4.y yVar2;
        int i11;
        boolean z10;
        boolean z11;
        boolean z12;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean i17;
        int i18;
        int i19;
        rVar.d0(-1413720282);
        if ((i10 & 6) == 0) {
            yVar2 = yVar;
            if (rVar.g(yVar2)) {
                i19 = 4;
            } else {
                i19 = 2;
            }
            i11 = i19 | i10;
        } else {
            yVar2 = yVar;
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i10 & 64) == 0) {
                i17 = rVar.g(j8Var);
            } else {
                i17 = rVar.i(j8Var);
            }
            if (i17) {
                i18 = 32;
            } else {
                i18 = 16;
            }
            i11 |= i18;
        }
        if ((i10 & 384) == 0) {
            if (rVar.i(null)) {
                i16 = 256;
            } else {
                i16 = 128;
            }
            i11 |= i16;
        }
        if ((i10 & 3072) == 0) {
            if (rVar.i(xVar)) {
                i15 = 2048;
            } else {
                i15 = 1024;
            }
            i11 |= i15;
        }
        if ((i10 & 24576) == 0) {
            if (rVar.h(z3)) {
                i14 = 16384;
            } else {
                i14 = 8192;
            }
            i11 |= i14;
        }
        if ((196608 & i10) == 0) {
            if (rVar.g(z0Var)) {
                i13 = 131072;
            } else {
                i13 = 65536;
            }
            i11 |= i13;
        }
        if ((1572864 & i10) == 0) {
            if (rVar.i(dVar)) {
                i12 = 1048576;
            } else {
                i12 = 524288;
            }
            i11 |= i12;
        }
        boolean z13 = false;
        if ((599187 & i11) != 599186) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar.T(i11 & 1, z10)) {
            String string = ((Resources) rVar.k(y3.k0.f9747c)).getString(2131624067);
            if ((i11 & 896) == 256) {
                z11 = true;
            } else {
                z11 = false;
            }
            if ((i11 & 112) != 32 && ((i11 & 64) == 0 || !rVar.i(j8Var))) {
                z12 = false;
            } else {
                z12 = true;
            }
            boolean i20 = z12 | z11 | rVar.i(xVar);
            if ((458752 & i11) == 131072) {
                z13 = true;
            }
            boolean z14 = i20 | z13;
            Object Q = rVar.Q();
            if (z14 || Q == k2.m.f5607a) {
                Q = new a8.e1(j8Var, xVar, z0Var, 15);
                rVar.m0(Q);
            }
            y4.l.a(yVar2, (r8.a) Q, new y4.z(14, z3), s2.i.c(-1287705660, new h2.b0(7, string, dVar), rVar), rVar, (i11 & 14) | 3072, 0);
        } else {
            rVar.W();
        }
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new e1.f(yVar, j8Var, xVar, z3, z0Var, dVar, i10);
        }
    }

    public static final void e(j8 j8Var, k2.z0 z0Var, s2.d dVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        j8 j8Var2;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean i16;
        int i17;
        int i18;
        rVar.d0(1873232064);
        if ((i10 & 6) == 0) {
            if (rVar.h(true)) {
                i18 = 4;
            } else {
                i18 = 2;
            }
            i11 = i18 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i10 & 64) == 0) {
                i16 = rVar.g(j8Var);
            } else {
                i16 = rVar.i(j8Var);
            }
            if (i16) {
                i17 = 32;
            } else {
                i17 = 16;
            }
            i11 |= i17;
        }
        if ((i10 & 384) == 0) {
            if (rVar.g(z0Var)) {
                i15 = 256;
            } else {
                i15 = 128;
            }
            i11 |= i15;
        }
        if ((i10 & 3072) == 0) {
            if (rVar.h(false)) {
                i14 = 2048;
            } else {
                i14 = 1024;
            }
            i11 |= i14;
        }
        int i19 = i10 & 24576;
        y2.o oVar = y2.o.f9663a;
        if (i19 == 0) {
            if (rVar.g(oVar)) {
                i13 = 16384;
            } else {
                i13 = 8192;
            }
            i11 |= i13;
        }
        if ((196608 & i10) == 0) {
            if (rVar.i(dVar)) {
                i12 = 131072;
            } else {
                i12 = 65536;
            }
            i11 |= i12;
        }
        if ((74899 & i11) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i11 & 1, z3)) {
            Object Q = rVar.Q();
            if (Q == k2.m.f5607a) {
                Q = k2.s.n(rVar);
                rVar.m0(Q);
            }
            d9.x xVar = (d9.x) Q;
            j8Var2 = j8Var;
            y2.r e10 = p3.c.e(d3.d.s(r3.h0.b(r3.h0.b(oVar, j8Var, new u(j8Var, 0)), j8Var, new u(j8Var, 1)).e(new t0(new q2(((Resources) rVar.k(y3.k0.f9747c)).getString(2131624068), xVar, j8Var2, 15, false))), new d2.d0(13, xVar, j8Var2)), new y2(9, j8Var2, z0Var));
            v3.n0 d10 = j1.q.d(y2.c.P, false);
            int hashCode = Long.hashCode(rVar.T);
            o1 m10 = rVar.m();
            y2.r c10 = y2.a.c(rVar, e10);
            x3.h.O.getClass();
            r8.a aVar = x3.g.f9317b;
            rVar.f0();
            if (rVar.S) {
                rVar.l(aVar);
            } else {
                rVar.p0();
            }
            k2.s.D(d10, rVar, x3.g.f9320f);
            k2.s.D(m10, rVar, x3.g.e);
            x3.e eVar = x3.g.f9321g;
            if (rVar.S || !s8.j.b(rVar.Q(), Integer.valueOf(hashCode))) {
                e2.a.s(hashCode, rVar, hashCode, eVar);
            }
            k2.s.D(c10, rVar, x3.g.f9319d);
            dVar.e(rVar, Integer.valueOf((i11 >> 15) & 14));
            rVar.q(true);
        } else {
            j8Var2 = j8Var;
            rVar.W();
        }
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new j2(j8Var2, z0Var, dVar, i10);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|23|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object f(r8.a r5, r8.e r6, j8.c r7) {
        /*
            boolean r0 = r7 instanceof i2.f
            if (r0 == 0) goto L13
            r0 = r7
            i2.f r0 = (i2.f) r0
            int r1 = r0.T
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.T = r1
            goto L18
        L13:
            i2.f r0 = new i2.f
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.S
            i8.a r1 = i8.a.P
            int r2 = r0.T
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            za.b.H(r7)     // Catch: i2.d -> L43
            goto L43
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            za.b.H(r7)
            a1.e0 r7 = new a1.e0     // Catch: i2.d -> L43
            r2 = 0
            r4 = 23
            r7.<init>(r5, r6, r2, r4)     // Catch: i2.d -> L43
            r0.T = r3     // Catch: i2.d -> L43
            java.lang.Object r5 = d9.z.f(r7, r0)     // Catch: i2.d -> L43
            if (r5 != r1) goto L43
            return r1
        L43:
            c8.a0 r5 = c8.a0.f1343a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: i2.h.f(r8.a, r8.e, j8.c):java.lang.Object");
    }

    public static y2.r g(y2.r rVar) {
        return rVar.e(new c0(new h2.z(1)));
    }

    public static final y2.r h(y2.r rVar, o oVar, r8.e eVar) {
        n1 n1Var = n1.P;
        return rVar.e(new e0(oVar, eVar));
    }

    public static final String i(long j7, String str, Locale locale, LinkedHashMap linkedHashMap) {
        String str2 = "S:" + str + locale.toLanguageTag();
        Object obj = linkedHashMap.get(str2);
        Object obj2 = obj;
        if (obj == null) {
            DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton(str, locale);
            instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
            instanceForSkeleton.setTimeZone(TimeZone.GMT_ZONE);
            linkedHashMap.put(str2, instanceForSkeleton);
            obj2 = instanceForSkeleton;
        }
        return ((DateFormat) obj2).format(new Date(j7));
    }

    public static DateTimeFormatter j(String str, Locale locale, Map map) {
        String str2 = "P:" + str + locale.toLanguageTag();
        Object obj = map.get(str2);
        if (obj == null) {
            obj = DateTimeFormatter.ofPattern(str, locale).withDecimalStyle(DecimalStyle.of(locale));
            map.put(str2, obj);
        }
        s8.j.d("null cannot be cast to non-null type java.time.format.DateTimeFormatter", obj);
        return (DateTimeFormatter) obj;
    }

    public static final Object k(v3.m0 m0Var) {
        v3.y yVar;
        Object i10 = m0Var.i();
        if (i10 instanceof v3.y) {
            yVar = (v3.y) i10;
        } else {
            yVar = null;
        }
        if (yVar == null) {
            return null;
        }
        return yVar.f9088d0;
    }

    public static final String l(int i10, k2.r rVar) {
        rVar.k(y3.k0.f9745a);
        return ((Context) rVar.k(y3.k0.f9746b)).getResources().getString(i10);
    }

    public static final o0 m(int i10, int i11, k2.r rVar) {
        boolean z3;
        boolean z10;
        boolean z11;
        boolean z12;
        if ((i11 & 4) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        Object systemService = ((Context) rVar.k(y3.k0.f9746b)).getSystemService("accessibility");
        s8.j.d("null cannot be cast to non-null type android.view.accessibility.AccessibilityManager", systemService);
        Object obj = (AccessibilityManager) systemService;
        if ((((i10 & 14) ^ 6) > 4 && rVar.h(true)) || (i10 & 6) == 4) {
            z10 = true;
        } else {
            z10 = false;
        }
        if ((((i10 & 112) ^ 48) > 32 && rVar.h(true)) || (i10 & 48) == 32) {
            z11 = true;
        } else {
            z11 = false;
        }
        boolean z13 = z10 | z11;
        if ((((i10 & 896) ^ 384) > 256 && rVar.h(z3)) || (i10 & 384) == 256) {
            z12 = true;
        } else {
            z12 = false;
        }
        boolean z14 = z12 | z13;
        Object Q = rVar.Q();
        Object obj2 = k2.m.f5607a;
        if (z14 || Q == obj2) {
            Q = new o0(true, true, z3);
            rVar.m0(Q);
        }
        o0 o0Var = (o0) Q;
        androidx.lifecycle.t tVar = (androidx.lifecycle.t) rVar.k(x5.e.f9490a);
        boolean g5 = rVar.g(o0Var) | rVar.i(obj);
        Object Q2 = rVar.Q();
        if (g5 || Q2 == obj2) {
            Q2 = new d2.d0(12, o0Var, obj);
            rVar.m0(Q2);
        }
        r8.c cVar = (r8.c) Q2;
        boolean g10 = rVar.g(o0Var) | rVar.i(obj);
        Object Q3 = rVar.Q();
        if (g10 || Q3 == obj2) {
            Q3 = new zl(11, o0Var, obj);
            rVar.m0(Q3);
        }
        b(tVar, cVar, (r8.a) Q3, rVar, 0);
        return o0Var;
    }

    public static final int n(int i10, int i11) {
        if (i10 == Integer.MAX_VALUE) {
            return i10;
        }
        int i12 = i10 - i11;
        if (i12 < 0) {
            return 0;
        }
        return i12;
    }
}
