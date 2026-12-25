package com.oxprobabillity.hardtack;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Path;
import android.graphics.RectF;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.icu.text.RelativeDateTimeFormatter;
import android.os.Build;
import android.view.Window;
import com.github.luben.zstd.BuildConfig;
import java.io.File;
import java.net.URI;
import java.text.DateFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class e9 {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f1583a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v8 */
    public static final void A(float f10, r8.a aVar, k2.r rVar, int i10) {
        int i11;
        int i12;
        boolean z3;
        final int i13;
        final float f11;
        k2.r rVar2;
        boolean z10;
        String F1;
        int i14;
        int i15;
        ?? r14;
        k2.r rVar3;
        k2.r rVar4;
        String F12;
        k2.r rVar5;
        long j7;
        File file;
        final r8.a aVar2 = aVar;
        rVar.d0(9925575);
        if (rVar.d(f10)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i16 = i10 | i11;
        if (rVar.i(aVar2)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i17 = i16 | i12;
        if ((i17 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i17 & 1, z3)) {
            nb nbVar = nb.f1948a;
            List f12 = nb.f();
            fe feVar = fe.f1630a;
            List n9 = fe.n();
            uk.f2252a.getClass();
            String a10 = uk.a();
            String f13 = uk.f();
            k2.j1 j1Var = ui.f2238a;
            boolean g5 = rVar.g(f12) | rVar.g(n9) | rVar.g(a10) | rVar.g(f13) | rVar.g(ui.h());
            Object Q = rVar.Q();
            k2.f fVar = k2.m.f5607a;
            String str = "phone";
            Object obj = Q;
            if (g5 || Q == fVar) {
                List K = z.c.K("phone", uk.a(), uk.f());
                List f14 = nb.f();
                ArrayList arrayList = new ArrayList(d8.p.T(f14, 10));
                Iterator it = f14.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ab) it.next()).e);
                }
                List e02 = d8.o.e0(d8.o.v0(K, arrayList));
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : e02) {
                    k2.j1 j1Var2 = ui.f2238a;
                    if (ui.o((String) obj2)) {
                        arrayList2.add(obj2);
                    }
                }
                rVar.m0(arrayList2);
                obj = arrayList2;
            }
            List<String> list = (List) obj;
            long j9 = 0;
            for (String str2 : list) {
                k2.j1 j1Var3 = ui.f2238a;
                s8.j.f("place", str2);
                if (str2.equals("phone")) {
                    j7 = ym.b().getTotalSpace();
                } else {
                    oi b10 = ui.b(str2);
                    if (b10 != null && (file = b10.f2011b) != null) {
                        j7 = file.getTotalSpace();
                    } else {
                        j7 = 0;
                    }
                }
                j9 += j7;
            }
            long max = Math.max(1L, j9);
            fe feVar2 = fe.f1630a;
            long g10 = fe.g();
            b8 b8Var = b8.f1465a;
            boolean e = rVar.e(b8.k().size()) | rVar.g(list) | rVar.f(g10);
            Object Q2 = rVar.Q();
            if (e || Q2 == fVar) {
                long j10 = 0;
                for (String str3 : list) {
                    k2.j1 j1Var4 = ui.f2238a;
                    j10 = ui.g(str3) + j10;
                }
                Long valueOf = Long.valueOf(j10);
                k2.j1 j1Var5 = ui.f2238a;
                uk.f2252a.getClass();
                String a11 = uk.a();
                if (!ui.o(a11)) {
                    a11 = null;
                }
                if (a11 != null) {
                    str = a11;
                }
                Q2 = new c8.j(valueOf, Long.valueOf(ui.g(str)));
                rVar.m0(Q2);
            }
            c8.j jVar = (c8.j) Q2;
            long longValue = ((Number) jVar.P).longValue();
            long longValue2 = ((Number) jVar.Q).longValue();
            lf lfVar = lf.R;
            nb nbVar2 = nb.f1948a;
            c8.j jVar2 = new c8.j(lfVar, Long.valueOf(nb.b(lf.V) + nb.b(lfVar)));
            lf lfVar2 = lf.S;
            fe feVar3 = fe.f1630a;
            c8.j jVar3 = new c8.j(lfVar2, Long.valueOf(fe.g()));
            lf lfVar3 = lf.T;
            c8.j jVar4 = new c8.j(lfVar3, Long.valueOf(nb.b(lfVar3)));
            lf lfVar4 = lf.U;
            List K2 = z.c.K(jVar2, jVar3, jVar4, new c8.j(lfVar4, Long.valueOf(nb.b(lfVar4))));
            Iterator it2 = K2.iterator();
            long j11 = 0;
            while (it2.hasNext()) {
                j11 = ((Number) ((c8.j) it2.next()).Q).longValue() + j11;
            }
            long max2 = Math.max(0L, (max - longValue) - j11);
            int i18 = i17 << 12;
            y2.o oVar = y2.o.f9663a;
            y2.r X = w5.X(oVar, false, null, null, null, aVar2, rVar, 15);
            j1.x a12 = j1.w.a(j1.j.g(14), y2.c.f9650b0, rVar, 6);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.r c10 = y2.a.c(rVar, X);
            x3.h.O.getClass();
            x3.f fVar2 = x3.g.f9317b;
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar2);
            } else {
                rVar.p0();
            }
            x3.e eVar = x3.g.f9320f;
            k2.s.D(a12, rVar, eVar);
            x3.e eVar2 = x3.g.e;
            k2.s.D(m10, rVar, eVar2);
            Integer valueOf2 = Integer.valueOf(hashCode);
            x3.e eVar3 = x3.g.f9321g;
            k2.s.u(rVar, valueOf2, eVar3);
            x3.d dVar = x3.g.f9322h;
            k2.s.z(rVar, dVar);
            x3.e eVar4 = x3.g.f9319d;
            k2.s.D(c10, rVar, eVar4);
            j1.d0 d0Var = j1.u1.f5062a;
            j1.p1 a13 = j1.n1.a(j1.j.f5011a, y2.c.f9649a0, rVar, 48);
            int hashCode2 = Long.hashCode(rVar.T);
            k2.o1 m11 = rVar.m();
            y2.r c11 = y2.a.c(rVar, d0Var);
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar2);
            } else {
                rVar.p0();
            }
            k2.s.D(a13, rVar, eVar);
            k2.s.D(m11, rVar, eVar2);
            a1.a.q(hashCode2, rVar, eVar3, rVar, dVar);
            k2.s.D(c11, rVar, eVar4);
            if (j11 > 0) {
                F1 = h7.h(j11);
                z10 = false;
            } else {
                z10 = false;
                F1 = F1("Nothing saved yet", new Object[0], null, null, 28);
            }
            m4.z zVar = q8.f2058a;
            int i19 = z10;
            String str4 = F1;
            List<c8.j> list2 = K2;
            w5.Q(str4, q8.j(46, q8.f2060c), 0L, null, 0, null, true, 0.0f, rVar, 1572864, 188);
            if (j11 > 0) {
                rVar.c0(-1923871418);
                i14 = 8;
                w5.Q(F1("saved", new Object[i19], "books and maps on the phone, after a size: 6.6 GB saved", null, 24), q8.j(24, q8.f2058a), pn.b().f1927f, j1.d.D(oVar, 8, 0.0f, 0.0f, 5, 6), 1, null, false, 0.0f, rVar, 27648, 224);
            } else {
                i14 = 8;
                rVar.c0(489686753);
            }
            rVar.q(i19);
            if (j11 > 0) {
                rVar.c0(-1923865256);
                String F13 = F1("{0} free", new Object[]{h7.h(longValue2)}, null, null, 28);
                if (1.0f <= 0.0d) {
                    k1.a.a("invalid weight; must be greater than zero");
                }
                float f15 = i14;
                i15 = 6;
                r14 = 1;
                w5.i(F13, j1.d.D(new j1.b1(1.0f, true), f15, 0.0f, 0.0f, f15, 6), q8.b(13, i19), 2, new t4.k(6), rVar, 3072, 0);
                rVar3 = rVar;
            } else {
                k2.r rVar6 = rVar;
                i15 = 6;
                r14 = 1;
                rVar6.c0(489833569);
                rVar3 = rVar6;
            }
            rVar3.q(i19);
            rVar3.q(r14);
            if (j11 <= 0) {
                rVar3.c0(1142197);
                w5.i(F1("{0} free", new Object[]{h7.h(longValue2)}, null, null, 28), oVar, q8.b(13, i19), 1, null, rVar, 3120, 16);
                rVar4 = rVar;
            } else {
                rVar3.c0(35461925);
                rVar4 = rVar3;
            }
            rVar4.q(i19);
            ArrayList arrayList3 = new ArrayList(d8.p.T(list2, 10));
            for (c8.j jVar5 : list2) {
                arrayList3.add(new a9(((Number) jVar5.Q).doubleValue() / max, ((lf) jVar5.P).a()));
                list2 = list2;
            }
            List list3 = list2;
            aVar2 = aVar;
            i13 = i10;
            int i20 = i15;
            J(d8.o.w0(arrayList3, new a9(max2 / max, f3.s.b(0.35f, pn.b().f1927f))), null, 0, 0, f10, pn.b().f1925c, rVar4, i18 & 57344, 14);
            f11 = f10;
            if (j11 > 0) {
                rVar4.c0(1152355);
                j1.d.c(null, j1.j.g(16), j1.j.g(i20), null, 0, 0, s2.i.c(1699414452, new ta(list3, r14), rVar4), rVar4, 1573296);
                rVar4.q(false);
                rVar5 = rVar4;
            } else {
                rVar4.c0(1164844);
                if (list.size() > r14) {
                    F12 = F1("Each hole is one percent of the phone and the SD card together. Gray is already taken.", new Object[0], null, null, 28);
                } else {
                    F12 = F1("Each hole is one percent of this phone. Gray is already taken.", new Object[0], null, null, 28);
                }
                m4.z zVar2 = q8.f2058a;
                w5.i(F12, null, q8.e(), 0, null, rVar, 0, 26);
                k2.r rVar7 = rVar;
                rVar7.q(false);
                rVar5 = rVar7;
            }
            rVar5.q(r14);
            rVar2 = rVar5;
        } else {
            i13 = i10;
            f11 = f10;
            k2.r rVar8 = rVar;
            rVar8.W();
            rVar2 = rVar8;
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new r8.e(f11, i13, aVar2) { // from class: com.oxprobabillity.hardtack.ua
                public final /* synthetic */ float P;
                public final /* synthetic */ r8.a Q;

                {
                    this.Q = aVar2;
                }

                @Override // r8.e
                public final Object e(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int G = k2.s.G(1);
                    e9.A(this.P, this.Q, (k2.r) obj3, G);
                    return c8.a0.f1343a;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x04db, code lost:
    
        if (r3 == r2) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x03a7, code lost:
    
        if (r5 == r4) goto L114;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v29, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v58 */
    /* JADX WARN: Type inference failed for: r13v6, types: [k2.r] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r5v28, types: [k2.r] */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v46, types: [int] */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v58 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void A0(java.lang.String r61, java.lang.String r62, k2.r r63, int r64) {
        /*
            Method dump skipped, instructions count: 2094
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.e9.A0(java.lang.String, java.lang.String, k2.r, int):void");
    }

    public static final String A1(long j7) {
        List list = jb.f1817a;
        String format = DateFormat.getDateInstance(2, jb.f().f1658b).format(new Date(j7));
        s8.j.e("format(...)", format);
        return format;
    }

    public static final void B(int i10, k2.r rVar) {
        boolean z3;
        r8.e eVar;
        k2.t1 t1Var;
        y7.e2 e2Var;
        String m12;
        String T;
        String str;
        k2.r rVar2 = rVar;
        rVar2.d0(-1396229547);
        int i11 = 0;
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i10 & 1, z3)) {
            rd rdVar = rd.f2111a;
            y7.c2 n9 = rd.n();
            if (n9 != null && (e2Var = (y7.e2) d8.o.k0(n9.f9979d, rd.f2127r.h())) != null) {
                long j7 = pn.b().f1929h;
                w5.o(0, 1, rVar2, false);
                float f10 = 10;
                y2.o oVar = y2.o.f9663a;
                int i12 = 6;
                float f11 = 26;
                float f12 = 18;
                y2.r z10 = j1.d.z(C1(w5.S(c3.h.i(j1.d.D(j1.d.B(oVar, f10, 0.0f, 2), 0.0f, 6, 0.0f, 0.0f, 13).e(j1.u1.f5062a), f10, r1.e.a(f11)), pn.b().f1928g, f11)), f12);
                Object Q = rVar2.Q();
                if (Q == k2.m.f5607a) {
                    Q = new vc(i12);
                    rVar2.m0(Q);
                }
                y2.r b10 = f4.p.b(z10, true, (r8.c) Q);
                j1.p1 a10 = j1.n1.a(j1.j.g(f12), y2.c.Z, rVar2, 54);
                int hashCode = Long.hashCode(rVar2.T);
                k2.o1 m10 = rVar2.m();
                y2.r c10 = y2.a.c(rVar2, b10);
                x3.h.O.getClass();
                x3.f fVar = x3.g.f9317b;
                rVar2.f0();
                if (rVar2.S) {
                    rVar2.l(fVar);
                } else {
                    rVar2.p0();
                }
                x3.e eVar2 = x3.g.f9320f;
                k2.s.D(a10, rVar2, eVar2);
                x3.e eVar3 = x3.g.e;
                k2.s.D(m10, rVar2, eVar3);
                Integer valueOf = Integer.valueOf(hashCode);
                x3.e eVar4 = x3.g.f9321g;
                k2.s.u(rVar2, valueOf, eVar4);
                x3.d dVar = x3.g.f9322h;
                k2.s.z(rVar2, dVar);
                x3.e eVar5 = x3.g.f9319d;
                k2.s.D(c10, rVar2, eVar5);
                k2.j1 j1Var = rd.f2130u;
                if (((Boolean) j1Var.getValue()).booleanValue()) {
                    m12 = "arrow.triangle.2.circlepath";
                } else {
                    m12 = m1(e2Var.f9997c);
                }
                w5.J(m12, j7, 50, null, null, rVar2, 384, 24);
                j1.x a11 = j1.w.a(j1.j.f5013c, y2.c.f9650b0, rVar2, 0);
                int hashCode2 = Long.hashCode(rVar2.T);
                k2.o1 m11 = rVar2.m();
                y2.r c11 = y2.a.c(rVar2, oVar);
                rVar2.f0();
                if (rVar2.S) {
                    rVar2.l(fVar);
                } else {
                    rVar2.p0();
                }
                k2.s.D(a11, rVar2, eVar2);
                k2.s.D(m11, rVar2, eVar3);
                a1.a.q(hashCode2, rVar2, eVar4, rVar2, dVar);
                k2.s.D(c11, rVar2, eVar5);
                if (((Boolean) j1Var.getValue()).booleanValue()) {
                    T = F1("Off the route", new Object[0], null, null, 28);
                } else if (((Boolean) rd.f2131v.getValue()).booleanValue()) {
                    T = F1("You have arrived", new Object[0], null, null, 28);
                } else {
                    T = x5.T(rd.f2128s.h());
                }
                m4.z zVar = q8.f2058a;
                w5.Q(T, q8.j(36, q8.f2060c), j7, null, 0, null, false, 0.0f, rVar, 0, 248);
                if (((Boolean) j1Var.getValue()).booleanValue()) {
                    str = F1("Go back or keep going for a new one", new Object[0], null, null, 28);
                } else if (((Boolean) rd.f2131v.getValue()).booleanValue()) {
                    od odVar = (od) rd.f2122m.getValue();
                    if (odVar == null || (str = odVar.f1990b) == null) {
                        str = BuildConfig.FLAVOR;
                    }
                } else {
                    str = e2Var.f9996b;
                }
                rVar2 = rVar;
                w5.Q(str, q8.f(), j7, null, 3, null, true, 0.7f, rVar2, 14180352, 40);
                rVar2.q(true);
                rVar2.q(true);
            } else {
                t1Var = rVar2.u();
                if (t1Var != null) {
                    eVar = new b8.b0(i10, 29);
                    t1Var.f5679d = eVar;
                }
                return;
            }
        } else {
            rVar2.W();
        }
        t1Var = rVar2.u();
        if (t1Var != null) {
            eVar = new re(i10, i11);
            t1Var.f5679d = eVar;
        }
    }

    public static final void B0(int i10, k2.r rVar) {
        boolean z3;
        Boolean bool;
        String F1;
        boolean z10;
        String F12;
        boolean z11;
        String F13;
        boolean z12;
        boolean z13;
        rVar.d0(-1325524353);
        int i11 = 1;
        int i12 = 0;
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            ag agVar = (ag) rVar.k(w5.f2323a);
            fe feVar = fe.f1630a;
            ArrayList h6 = fe.h();
            wc wcVar = wc.f2330a;
            y7.u i13 = wc.i();
            h8.c cVar = null;
            if (i13 != null) {
                if (!h6.isEmpty()) {
                    int size = h6.size();
                    int i14 = 0;
                    while (i14 < size) {
                        Object obj = h6.get(i14);
                        i14++;
                        if (((y7.g) obj).f10012c.a(i13)) {
                            z13 = true;
                            break;
                        }
                    }
                }
                z13 = false;
                bool = Boolean.valueOf(z13);
            } else {
                bool = null;
            }
            nb nbVar = nb.f1948a;
            lf lfVar = lf.R;
            Integer valueOf = Integer.valueOf(nb.l(lfVar).size());
            ArrayList l10 = nb.l(lfVar);
            ArrayList arrayList = new ArrayList(d8.p.T(l10, 10));
            int size2 = l10.size();
            int i15 = 0;
            while (i15 < size2) {
                Object obj2 = l10.get(i15);
                i15++;
                arrayList.add(((ab) obj2).f1444a.f1994a);
            }
            Object Q = rVar.Q();
            int i16 = 7;
            int i17 = 2;
            Object obj3 = k2.m.f5607a;
            if (Q == obj3) {
                Q = new b2.c(i17, cVar, i16);
                rVar.m0(Q);
            }
            r8.e eVar = (r8.e) Q;
            Object Q2 = rVar.Q();
            if (Q2 == obj3) {
                Q2 = k2.s.x(valueOf);
                rVar.m0(Q2);
            }
            k2.z0 z0Var = (k2.z0) Q2;
            boolean i18 = rVar.i(eVar);
            Object Q3 = rVar.Q();
            if (i18 || Q3 == obj3) {
                Q3 = new k2.r2(eVar, z0Var, cVar, i11);
                rVar.m0(Q3);
            }
            k2.s.h(arrayList, rVar, (r8.e) Q3);
            k2.j1 j1Var = l8.f1892a;
            String e = l8.e();
            String F14 = F1("Guides and tools", new Object[0], null, null, 28);
            String F15 = F1("Always here", new Object[0], null, null, 28);
            Object Q4 = rVar.Q();
            if (Q4 == obj3) {
                Q4 = new b1.v1(i17);
                rVar.m0(Q4);
            }
            wa waVar = new wa(F14, F15, true, (r8.a) Q4);
            String F16 = F1("Books", new Object[0], null, null, 28);
            if (((Number) z0Var.getValue()).intValue() == 0) {
                F1 = F1("No books yet", new Object[0], null, null, 28);
            } else {
                F1 = F1("{0} open and readable", new Object[]{Integer.valueOf(((Number) z0Var.getValue()).intValue())}, null, null, 28);
            }
            if (((Number) z0Var.getValue()).intValue() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            Object Q5 = rVar.Q();
            if (Q5 == obj3) {
                Q5 = new g9(6);
                rVar.m0(Q5);
            }
            wa waVar2 = new wa(F16, F1, z10, (r8.a) Q5);
            String F17 = F1("Map of where you are", new Object[0], null, null, 28);
            if (h6.isEmpty()) {
                F12 = F1("No map saved yet", new Object[0], null, null, 28);
            } else if (s8.j.b(bool, Boolean.FALSE)) {
                F12 = F1("You are outside your saved areas", new Object[0], null, null, 28);
            } else {
                F12 = F1("Streets, search and routes", new Object[0], null, null, 28);
            }
            if (bool != null) {
                z11 = bool.booleanValue();
            } else if (!h6.isEmpty()) {
                z11 = true;
            } else {
                z11 = false;
            }
            Object Q6 = rVar.Q();
            if (Q6 == obj3) {
                Q6 = new g9(7);
                rVar.m0(Q6);
            }
            wa waVar3 = new wa(F17, F12, z11, (r8.a) Q6);
            String F18 = F1("Answers", new Object[0], null, null, 28);
            if (e == null || (F13 = l8.h(e)) == null) {
                F13 = F1("The AI isn't downloaded", new Object[0], null, null, 28);
            }
            if (e != null) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean g5 = rVar.g(agVar);
            Object Q7 = rVar.Q();
            if (g5 || Q7 == obj3) {
                Q7 = new s(agVar, 25);
                rVar.m0(Q7);
            }
            w5.e(null, 0L, 4, s2.i.c(1030930447, new ta(z.c.K(waVar, waVar2, waVar3, new wa(F18, F13, z12, (r8.a) Q7)), i12), rVar), rVar, 3456, 3);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new b8.b0(i10, 17);
        }
    }

    public static final void B1(File file, String str) {
        s8.j.f("title", str);
        j7.a(new s2.d(new e(17, file, str), true, -2095285641));
    }

    public static final void C(int i10, k2.r rVar) {
        boolean z3;
        rVar.d0(-1163641567);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            q0(x5.f2366o, rVar, 6);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new re(i10, 4);
        }
    }

    public static final void C0(int i10, k2.r rVar) {
        boolean z3;
        k2.t1 u10;
        re reVar;
        rVar.d0(801911721);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            ok okVar = (ok) pk.f2047c.getValue();
            if (okVar == null) {
                u10 = rVar.u();
                if (u10 != null) {
                    reVar = new re(i10, 22);
                    u10.f5679d = reVar;
                }
                return;
            }
            boolean b10 = s8.j.b(okVar.f2016b, "chat");
            boolean g5 = rVar.g(okVar.f2015a);
            Object Q = rVar.Q();
            k2.f fVar = k2.m.f5607a;
            if (g5 || Q == fVar) {
                Q = k2.s.x(null);
                rVar.m0(Q);
            }
            k2.z0 z0Var = (k2.z0) Q;
            Object Q2 = rVar.Q();
            if (Q2 == fVar) {
                Q2 = new rj(3);
                rVar.m0(Q2);
            }
            r8.a aVar = (r8.a) Q2;
            w5.D(aVar, false, s2.i.c(-1830582645, new n5(b10, z0Var, okVar, aVar), rVar), rVar, 390);
        } else {
            rVar.W();
        }
        u10 = rVar.u();
        if (u10 != null) {
            reVar = new re(i10, 23);
            u10.f5679d = reVar;
        }
    }

    public static final y2.r C1(y2.r rVar) {
        s8.j.f("<this>", rVar);
        return r3.h0.b(rVar, c8.a0.f1343a, k6.f1863c);
    }

    public static final void D(u9 u9Var, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        rVar.d0(923780108);
        if (rVar.g(u9Var)) {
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
            ag agVar = (ag) rVar.k(w5.f2323a);
            ArrayList arrayList = z9.f2436a;
            Object obj = (List) ((LinkedHashMap) z9.f2437b.f1400a).get(u9Var.f2232a);
            if (obj == null) {
                obj = d8.v.P;
            }
            w5.w(u9Var.a(), true, 0, null, null, null, null, s2.i.c(1207467400, new e(6, obj, agVar), rVar), rVar, 12583344, 120);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new a9.v(u9Var, i10, 7);
        }
    }

    public static final void D0(int i10, k2.r rVar) {
        boolean z3;
        rVar.d0(1720919896);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            Object Q = rVar.Q();
            if (Q == k2.m.f5607a) {
                Q = new g9(17);
                rVar.m0(Q);
            }
            w5.w(F1("Program code", new Object[0], null, null, 28), true, 26, null, null, null, null, s2.i.c(-672282788, new e(9, (dk) p.i("repos", (r8.a) Q, rVar, 54), (d3.l) rVar.k(y3.e1.f9700i)), rVar), rVar, 12583344, 120);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new b8.b0(i10, 18);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:1002:0x0f86, code lost:
    
        if (r13.equals("network.slash") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1008:0x0fa2, code lost:
    
        if (r13.equals("apple.intelligence") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0156, code lost:
    
        if (r13.equals("bubble.left.and.bubble.right.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x04d5, code lost:
    
        return ca.k.p();
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x046c, code lost:
    
        return a.a.v();
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x019c, code lost:
    
        if (r13.equals("shield.lefthalf.filled") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0971, code lost:
    
        return f2.b.n();
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x01a6, code lost:
    
        if (r13.equals("shippingbox.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0d77, code lost:
    
        return d8.h0.q();
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0290, code lost:
    
        if (r13.equals("character.book.closed.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x02a9, code lost:
    
        if (r13.equals("books.vertical") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x09ad, code lost:
    
        return g0.d.s();
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x02c2, code lost:
    
        if (r13.equals("gearshape.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x047b, code lost:
    
        return z.c.E();
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x02db, code lost:
    
        if (r13.equals("brain.head.profile") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0764, code lost:
    
        return a.a.w();
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x0321, code lost:
    
        if (r13.equals("antenna.radiowaves.left.and.right") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x08cc, code lost:
    
        return ca.k.j();
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x0356, code lost:
    
        if (r13.equals("staroflife.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x0e49, code lost:
    
        if (r13.equals("staroflife.fill") == false) goto L1165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x0e4f, code lost:
    
        return d8.h0.m();
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004d, code lost:
    
        if (r13.equals("sparkles") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x0e54, code lost:
    
        return g0.d.p();
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x039c, code lost:
    
        if (r13.equals("thermometer.snowflake") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0fa9, code lost:
    
        return z.c.h();
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x0854, code lost:
    
        return ca.k.f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x03b5, code lost:
    
        if (r13.equals("exclamationmark.triangle") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x0683, code lost:
    
        return f2.e.G();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0057, code lost:
    
        if (r13.equals("tent.2.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x03fb, code lost:
    
        if (r13.equals("doc.plaintext.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:268:0x0c46, code lost:
    
        return z.c.o();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0d3b, code lost:
    
        return a.a.n();
     */
    /* JADX WARN: Code restructure failed: missing block: B:282:0x0432, code lost:
    
        if (r13.equals("clock.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:284:0x0755, code lost:
    
        return za.b.z();
     */
    /* JADX WARN: Code restructure failed: missing block: B:294:0x045a, code lost:
    
        if (r13.equals("location.north.line.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:296:0x0d2c, code lost:
    
        return u8.b.y();
     */
    /* JADX WARN: Code restructure failed: missing block: B:298:0x0464, code lost:
    
        if (r13.equals("dog.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0061, code lost:
    
        if (r13.equals("sun.dust.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x0473, code lost:
    
        if (r13.equals("gearshape.2.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0ce1, code lost:
    
        return h0.j.s();
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x04cd, code lost:
    
        if (r13.equals("bubble.left.and.text.bubble.right.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x04dc, code lost:
    
        if (r13.equals("doc.text") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x04e6, code lost:
    
        if (r13.equals("doc.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x04ff, code lost:
    
        if (r13.equals("hand.raised.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x0e2b, code lost:
    
        return h0.j.v();
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x0509, code lost:
    
        if (r13.equals("fan.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x07c8, code lost:
    
        return a.a.e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:436:0x067b, code lost:
    
        if (r13.equals("exclamationmark.triangle.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:450:0x06b7, code lost:
    
        if (r13.equals("map.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:452:0x0827, code lost:
    
        return g0.d.u();
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0098, code lost:
    
        if (r13.equals("checkmark.seal.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:462:0x06df, code lost:
    
        if (r13.equals("trash") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:464:0x0f71, code lost:
    
        return u8.b.p();
     */
    /* JADX WARN: Code restructure failed: missing block: B:466:0x06e9, code lost:
    
        if (r13.equals("timer") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:468:0x06f3, code lost:
    
        if (r13.equals("ruler") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:470:0x07b9, code lost:
    
        return f2.c.E();
     */
    /* JADX WARN: Code restructure failed: missing block: B:476:0x070c, code lost:
    
        if (r13.equals("pause") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:478:0x0890, code lost:
    
        return u8.b.z();
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0c28, code lost:
    
        return f2.b.s();
     */
    /* JADX WARN: Code restructure failed: missing block: B:488:0x0734, code lost:
    
        if (r13.equals("house") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:490:0x0743, code lost:
    
        if (r13.equals("globe") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:492:0x074d, code lost:
    
        if (r13.equals("clock") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:494:0x075c, code lost:
    
        if (r13.equals("brain") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:496:0x076b, code lost:
    
        if (r13.equals("globe.americas.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:506:0x0798, code lost:
    
        if (r13.equals("cloud.bolt.rain.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:508:0x0944, code lost:
    
        return f2.c.F();
     */
    /* JADX WARN: Code restructure failed: missing block: B:514:0x07b1, code lost:
    
        if (r13.equals("ruler.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:516:0x07c0, code lost:
    
        if (r13.equals("wind") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:526:0x07ed, code lost:
    
        if (r13.equals("play") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:528:0x0f62, code lost:
    
        return h0.j.w();
     */
    /* JADX WARN: Code restructure failed: missing block: B:530:0x07f7, code lost:
    
        if (r13.equals("atom") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:532:0x0c37, code lost:
    
        return d8.h0.z();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b1, code lost:
    
        if (r13.equals("book.closed.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:542:0x081f, code lost:
    
        if (r13.equals("map") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:552:0x084c, code lost:
    
        if (r13.equals("snowflake") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0afc, code lost:
    
        return d8.h0.h();
     */
    /* JADX WARN: Code restructure failed: missing block: B:566:0x0888, code lost:
    
        if (r13.equals("pause.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00bb, code lost:
    
        if (r13.equals("house.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:580:0x08c4, code lost:
    
        if (r13.equals("dot.radiowaves.left.and.right") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x073c, code lost:
    
        return z.c.t();
     */
    /* JADX WARN: Code restructure failed: missing block: B:610:0x093c, code lost:
    
        if (r13.equals("cloud.bolt.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:620:0x0969, code lost:
    
        if (r13.equals("shield.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:634:0x09a5, code lost:
    
        if (r13.equals("books.vertical.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:640:0x09c3, code lost:
    
        if (r13.equals("circle.dashed") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:642:0x0d1d, code lost:
    
        return h0.j.x();
     */
    /* JADX WARN: Code restructure failed: missing block: B:672:0x0a36, code lost:
    
        if (r13.equals("aqi.medium") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:678:0x0a4f, code lost:
    
        if (r13.equals("square.and.arrow.down") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:680:0x0ecc, code lost:
    
        return d8.h0.n();
     */
    /* JADX WARN: Code restructure failed: missing block: B:694:0x0a86, code lost:
    
        if (r13.equals("arrowtriangle.up.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:716:0x0adb, code lost:
    
        if (r13.equals("curlybraces.square.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:718:0x0be2, code lost:
    
        return g0.d.k();
     */
    /* JADX WARN: Code restructure failed: missing block: B:724:0x0af4, code lost:
    
        if (r13.equals("book.closed") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:730:0x0b12, code lost:
    
        if (r13.equals("cylinder.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:732:0x0da4, code lost:
    
        return f2.a.s();
     */
    /* JADX WARN: Code restructure failed: missing block: B:746:0x0b49, code lost:
    
        if (r13.equals("wifi.slash") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:748:0x0f8d, code lost:
    
        return f2.b.t();
     */
    /* JADX WARN: Code restructure failed: missing block: B:786:0x0bda, code lost:
    
        if (r13.equals("curlybraces") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:792:0x0bf8, code lost:
    
        if (r13.equals("mappin") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:794:0x0c0a, code lost:
    
        return z.c.x();
     */
    /* JADX WARN: Code restructure failed: missing block: B:796:0x0c02, code lost:
    
        if (r13.equals("mappin.circle.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:802:0x0c20, code lost:
    
        if (r13.equals("checkmark.seal") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:804:0x0c2f, code lost:
    
        if (r13.equals("flask.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:806:0x0c3e, code lost:
    
        if (r13.equals("doc.text.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:812:0x0c5c, code lost:
    
        if (r13.equals("terminal") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:814:0x0dc2, code lost:
    
        return f2.h.T();
     */
    /* JADX WARN: Code restructure failed: missing block: B:824:0x0c84, code lost:
    
        if (r13.equals("iphone.radiowaves.left.and.right") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:826:0x0d95, code lost:
    
        return ca.k.w();
     */
    /* JADX WARN: Code restructure failed: missing block: B:848:0x0cd9, code lost:
    
        if (r13.equals("smoke.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:862:0x0d15, code lost:
    
        if (r13.equals("circle") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:864:0x0d24, code lost:
    
        if (r13.equals("location.north.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:866:0x0d33, code lost:
    
        if (r13.equals("tent.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:880:0x0d6f, code lost:
    
        if (r13.equals("archivebox.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:886:0x0d8d, code lost:
    
        if (r13.equals("iphone.gen3.radiowaves.left.and.right") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:888:0x0d9c, code lost:
    
        if (r13.equals("cylinder.split.1x2.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:894:0x0dba, code lost:
    
        if (r13.equals("terminal.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x012e, code lost:
    
        if (r13.equals("globe.americas") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0773, code lost:
    
        return d8.h0.x();
     */
    /* JADX WARN: Code restructure failed: missing block: B:920:0x0e23, code lost:
    
        if (r13.equals("hand.raised") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:926:0x0e41, code lost:
    
        if (r13.equals("heart.text.square.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:956:0x0ec4, code lost:
    
        if (r13.equals("arrow.down") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:994:0x0f5a, code lost:
    
        if (r13.equals("play.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:996:0x0f69, code lost:
    
        if (r13.equals("trash.fill") == false) goto L1299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0025, code lost:
    
        if (r13.equals("pawprint.fill") == false) goto L1299;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000b. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final k3.e D1(java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 5176
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.e9.D1(java.lang.String):k3.e");
    }

    public static final void E(r9 r9Var, r8.a aVar, k2.r rVar, int i10) {
        int i11;
        int i12;
        boolean z3;
        r8.a aVar2;
        long j7;
        k2.r rVar2 = rVar;
        s8.j.f("g", r9Var);
        s8.j.f("f", aVar);
        rVar2.d0(-942333387);
        if (rVar2.g(r9Var)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i13 = i11 | i10;
        if (rVar2.i(aVar)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i14 = i13 | i12;
        if ((i14 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i14 & 1, z3)) {
            aVar2 = aVar;
            y2.r B = j1.d.B(w5.X(j1.u1.f5062a, false, null, null, null, aVar, rVar, 15), 0.0f, 8, 1);
            j1.p1 a10 = j1.n1.a(j1.j.g(14), y2.c.Z, rVar, 54);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.r c10 = y2.a.c(rVar, B);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar);
            } else {
                rVar.p0();
            }
            x3.e eVar = x3.g.f9320f;
            k2.s.D(a10, rVar, eVar);
            x3.e eVar2 = x3.g.e;
            k2.s.D(m10, rVar, eVar2);
            Integer valueOf = Integer.valueOf(hashCode);
            x3.e eVar3 = x3.g.f9321g;
            k2.s.u(rVar, valueOf, eVar3);
            x3.d dVar = x3.g.f9322h;
            k2.s.z(rVar, dVar);
            x3.e eVar4 = x3.g.f9319d;
            k2.s.D(c10, rVar, eVar4);
            String str = r9Var.f2099d;
            if (r9Var.e) {
                j7 = pn.b().f1931j;
            } else {
                j7 = pn.b().f1930i;
            }
            w5.K(str, j7, 0.0f, rVar, 0, 4);
            if (1.0f <= 0.0d) {
                k1.a.a("invalid weight; must be greater than zero");
            }
            j1.b1 b1Var = new j1.b1(1.0f, true);
            j1.x a11 = j1.w.a(j1.j.g(2), y2.c.f9650b0, rVar, 6);
            int hashCode2 = Long.hashCode(rVar.T);
            k2.o1 m11 = rVar.m();
            y2.r c11 = y2.a.c(rVar, b1Var);
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar);
            } else {
                rVar.p0();
            }
            k2.s.D(a11, rVar, eVar);
            k2.s.D(m11, rVar, eVar2);
            a1.a.q(hashCode2, rVar, eVar3, rVar, dVar);
            k2.s.D(c11, rVar, eVar4);
            w5.Q(r9Var.f2097b, q8.j(20, q8.f2059b), 0L, null, 0, null, false, 0.0f, rVar, 0, 252);
            w5.i(r9Var.f2098c, null, null, 5, null, rVar, 3072, 22);
            rVar2 = rVar;
            rVar2.q(true);
            rVar2.q(true);
        } else {
            aVar2 = aVar;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new a8.t(r9Var, aVar2, i10, 13);
        }
    }

    public static final void E0(r8.a aVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        int i12;
        rVar.d0(334399507);
        int i13 = 2;
        if ((i10 & 6) == 0) {
            if (rVar.i(aVar)) {
                i12 = 4;
            } else {
                i12 = 2;
            }
            i11 = i12 | i10;
        } else {
            i11 = i10;
        }
        boolean z10 = false;
        if ((i11 & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i11 & 1, z3)) {
            Object obj = rd.f2111a;
            wc wcVar = wc.f2330a;
            y7.u i14 = wc.i();
            y2.r h6 = j1.u1.h(j1.d.B(y2.o.f9663a, 14, 0.0f, 2).e(j1.u1.f5062a), 0.0f, 420, 1);
            long j7 = pn.b().f1924b;
            k2.v2 v2Var = w5.f2323a;
            y2.r C1 = C1(w5.S(h6, j7, jf.f1826b));
            j1.j1 d10 = j1.d.d(6, 1);
            boolean i15 = rVar.i(obj) | rVar.i(i14);
            if ((i11 & 14) == 4) {
                z10 = true;
            }
            boolean z11 = i15 | z10;
            Object Q = rVar.Q();
            if (z11 || Q == k2.m.f5607a) {
                Q = new b1.k0(i14, aVar);
                rVar.m0(Q);
            }
            f2.f.c(C1, null, d10, false, null, null, null, false, null, (r8.c) Q, rVar, 384, 506);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new ca(i10, i13, aVar);
        }
    }

    public static c8.j E1() {
        y7.e2 e2Var;
        String str;
        rd rdVar = rd.f2111a;
        y7.c2 n9 = rd.n();
        if (n9 != null) {
            e2Var = (y7.e2) d8.o.k0(n9.f9979d, rd.f2127r.h());
        } else {
            e2Var = null;
        }
        boolean booleanValue = ((Boolean) rd.f2131v.getValue()).booleanValue();
        String str2 = BuildConfig.FLAVOR;
        if (booleanValue) {
            String F1 = F1("You have arrived", new Object[0], null, null, 28);
            od odVar = (od) rd.f2122m.getValue();
            if (odVar != null && (str = odVar.f1990b) != null) {
                str2 = str;
            }
            return new c8.j(F1, str2);
        }
        if (((Boolean) rd.f2130u.getValue()).booleanValue()) {
            return new c8.j(F1("Off the route", new Object[0], null, null, 28), F1("Go back or keep going for a new one", new Object[0], null, null, 28));
        }
        if (e2Var == null) {
            return new c8.j(F1("Finding the way", new Object[0], null, null, 28), BuildConfig.FLAVOR);
        }
        return new c8.j(e2.a.j(x5.T(rd.f2128s.h()), ": ", e2Var.f9996b), F1("{0} left", new Object[]{x5.T(rd.f2129t.h())}, null, null, 28));
    }

    public static final void F(r9 r9Var, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        rVar.d0(-1310763440);
        if (rVar.g(r9Var)) {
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
            ag agVar = (ag) rVar.k(w5.f2323a);
            Object Q = rVar.Q();
            if (Q == k2.m.f5607a) {
                Q = k2.s.x(d8.x.P);
                rVar.m0(Q);
            }
            uk.f2252a.getClass();
            w5.w(r9Var.f2097b, true, 22, s2.i.c(-14655688, new l4(uk.i().contains(r9Var.f2096a), r9Var), rVar), null, null, s2.i.c(-933555715, new ha(r9Var), rVar), s2.i.c(-754808884, new c6((Object) r9Var, (Object) agVar, (k2.z0) Q, 2), rVar), rVar, 14159280, 48);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new ha(r9Var, i10);
        }
    }

    public static final void F0(String str, String str2, r8.a aVar, k2.r rVar, int i10) {
        int i11;
        int i12;
        int i13;
        boolean z3;
        int i14;
        rVar.d0(-414333285);
        if ((i10 & 6) == 0) {
            if (rVar.g(str)) {
                i14 = 4;
            } else {
                i14 = 2;
            }
            i11 = i10 | i14;
        } else {
            i11 = i10;
        }
        if (rVar.g(str2)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i15 = i11 | i12;
        if (rVar.i(aVar)) {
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
        if (rVar.T(i16 & 1, z3)) {
            w5.n(str, str2, 0L, 50, k1(), false, 24, null, aVar, rVar, (i16 & 14) | 1575936 | (i16 & 112) | ((i16 << 18) & 234881024), 164);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new p4(str, str2, aVar, i10, 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.util.List] */
    public static String F1(String str, Object[] objArr, String str2, Number number, int i10) {
        ArrayList arrayList;
        String str3;
        Double d10;
        hb hbVar = hb.Q;
        if ((i10 & 4) != 0) {
            str2 = BuildConfig.FLAVOR;
        }
        String str4 = str2;
        if ((i10 & 8) != 0) {
            number = null;
        }
        if ((i10 & 16) != 0) {
            hbVar = hb.P;
        }
        hb hbVar2 = hbVar;
        s8.j.f("key", str);
        List list = jb.f1817a;
        gb f10 = jb.f();
        ArrayList arrayList2 = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            arrayList2.add(String.valueOf(obj));
        }
        if (number != null) {
            arrayList = z.c.J(Double.valueOf(number.doubleValue()));
        } else {
            ArrayList arrayList3 = new ArrayList(objArr.length);
            for (Object obj2 : objArr) {
                if (obj2 instanceof Number) {
                    d10 = Double.valueOf(((Number) obj2).doubleValue());
                } else {
                    if (obj2 instanceof String) {
                        str3 = (String) obj2;
                    } else {
                        str3 = null;
                    }
                    if (str3 != null) {
                        List list2 = jb.f1817a;
                        d10 = jb.l(str3);
                    } else {
                        d10 = null;
                    }
                }
                arrayList3.add(d10);
            }
            arrayList = arrayList3;
        }
        return f10.b(str, str4, arrayList2, arrayList, hbVar2);
    }

    public static final void G(int i10, k2.r rVar) {
        boolean z3;
        rVar.d0(1276112100);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            Object Q = rVar.Q();
            Object obj = k2.m.f5607a;
            if (Q == obj) {
                Q = k2.s.x(Boolean.FALSE);
                rVar.m0(Q);
            }
            k2.z0 z0Var = (k2.z0) Q;
            Object Q2 = rVar.Q();
            if (Q2 == obj) {
                Q2 = k2.s.x(Boolean.FALSE);
                rVar.m0(Q2);
            }
            k2.z0 z0Var2 = (k2.z0) Q2;
            Object Q3 = rVar.Q();
            if (Q3 == obj) {
                Q3 = b1.e.a(0.0f);
                rVar.m0(Q3);
            }
            b1.d dVar = (b1.d) Q3;
            boolean i11 = rVar.i(dVar);
            Object Q4 = rVar.Q();
            if (i11 || Q4 == obj) {
                Q4 = new va(dVar, null, 1);
                rVar.m0(Q4);
            }
            k2.s.h(c8.a0.f1343a, rVar, (r8.e) Q4);
            long d10 = f3.y.d(4294176479L);
            long d11 = f3.y.d(4292466118L);
            Object Q5 = rVar.Q();
            if (Q5 == obj) {
                Q5 = new pe(15);
                rVar.m0(Q5);
            }
            r8.a aVar = (r8.a) Q5;
            Object Q6 = rVar.Q();
            if (Q6 == obj) {
                Q6 = new pe(16);
                rVar.m0(Q6);
            }
            w5.v(null, aVar, (r8.a) Q6, rVar, 432, 1);
            j1.d.a(c3.h.b(d1.n.f(j1.u1.f5064c, f3.s.f3582b, f3.y.f3602b)), null, s2.i.c(-1537563058, new kg(dVar, z0Var, d10, d11, z0Var2, 0), rVar), rVar, 3078, 6);
            if (((Boolean) z0Var2.getValue()).booleanValue()) {
                rVar.c0(-2016800050);
                Object Q7 = rVar.Q();
                if (Q7 == obj) {
                    Q7 = new lg(z0Var2, 0);
                    rVar.m0(Q7);
                }
                w5.D((r8.a) Q7, false, x5.f2374w, rVar, 390);
            } else {
                rVar.c0(1903963518);
            }
            rVar.q(false);
            if (((Boolean) z0Var.getValue()).booleanValue()) {
                rVar.c0(-2016790903);
                Object Q8 = rVar.Q();
                if (Q8 == obj) {
                    Q8 = new lg(z0Var, 1);
                    rVar.m0(Q8);
                }
                w5.D((r8.a) Q8, false, x5.f2375x, rVar, 390);
            } else {
                rVar.c0(1904242270);
            }
            rVar.q(false);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new re(i10, 14);
        }
    }

    public static final void G0(y7.c2 c2Var, od odVar, k2.r rVar, int i10) {
        int i11;
        int i12;
        boolean z3;
        rVar.d0(1260462721);
        if (rVar.i(c2Var)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i13 = i11 | i10;
        if (rVar.i(odVar)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i14 = i13 | i12;
        if ((i14 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i14 & 1, z3)) {
            q0(s2.i.c(-1813797878, new e(13, odVar, c2Var), rVar), rVar, 6);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new a8.t(c2Var, odVar, i10, 17);
        }
    }

    public static final r9.l G1(Object obj) {
        if (obj == null) {
            return r9.u.INSTANCE;
        }
        if (obj instanceof r9.l) {
            return (r9.l) obj;
        }
        if (obj instanceof Boolean) {
            q9.a0 a0Var = r9.m.f8031a;
            return new r9.r((Boolean) obj, false);
        }
        if (obj instanceof Number) {
            q9.a0 a0Var2 = r9.m.f8031a;
            return new r9.r((Number) obj, false);
        }
        if (obj instanceof String) {
            q9.a0 a0Var3 = r9.m.f8031a;
            return new r9.r((String) obj, true);
        }
        if (obj instanceof Map) {
            Set<Map.Entry> entrySet = ((Map) obj).entrySet();
            int G = d8.c0.G(d8.p.T(entrySet, 10));
            if (G < 16) {
                G = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(G);
            for (Map.Entry entry : entrySet) {
                linkedHashMap.put(String.valueOf(entry.getKey()), G1(entry.getValue()));
            }
            return new r9.x(linkedHashMap);
        }
        if (obj instanceof Iterable) {
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList = new ArrayList(d8.p.T(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(G1(it.next()));
            }
            return new r9.e(arrayList);
        }
        String obj2 = obj.toString();
        q9.a0 a0Var4 = r9.m.f8031a;
        if (obj2 == null) {
            return r9.u.INSTANCE;
        }
        return new r9.r(obj2, true);
    }

    public static final void H(int i10, k2.r rVar) {
        boolean z3;
        rVar.d0(-513580872);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            q0(x5.f2365n, rVar, 6);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new re(i10, 3);
        }
    }

    public static final void H0(int i10, k2.r rVar) {
        boolean z3;
        rVar.d0(909632451);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            w5.r(58, rVar, 6, 0);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new b8.b0(i10, 25);
        }
    }

    public static void H1() {
        NearbyService nearbyService = NearbyService.P;
        if (!h0.a()) {
            uk.f2252a.getClass();
            if (!uk.c() || !uk.b()) {
                if (nearbyService != null) {
                    nearbyService.stopSelf();
                    return;
                }
                return;
            }
        }
        if (nearbyService != null) {
            nearbyService.b();
        } else {
            if (MainActivity.f1420k0 == null) {
                return;
            }
            try {
                h7.g().startForegroundService(new Intent(h7.g(), (Class<?>) NearbyService.class));
            } catch (Throwable th) {
                za.b.d(th);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void I(final double r17, final long r19, y2.r r21, int r22, k2.r r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.e9.I(double, long, y2.r, int, k2.r, int, int):void");
    }

    public static final void I0(r8.c cVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        rVar.d0(665663598);
        if (rVar.i(cVar)) {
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
            q0(s2.i.c(-407352443, new ve(cVar, 0), rVar), rVar, 6);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new we(cVar, i10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void J(final java.util.List r20, y2.r r21, int r22, int r23, float r24, long r25, k2.r r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.e9.J(java.util.List, y2.r, int, int, float, long, k2.r, int, int):void");
    }

    public static final void J0(r8.a aVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        Window window;
        long j7;
        String F1;
        int i12;
        k2.r rVar2 = rVar;
        rVar2.d0(484859654);
        if ((i10 & 6) == 0) {
            if (rVar2.i(aVar)) {
                i12 = 4;
            } else {
                i12 = 2;
            }
            i11 = i12 | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i11 & 1, z3)) {
            Object Q = rVar2.Q();
            k2.f fVar = k2.m.f5607a;
            if (Q == fVar) {
                Q = k2.s.x(Boolean.FALSE);
                rVar2.m0(Q);
            }
            k2.z0 z0Var = (k2.z0) Q;
            MainActivity mainActivity = MainActivity.f1420k0;
            if (mainActivity != null) {
                window = mainActivity.getWindow();
            } else {
                window = null;
            }
            boolean i13 = rVar2.i(window);
            Object Q2 = rVar2.Q();
            if (i13 || Q2 == fVar) {
                Q2 = new a8.m(17, window);
                rVar2.m0(Q2);
            }
            k2.s.d(c8.a0.f1343a, (r8.c) Q2, rVar2);
            j1.d0 d0Var = j1.u1.f5064c;
            if (((Boolean) z0Var.getValue()).booleanValue()) {
                j7 = f3.s.f3584d;
            } else {
                j7 = f3.s.f3583c;
            }
            y2.r f10 = d1.n.f(d0Var, j7, f3.y.f3602b);
            v3.n0 d10 = j1.q.d(y2.c.W, false);
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, f10);
            x3.h.O.getClass();
            x3.f fVar2 = x3.g.f9317b;
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar2);
            } else {
                rVar2.p0();
            }
            x3.e eVar = x3.g.f9320f;
            k2.s.D(d10, rVar2, eVar);
            x3.e eVar2 = x3.g.e;
            k2.s.D(m10, rVar2, eVar2);
            Integer valueOf = Integer.valueOf(hashCode);
            x3.e eVar3 = x3.g.f9321g;
            k2.s.u(rVar2, valueOf, eVar3);
            x3.d dVar = x3.g.f9322h;
            k2.s.z(rVar2, dVar);
            x3.e eVar4 = x3.g.f9319d;
            k2.s.D(c10, rVar2, eVar4);
            y2.r z10 = j1.d.z(j1.u1.f5062a, 30);
            j1.p1 a10 = j1.n1.a(j1.j.f5016g, y2.c.Y, rVar2, 6);
            int hashCode2 = Long.hashCode(rVar2.T);
            k2.o1 m11 = rVar2.m();
            y2.r c11 = y2.a.c(rVar2, z10);
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar2);
            } else {
                rVar2.p0();
            }
            k2.s.D(a10, rVar2, eVar);
            k2.s.D(m11, rVar2, eVar2);
            a1.a.q(hashCode2, rVar2, eVar3, rVar2, dVar);
            k2.s.D(c11, rVar2, eVar4);
            rVar2.c0(-873510559);
            if (((Boolean) z0Var.getValue()).booleanValue()) {
                F1 = F1("White", new Object[0], null, null, 28);
            } else {
                F1 = F1("Red", new Object[0], null, null, 28);
            }
            Object Q3 = rVar2.Q();
            if (Q3 == fVar) {
                Q3 = new lg(z0Var, 16);
                rVar2.m0(Q3);
            }
            for (c8.j jVar : z.c.K(new c8.j(F1, (r8.a) Q3), new c8.j(F1("Close", new Object[0], null, null, 28), aVar))) {
                String str = (String) jVar.P;
                y2.r z11 = j1.d.z(w5.X(y2.o.f9663a, false, null, null, null, (r8.a) jVar.Q, rVar2, 15), 12);
                v3.n0 d11 = j1.q.d(y2.c.P, false);
                int hashCode3 = Long.hashCode(rVar2.T);
                k2.o1 m12 = rVar2.m();
                y2.r c12 = y2.a.c(rVar2, z11);
                x3.h.O.getClass();
                x3.f fVar3 = x3.g.f9317b;
                rVar2.f0();
                if (rVar2.S) {
                    rVar2.l(fVar3);
                } else {
                    rVar2.p0();
                }
                k2.s.D(d11, rVar2, x3.g.f9320f);
                k2.s.D(m12, rVar2, x3.g.e);
                k2.s.u(rVar2, Integer.valueOf(hashCode3), x3.g.f9321g);
                k2.s.z(rVar2, x3.g.f9322h);
                k2.s.D(c12, rVar2, x3.g.f9319d);
                w5.Q(str, q8.j(24, q8.f2059b), f3.s.f3582b, null, 0, null, false, 0.0f, rVar, 384, 248);
                rVar2 = rVar;
                rVar2.q(true);
            }
            a1.a.y(rVar2, false, true, true);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new ca(i10, 5, aVar);
        }
    }

    public static final void K(int i10, k2.r rVar) {
        boolean z3;
        k2.r rVar2;
        float f10;
        rVar.d0(-1082139406);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            ag agVar = (ag) rVar.k(w5.f2323a);
            Object Q = rVar.Q();
            Object obj = k2.m.f5607a;
            if (Q == obj) {
                if (f1583a) {
                    f10 = 1.0f;
                } else {
                    f10 = 0.0f;
                }
                Q = b1.e.a(f10);
                rVar.m0(Q);
            }
            b1.d dVar = (b1.d) Q;
            boolean i11 = rVar.i(dVar);
            Object Q2 = rVar.Q();
            if (i11 || Q2 == obj) {
                Q2 = new va(dVar, null, 0);
                rVar.m0(Q2);
            }
            k2.s.h(c8.a0.f1343a, rVar, (r8.e) Q2);
            rVar2 = rVar;
            w5.w("Hardtack", false, 28, s2.i.c(1452868058, new t(agVar, 10, false), rVar), null, null, null, s2.i.c(-895195026, new e(8, agVar, dVar), rVar), rVar2, 12586374, 114);
        } else {
            rVar2 = rVar;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new b8.b0(i10, 16);
        }
    }

    public static final void K0(int i10, k2.r rVar) {
        boolean z3;
        rVar.d0(-505634423);
        int i11 = 0;
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            Object Q = rVar.Q();
            Object obj = k2.m.f5607a;
            if (Q == obj) {
                Q = new g9(12);
                rVar.m0(Q);
            }
            tk tkVar = (tk) p.i("search", (r8.a) Q, rVar, 54);
            ag agVar = (ag) rVar.k(w5.f2323a);
            Object Q2 = rVar.Q();
            if (Q2 == obj) {
                Q2 = new d3.v();
                rVar.m0(Q2);
            }
            d3.v vVar = (d3.v) Q2;
            boolean i12 = rVar.i(tkVar);
            Object Q3 = rVar.Q();
            h8.c cVar = null;
            if (i12 || Q3 == obj) {
                Q3 = new b2.n(tkVar, vVar, cVar, 4);
                rVar.m0(Q3);
            }
            k2.s.h(c8.a0.f1343a, rVar, (r8.e) Q3);
            String str = (String) tkVar.f2221a.getValue();
            List list = jb.f1817a;
            String str2 = jb.f().f1657a;
            boolean i13 = rVar.i(tkVar);
            Object Q4 = rVar.Q();
            if (i13 || Q4 == obj) {
                Q4 = new xa(tkVar, cVar, i11);
                rVar.m0(Q4);
            }
            k2.s.g(str, str2, (r8.e) Q4, rVar);
            w5.w(F1("Search", new Object[0], null, null, 28), false, 24, null, null, s2.i.c(-1260374185, new a8.t(14, tkVar, vVar), rVar), null, s2.i.c(-1240711675, new e(7, tkVar, agVar), rVar), rVar, 12779904, 90);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new b8.b0(i10, 15);
        }
    }

    public static final void L(String str, String str2, r8.a aVar, k2.r rVar, int i10) {
        boolean z3;
        y2.r a10 = j1.q1.a();
        if ((((i10 & 896) ^ 384) > 256 && rVar.g(aVar)) || (i10 & 384) == 256) {
            z3 = true;
        } else {
            z3 = false;
        }
        Object Q = rVar.Q();
        if (z3 || Q == k2.m.f5607a) {
            Q = new r4(2, aVar);
            rVar.m0(Q);
        }
        y2.r X = w5.X(a10, false, null, null, null, (r8.a) Q, rVar, 15);
        j1.x a11 = j1.w.a(j1.j.g(8), y2.c.f9651c0, rVar, 54);
        int hashCode = Long.hashCode(rVar.T);
        k2.o1 m10 = rVar.m();
        y2.r c10 = y2.a.c(rVar, X);
        x3.h.O.getClass();
        x3.f fVar = x3.g.f9317b;
        rVar.f0();
        if (rVar.S) {
            rVar.l(fVar);
        } else {
            rVar.p0();
        }
        x3.e eVar = x3.g.f9320f;
        k2.s.D(a11, rVar, eVar);
        x3.e eVar2 = x3.g.e;
        k2.s.D(m10, rVar, eVar2);
        Integer valueOf = Integer.valueOf(hashCode);
        x3.e eVar3 = x3.g.f9321g;
        k2.s.u(rVar, valueOf, eVar3);
        x3.d dVar = x3.g.f9322h;
        k2.s.z(rVar, dVar);
        x3.e eVar4 = x3.g.f9319d;
        k2.s.D(c10, rVar, eVar4);
        y2.r f10 = d1.n.f(c3.h.a(j1.u1.m(y2.o.f9663a, 58), r1.e.f7867a), pn.b().f1924b, f3.y.f3602b);
        v3.n0 d10 = j1.q.d(y2.c.T, false);
        int hashCode2 = Long.hashCode(rVar.T);
        k2.o1 m11 = rVar.m();
        y2.r c11 = y2.a.c(rVar, f10);
        rVar.f0();
        if (rVar.S) {
            rVar.l(fVar);
        } else {
            rVar.p0();
        }
        k2.s.D(d10, rVar, eVar);
        k2.s.D(m11, rVar, eVar2);
        a1.a.q(hashCode2, rVar, eVar3, rVar, dVar);
        k2.s.D(c11, rVar, eVar4);
        w5.J(str, pn.b().f1930i, 26, null, null, rVar, 390, 24);
        rVar.q(true);
        m4.z zVar = q8.f2058a;
        w5.Q(str2, q8.j(17, q8.f2058a), 0L, null, 0, null, true, 0.0f, rVar, 1572864, 188);
        rVar.q(true);
    }

    public static final void L0(String str, String str2, String str3, r8.a aVar, k2.r rVar, int i10) {
        y2.r B = j1.d.B(w5.X(j1.u1.f5062a, false, null, null, null, aVar, rVar, 15), 0.0f, 6, 1);
        j1.p1 a10 = j1.n1.a(j1.j.g(14), y2.c.Z, rVar, 54);
        int hashCode = Long.hashCode(rVar.T);
        k2.o1 m10 = rVar.m();
        y2.r c10 = y2.a.c(rVar, B);
        x3.h.O.getClass();
        x3.f fVar = x3.g.f9317b;
        x3.b2 b2Var = rVar.f5632a;
        rVar.f0();
        if (rVar.S) {
            rVar.l(fVar);
        } else {
            rVar.p0();
        }
        x3.e eVar = x3.g.f9320f;
        k2.s.D(a10, rVar, eVar);
        x3.e eVar2 = x3.g.e;
        k2.s.D(m10, rVar, eVar2);
        Integer valueOf = Integer.valueOf(hashCode);
        x3.e eVar3 = x3.g.f9321g;
        k2.s.u(rVar, valueOf, eVar3);
        x3.d dVar = x3.g.f9322h;
        k2.s.z(rVar, dVar);
        x3.e eVar4 = x3.g.f9319d;
        k2.s.D(c10, rVar, eVar4);
        w5.K(str, pn.b().f1930i, 0.0f, rVar, i10 & 14, 4);
        if (1.0f <= 0.0d) {
            k1.a.a("invalid weight; must be greater than zero");
        }
        j1.b1 b1Var = new j1.b1(1.0f, true);
        j1.x a11 = j1.w.a(j1.j.g(2), y2.c.f9650b0, rVar, 6);
        int hashCode2 = Long.hashCode(rVar.T);
        k2.o1 m11 = rVar.m();
        y2.r c11 = y2.a.c(rVar, b1Var);
        rVar.f0();
        if (rVar.S) {
            rVar.l(fVar);
        } else {
            rVar.p0();
        }
        k2.s.D(a11, rVar, eVar);
        k2.s.D(m11, rVar, eVar2);
        a1.a.q(hashCode2, rVar, eVar3, rVar, dVar);
        k2.s.D(c11, rVar, eVar4);
        w5.Q(str2, q8.j(20, q8.f2059b), 0L, null, 0, null, false, 0.0f, rVar, 0, 252);
        w5.i(str3, null, null, 3, null, rVar, 3072, 22);
        rVar.q(true);
        rVar.q(true);
    }

    public static final void M(ab abVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        boolean z10;
        k2.r rVar2 = rVar;
        s8.j.f("m", abVar);
        of ofVar = abVar.f1444a;
        rVar2.d0(-1724064076);
        if (rVar2.g(abVar)) {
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
        if (rVar2.T(i12 & 1, z3)) {
            y2.r B = j1.d.B(j1.u1.f5062a, 0.0f, 8, 1);
            j1.p1 a10 = j1.n1.a(j1.j.g(14), y2.c.Z, rVar2, 54);
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, B);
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
            w5.K(ofVar.e, ofVar.f1995b.a(), 0.0f, rVar2, 0, 4);
            if (1.0f <= 0.0d) {
                k1.a.a("invalid weight; must be greater than zero");
            }
            j1.b1 b1Var = new j1.b1(1.0f, true);
            j1.x a11 = j1.w.a(j1.j.g(2), y2.c.f9650b0, rVar2, 6);
            int hashCode2 = Long.hashCode(rVar2.T);
            k2.o1 m11 = rVar2.m();
            y2.r c11 = y2.a.c(rVar2, b1Var);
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
            String b10 = ofVar.b();
            m4.z zVar = q8.f2058a;
            w5.Q(b10, q8.j(20, q8.f2059b), 0L, null, 1, null, false, 0.0f, rVar, 24576, 236);
            y0 y0Var = y0.f2389a;
            String d10 = y0.d(ofVar);
            String h6 = h7.h(abVar.f1445b);
            String a12 = ofVar.a();
            String str = ofVar.f2000h;
            if (str.length() == 0) {
                str = null;
            }
            w5.i(d8.o.n0(d8.l.f0(new String[]{d10, h6, a12, str}), ", ", null, null, null, 62), null, q8.e(), 2, null, rVar, 3072, 18);
            rVar2 = rVar;
            rVar2.q(true);
            nb nbVar = nb.f1948a;
            if (((Set) nb.e.getValue()).contains(ofVar.f1994a)) {
                rVar2.c0(1270258810);
                z10 = false;
                w5.J("exclamationmark.triangle.fill", pn.b().f1931j, 0.0f, null, F1("Damaged file", new Object[0], null, null, 28), rVar, 6, 12);
                rVar2 = rVar;
            } else {
                z10 = false;
                rVar2.c0(723388562);
            }
            rVar2.q(z10);
            rVar2.q(true);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new a9.v(abVar, i10, 8);
        }
    }

    public static final void M0(int i10, k2.r rVar) {
        boolean z3;
        rVar.d0(1440679173);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            w5.w(F1("Settings", new Object[0], null, null, 28), true, 0.0f, null, null, null, null, x5.F, rVar, 12582960, 124);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new re(i10, 25);
        }
    }

    public static final void N(int i10, k2.r rVar) {
        boolean z3;
        rVar.d0(-667428609);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            Object Q = rVar.Q();
            k2.f fVar = k2.m.f5607a;
            if (Q == fVar) {
                Q = k2.s.x(null);
                rVar.m0(Q);
            }
            k2.z0 z0Var = (k2.z0) Q;
            ag agVar = (ag) rVar.k(w5.f2323a);
            String F1 = F1("On this phone", new Object[0], null, null, 28);
            boolean g5 = rVar.g(agVar);
            Object Q2 = rVar.Q();
            if (g5 || Q2 == fVar) {
                Q2 = new b1.k0(15, agVar, z0Var);
                rVar.m0(Q2);
            }
            w5.s(F1, true, null, null, null, null, (r8.c) Q2, rVar, 48, 124);
            ab abVar = (ab) z0Var.getValue();
            if (abVar == null) {
                rVar.c0(-1960286664);
            } else {
                rVar.c0(-1960286663);
                Object Q3 = rVar.Q();
                if (Q3 == fVar) {
                    Q3 = new t6(z0Var, 10);
                    rVar.m0(Q3);
                }
                x5.m(abVar, (r8.a) Q3, rVar, 48);
            }
            rVar.q(false);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new b8.b0(i10, 21);
        }
    }

    public static final void N0(vk vkVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        rVar.d0(2138391595);
        if (rVar.i(vkVar)) {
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
            w5.w(F1(vkVar.f2311b, new Object[0], null, null, 28), true, 0, null, null, null, null, s2.i.c(-460192089, new e(11, vkVar, (ag) rVar.k(w5.f2323a)), rVar), rVar, 12583344, 120);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new a9.v(vkVar, i10, 9);
        }
    }

    public static final void O(int i10, k2.r rVar) {
        boolean z3;
        boolean z10;
        x3.d dVar;
        x3.e eVar;
        x3.e eVar2;
        String str;
        x3.e eVar3;
        x3.e eVar4;
        String F1;
        String str2;
        k2.r rVar2 = rVar;
        rVar2.d0(1812001195);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i10 & 1, z3)) {
            fe feVar = fe.f1630a;
            sd k10 = fe.k();
            if (k10 == null) {
                k2.t1 u10 = rVar2.u();
                if (u10 != null) {
                    u10.f5679d = new re(i10, 5);
                    return;
                }
                return;
            }
            String str3 = k10.e;
            if (str3 != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean i11 = rVar2.i(k10);
            Object Q = rVar2.Q();
            if (i11 || Q == k2.m.f5607a) {
                Q = new a0.a(26, k10);
                rVar2.m0(Q);
            }
            y2.o oVar = y2.o.f9663a;
            y2.r B = j1.d.B(j1.u1.f(d1.n.f(w5.X(oVar, z10, null, null, null, (r8.a) Q, rVar2, 14), k1(), r1.e.f7867a), 50), 16, 0.0f, 2);
            j1.p1 a10 = j1.n1.a(j1.j.g(10), y2.c.Z, rVar2, 54);
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, B);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar);
            } else {
                rVar2.p0();
            }
            x3.e eVar5 = x3.g.f9320f;
            k2.s.D(a10, rVar2, eVar5);
            x3.e eVar6 = x3.g.e;
            k2.s.D(m10, rVar2, eVar6);
            Integer valueOf = Integer.valueOf(hashCode);
            x3.e eVar7 = x3.g.f9321g;
            k2.s.u(rVar2, valueOf, eVar7);
            x3.d dVar2 = x3.g.f9322h;
            k2.s.z(rVar2, dVar2);
            x3.e eVar8 = x3.g.f9319d;
            k2.s.D(c10, rVar2, eVar8);
            if (str3 == null) {
                rVar2.c0(-401974982);
                eVar = eVar7;
                dVar = dVar2;
                eVar2 = eVar8;
                w5.F(18, 0L, null, rVar, 6, 6);
                rVar2 = rVar;
                rVar2.q(false);
                eVar3 = eVar6;
                str = str3;
                eVar4 = eVar5;
            } else {
                dVar = dVar2;
                eVar = eVar7;
                eVar2 = eVar8;
                rVar2.c0(-401974396);
                str = str3;
                eVar3 = eVar6;
                eVar4 = eVar5;
                w5.J("exclamationmark.triangle.fill", pn.b().f1931j, 20, null, null, rVar2, 390, 24);
                rVar2.q(false);
            }
            j1.x a11 = j1.w.a(j1.j.f5013c, y2.c.f9650b0, rVar2, 0);
            int hashCode2 = Long.hashCode(rVar2.T);
            k2.o1 m11 = rVar2.m();
            y2.r c11 = y2.a.c(rVar2, oVar);
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar);
            } else {
                rVar2.p0();
            }
            k2.s.D(a11, rVar2, eVar4);
            k2.s.D(m11, rVar2, eVar3);
            a1.a.q(hashCode2, rVar2, eVar, rVar2, dVar);
            k2.s.D(c11, rVar2, eVar2);
            w5.Q(k10.f2174a.f10011b, q8.j(17, q8.f2059b), 0L, null, 1, null, false, 0.0f, rVar, 24576, 236);
            if (str == null) {
                if (k10.f2175b) {
                    str2 = F1("Photos, ", new Object[0], null, null, 28);
                } else {
                    str2 = BuildConfig.FLAVOR;
                }
                F1 = F1("{0}{1} of {2}", new Object[]{str2, h7.h(k10.f2176c), h7.h(k10.f2177d)}, null, null, 28);
            } else {
                F1 = F1("Paused. Tap to retry", new Object[0], null, null, 28);
            }
            w5.Q(F1, q8.b(11, false), pn.b().f1927f, null, 1, null, false, 0.0f, rVar, 24576, 232);
            rVar2 = rVar;
            rVar2.q(true);
            rVar2.q(true);
        } else {
            rVar2.W();
        }
        k2.t1 u11 = rVar2.u();
        if (u11 != null) {
            u11.f5679d = new re(i10, 6);
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public static final void O0(com.oxprobabillity.hardtack.r9 r43, r8.a r44, k2.r r45, int r46) {
        /*
            Method dump skipped, instructions count: 1200
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.e9.O0(com.oxprobabillity.hardtack.r9, r8.a, k2.r, int):void");
    }

    public static final void P(int i10, k2.r rVar) {
        boolean z3;
        Object obj;
        String str;
        y2.h hVar = y2.c.f9650b0;
        rVar.d0(1053709719);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            float f10 = 16;
            j1.x a10 = j1.w.a(j1.j.g(f10), hVar, rVar, 6);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.o oVar = y2.o.f9663a;
            y2.r c10 = y2.a.c(rVar, oVar);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar);
            } else {
                rVar.p0();
            }
            x3.e eVar = x3.g.f9320f;
            k2.s.D(a10, rVar, eVar);
            x3.e eVar2 = x3.g.e;
            k2.s.D(m10, rVar, eVar2);
            Integer valueOf = Integer.valueOf(hashCode);
            x3.e eVar3 = x3.g.f9321g;
            k2.s.u(rVar, valueOf, eVar3);
            x3.d dVar = x3.g.f9322h;
            k2.s.z(rVar, dVar);
            x3.e eVar4 = x3.g.f9319d;
            k2.s.D(c10, rVar, eVar4);
            j1.d0 d0Var = j1.u1.f5062a;
            long j7 = pn.b().f1924b;
            k2.v2 v2Var = w5.f2323a;
            float f11 = 4;
            y2.r A = j1.d.A(w5.S(d0Var, j7, jf.f1826b), f10, f11);
            j1.x a11 = j1.w.a(j1.j.f5013c, hVar, rVar, 0);
            int hashCode2 = Long.hashCode(rVar.T);
            k2.o1 m11 = rVar.m();
            y2.r c11 = y2.a.c(rVar, A);
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar);
            } else {
                rVar.p0();
            }
            k2.s.D(a11, rVar, eVar);
            k2.s.D(m11, rVar, eVar2);
            a1.a.q(hashCode2, rVar, eVar3, rVar, dVar);
            k2.s.D(c11, rVar, eVar4);
            String F1 = F1("Same as the phone", new Object[0], null, null, 28);
            Iterator it = jb.f1817a.iterator();
            while (true) {
                if (it.hasNext()) {
                    obj = it.next();
                    String str2 = ((eb) obj).f1584a;
                    List list = jb.f1817a;
                    if (str2.equals(jb.g())) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            eb ebVar = (eb) obj;
            if (ebVar != null) {
                str = ebVar.f1585b;
            } else {
                str = "English";
            }
            Q(null, F1, str, rVar, 6);
            rVar.q(true);
            y2.r A2 = j1.d.A(w5.S(j1.u1.f5062a, pn.b().f1924b, jf.f1826b), f10, f11);
            j1.x a12 = j1.w.a(j1.j.f5013c, hVar, rVar, 0);
            int hashCode3 = Long.hashCode(rVar.T);
            k2.o1 m12 = rVar.m();
            y2.r c12 = y2.a.c(rVar, A2);
            x3.h.O.getClass();
            x3.f fVar2 = x3.g.f9317b;
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar2);
            } else {
                rVar.p0();
            }
            k2.s.D(a12, rVar, x3.g.f9320f);
            k2.s.D(m12, rVar, x3.g.e);
            k2.s.u(rVar, Integer.valueOf(hashCode3), x3.g.f9321g);
            k2.s.z(rVar, x3.g.f9322h);
            k2.s.D(c12, rVar, x3.g.f9319d);
            rVar.c0(-1737769);
            int i11 = 0;
            for (Object obj2 : jb.f1817a) {
                int i12 = i11 + 1;
                if (i11 >= 0) {
                    eb ebVar2 = (eb) obj2;
                    Q(ebVar2.f1584a, ebVar2.f1585b, F1(ebVar2.f1586c, new Object[0], "language", null, 24), rVar, 0);
                    if (i11 < z.c.v(jb.f1817a)) {
                        rVar.c0(108089538);
                        w5.r(0.0f, rVar, 0, 1);
                    } else {
                        rVar.c0(-944185850);
                    }
                    rVar.q(false);
                    i11 = i12;
                } else {
                    z.c.P();
                    throw null;
                }
            }
            rVar.q(false);
            rVar.q(true);
            String F12 = F1("Guides, tools and buttons change at once, no internet needed. Books keep the language they were written in: choose it in Settings, Language of books.", new Object[0], null, null, 28);
            y2.r B = j1.d.B(oVar, f11, 0.0f, 2);
            m4.z zVar = q8.f2058a;
            w5.i(F12, B, q8.e(), 0, null, rVar, 48, 24);
            rVar.q(true);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new re(i10, 27);
        }
    }

    public static final void P0(int i10, k2.r rVar) {
        boolean z3;
        k2.r rVar2;
        rVar.d0(1301952121);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            rVar2 = rVar;
            w5.O(sn.Z, 0.0f, null, x5.f2369r, rVar2, 3078, 6);
        } else {
            rVar2 = rVar;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new re(i10, 11);
        }
    }

    public static final void Q(String str, String str2, String str3, k2.r rVar, int i10) {
        boolean z3;
        boolean z10;
        boolean z11 = false;
        List list = jb.f1817a;
        if (str != null ? !(!((Boolean) jb.f1821f.getValue()).booleanValue() || !jb.f().f1657a.equals(str)) : !((Boolean) jb.f1821f.getValue()).booleanValue()) {
            z3 = true;
        } else {
            z3 = false;
        }
        j1.d0 d0Var = j1.u1.f5062a;
        if ((((i10 & 14) ^ 6) > 4 && rVar.g(str)) || (i10 & 6) == 4) {
            z10 = true;
        } else {
            z10 = false;
        }
        Object Q = rVar.Q();
        k2.f fVar = k2.m.f5607a;
        if (z10 || Q == fVar) {
            Q = new v(15, str, z11);
            rVar.m0(Q);
        }
        y2.r X = w5.X(d0Var, false, null, null, null, (r8.a) Q, rVar, 15);
        boolean h6 = rVar.h(z3);
        Object Q2 = rVar.Q();
        if (h6 || Q2 == fVar) {
            Q2 = new h(7, z3);
            rVar.m0(Q2);
        }
        y2.r b10 = f4.p.b(X, false, (r8.c) Q2);
        if (str == null) {
            str = "phone";
        }
        y2.r B = j1.d.B(j1.u1.h(w5.V(b10, "language-".concat(str)), 52, 0.0f, 2), 0.0f, 6, 1);
        j1.p1 a10 = j1.n1.a(j1.j.g(12), y2.c.Z, rVar, 54);
        int hashCode = Long.hashCode(rVar.T);
        k2.o1 m10 = rVar.m();
        y2.r c10 = y2.a.c(rVar, B);
        x3.h.O.getClass();
        x3.f fVar2 = x3.g.f9317b;
        rVar.f0();
        if (rVar.S) {
            rVar.l(fVar2);
        } else {
            rVar.p0();
        }
        x3.e eVar = x3.g.f9320f;
        k2.s.D(a10, rVar, eVar);
        x3.e eVar2 = x3.g.e;
        k2.s.D(m10, rVar, eVar2);
        Integer valueOf = Integer.valueOf(hashCode);
        x3.e eVar3 = x3.g.f9321g;
        k2.s.u(rVar, valueOf, eVar3);
        x3.d dVar = x3.g.f9322h;
        k2.s.z(rVar, dVar);
        x3.e eVar4 = x3.g.f9319d;
        k2.s.D(c10, rVar, eVar4);
        if (1.0f <= 0.0d) {
            k1.a.a("invalid weight; must be greater than zero");
        }
        j1.b1 b1Var = new j1.b1(1.0f, true);
        j1.x a11 = j1.w.a(j1.j.f5013c, y2.c.f9650b0, rVar, 0);
        int hashCode2 = Long.hashCode(rVar.T);
        k2.o1 m11 = rVar.m();
        y2.r c11 = y2.a.c(rVar, b1Var);
        rVar.f0();
        if (rVar.S) {
            rVar.l(fVar2);
        } else {
            rVar.p0();
        }
        k2.s.D(a11, rVar, eVar);
        k2.s.D(m11, rVar, eVar2);
        a1.a.q(hashCode2, rVar, eVar3, rVar, dVar);
        k2.s.D(c11, rVar, eVar4);
        w5.Q(str2, null, 0L, null, 0, null, false, 0.0f, rVar, 0, 254);
        k2.r rVar2 = rVar;
        if (!s8.j.b(str3, str2)) {
            rVar2.c0(479375761);
            m4.z zVar = q8.f2058a;
            w5.i(str3, null, q8.e(), 0, null, rVar, 0, 26);
            rVar2 = rVar;
        } else {
            rVar2.c0(1975770730);
        }
        rVar2.q(false);
        rVar2.q(true);
        if (z3) {
            rVar2.c0(206486145);
            w5.J("checkmark", pn.b().f1930i, 0.0f, null, null, rVar2, 6, 28);
        } else {
            rVar2.c0(2106132992);
        }
        rVar2.q(false);
        rVar2.q(true);
    }

    public static final void Q0(String str, long j7, k2.r rVar, int i10) {
        int i11;
        int i12;
        boolean z3;
        s8.j.f("t", str);
        rVar.d0(1018415436);
        if (rVar.g(str)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i13 = i11 | i10;
        if (rVar.f(j7)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i14 = i13 | i12;
        if ((i14 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i14 & 1, z3)) {
            m4.z zVar = q8.f2058a;
            w5.Q(str, i4.p0.a(q8.d(), 0L, 0L, q8.f2058a, null, 0L, null, 0, 0, 0L, null, 16777211), j7, j1.d.A(d1.n.f(c3.h.a(y2.o.f9663a, r1.e.f7867a), f3.s.b(0.13f, j7), f3.y.f3602b), 9, 4), 2, null, false, 0.0f, rVar, (i14 & 14) | 24576 | ((i14 << 3) & 896), 224);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new ac(j7, i10, str);
        }
    }

    public static final void R(int i10, k2.r rVar) {
        boolean z3;
        rVar.d0(-1576658128);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            w5.w(F1("App language", new Object[0], null, null, 28), false, 0.0f, null, null, null, null, x5.G, rVar, 12582912, 126);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new re(i10, 24);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0310, code lost:
    
        if (r4 == r3) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x022d, code lost:
    
        if (r11 == r7) goto L52;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [int] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void R0(final boolean r45, final r8.c r46, r8.a r47, k2.r r48, final int r49) {
        /*
            Method dump skipped, instructions count: 1090
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.e9.R0(boolean, r8.c, r8.a, k2.r, int):void");
    }

    public static final void S(float f10, float f11, s2.d dVar, k2.r rVar, int i10) {
        int i11;
        int i12;
        boolean z3;
        boolean z10;
        rVar.d0(-1817672483);
        if (rVar.d(f10)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i13 = i11 | i10;
        if (rVar.d(f11)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i14 = i13 | i12;
        boolean z11 = false;
        if ((i14 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i14 & 1, z3)) {
            if ((i14 & 14) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            if ((i14 & 112) == 32) {
                z11 = true;
            }
            boolean z12 = z10 | z11;
            Object Q = rVar.Q();
            if (z12 || Q == k2.m.f5607a) {
                Q = new jc(f10, f11, 0);
                rVar.m0(Q);
            }
            v3.n0 n0Var = (v3.n0) Q;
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
            k2.s.D(n0Var, rVar, x3.g.f9320f);
            k2.s.D(m10, rVar, x3.g.e);
            k2.s.u(rVar, Integer.valueOf(hashCode), x3.g.f9321g);
            k2.s.z(rVar, x3.g.f9322h);
            k2.s.D(c10, rVar, x3.g.f9319d);
            dVar.e(rVar, 6);
            rVar.q(true);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new cc(f10, f11, dVar, i10, 0);
        }
    }

    public static final void S0(int i10, k2.r rVar) {
        boolean z3;
        k2.r rVar2;
        rVar.d0(818083667);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            rVar2 = rVar;
            w5.O(sn.V, 0.0f, null, x5.J, rVar2, 3078, 6);
        } else {
            rVar2 = rVar;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new xk(i10, 0);
        }
    }

    public static final void T(int i10, k2.r rVar) {
        boolean z3;
        k2.r rVar2;
        rVar.d0(1584747713);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            rVar2 = rVar;
            w5.O(sn.f2183c0, 0.0f, null, x5.f2371t, rVar2, 3078, 6);
        } else {
            rVar2 = rVar;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new re(i10, 7);
        }
    }

    public static final void T0(int i10, k2.r rVar) {
        boolean z3;
        k2.r rVar2;
        int i11;
        int i12;
        String F1;
        String F12;
        float f10;
        long j7;
        k2.r rVar3 = rVar;
        rVar3.d0(1095325610);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar3.T(i10 & 1, z3)) {
            j1.d0 d0Var = j1.u1.f5064c;
            long j9 = pn.b().f1923a;
            f3.k0 k0Var = f3.y.f3602b;
            y2.r F = j1.d.F(d1.n.f(d0Var, j9, k0Var));
            j1.x a10 = j1.w.a(j1.j.f5013c, y2.c.f9651c0, rVar3, 48);
            int hashCode = Long.hashCode(rVar3.T);
            k2.o1 m10 = rVar3.m();
            y2.r c10 = y2.a.c(rVar3, F);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar3.f0();
            if (rVar3.S) {
                rVar3.l(fVar);
            } else {
                rVar3.p0();
            }
            x3.e eVar = x3.g.f9320f;
            k2.s.D(a10, rVar3, eVar);
            x3.e eVar2 = x3.g.e;
            k2.s.D(m10, rVar3, eVar2);
            Integer valueOf = Integer.valueOf(hashCode);
            x3.e eVar3 = x3.g.f9321g;
            k2.s.u(rVar3, valueOf, eVar3);
            x3.d dVar = x3.g.f9322h;
            k2.s.z(rVar3, dVar);
            x3.e eVar4 = x3.g.f9319d;
            k2.s.D(c10, rVar3, eVar4);
            fo foVar = fo.P;
            Object Q = rVar3.Q();
            k2.f fVar2 = k2.m.f5607a;
            Object obj = Q;
            if (Q == fVar2) {
                fo[] foVarArr = {go.d()};
                rVar3.m0(foVarArr);
                obj = foVarArr;
            }
            fo[] foVarArr2 = (fo[]) obj;
            int ordinal = go.d().ordinal();
            if (1 <= ordinal && ordinal < 7) {
                foVarArr2[0] = go.d();
            }
            fo foVar2 = foVarArr2[0];
            float f11 = 12;
            y2.r B = j1.d.B(j1.u1.f5062a, f11, 0.0f, 2);
            j1.p1 a11 = j1.n1.a(j1.j.f5016g, y2.c.Z, rVar3, 54);
            int hashCode2 = Long.hashCode(rVar3.T);
            k2.o1 m11 = rVar3.m();
            y2.r c11 = y2.a.c(rVar3, B);
            rVar3.f0();
            if (rVar3.S) {
                rVar3.l(fVar);
            } else {
                rVar3.p0();
            }
            k2.s.D(a11, rVar3, eVar);
            k2.s.D(m11, rVar3, eVar2);
            a1.a.q(hashCode2, rVar3, eVar3, rVar3, dVar);
            k2.s.D(c11, rVar3, eVar4);
            String F13 = F1("Back", new Object[0], null, null, 28);
            float f12 = 30;
            y2.o oVar = y2.o.f9663a;
            y2.r V = w5.V(oVar, "onboarding-back");
            Object Q2 = rVar3.Q();
            if (Q2 == fVar2) {
                Q2 = new pe(12);
                rVar3.m0(Q2);
            }
            w5.n("chevron.left", F13, 0L, 0.0f, 0L, false, f12, V, (r8.a) Q2, rVar, 102236166, 60);
            String F14 = F1("Step {0} of {1}", new Object[]{Integer.valueOf(foVar2.ordinal()), 6}, null, null, 28);
            boolean g5 = rVar.g(F14);
            Object Q3 = rVar.Q();
            if (g5 || Q3 == fVar2) {
                Q3 = new x2(F14, 5);
                rVar.m0(Q3);
            }
            y2.r a12 = f4.p.a(oVar, (r8.c) Q3);
            j1.p1 a13 = j1.n1.a(j1.j.g(7), y2.c.Y, rVar, 6);
            int hashCode3 = Long.hashCode(rVar.T);
            k2.o1 m12 = rVar.m();
            y2.r c12 = y2.a.c(rVar, a12);
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar);
            } else {
                rVar.p0();
            }
            k2.s.D(a13, rVar, eVar);
            k2.s.D(m12, rVar, eVar2);
            a1.a.q(hashCode3, rVar, eVar3, rVar, dVar);
            k2.s.D(c12, rVar, eVar4);
            rVar.c0(-1112619787);
            int i13 = 1;
            while (true) {
                i11 = 22;
                if (i13 >= 7) {
                    break;
                }
                if (i13 == foVar2.ordinal()) {
                    f10 = 22;
                } else {
                    f10 = 9;
                }
                k2.u2 a14 = b1.h.a(f10, null, rVar, 384, 10);
                if (i13 <= foVar2.ordinal()) {
                    j7 = pn.b().f1928g;
                } else {
                    j7 = pn.b().f1925c;
                }
                j1.q.a(d1.n.f(c3.h.a(j1.u1.n(oVar, ((u4.f) a14.getValue()).P, 9), r1.e.f7867a), ((f3.s) a1.m1.a(j7, null, "dot", rVar, 384, 10).getValue()).f3588a, k0Var), rVar, 0);
                i13++;
            }
            rVar.q(false);
            rVar.q(true);
            y2.r r4 = j1.u1.r(j1.u1.h(oVar, 44, 0.0f, 2), 46, 0.0f, 2);
            Object Q4 = rVar.Q();
            if (Q4 == fVar2) {
                i12 = 13;
                Q4 = new pe(i12);
                rVar.m0(Q4);
            } else {
                i12 = 13;
            }
            y2.r B2 = j1.d.B(w5.V(w5.X(r4, false, null, null, null, (r8.a) Q4, rVar, 15), "onboarding-skip"), 8, 0.0f, 2);
            v3.n0 d10 = j1.q.d(y2.c.T, false);
            int hashCode4 = Long.hashCode(rVar.T);
            k2.o1 m13 = rVar.m();
            y2.r c13 = y2.a.c(rVar, B2);
            x3.h.O.getClass();
            x3.f fVar3 = x3.g.f9317b;
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar3);
            } else {
                rVar.p0();
            }
            k2.s.D(d10, rVar, x3.g.f9320f);
            k2.s.D(m13, rVar, x3.g.e);
            k2.s.u(rVar, Integer.valueOf(hashCode4), x3.g.f9321g);
            k2.s.z(rVar, x3.g.f9322h);
            k2.s.D(c13, rVar, x3.g.f9319d);
            if (go.c()) {
                F1 = F1("Close", new Object[0], null, null, 28);
            } else {
                F1 = F1("Skip", new Object[0], null, null, 28);
            }
            m4.z zVar = q8.f2058a;
            w5.Q(F1, q8.j(19, q8.f2058a), pn.b().f1927f, null, 0, null, false, 0.0f, rVar, 0, 248);
            rVar.q(true);
            rVar.q(true);
            if (1.0f <= 0.0d) {
                k1.a.a("invalid weight; must be greater than zero");
            }
            float f13 = 700;
            y2.r r10 = j1.u1.r(new j1.b1(1.0f, true), 0.0f, f13, 1);
            Object Q5 = rVar.Q();
            if (Q5 == fVar2) {
                Q5 = new vc(i11);
                rVar.m0(Q5);
            }
            a1.p.b(foVar2, r10, (r8.c) Q5, null, "tour", null, x5.f2376y, rVar, 1597824, 40);
            if (foVar2 != fo.S) {
                F12 = F1("Next", new Object[0], null, null, 28);
            } else if (go.c()) {
                F12 = F1("Done", new Object[0], null, null, 28);
            } else {
                F12 = F1("Choose what to download", new Object[0], null, null, 28);
            }
            String str = F12;
            y2.r V2 = w5.V(j1.d.D(j1.d.B(j1.u1.r(oVar, 0.0f, f13, 1), 20, 0.0f, 2), 0.0f, 4, 0.0f, f11, 5), "onboarding-next");
            Object Q6 = rVar.Q();
            if (Q6 == fVar2) {
                Q6 = new pe(14);
                rVar.m0(Q6);
            }
            w5.d(str, null, 0L, 0L, false, false, false, null, V2, (r8.a) Q6, rVar, 805306368, 254);
            k2.r rVar4 = rVar;
            rVar4.q(true);
            rVar2 = rVar4;
        } else {
            rVar3.W();
            rVar2 = rVar3;
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new re(i10, 13);
        }
    }

    public static final void U(int i10, k2.r rVar) {
        boolean z3;
        Object obj;
        rVar.d0(-1378772194);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            ag agVar = (ag) rVar.k(w5.f2323a);
            Object Q = rVar.Q();
            Object obj2 = k2.m.f5607a;
            if (Q == obj2) {
                Q = k2.s.x(null);
                rVar.m0(Q);
            }
            k2.z0 z0Var = (k2.z0) Q;
            Object Q2 = rVar.Q();
            if (Q2 == obj2) {
                Q2 = k2.s.x(Boolean.FALSE);
                rVar.m0(Q2);
            }
            k2.z0 z0Var2 = (k2.z0) Q2;
            Object bVar = new g.b(0);
            Object Q3 = rVar.Q();
            if (Q3 == obj2) {
                Q3 = new dc(z0Var2, z0Var, 0);
                rVar.m0(Q3);
            }
            k2.s.B(bVar, rVar);
            Object B = k2.s.B((r8.c) Q3, rVar);
            Object[] objArr = new Object[0];
            Object Q4 = rVar.Q();
            if (Q4 == obj2) {
                Q4 = new b1.v1(1);
                rVar.m0(Q4);
            }
            Object obj3 = (String) v2.m.c(objArr, (r8.a) Q4, rVar, 48);
            f.g gVar = (f.g) rVar.k(c.i.f1171a);
            if (gVar == null) {
                rVar.c0(1213380307);
                Object obj4 = (Context) rVar.k(y3.k0.f9746b);
                while (true) {
                    if (obj4 instanceof ContextWrapper) {
                        if (obj4 instanceof f.g) {
                            break;
                        } else {
                            obj4 = ((ContextWrapper) obj4).getBaseContext();
                        }
                    } else {
                        obj4 = null;
                        break;
                    }
                }
                gVar = (f.g) obj4;
            } else {
                rVar.c0(1213379439);
            }
            rVar.q(false);
            if (gVar != null) {
                Object obj5 = ((b.l) gVar).X;
                Object Q5 = rVar.Q();
                if (Q5 == obj2) {
                    Q5 = new Object();
                    rVar.m0(Q5);
                }
                c.a aVar = (c.a) Q5;
                Object Q6 = rVar.Q();
                if (Q6 == obj2) {
                    Q6 = new c.k(aVar);
                    rVar.m0(Q6);
                }
                c.k kVar = (c.k) Q6;
                boolean i11 = rVar.i(aVar) | rVar.i(obj5) | rVar.g(obj3) | rVar.i(bVar) | rVar.g(B);
                Object Q7 = rVar.Q();
                if (!i11 && Q7 != obj2) {
                    obj = obj5;
                } else {
                    Q7 = new b2.a(aVar, obj5, obj3, bVar, B, 1);
                    obj = obj5;
                    rVar.m0(Q7);
                }
                r8.c cVar = (r8.c) Q7;
                boolean g5 = rVar.g(bVar) | rVar.g(obj) | rVar.g(obj3);
                Object Q8 = rVar.Q();
                if (g5 || Q8 == obj2) {
                    Q8 = new k2.g0(cVar);
                    rVar.m0(Q8);
                }
                w5.w(F1("Library", new Object[0], null, null, 28), false, 26, null, null, null, null, s2.i.c(855919138, new c6((Object) agVar, (Object) kVar, z0Var2, 3), rVar), rVar, 12583296, 122);
                String F1 = F1("Can't add this file", new Object[0], null, null, 28);
                String str = (String) z0Var.getValue();
                Object Q9 = rVar.Q();
                if (Q9 == obj2) {
                    Q9 = new t6(z0Var, 17);
                    rVar.m0(Q9);
                }
                w5.L(F1, str, (r8.a) Q9, rVar, 384);
            } else {
                throw new IllegalStateException("No ActivityResultRegistryOwner was provided via LocalActivityResultRegistryOwner");
            }
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new b8.b0(i10, 24);
        }
    }

    public static final void U0(int i10, int i11, k2.r rVar, boolean z3) {
        int i12;
        int i13;
        boolean z10;
        rVar.d0(-1293244363);
        int i14 = i11 & 1;
        if (i14 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            if (rVar.h(z3)) {
                i13 = 4;
            } else {
                i13 = 2;
            }
            i12 = i13 | i10;
        } else {
            i12 = i10;
        }
        boolean z11 = false;
        if ((i12 & 3) != 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar.T(i12 & 1, z10)) {
            if (i14 != 0) {
                z3 = false;
            }
            if ((i12 & 14) == 4) {
                z11 = true;
            }
            Object Q = rVar.Q();
            if (z11 || Q == k2.m.f5607a) {
                Q = new h(4, z3);
                rVar.m0(Q);
            }
            k2.s.d(c8.a0.f1343a, (r8.c) Q, rVar);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new sc(i10, i11, 0, z3);
        }
    }

    public static final void V(int i10, k2.r rVar) {
        boolean z3;
        rVar.d0(-1802997002);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            w5.w(F1("Sources and licenses", new Object[0], null, null, 28), false, 0.0f, null, null, null, null, x5.H, rVar, 12582912, 126);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new re(i10, 26);
        }
    }

    public static final void V0(int i10, k2.r rVar) {
        boolean z3;
        k2.r rVar2;
        rVar.d0(-1090009431);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            rVar2 = rVar;
            w5.O(sn.W, 12, null, x5.K, rVar2, 3126, 4);
        } else {
            rVar2 = rVar;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new re(i10, 28);
        }
    }

    public static final void W(int i10, k2.r rVar) {
        boolean z3;
        k2.r rVar2;
        rVar.d0(-1451488965);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            rVar2 = rVar;
            w5.O(sn.f2184d0, 0.0f, null, x5.f2372u, rVar2, 3078, 6);
        } else {
            rVar2 = rVar;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new re(i10, 8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void W0(d3.l r9, com.oxprobabillity.hardtack.dk r10) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.e9.W0(d3.l, com.oxprobabillity.hardtack.dk):void");
    }

    public static final void X(int i10, k2.r rVar) {
        boolean z3;
        k2.r rVar2;
        k2.t1 u10;
        b8.b0 b0Var;
        rVar.d0(-18370003);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            uk.f2252a.getClass();
            if (((Boolean) uk.H.u(uk.f2253b[31])).booleanValue()) {
                u10 = rVar.u();
                if (u10 != null) {
                    b0Var = new b8.b0(i10, 26);
                    u10.f5679d = b0Var;
                }
                return;
            }
            rVar2 = rVar;
            w5.e(w5.V(y2.o.f9663a, "maker-card"), 0L, 14, x5.f2362k, rVar2, 3456, 2);
        } else {
            rVar2 = rVar;
            rVar2.W();
        }
        u10 = rVar2.u();
        if (u10 != null) {
            b0Var = new b8.b0(i10, 27);
            u10.f5679d = b0Var;
        }
    }

    public static final String X0(long j7) {
        List list = jb.f1817a;
        RelativeDateTimeFormatter relativeDateTimeFormatter = RelativeDateTimeFormatter.getInstance(jb.f().f1658b);
        long max = Math.max(0L, System.currentTimeMillis() - j7) / 1000;
        if (max < 60) {
            String format = relativeDateTimeFormatter.format(RelativeDateTimeFormatter.Direction.PLAIN, RelativeDateTimeFormatter.AbsoluteUnit.NOW);
            s8.j.e("format(...)", format);
            return format;
        }
        if (max < 3600) {
            String format2 = relativeDateTimeFormatter.format(max / 60, RelativeDateTimeFormatter.Direction.LAST, RelativeDateTimeFormatter.RelativeUnit.MINUTES);
            s8.j.e("ago$past(...)", format2);
            return format2;
        }
        if (max < 86400) {
            String format3 = relativeDateTimeFormatter.format(max / 3600, RelativeDateTimeFormatter.Direction.LAST, RelativeDateTimeFormatter.RelativeUnit.HOURS);
            s8.j.e("ago$past(...)", format3);
            return format3;
        }
        if (max < 2592000) {
            String format4 = relativeDateTimeFormatter.format(max / 86400, RelativeDateTimeFormatter.Direction.LAST, RelativeDateTimeFormatter.RelativeUnit.DAYS);
            s8.j.e("ago$past(...)", format4);
            return format4;
        }
        if (max < 31536000) {
            String format5 = relativeDateTimeFormatter.format(max / 2592000, RelativeDateTimeFormatter.Direction.LAST, RelativeDateTimeFormatter.RelativeUnit.MONTHS);
            s8.j.e("ago$past(...)", format5);
            return format5;
        }
        String format6 = relativeDateTimeFormatter.format(max / 31536000, RelativeDateTimeFormatter.Direction.LAST, RelativeDateTimeFormatter.RelativeUnit.YEARS);
        s8.j.e("ago$past(...)", format6);
        return format6;
    }

    public static final void Y(int i10, k2.r rVar) {
        boolean z3;
        k2.r rVar2 = rVar;
        rVar2.d0(-625563573);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i11 = 28;
        if (rVar2.T(i10 & 1, z3)) {
            j1.d0 d0Var = j1.u1.f5062a;
            Object Q = rVar2.Q();
            if (Q == k2.m.f5607a) {
                Q = new g9(23);
                rVar2.m0(Q);
            }
            y2.r B = j1.d.B(w5.V(w5.X(d0Var, false, null, null, null, (r8.a) Q, rVar2, 15), "maker-row"), 0.0f, 10, 1);
            j1.p1 a10 = j1.n1.a(j1.j.g(14), y2.c.Z, rVar2, 54);
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, B);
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
            z(40, rVar2, 6, 0);
            if (1.0f <= 0.0d) {
                k1.a.a("invalid weight; must be greater than zero");
            }
            j1.b1 b1Var = new j1.b1(1.0f, true);
            j1.x a11 = j1.w.a(j1.j.f5013c, y2.c.f9650b0, rVar2, 0);
            int hashCode2 = Long.hashCode(rVar2.T);
            k2.o1 m11 = rVar2.m();
            y2.r c11 = y2.a.c(rVar2, b1Var);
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
            w5.Q(F1("Made by {0}", new Object[]{"0xProbability"}, null, null, 28), null, 0L, null, 0, null, false, 0.0f, rVar, 0, 254);
            String F1 = F1("{0} on X", new Object[]{"@0xProbabillity"}, null, null, 28);
            m4.z zVar = q8.f2058a;
            w5.i(F1, null, q8.e(), 0, null, rVar, 0, 26);
            rVar2 = rVar;
            rVar2.q(true);
            w5.J("chevron.right", pn.b().f1927f, 20, null, null, rVar2, 390, 24);
            rVar2.q(true);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new b8.b0(i10, i11);
        }
    }

    public static double Y0(cp cpVar) {
        return Math.asin(f2.e.j(cpVar.f1548c, -1.0d, 1.0d)) / 0.017453292519943295d;
    }

    public static final void Z(r8.a aVar, k2.r rVar, int i10, int i11) {
        r8.a aVar2;
        int i12;
        int i13;
        boolean z3;
        r8.a aVar3;
        k2.r rVar2 = rVar;
        rVar2.d0(1744419786);
        int i14 = i11 & 1;
        if (i14 != 0) {
            i13 = i10 | 6;
            aVar2 = aVar;
        } else {
            aVar2 = aVar;
            if (rVar2.i(aVar2)) {
                i12 = 4;
            } else {
                i12 = 2;
            }
            i13 = i12 | i10;
        }
        if ((i13 & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i13 & 1, z3)) {
            if (i14 != 0) {
                aVar3 = null;
            } else {
                aVar3 = aVar2;
            }
            Object Q = rVar2.Q();
            Object obj = k2.m.f5607a;
            if (Q == obj) {
                Q = k2.s.x(null);
                rVar2.m0(Q);
            }
            k2.z0 z0Var = (k2.z0) Q;
            Object Q2 = rVar2.Q();
            if (Q2 == obj) {
                Q2 = k2.s.x(null);
                rVar2.m0(Q2);
            }
            k2.z0 z0Var2 = (k2.z0) Q2;
            fe feVar = fe.f1630a;
            w5.w(F1("Offline maps", new Object[0], null, null, 28), true, 18, null, null, null, null, s2.i.c(-1816600506, new c6(aVar3, z0Var2, z0Var), rVar2), rVar2, 12583344, 120);
            rVar2 = rVar2;
            y7.g gVar = (y7.g) z0Var2.getValue();
            if (gVar == null) {
                rVar2.c0(-1090831356);
            } else {
                rVar2.c0(-1090831355);
                Object Q3 = rVar2.Q();
                if (Q3 == obj) {
                    Q3 = new t6(z0Var2, 18);
                    rVar2.m0(Q3);
                }
                a(gVar, (r8.a) Q3, rVar2, 48);
            }
            rVar2.q(false);
            y7.g gVar2 = (y7.g) z0Var.getValue();
            if (gVar2 == null) {
                rVar2.c0(-1090762319);
            } else {
                rVar2.c0(-1090762318);
                String F1 = F1("Delete {0}?", new Object[]{gVar2.f10011b}, null, null, 28);
                String F12 = F1("You need internet to get it back.", new Object[0], null, null, 28);
                String F13 = F1("Delete map", new Object[0], null, null, 28);
                Object Q4 = rVar2.Q();
                if (Q4 == obj) {
                    Q4 = new t6(z0Var, 19);
                    rVar2.m0(Q4);
                }
                r8.a aVar4 = (r8.a) Q4;
                boolean i15 = rVar2.i(feVar) | rVar2.i(gVar2);
                Object Q5 = rVar2.Q();
                if (i15 || Q5 == obj) {
                    Q5 = new ke(gVar2, 0);
                    rVar2.m0(Q5);
                }
                w5.a(F1, F12, F13, true, null, aVar4, (r8.a) Q5, rVar2, 199680, 16);
            }
            rVar2.q(false);
        } else {
            rVar2.W();
            aVar3 = aVar2;
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new ca(aVar3, i10, i11, 1);
        }
    }

    public static void Z0() {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33 && h7.g().checkSelfPermission("android.permission.POST_NOTIFICATIONS") != 0) {
            uk.f2252a.getClass();
            cc.a aVar = uk.G;
            y8.d[] dVarArr = uk.f2253b;
            if (!((Boolean) aVar.u(dVarArr[30])).booleanValue() && i10 >= 33) {
                aVar.E(dVarArr[30], Boolean.TRUE);
                y1(z.c.J("android.permission.POST_NOTIFICATIONS"), new vc(19));
            }
        }
    }

    public static final void a(y7.g gVar, r8.a aVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        rVar.d0(-1193943267);
        if (rVar.i(gVar)) {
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
            w5.D(aVar, false, s2.i.c(1847294847, new e(12, gVar, aVar), rVar), rVar, 390);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new a8.t(gVar, aVar, i10, 16);
        }
    }

    public static final void a0(final boolean z3, k2.r rVar, final int i10) {
        int i11;
        boolean z10;
        k2.r rVar2;
        boolean z11;
        boolean z12;
        rd rdVar;
        boolean z13;
        k2.z0 z0Var;
        boolean z14;
        int i12;
        Object obj;
        boolean z15;
        k2.z0 z0Var2;
        boolean z16;
        Object obj2;
        k2.r rVar3;
        boolean z17;
        Object obj3;
        k2.r rVar4 = rVar;
        rVar4.d0(2049875601);
        if (rVar4.h(z3)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i13 = i10 | i11;
        if ((i13 & 3) != 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar4.T(i13 & 1, z10)) {
            rd rdVar2 = rd.f2111a;
            d3.l lVar = (d3.l) rVar4.k(y3.e1.f9700i);
            Object Q = rVar4.Q();
            k2.f fVar = k2.m.f5607a;
            Object obj4 = Q;
            if (Q == fVar) {
                k2.j1 x10 = k2.s.x(null);
                rVar4.m0(x10);
                obj4 = x10;
            }
            k2.z0 z0Var3 = (k2.z0) obj4;
            Object Q2 = rVar4.Q();
            Object obj5 = Q2;
            if (Q2 == fVar) {
                k2.j1 x11 = k2.s.x(null);
                rVar4.m0(x11);
                obj5 = x11;
            }
            k2.z0 z0Var4 = (k2.z0) obj5;
            Object Q3 = rVar4.Q();
            Object obj6 = Q3;
            if (Q3 == fVar) {
                k2.j1 x12 = k2.s.x(Boolean.FALSE);
                rVar4.m0(x12);
                obj6 = x12;
            }
            k2.z0 z0Var5 = (k2.z0) obj6;
            WeakHashMap weakHashMap = j1.f2.f4969w;
            int i14 = j1.u.f(rVar4).f4974f.e().f3068b;
            j1.d0 d0Var = j1.u1.f5064c;
            v3.n0 d10 = j1.q.d(y2.c.P, false);
            int hashCode = Long.hashCode(rVar4.T);
            k2.o1 m10 = rVar4.m();
            y2.r c10 = y2.a.c(rVar4, d0Var);
            x3.h.O.getClass();
            x3.f fVar2 = x3.g.f9317b;
            rVar4.f0();
            if (rVar4.S) {
                rVar4.l(fVar2);
            } else {
                rVar4.p0();
            }
            x3.e eVar = x3.g.f9320f;
            k2.s.D(d10, rVar4, eVar);
            x3.e eVar2 = x3.g.e;
            k2.s.D(m10, rVar4, eVar2);
            Integer valueOf = Integer.valueOf(hashCode);
            x3.e eVar3 = x3.g.f9321g;
            k2.s.u(rVar4, valueOf, eVar3);
            x3.d dVar = x3.g.f9322h;
            k2.s.z(rVar4, dVar);
            x3.e eVar4 = x3.g.f9319d;
            k2.s.D(c10, rVar4, eVar4);
            rVar4.c0(2143778871);
            if (z3 && !((Boolean) rd.f2114d.getValue()).booleanValue()) {
                z11 = true;
            } else {
                z11 = false;
            }
            md.a(i14, 0, rVar4, z11);
            je jeVar = (je) rk.f2145c.getValue();
            boolean i15 = rVar4.i(rdVar2);
            Object Q4 = rVar4.Q();
            Object obj7 = Q4;
            if (i15 || Q4 == fVar) {
                ye yeVar = new ye(null);
                rVar4.m0(yeVar);
                obj7 = yeVar;
            }
            k2.s.h(jeVar, rVar4, (r8.e) obj7);
            if (!z3) {
                rVar4.q(false);
                z16 = false;
                rdVar = rdVar2;
                z0Var2 = z0Var4;
                z15 = true;
                rVar3 = rVar4;
            } else {
                U0(6, 0, rVar4, true);
                if ((((Boolean) z0Var5.getValue()).booleanValue() || rd.m().length() > 0 || rd.j() || rd.n() != null || ((od) rd.f2120k.getValue()) != null || rd.i() != null) && !rd.k()) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean i16 = rVar4.i(rdVar2) | rVar4.i(lVar);
                Object Q5 = rVar4.Q();
                Object obj8 = Q5;
                if (i16 || Q5 == fVar) {
                    y yVar = new y(lVar, z0Var5, 1);
                    rVar4.m0(yVar);
                    obj8 = yVar;
                }
                a.a.a(z12, (r8.a) obj8, rVar4, 0, 0);
                w5.H(0.85f, rVar4, 54, 0);
                if (rd.j()) {
                    rVar4.c0(-1039196810);
                    b(0, rVar4);
                } else {
                    rVar4.c0(2144647831);
                }
                rVar4.q(false);
                y2.r s10 = j1.d.s(j1.d.E(d0Var));
                j1.x a10 = j1.w.a(j1.j.f5013c, y2.c.f9650b0, rVar4, 0);
                int hashCode2 = Long.hashCode(rVar4.T);
                k2.o1 m11 = rVar4.m();
                y2.r c11 = y2.a.c(rVar4, s10);
                rVar4.f0();
                rdVar = rdVar2;
                if (rVar4.S) {
                    rVar4.l(fVar2);
                } else {
                    rVar4.p0();
                }
                k2.s.D(a10, rVar4, eVar);
                k2.s.D(m11, rVar4, eVar2);
                a1.a.q(hashCode2, rVar4, eVar3, rVar4, dVar);
                k2.s.D(c11, rVar4, eVar4);
                if (rd.k()) {
                    rVar4.c0(1448116101);
                    z13 = false;
                    B(0, rVar4);
                } else if (!rd.j()) {
                    rVar4.c0(1448117368);
                    boolean booleanValue = ((Boolean) z0Var5.getValue()).booleanValue();
                    Object Q6 = rVar4.Q();
                    Object obj9 = Q6;
                    if (Q6 == fVar) {
                        x xVar = new x(z0Var5, 25);
                        rVar4.m0(xVar);
                        obj9 = xVar;
                    }
                    r8.c cVar = (r8.c) obj9;
                    boolean i17 = rVar4.i(lVar);
                    Object Q7 = rVar4.Q();
                    Object obj10 = Q7;
                    if (i17 || Q7 == fVar) {
                        y yVar2 = new y(lVar, z0Var5, 2);
                        rVar4.m0(yVar2);
                        obj10 = yVar2;
                    }
                    R0(booleanValue, cVar, (r8.a) obj10, rVar4, 48);
                    z13 = false;
                } else {
                    z13 = false;
                    rVar4.c0(1942029837);
                }
                rVar4.q(z13);
                if (1.0f <= 0.0d) {
                    k1.a.a("invalid weight; must be greater than zero");
                }
                j1.d.g(rVar4, new j1.b1(1.0f, true));
                if (!((Boolean) z0Var5.getValue()).booleanValue() && rd.m().length() == 0) {
                    rVar4.c0(1448122282);
                    Object Q8 = rVar4.Q();
                    Object obj11 = Q8;
                    if (Q8 == fVar) {
                        x xVar2 = new x(z0Var3, 26);
                        rVar4.m0(xVar2);
                        obj11 = xVar2;
                    }
                    r8.c cVar2 = (r8.c) obj11;
                    Object Q9 = rVar4.Q();
                    if (Q9 == fVar) {
                        z0Var = z0Var4;
                        u3 u3Var = new u3(z0Var, 2);
                        rVar4.m0(u3Var);
                        obj2 = u3Var;
                    } else {
                        z0Var = z0Var4;
                        obj2 = Q9;
                    }
                    l(cVar2, (r8.e) obj2, rVar4, 438);
                    z14 = false;
                } else {
                    z0Var = z0Var4;
                    z14 = false;
                    rVar4.c0(1942168717);
                }
                rVar4.q(z14);
                rVar4.q(true);
                boolean booleanValue2 = ((Boolean) rd.f2114d.getValue()).booleanValue();
                b1.y1 p5 = b1.e.p(260, 6, null);
                Object Q10 = rVar4.Q();
                Object obj12 = Q10;
                if (Q10 == fVar) {
                    vc vcVar = new vc(3);
                    rVar4.m0(vcVar);
                    obj12 = vcVar;
                }
                b1.z1 z1Var = a1.z0.f102a;
                a1.e1 a11 = new a1.e1(new a1.r1((a1.g1) null, new a1.o1(new a1.y0((r8.c) obj12, 2), p5), (a1.n0) null, (a1.l1) null, (LinkedHashMap) null, 125)).a(a1.z0.a(b1.e.p(200, 6, null), 2));
                b1.y1 p8 = b1.e.p(220, 6, null);
                Object Q11 = rVar4.Q();
                if (Q11 == fVar) {
                    i12 = 4;
                    vc vcVar2 = new vc(i12);
                    rVar4.m0(vcVar2);
                    obj = vcVar2;
                } else {
                    i12 = 4;
                    obj = Q11;
                }
                z15 = true;
                z0Var2 = z0Var;
                a1.j0.b(booleanValue2, null, a11, new a1.f1(new a1.r1((a1.g1) null, new a1.o1(new a1.y0((r8.c) obj, i12), p8), (a1.n0) null, (a1.l1) null, (LinkedHashMap) null, 125)).a(a1.z0.b(b1.e.p(180, 6, null), 2)), null, s2.i.c(647990771, new g7(true ? 1 : 0), rVar4), rVar, 200064, 18);
                k2.r rVar5 = rVar;
                z16 = false;
                rVar5.q(false);
                rVar3 = rVar5;
            }
            rVar3.q(z15);
            ni niVar = (ni) z0Var3.getValue();
            if (niVar == null) {
                rVar3.c0(2001226590);
                rVar3.q(z16);
                z17 = z16;
            } else {
                rVar3.c0(2001226591);
                Object Q12 = rVar3.Q();
                Object obj13 = Q12;
                if (Q12 == fVar) {
                    t6 t6Var = new t6(z0Var3, 22);
                    rVar3.m0(t6Var);
                    obj13 = t6Var;
                }
                r8.a aVar = (r8.a) obj13;
                rd rdVar3 = rdVar;
                boolean i18 = rVar3.i(rdVar3);
                Object Q13 = rVar3.Q();
                Object obj14 = Q13;
                if (i18 || Q13 == fVar) {
                    vc vcVar3 = new vc(5);
                    rVar3.m0(vcVar3);
                    obj14 = vcVar3;
                }
                r8.c cVar3 = (r8.c) obj14;
                boolean i19 = rVar3.i(rdVar3);
                Object Q14 = rVar3.Q();
                if (!i19 && Q14 != fVar) {
                    z17 = false;
                    obj3 = Q14;
                } else {
                    z17 = false;
                    pe peVar = new pe(false ? 1 : 0);
                    rVar3.m0(peVar);
                    obj3 = peVar;
                }
                u0(niVar, aVar, cVar3, (r8.a) obj3, rVar3, 48);
                rVar3.q(z17);
            }
            c8.j jVar = (c8.j) z0Var2.getValue();
            if (jVar == null) {
                rVar3.c0(2001320737);
                rVar3.q(z17);
                rVar2 = rVar3;
            } else {
                rVar3.c0(2001320738);
                String str = (String) jVar.P;
                String str2 = (String) jVar.Q;
                Object Q15 = rVar3.Q();
                Object obj15 = Q15;
                if (Q15 == fVar) {
                    t6 t6Var2 = new t6(z0Var2, 21);
                    rVar3.m0(t6Var2);
                    obj15 = t6Var2;
                }
                w5.L(str, str2, (r8.a) obj15, rVar3, 384);
                rVar3.q(false);
                rVar2 = rVar3;
            }
        } else {
            rVar4.W();
            rVar2 = rVar4;
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new r8.e(i10, z3) { // from class: com.oxprobabillity.hardtack.qe
                public final /* synthetic */ boolean P;

                {
                    this.P = z3;
                }

                @Override // r8.e
                public final Object e(Object obj16, Object obj17) {
                    ((Integer) obj17).getClass();
                    int G = k2.s.G(1);
                    e9.a0(this.P, (k2.r) obj16, G);
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static double a1(cp cpVar) {
        s8.j.f("v", cpVar);
        double atan2 = (Math.atan2(cpVar.f1546a, cpVar.f1547b) / 0.017453292519943295d) % 360.0d;
        if (atan2 == 0.0d || Math.signum(atan2) == Math.signum(360.0d)) {
            return atan2;
        }
        return atan2 + 360.0d;
    }

    public static final void b(int i10, k2.r rVar) {
        boolean z3;
        k2.r rVar2;
        rVar.d0(1937685877);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            rVar2 = rVar;
            j1.d.a(j1.u1.f5064c, null, x5.f2367p, rVar2, 3078, 6);
        } else {
            rVar2 = rVar;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new re(i10, 2);
        }
    }

    public static final void b0(final hf hfVar, r8.c cVar, r8.a aVar, r8.a aVar2, k2.r rVar, int i10) {
        int i11;
        int i12;
        boolean z3;
        final int i13;
        x3.f fVar;
        j1.d0 d0Var;
        String str;
        String str2;
        k2.z0 z0Var;
        boolean z10;
        final r8.c cVar2 = cVar;
        k2.r rVar2 = rVar;
        rVar2.d0(-1971814150);
        if (rVar2.i(hfVar)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i14 = i10 | i11;
        if (rVar2.i(aVar2)) {
            i12 = 2048;
        } else {
            i12 = 1024;
        }
        int i15 = i14 | i12;
        if ((i15 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i15 & 1, z3)) {
            d1.t1 q8 = d1.n.q(rVar2);
            y2.o oVar = y2.o.f9663a;
            y2.r s10 = j1.d.s(j1.d.w(j1.d.D(j1.d.B(d1.n.r(oVar, q8, true), jf.f1825a, 0.0f, 2), 0.0f, 0.0f, 0.0f, 26, 7)));
            j1.x a10 = j1.w.a(j1.j.g(12), y2.c.f9650b0, rVar2, 6);
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, s10);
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
            Object Q = rVar2.Q();
            k2.f fVar3 = k2.m.f5607a;
            if (Q == fVar3) {
                Q = k2.s.x(Boolean.FALSE);
                rVar2.m0(Q);
            }
            k2.z0 z0Var2 = (k2.z0) Q;
            j1.p1 a11 = j1.n1.a(j1.j.f5011a, y2.c.Z, rVar2, 48);
            int hashCode2 = Long.hashCode(rVar2.T);
            k2.o1 m11 = rVar2.m();
            y2.r c11 = y2.a.c(rVar2, oVar);
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar2);
            } else {
                rVar2.p0();
            }
            k2.s.D(a11, rVar2, eVar);
            k2.s.D(m11, rVar2, eVar2);
            a1.a.q(hashCode2, rVar2, eVar3, rVar2, dVar);
            k2.s.D(c11, rVar2, eVar4);
            final int i16 = 0;
            String F1 = F1("Medical card", new Object[0], null, null, 28);
            m4.z zVar = q8.f2058a;
            i4.p0 j7 = q8.j(30, q8.f2060c);
            if (1.0f <= 0.0d) {
                k1.a.a("invalid weight; must be greater than zero");
            }
            w5.Q(F1, j7, 0L, new j1.b1(1.0f, true), 0, null, false, 0.0f, rVar, 0, 244);
            w5.y(F1("Done", new Object[0], null, null, 28), null, true, false, null, aVar, rVar, 196992, 26);
            rVar.q(true);
            String F12 = F1("Name", new Object[0], null, null, 28);
            String F13 = F1("First and last name", new Object[0], null, null, 28);
            String str3 = hfVar.f1729b;
            boolean i17 = rVar.i(hfVar);
            Object Q2 = rVar.Q();
            if (i17 || Q2 == fVar3) {
                Q2 = new r8.c() { // from class: com.oxprobabillity.hardtack.vh
                    @Override // r8.c
                    public final Object g(Object obj) {
                        switch (i16) {
                            case 0:
                                String str4 = (String) obj;
                                s8.j.f("it", str4);
                                cVar2.g(hf.a(hfVar, str4, null, null, null, null, null, null, null, null, 1021));
                                break;
                            case BuildConfig.VERSION_CODE /* 1 */:
                                String str5 = (String) obj;
                                s8.j.f("it", str5);
                                cVar2.g(hf.a(hfVar, null, null, str5, null, null, null, null, null, null, 1015));
                                break;
                            case Logger.VERBOSE /* 2 */:
                                String str6 = (String) obj;
                                s8.j.f("it", str6);
                                cVar2.g(hf.a(hfVar, null, str6, null, null, null, null, null, null, null, 1019));
                                break;
                            case Logger.DEBUG /* 3 */:
                                String str7 = (String) obj;
                                s8.j.f("it", str7);
                                cVar2.g(hf.a(hfVar, null, null, null, str7, null, null, null, null, null, 1007));
                                break;
                            case Logger.INFO /* 4 */:
                                String str8 = (String) obj;
                                s8.j.f("it", str8);
                                cVar2.g(hf.a(hfVar, null, null, null, null, str8, null, null, null, null, 991));
                                break;
                            case 5:
                                String str9 = (String) obj;
                                s8.j.f("it", str9);
                                cVar2.g(hf.a(hfVar, null, null, null, null, null, str9, null, null, null, 959));
                                break;
                            case 6:
                                String str10 = (String) obj;
                                s8.j.f("it", str10);
                                cVar2.g(hf.a(hfVar, null, null, null, null, null, null, str10, null, null, 895));
                                break;
                            case 7:
                                String str11 = (String) obj;
                                s8.j.f("it", str11);
                                cVar2.g(hf.a(hfVar, null, null, null, null, null, null, null, str11, null, 767));
                                break;
                            default:
                                String str12 = (String) obj;
                                s8.j.f("it", str12);
                                cVar2.g(hf.a(hfVar, null, null, null, null, null, null, null, null, str12, 511));
                                break;
                        }
                        return c8.a0.f1343a;
                    }
                };
                rVar.m0(Q2);
            }
            w5.q(F12, F13, str3, 0, (r8.c) Q2, rVar, 0, 8);
            String F14 = F1("Date of birth", new Object[0], null, null, 28);
            Object Q3 = rVar.Q();
            if (Q3 == fVar3) {
                Q3 = nn.E(579614400000L, "dMMMMy");
                rVar.m0(Q3);
            }
            String str4 = (String) Q3;
            String str5 = hfVar.f1730c;
            boolean i18 = rVar.i(hfVar);
            Object Q4 = rVar.Q();
            if (!i18 && Q4 != fVar3) {
                i13 = 2;
            } else {
                i13 = 2;
                Q4 = new r8.c() { // from class: com.oxprobabillity.hardtack.vh
                    @Override // r8.c
                    public final Object g(Object obj) {
                        switch (i13) {
                            case 0:
                                String str42 = (String) obj;
                                s8.j.f("it", str42);
                                cVar2.g(hf.a(hfVar, str42, null, null, null, null, null, null, null, null, 1021));
                                break;
                            case BuildConfig.VERSION_CODE /* 1 */:
                                String str52 = (String) obj;
                                s8.j.f("it", str52);
                                cVar2.g(hf.a(hfVar, null, null, str52, null, null, null, null, null, null, 1015));
                                break;
                            case Logger.VERBOSE /* 2 */:
                                String str6 = (String) obj;
                                s8.j.f("it", str6);
                                cVar2.g(hf.a(hfVar, null, str6, null, null, null, null, null, null, null, 1019));
                                break;
                            case Logger.DEBUG /* 3 */:
                                String str7 = (String) obj;
                                s8.j.f("it", str7);
                                cVar2.g(hf.a(hfVar, null, null, null, str7, null, null, null, null, null, 1007));
                                break;
                            case Logger.INFO /* 4 */:
                                String str8 = (String) obj;
                                s8.j.f("it", str8);
                                cVar2.g(hf.a(hfVar, null, null, null, null, str8, null, null, null, null, 991));
                                break;
                            case 5:
                                String str9 = (String) obj;
                                s8.j.f("it", str9);
                                cVar2.g(hf.a(hfVar, null, null, null, null, null, str9, null, null, null, 959));
                                break;
                            case 6:
                                String str10 = (String) obj;
                                s8.j.f("it", str10);
                                cVar2.g(hf.a(hfVar, null, null, null, null, null, null, str10, null, null, 895));
                                break;
                            case 7:
                                String str11 = (String) obj;
                                s8.j.f("it", str11);
                                cVar2.g(hf.a(hfVar, null, null, null, null, null, null, null, str11, null, 767));
                                break;
                            default:
                                String str12 = (String) obj;
                                s8.j.f("it", str12);
                                cVar2.g(hf.a(hfVar, null, null, null, null, null, null, null, null, str12, 511));
                                break;
                        }
                        return c8.a0.f1343a;
                    }
                };
                rVar.m0(Q4);
            }
            w5.q(F14, str4, str5, 0, (r8.c) Q4, rVar, 48, 8);
            j1.d0 d0Var2 = j1.u1.f5062a;
            y2.r B = j1.d.B(w5.S(d0Var2, pn.b().f1924b, jf.f1826b), 14, 0.0f, i13);
            v3.n0 d10 = j1.q.d(y2.c.P, false);
            int hashCode3 = Long.hashCode(rVar.T);
            k2.o1 m12 = rVar.m();
            y2.r c12 = y2.a.c(rVar, B);
            rVar.f0();
            if (rVar.S) {
                fVar = fVar2;
                rVar.l(fVar);
            } else {
                fVar = fVar2;
                rVar.p0();
            }
            k2.s.D(d10, rVar, eVar);
            k2.s.D(m12, rVar, eVar2);
            a1.a.q(hashCode3, rVar, eVar3, rVar, dVar);
            k2.s.D(c12, rVar, eVar4);
            String F15 = F1("Blood type", new Object[0], null, null, 28);
            String str6 = hfVar.f1731d;
            if (str6.length() == 0) {
                d0Var = d0Var2;
                str = F1("Unknown", new Object[0], null, null, 28);
            } else {
                d0Var = d0Var2;
                str = str6;
            }
            Object Q5 = rVar.Q();
            if (Q5 == fVar3) {
                str2 = "Unknown";
                z0Var = z0Var2;
                Q5 = new lg(z0Var, 4);
                rVar.m0(Q5);
            } else {
                str2 = "Unknown";
                z0Var = z0Var2;
            }
            w5.x(F15, str, (r8.a) Q5, rVar, 384);
            rVar.q(true);
            String F16 = F1("Allergies", new Object[0], null, null, 28);
            String F17 = F1("Penicillin, nuts, bee stings", new Object[0], null, null, 28);
            String str7 = hfVar.e;
            boolean i19 = rVar.i(hfVar);
            Object Q6 = rVar.Q();
            if (i19 || Q6 == fVar3) {
                final int i20 = 3;
                Q6 = new r8.c() { // from class: com.oxprobabillity.hardtack.vh
                    @Override // r8.c
                    public final Object g(Object obj) {
                        switch (i20) {
                            case 0:
                                String str42 = (String) obj;
                                s8.j.f("it", str42);
                                cVar2.g(hf.a(hfVar, str42, null, null, null, null, null, null, null, null, 1021));
                                break;
                            case BuildConfig.VERSION_CODE /* 1 */:
                                String str52 = (String) obj;
                                s8.j.f("it", str52);
                                cVar2.g(hf.a(hfVar, null, null, str52, null, null, null, null, null, null, 1015));
                                break;
                            case Logger.VERBOSE /* 2 */:
                                String str62 = (String) obj;
                                s8.j.f("it", str62);
                                cVar2.g(hf.a(hfVar, null, str62, null, null, null, null, null, null, null, 1019));
                                break;
                            case Logger.DEBUG /* 3 */:
                                String str72 = (String) obj;
                                s8.j.f("it", str72);
                                cVar2.g(hf.a(hfVar, null, null, null, str72, null, null, null, null, null, 1007));
                                break;
                            case Logger.INFO /* 4 */:
                                String str8 = (String) obj;
                                s8.j.f("it", str8);
                                cVar2.g(hf.a(hfVar, null, null, null, null, str8, null, null, null, null, 991));
                                break;
                            case 5:
                                String str9 = (String) obj;
                                s8.j.f("it", str9);
                                cVar2.g(hf.a(hfVar, null, null, null, null, null, str9, null, null, null, 959));
                                break;
                            case 6:
                                String str10 = (String) obj;
                                s8.j.f("it", str10);
                                cVar2.g(hf.a(hfVar, null, null, null, null, null, null, str10, null, null, 895));
                                break;
                            case 7:
                                String str11 = (String) obj;
                                s8.j.f("it", str11);
                                cVar2.g(hf.a(hfVar, null, null, null, null, null, null, null, str11, null, 767));
                                break;
                            default:
                                String str12 = (String) obj;
                                s8.j.f("it", str12);
                                cVar2.g(hf.a(hfVar, null, null, null, null, null, null, null, null, str12, 511));
                                break;
                        }
                        return c8.a0.f1343a;
                    }
                };
                rVar.m0(Q6);
            }
            x3.f fVar4 = fVar;
            k2.z0 z0Var3 = z0Var;
            w5.q(F16, F17, str7, 0, (r8.c) Q6, rVar, 0, 8);
            String F18 = F1("Conditions", new Object[0], null, null, 28);
            String F19 = F1("Asthma, diabetes", new Object[0], null, null, 28);
            String str8 = hfVar.f1732f;
            boolean i21 = rVar.i(hfVar);
            Object Q7 = rVar.Q();
            if (i21 || Q7 == fVar3) {
                final int i22 = 4;
                Q7 = new r8.c() { // from class: com.oxprobabillity.hardtack.vh
                    @Override // r8.c
                    public final Object g(Object obj) {
                        switch (i22) {
                            case 0:
                                String str42 = (String) obj;
                                s8.j.f("it", str42);
                                cVar2.g(hf.a(hfVar, str42, null, null, null, null, null, null, null, null, 1021));
                                break;
                            case BuildConfig.VERSION_CODE /* 1 */:
                                String str52 = (String) obj;
                                s8.j.f("it", str52);
                                cVar2.g(hf.a(hfVar, null, null, str52, null, null, null, null, null, null, 1015));
                                break;
                            case Logger.VERBOSE /* 2 */:
                                String str62 = (String) obj;
                                s8.j.f("it", str62);
                                cVar2.g(hf.a(hfVar, null, str62, null, null, null, null, null, null, null, 1019));
                                break;
                            case Logger.DEBUG /* 3 */:
                                String str72 = (String) obj;
                                s8.j.f("it", str72);
                                cVar2.g(hf.a(hfVar, null, null, null, str72, null, null, null, null, null, 1007));
                                break;
                            case Logger.INFO /* 4 */:
                                String str82 = (String) obj;
                                s8.j.f("it", str82);
                                cVar2.g(hf.a(hfVar, null, null, null, null, str82, null, null, null, null, 991));
                                break;
                            case 5:
                                String str9 = (String) obj;
                                s8.j.f("it", str9);
                                cVar2.g(hf.a(hfVar, null, null, null, null, null, str9, null, null, null, 959));
                                break;
                            case 6:
                                String str10 = (String) obj;
                                s8.j.f("it", str10);
                                cVar2.g(hf.a(hfVar, null, null, null, null, null, null, str10, null, null, 895));
                                break;
                            case 7:
                                String str11 = (String) obj;
                                s8.j.f("it", str11);
                                cVar2.g(hf.a(hfVar, null, null, null, null, null, null, null, str11, null, 767));
                                break;
                            default:
                                String str12 = (String) obj;
                                s8.j.f("it", str12);
                                cVar2.g(hf.a(hfVar, null, null, null, null, null, null, null, null, str12, 511));
                                break;
                        }
                        return c8.a0.f1343a;
                    }
                };
                rVar.m0(Q7);
            }
            w5.q(F18, F19, str8, 0, (r8.c) Q7, rVar, 0, 8);
            String F110 = F1("Medicines and doses", new Object[0], null, null, 28);
            String F111 = F1("Name, how much, how often", new Object[0], null, null, 28);
            String str9 = hfVar.f1733g;
            boolean i23 = rVar.i(hfVar);
            Object Q8 = rVar.Q();
            final int i24 = 5;
            if (i23 || Q8 == fVar3) {
                Q8 = new r8.c() { // from class: com.oxprobabillity.hardtack.vh
                    @Override // r8.c
                    public final Object g(Object obj) {
                        switch (i24) {
                            case 0:
                                String str42 = (String) obj;
                                s8.j.f("it", str42);
                                cVar2.g(hf.a(hfVar, str42, null, null, null, null, null, null, null, null, 1021));
                                break;
                            case BuildConfig.VERSION_CODE /* 1 */:
                                String str52 = (String) obj;
                                s8.j.f("it", str52);
                                cVar2.g(hf.a(hfVar, null, null, str52, null, null, null, null, null, null, 1015));
                                break;
                            case Logger.VERBOSE /* 2 */:
                                String str62 = (String) obj;
                                s8.j.f("it", str62);
                                cVar2.g(hf.a(hfVar, null, str62, null, null, null, null, null, null, null, 1019));
                                break;
                            case Logger.DEBUG /* 3 */:
                                String str72 = (String) obj;
                                s8.j.f("it", str72);
                                cVar2.g(hf.a(hfVar, null, null, null, str72, null, null, null, null, null, 1007));
                                break;
                            case Logger.INFO /* 4 */:
                                String str82 = (String) obj;
                                s8.j.f("it", str82);
                                cVar2.g(hf.a(hfVar, null, null, null, null, str82, null, null, null, null, 991));
                                break;
                            case 5:
                                String str92 = (String) obj;
                                s8.j.f("it", str92);
                                cVar2.g(hf.a(hfVar, null, null, null, null, null, str92, null, null, null, 959));
                                break;
                            case 6:
                                String str10 = (String) obj;
                                s8.j.f("it", str10);
                                cVar2.g(hf.a(hfVar, null, null, null, null, null, null, str10, null, null, 895));
                                break;
                            case 7:
                                String str11 = (String) obj;
                                s8.j.f("it", str11);
                                cVar2.g(hf.a(hfVar, null, null, null, null, null, null, null, str11, null, 767));
                                break;
                            default:
                                String str12 = (String) obj;
                                s8.j.f("it", str12);
                                cVar2.g(hf.a(hfVar, null, null, null, null, null, null, null, null, str12, 511));
                                break;
                        }
                        return c8.a0.f1343a;
                    }
                };
                rVar.m0(Q8);
            }
            w5.q(F110, F111, str9, 0, (r8.c) Q8, rVar, 0, 8);
            w5.B(F1("Who to call", new Object[0], null, null, 28), null, null, null, rVar, 0, 14);
            String F112 = F1("Name", new Object[0], null, null, 28);
            String F113 = F1("Someone who knows this person well", new Object[0], null, null, 28);
            String str10 = hfVar.f1734h;
            boolean i25 = rVar.i(hfVar);
            Object Q9 = rVar.Q();
            if (i25 || Q9 == fVar3) {
                final int i26 = 6;
                Q9 = new r8.c() { // from class: com.oxprobabillity.hardtack.vh
                    @Override // r8.c
                    public final Object g(Object obj) {
                        switch (i26) {
                            case 0:
                                String str42 = (String) obj;
                                s8.j.f("it", str42);
                                cVar2.g(hf.a(hfVar, str42, null, null, null, null, null, null, null, null, 1021));
                                break;
                            case BuildConfig.VERSION_CODE /* 1 */:
                                String str52 = (String) obj;
                                s8.j.f("it", str52);
                                cVar2.g(hf.a(hfVar, null, null, str52, null, null, null, null, null, null, 1015));
                                break;
                            case Logger.VERBOSE /* 2 */:
                                String str62 = (String) obj;
                                s8.j.f("it", str62);
                                cVar2.g(hf.a(hfVar, null, str62, null, null, null, null, null, null, null, 1019));
                                break;
                            case Logger.DEBUG /* 3 */:
                                String str72 = (String) obj;
                                s8.j.f("it", str72);
                                cVar2.g(hf.a(hfVar, null, null, null, str72, null, null, null, null, null, 1007));
                                break;
                            case Logger.INFO /* 4 */:
                                String str82 = (String) obj;
                                s8.j.f("it", str82);
                                cVar2.g(hf.a(hfVar, null, null, null, null, str82, null, null, null, null, 991));
                                break;
                            case 5:
                                String str92 = (String) obj;
                                s8.j.f("it", str92);
                                cVar2.g(hf.a(hfVar, null, null, null, null, null, str92, null, null, null, 959));
                                break;
                            case 6:
                                String str102 = (String) obj;
                                s8.j.f("it", str102);
                                cVar2.g(hf.a(hfVar, null, null, null, null, null, null, str102, null, null, 895));
                                break;
                            case 7:
                                String str11 = (String) obj;
                                s8.j.f("it", str11);
                                cVar2.g(hf.a(hfVar, null, null, null, null, null, null, null, str11, null, 767));
                                break;
                            default:
                                String str12 = (String) obj;
                                s8.j.f("it", str12);
                                cVar2.g(hf.a(hfVar, null, null, null, null, null, null, null, null, str12, 511));
                                break;
                        }
                        return c8.a0.f1343a;
                    }
                };
                rVar.m0(Q9);
            }
            w5.q(F112, F113, str10, 0, (r8.c) Q9, rVar, 0, 8);
            String F114 = F1("Phone", new Object[0], null, null, 28);
            String F115 = F1("Number", new Object[0], null, null, 28);
            String str11 = hfVar.f1735i;
            boolean i27 = rVar.i(hfVar);
            Object Q10 = rVar.Q();
            if (i27 || Q10 == fVar3) {
                final int i28 = 7;
                Q10 = new r8.c() { // from class: com.oxprobabillity.hardtack.vh
                    @Override // r8.c
                    public final Object g(Object obj) {
                        switch (i28) {
                            case 0:
                                String str42 = (String) obj;
                                s8.j.f("it", str42);
                                cVar2.g(hf.a(hfVar, str42, null, null, null, null, null, null, null, null, 1021));
                                break;
                            case BuildConfig.VERSION_CODE /* 1 */:
                                String str52 = (String) obj;
                                s8.j.f("it", str52);
                                cVar2.g(hf.a(hfVar, null, null, str52, null, null, null, null, null, null, 1015));
                                break;
                            case Logger.VERBOSE /* 2 */:
                                String str62 = (String) obj;
                                s8.j.f("it", str62);
                                cVar2.g(hf.a(hfVar, null, str62, null, null, null, null, null, null, null, 1019));
                                break;
                            case Logger.DEBUG /* 3 */:
                                String str72 = (String) obj;
                                s8.j.f("it", str72);
                                cVar2.g(hf.a(hfVar, null, null, null, str72, null, null, null, null, null, 1007));
                                break;
                            case Logger.INFO /* 4 */:
                                String str82 = (String) obj;
                                s8.j.f("it", str82);
                                cVar2.g(hf.a(hfVar, null, null, null, null, str82, null, null, null, null, 991));
                                break;
                            case 5:
                                String str92 = (String) obj;
                                s8.j.f("it", str92);
                                cVar2.g(hf.a(hfVar, null, null, null, null, null, str92, null, null, null, 959));
                                break;
                            case 6:
                                String str102 = (String) obj;
                                s8.j.f("it", str102);
                                cVar2.g(hf.a(hfVar, null, null, null, null, null, null, str102, null, null, 895));
                                break;
                            case 7:
                                String str112 = (String) obj;
                                s8.j.f("it", str112);
                                cVar2.g(hf.a(hfVar, null, null, null, null, null, null, null, str112, null, 767));
                                break;
                            default:
                                String str12 = (String) obj;
                                s8.j.f("it", str12);
                                cVar2.g(hf.a(hfVar, null, null, null, null, null, null, null, null, str12, 511));
                                break;
                        }
                        return c8.a0.f1343a;
                    }
                };
                rVar.m0(Q10);
            }
            w5.q(F114, F115, str11, 4, (r8.c) Q10, rVar, 3072, 0);
            String F116 = F1("Notes", new Object[0], null, null, 28);
            String F117 = F1("Anything else", new Object[0], null, null, 28);
            String str12 = hfVar.f1736j;
            boolean i29 = rVar.i(hfVar);
            Object Q11 = rVar.Q();
            if (i29 || Q11 == fVar3) {
                final int i30 = 8;
                Q11 = new r8.c() { // from class: com.oxprobabillity.hardtack.vh
                    @Override // r8.c
                    public final Object g(Object obj) {
                        switch (i30) {
                            case 0:
                                String str42 = (String) obj;
                                s8.j.f("it", str42);
                                cVar2.g(hf.a(hfVar, str42, null, null, null, null, null, null, null, null, 1021));
                                break;
                            case BuildConfig.VERSION_CODE /* 1 */:
                                String str52 = (String) obj;
                                s8.j.f("it", str52);
                                cVar2.g(hf.a(hfVar, null, null, str52, null, null, null, null, null, null, 1015));
                                break;
                            case Logger.VERBOSE /* 2 */:
                                String str62 = (String) obj;
                                s8.j.f("it", str62);
                                cVar2.g(hf.a(hfVar, null, str62, null, null, null, null, null, null, null, 1019));
                                break;
                            case Logger.DEBUG /* 3 */:
                                String str72 = (String) obj;
                                s8.j.f("it", str72);
                                cVar2.g(hf.a(hfVar, null, null, null, str72, null, null, null, null, null, 1007));
                                break;
                            case Logger.INFO /* 4 */:
                                String str82 = (String) obj;
                                s8.j.f("it", str82);
                                cVar2.g(hf.a(hfVar, null, null, null, null, str82, null, null, null, null, 991));
                                break;
                            case 5:
                                String str92 = (String) obj;
                                s8.j.f("it", str92);
                                cVar2.g(hf.a(hfVar, null, null, null, null, null, str92, null, null, null, 959));
                                break;
                            case 6:
                                String str102 = (String) obj;
                                s8.j.f("it", str102);
                                cVar2.g(hf.a(hfVar, null, null, null, null, null, null, str102, null, null, 895));
                                break;
                            case 7:
                                String str112 = (String) obj;
                                s8.j.f("it", str112);
                                cVar2.g(hf.a(hfVar, null, null, null, null, null, null, null, str112, null, 767));
                                break;
                            default:
                                String str122 = (String) obj;
                                s8.j.f("it", str122);
                                cVar2.g(hf.a(hfVar, null, null, null, null, null, null, null, null, str122, 511));
                                break;
                        }
                        return c8.a0.f1343a;
                    }
                };
                rVar.m0(Q11);
            }
            w5.q(F116, F117, str12, 0, (r8.c) Q11, rVar, 0, 8);
            y2.r h6 = j1.u1.h(w5.X(d0Var, false, null, null, null, aVar2, rVar, 15), 48, 0.0f, 2);
            v3.n0 d11 = j1.q.d(y2.c.T, false);
            int hashCode4 = Long.hashCode(rVar.T);
            k2.o1 m13 = rVar.m();
            y2.r c13 = y2.a.c(rVar, h6);
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar4);
            } else {
                rVar.p0();
            }
            k2.s.D(d11, rVar, eVar);
            k2.s.D(m13, rVar, eVar2);
            a1.a.q(hashCode4, rVar, eVar3, rVar, dVar);
            k2.s.D(c13, rVar, eVar4);
            String str13 = str2;
            final int i31 = 1;
            w5.Q(F1("Delete this card", new Object[0], null, null, 28), q8.j(20, q8.f2058a), pn.b().f1931j, null, 0, null, false, 0.0f, rVar, 0, 248);
            rVar2 = rVar;
            rVar2.q(true);
            if (((Boolean) z0Var3.getValue()).booleanValue()) {
                rVar2.c0(633530028);
                String F118 = F1("Blood type", new Object[0], null, null, 28);
                List J = z.c.J(new c8.j(BuildConfig.FLAVOR, F1(str13, new Object[0], null, null, 28)));
                List<String> K = z.c.K("O−", "O+", "A−", "A+", "B−", "B+", "AB−", "AB+");
                ArrayList arrayList = new ArrayList(d8.p.T(K, 10));
                for (String str14 : K) {
                    arrayList.add(new c8.j(str14, str14));
                }
                ArrayList v0 = d8.o.v0(J, arrayList);
                String str15 = hfVar.f1731d;
                Object Q12 = rVar2.Q();
                if (Q12 == fVar3) {
                    Q12 = new lg(z0Var3, 5);
                    rVar2.m0(Q12);
                }
                r8.a aVar3 = (r8.a) Q12;
                boolean i32 = rVar2.i(hfVar);
                Object Q13 = rVar2.Q();
                if (!i32 && Q13 != fVar3) {
                    cVar2 = cVar;
                } else {
                    cVar2 = cVar;
                    Q13 = new r8.c() { // from class: com.oxprobabillity.hardtack.vh
                        @Override // r8.c
                        public final Object g(Object obj) {
                            switch (i31) {
                                case 0:
                                    String str42 = (String) obj;
                                    s8.j.f("it", str42);
                                    cVar2.g(hf.a(hfVar, str42, null, null, null, null, null, null, null, null, 1021));
                                    break;
                                case BuildConfig.VERSION_CODE /* 1 */:
                                    String str52 = (String) obj;
                                    s8.j.f("it", str52);
                                    cVar2.g(hf.a(hfVar, null, null, str52, null, null, null, null, null, null, 1015));
                                    break;
                                case Logger.VERBOSE /* 2 */:
                                    String str62 = (String) obj;
                                    s8.j.f("it", str62);
                                    cVar2.g(hf.a(hfVar, null, str62, null, null, null, null, null, null, null, 1019));
                                    break;
                                case Logger.DEBUG /* 3 */:
                                    String str72 = (String) obj;
                                    s8.j.f("it", str72);
                                    cVar2.g(hf.a(hfVar, null, null, null, str72, null, null, null, null, null, 1007));
                                    break;
                                case Logger.INFO /* 4 */:
                                    String str82 = (String) obj;
                                    s8.j.f("it", str82);
                                    cVar2.g(hf.a(hfVar, null, null, null, null, str82, null, null, null, null, 991));
                                    break;
                                case 5:
                                    String str92 = (String) obj;
                                    s8.j.f("it", str92);
                                    cVar2.g(hf.a(hfVar, null, null, null, null, null, str92, null, null, null, 959));
                                    break;
                                case 6:
                                    String str102 = (String) obj;
                                    s8.j.f("it", str102);
                                    cVar2.g(hf.a(hfVar, null, null, null, null, null, null, str102, null, null, 895));
                                    break;
                                case 7:
                                    String str112 = (String) obj;
                                    s8.j.f("it", str112);
                                    cVar2.g(hf.a(hfVar, null, null, null, null, null, null, null, str112, null, 767));
                                    break;
                                default:
                                    String str122 = (String) obj;
                                    s8.j.f("it", str122);
                                    cVar2.g(hf.a(hfVar, null, null, null, null, null, null, null, null, str122, 511));
                                    break;
                            }
                            return c8.a0.f1343a;
                        }
                    };
                    rVar2.m0(Q13);
                }
                w5.h(F118, v0, str15, aVar3, (r8.c) Q13, rVar2, 3072);
                z10 = false;
            } else {
                cVar2 = cVar;
                z10 = false;
                rVar2.c0(-1835224942);
            }
            rVar2.q(z10);
            rVar2.q(true);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new se(hfVar, cVar2, aVar, aVar2, i10);
        }
    }

    public static final double b1(cp cpVar, cp cpVar2) {
        s8.j.f("a", cpVar);
        s8.j.f("b", cpVar2);
        return Math.acos(f2.e.j(cpVar.b(cpVar2), -1.0d, 1.0d)) / 0.017453292519943295d;
    }

    public static final void c(int i10, k2.r rVar) {
        boolean z3;
        k2.r rVar2;
        rVar.d0(1255839512);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            rVar2 = rVar;
            w5.O(sn.f2182b0, 0.0f, null, x5.f2370s, rVar2, 3078, 6);
        } else {
            rVar2 = rVar;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new re(i10, 10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void c0(int i10, k2.r rVar) {
        boolean z3;
        k2.r rVar2;
        Object d10;
        rVar.d0(1669246956);
        boolean z10 = false;
        Object[] objArr = 0;
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            Object Q = rVar.Q();
            k2.f fVar = k2.m.f5607a;
            Object obj = null;
            if (Q == fVar) {
                c8.o oVar = ym.f2412a;
                try {
                    r9.q qVar = h7.f1719c;
                    String X = o8.j.X(new File(ym.b(), "medical.json"));
                    qVar.getClass();
                    d10 = qVar.a(X, new q9.d(hf.Companion.serializer(), 0));
                } catch (Throwable th) {
                    d10 = za.b.d(th);
                }
                if (d10 instanceof c8.l) {
                    d10 = null;
                }
                Object obj2 = (List) d10;
                if (obj2 == null) {
                    obj2 = d8.v.P;
                }
                Q = k2.s.x(obj2);
                rVar.m0(Q);
            }
            k2.z0 z0Var = (k2.z0) Q;
            Object Q2 = rVar.Q();
            if (Q2 == fVar) {
                Q2 = k2.s.x(null);
                rVar.m0(Q2);
            }
            k2.z0 z0Var2 = (k2.z0) Q2;
            Object Q3 = rVar.Q();
            if (Q3 == fVar) {
                Q3 = k2.s.x(null);
                rVar.m0(Q3);
            }
            k2.z0 z0Var3 = (k2.z0) Q3;
            int i11 = 5;
            rVar2 = rVar;
            w5.O(sn.f2194n0, 14, null, s2.i.c(-849291739, new c6(z0Var, z0Var2, (Object) z0Var3, i11), rVar), rVar2, 3126, 4);
            Iterator it = ((List) z0Var.getValue()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (s8.j.b(((hf) next).f1728a, (UUID) z0Var2.getValue())) {
                    obj = next;
                    break;
                }
            }
            hf hfVar = (hf) obj;
            if (hfVar == null) {
                rVar2.c0(1406185826);
                rVar2.q(false);
            } else {
                rVar2.c0(1406185827);
                Object Q4 = rVar2.Q();
                if (Q4 == fVar) {
                    Q4 = new g3(z0Var2, z0Var, i11, z10);
                    rVar2.m0(Q4);
                }
                w5.D((r8.a) Q4, false, s2.i.c(-1185390674, new wh(hfVar, z0Var, z0Var2, objArr == true ? 1 : 0), rVar2), rVar2, 390);
                rVar2.q(false);
            }
            hf hfVar2 = (hf) z0Var3.getValue();
            if (hfVar2 == null) {
                rVar2.c0(1406476420);
                rVar2.q(false);
            } else {
                rVar2.c0(1406476421);
                Object Q5 = rVar2.Q();
                int i12 = 6;
                if (Q5 == fVar) {
                    Q5 = new lg(z0Var3, i12);
                    rVar2.m0(Q5);
                }
                w5.D((r8.a) Q5, false, s2.i.c(-1653079529, new b2.k(i12, hfVar2), rVar2), rVar2, 390);
                rVar2.q(false);
            }
        } else {
            rVar2 = rVar;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new re(i10, 18);
        }
    }

    public static final void c1(f3.i iVar, float f10, float f11, float f12, float f13) {
        float f14 = f11 - f10;
        float f15 = f12 - f10;
        float f16 = f11 + f10;
        float f17 = f12 + f10;
        if (iVar.f3538b == null) {
            iVar.f3538b = new RectF();
        }
        RectF rectF = iVar.f3538b;
        s8.j.c(rectF);
        rectF.set(f14, f15, f16, f17);
        Path path = iVar.f3537a;
        RectF rectF2 = iVar.f3538b;
        s8.j.c(rectF2);
        path.arcTo(rectF2, f13, 90.0f, false);
    }

    public static final void d(lh lhVar, final String str, final String str2, final String str3, final long j7, k2.r rVar, final int i10) {
        int i11;
        int i12;
        int i13;
        boolean z3;
        lh lhVar2;
        k2.r rVar2 = rVar;
        rVar2.d0(-1991338185);
        if (rVar2.g(str2)) {
            i11 = 256;
        } else {
            i11 = 128;
        }
        int i14 = i10 | i11;
        if (rVar2.g(str3)) {
            i12 = 2048;
        } else {
            i12 = 1024;
        }
        int i15 = i14 | i12;
        if (rVar2.f(j7)) {
            i13 = 16384;
        } else {
            i13 = 8192;
        }
        int i16 = i15 | i13;
        if ((i16 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i16 & 1, z3)) {
            ag agVar = (ag) rVar2.k(w5.f2323a);
            j1.d0 d0Var = j1.u1.f5062a;
            boolean g5 = rVar2.g(agVar);
            Object Q = rVar2.Q();
            if (!g5 && Q != k2.m.f5607a) {
                lhVar2 = lhVar;
            } else {
                lhVar2 = lhVar;
                Q = new a8.u(24, agVar, lhVar2);
                rVar2.m0(Q);
            }
            y2.r S = w5.S(w5.X(d0Var, false, null, null, null, (r8.a) Q, rVar2, 15), pn.b().f1924b, jf.f1826b);
            float f10 = 14;
            y2.r z10 = j1.d.z(S, f10);
            j1.p1 a10 = j1.n1.a(j1.j.g(f10), y2.c.Z, rVar2, 54);
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, z10);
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
            int i17 = i16 >> 9;
            w5.K(str, j7, 50, rVar2, 390 | (i17 & 112), 0);
            if (1.0f <= 0.0d) {
                k1.a.a("invalid weight; must be greater than zero");
            }
            j1.b1 b1Var = new j1.b1(1.0f, true);
            j1.x a11 = j1.w.a(j1.j.g(2), y2.c.f9650b0, rVar2, 6);
            int hashCode2 = Long.hashCode(rVar2.T);
            k2.o1 m11 = rVar2.m();
            y2.r c11 = y2.a.c(rVar2, b1Var);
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
            w5.Q(str2, q8.j(22, q8.f2059b), 0L, null, 0, null, false, 0.0f, rVar, (i16 >> 6) & 14, 252);
            w5.i(str3, null, null, 0, null, rVar, i17 & 14, 30);
            rVar2 = rVar;
            rVar2.q(true);
            rVar2.q(true);
        } else {
            lhVar2 = lhVar;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            final lh lhVar3 = lhVar2;
            u10.f5679d = new r8.e(str, str2, str3, j7, i10) { // from class: com.oxprobabillity.hardtack.rb
                public final /* synthetic */ String Q;
                public final /* synthetic */ String R;
                public final /* synthetic */ String S;
                public final /* synthetic */ long T;

                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int G = k2.s.G(55);
                    e9.d(lh.this, this.Q, this.R, this.S, this.T, (k2.r) obj, G);
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static final void d0(k2.z0 z0Var, ArrayList arrayList) {
        z0Var.setValue(arrayList);
        c8.o oVar = ym.f2412a;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            if (!((hf) obj).c()) {
                arrayList2.add(obj);
            }
        }
        ym.c("medical.json", h7.f1719c.b(new q9.d(hf.Companion.serializer(), 0), arrayList2));
    }

    public static final void d1(float f10, f3.i iVar, float f11, float f12, float f13, float f14, float f15, float f16) {
        int i10 = 0;
        while (true) {
            float f17 = i10 / 40;
            double d10 = 2;
            float cos = ((float) ((Math.cos(((f17 * 3.141592653589793d) * d10) * 5) - 1) / d10)) * f10;
            iVar.f((f15 * cos) + a1.a.a(f13, f11, f17, f11), (cos * f16) + a1.a.a(f14, f12, f17, f12));
            if (i10 != 40) {
                i10++;
            } else {
                return;
            }
        }
    }

    public static final void e(final long j7, final long j9, final y2.r rVar, k2.r rVar2, final int i10) {
        int i11;
        boolean z3;
        int i12;
        rVar2.d0(1242272830);
        if (rVar2.f(j7)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i13 = i11 | i10;
        if ((i10 & 384) == 0) {
            if (rVar2.g(rVar)) {
                i12 = 256;
            } else {
                i12 = 128;
            }
            i13 |= i12;
        }
        boolean z10 = true;
        if ((i13 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i13 & 1, z3)) {
            y2.r j10 = j1.d.j(rVar, 1.0f);
            if ((i13 & 14) != 4) {
                z10 = false;
            }
            Object Q = rVar2.Q();
            if (z10 || Q == k2.m.f5607a) {
                Q = new r8.c() { // from class: com.oxprobabillity.hardtack.la
                    @Override // r8.c
                    public final Object g(Object obj) {
                        boolean z11;
                        float f10;
                        h3.e eVar = (h3.e) obj;
                        s8.j.f("$this$Canvas", eVar);
                        float min = Math.min(Float.intBitsToFloat((int) (eVar.c() >> 32)), Float.intBitsToFloat((int) (eVar.c() & 4294967295L)));
                        float f11 = min * 0.27f;
                        f3.i a10 = f3.l.a();
                        float f12 = min * 0.2f;
                        float f13 = 0.02f * min;
                        a10.g(f12, 0.0f);
                        float f14 = min - f12;
                        e9.d1(f13, a10, f12, 0.0f, f14, 0.0f, 0.0f, -1.0f);
                        e9.c1(a10, f12, f14, f12, -90.0f);
                        e9.d1(f13, a10, min, f12, min, f14, 1.0f, 0.0f);
                        e9.c1(a10, f12, f14, f14, 0.0f);
                        e9.d1(f13, a10, f14, min, f12, min, 0.0f, 1.0f);
                        e9.c1(a10, f12, f12, f14, 90.0f);
                        e9.d1(f13, a10, 0.0f, f14, 0.0f, f12, -1.0f, 0.0f);
                        e9.c1(a10, f12, f12, f12, 180.0f);
                        a10.d();
                        h3.e.S(eVar, a10, j7, null, 60);
                        int i14 = -1;
                        while (true) {
                            if (i14 < 2) {
                                int i15 = -1;
                                for (int i16 = 2; i15 < i16; i16 = 2) {
                                    if (i14 != 0 && i15 != 0) {
                                        z11 = false;
                                    } else {
                                        z11 = true;
                                    }
                                    long j11 = j9;
                                    if (!z11) {
                                        j11 = f3.s.b(0.35f, j11);
                                    }
                                    if (z11) {
                                        f10 = 0.114f;
                                    } else {
                                        f10 = 0.047f;
                                    }
                                    float f15 = min / i16;
                                    float f16 = (i15 * f11) + f15;
                                    long j12 = j11;
                                    h3.e.g0(eVar, j12, f10 * min, (Float.floatToRawIntBits(f16) & 4294967295L) | (Float.floatToRawIntBits((i14 * f11) + f15) << 32), null, 0, 120);
                                    i15++;
                                }
                                i14++;
                            } else {
                                return c8.a0.f1343a;
                            }
                        }
                    }
                };
                rVar2.m0(Q);
            }
            d1.n.a(j10, (r8.c) Q, rVar2, 0);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new r8.e() { // from class: com.oxprobabillity.hardtack.ma
                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    e9.e(j7, j9, rVar, (k2.r) obj, k2.s.G(i10 | 1));
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static final void e0(int i10, k2.r rVar) {
        boolean z3;
        rVar.d0(1042556275);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            w5.w(F1("AI assistant", new Object[0], null, null, 28), true, 18, null, null, null, null, x5.f2360i, rVar, 12583344, 120);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new b8.b0(i10, 19);
        }
    }

    public static void e1(int i10, String str, String str2) {
        s8.j.f("name", str2);
        ((NotificationManager) h7.g().getSystemService(NotificationManager.class)).createNotificationChannel(new NotificationChannel(str, str2, i10));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:19:0x007d. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0799  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x07bf  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x07dd  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x07e0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x07c9  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x079d  */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v31 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f(com.oxprobabillity.hardtack.r9 r49, com.oxprobabillity.hardtack.j9 r50, int r51, java.util.Set r52, r8.c r53, k2.r r54, int r55) {
        /*
            Method dump skipped, instructions count: 2172
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.e9.f(com.oxprobabillity.hardtack.r9, com.oxprobabillity.hardtack.j9, int, java.util.Set, r8.c, k2.r, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0261  */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v5, types: [int] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.String, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r2v36, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v71 */
    /* JADX WARN: Type inference failed for: r5v0, types: [k2.r] */
    /* JADX WARN: Type inference failed for: r9v5, types: [int] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f0(com.oxprobabillity.hardtack.of r27, boolean r28, k2.r r29, int r30, int r31) {
        /*
            Method dump skipped, instructions count: 1016
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.e9.f0(com.oxprobabillity.hardtack.of, boolean, k2.r, int, int):void");
    }

    public static zk f1(long j7, y7.u uVar) {
        Long l10;
        Long l11;
        Long l12;
        boolean z3;
        boolean z10;
        boolean z11;
        double G = (nn.G(j7) + 43200000) / 1000.0d;
        double d10 = 86400;
        double d11 = (((G / d10) + 2440587.5d) - 2451545) / 36525;
        double d12 = ((((3.032E-4d * d11) + 36000.76983d) * d11) + 280.46646d) % 360;
        double d13 = ((35999.05029d - (1.537E-4d * d11)) * d11) + 357.52911d;
        double d14 = 0.016708634d - (4.2037E-5d * d11);
        double d15 = d13 * 0.017453292519943295d;
        double d16 = 2;
        double d17 = d16 * d13 * 0.017453292519943295d;
        double d18 = (125.04d - (1934.136d * d11)) * 0.017453292519943295d;
        double sin = ((((Math.sin((3 * d13) * 0.017453292519943295d) * 2.89E-4d) + ((Math.sin(d17) * 0.019993d) + ((1.914602d - (0.004817d * d11)) * Math.sin(d15)))) + d12) - 0.00569d) - (Math.sin(d18) * 0.00478d);
        double cos = (Math.cos(d18) * 0.00256d) + (23.43929111111111d - (d11 * 0.0130042d));
        double pow = Math.pow(Math.tan((cos / d16) * 0.017453292519943295d), d16);
        double d19 = 4;
        double d20 = d16 * d12 * 0.017453292519943295d;
        double cos2 = ((((Math.cos(d20) * (Math.sin(d15) * ((d19 * d14) * pow))) + ((Math.sin(d20) * pow) - (Math.sin(d15) * (d16 * d14)))) - (Math.sin((d12 * d19) * 0.017453292519943295d) * ((0.5d * pow) * pow))) - (Math.sin(d17) * ((1.25d * d14) * d14))) * (d19 / 0.017453292519943295d);
        double asin = Math.asin(Math.sin(sin * 0.017453292519943295d) * Math.sin(cos * 0.017453292519943295d)) / 0.017453292519943295d;
        double d21 = uVar.f10211b;
        double floor = (((720 - (d19 * d21)) - cos2) * 60) + (Math.floor(((240 * d21) + G) / d10) * d10);
        Double g12 = g1(uVar, asin, 90.833d);
        Double g13 = g1(uVar, asin, 96.0d);
        double d22 = 1000;
        long j9 = (long) (floor * d22);
        Long l13 = null;
        if (g12 != null) {
            l10 = Long.valueOf((long) ((floor - g12.doubleValue()) * d22));
        } else {
            l10 = null;
        }
        if (g12 != null) {
            l11 = Long.valueOf((long) ((g12.doubleValue() + floor) * d22));
        } else {
            l11 = null;
        }
        if (g13 != null) {
            l12 = Long.valueOf((long) ((floor - g13.doubleValue()) * d22));
        } else {
            l12 = null;
        }
        if (g13 != null) {
            l13 = Long.valueOf((long) ((g13.doubleValue() + floor) * d22));
        }
        Long l14 = l13;
        if (g12 == null) {
            if (uVar.f10210a > 0.0d) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (asin > 0.0d) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z10 == z11) {
                z3 = true;
                return new zk(j9, l10, l11, l12, l14, z3);
            }
        }
        z3 = false;
        return new zk(j9, l10, l11, l12, l14, z3);
    }

    public static final void g(ArrayList arrayList, List list, boolean z3, k2.r rVar) {
        int i10;
        long j7;
        Object valueOf;
        j1.d0 d0Var = j1.u1.f5062a;
        if (z3) {
            i10 = 8;
        } else {
            i10 = 10;
        }
        y2.r B = j1.d.B(d0Var, 0.0f, i10, 1);
        j1.p1 a10 = j1.n1.a(j1.j.g(14), y2.c.Y, rVar, 6);
        int hashCode = Long.hashCode(rVar.T);
        k2.o1 m10 = rVar.m();
        y2.r c10 = y2.a.c(rVar, B);
        x3.h.O.getClass();
        x3.f fVar = x3.g.f9317b;
        x3.b2 b2Var = rVar.f5632a;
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
        rVar.c0(-1668985936);
        int i11 = 0;
        for (Object obj : list) {
            int i12 = i11 + 1;
            m4.z zVar = null;
            if (i11 >= 0) {
                String str = (String) obj;
                m4.z zVar2 = q8.f2058a;
                i4.p0 g5 = q8.g();
                if (z3 || i11 > 0) {
                    zVar = q8.f2059b;
                }
                i4.p0 a11 = i4.p0.a(g5, 0L, 0L, zVar, null, 0L, null, 0, 0, 0L, null, 16777211);
                mh b10 = pn.b();
                if (z3) {
                    j7 = b10.f1927f;
                } else {
                    j7 = b10.e;
                }
                if (i11 >= 0 && i11 < arrayList.size()) {
                    valueOf = arrayList.get(i11);
                } else {
                    valueOf = Float.valueOf(8.0f);
                }
                float floatValue = ((Number) valueOf).floatValue();
                if (floatValue <= 0.0d) {
                    k1.a.a("invalid weight; must be greater than zero");
                }
                float f10 = floatValue;
                long j9 = j7;
                if (f10 > Float.MAX_VALUE) {
                    f10 = Float.MAX_VALUE;
                }
                w5.Q(str, a11, j9, new j1.b1(f10, true), 0, null, false, 0.0f, rVar, 0, 240);
                i11 = i12;
            } else {
                z.c.P();
                throw null;
            }
        }
        rVar.q(false);
        rVar.q(true);
    }

    public static final void g0(boolean z3, of ofVar, k2.z0 z0Var, String str, k2.r rVar) {
        y2.r V = w5.V(y2.o.f9663a, "get-" + ofVar.f1994a);
        boolean g5 = rVar.g(ofVar);
        Object Q = rVar.Q();
        if (g5 || Q == k2.m.f5607a) {
            Q = new a8.u(25, ofVar, z0Var);
            rVar.m0(Q);
        }
        w5.d(str, "arrow.down", 0L, 0L, true, z3, false, null, V, (r8.a) Q, rVar, 24624, 204);
    }

    public static final Double g1(y7.u uVar, double d10, double d11) {
        double cos = Math.cos(d11 * 0.017453292519943295d);
        double d12 = uVar.f10210a;
        double d13 = d10 * 0.017453292519943295d;
        double cos2 = (cos / (Math.cos(d13) * Math.cos(d12 * 0.017453292519943295d))) - (Math.tan(d13) * Math.tan(d12 * 0.017453292519943295d));
        if (Math.abs(cos2) > 1.0d) {
            return null;
        }
        return Double.valueOf((Math.acos(cos2) / 0.017453292519943295d) * 240);
    }

    public static final void h(String str, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        k2.r rVar2;
        s8.j.f("start", str);
        rVar.d0(565393652);
        if (rVar.g(str)) {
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
            rVar2 = rVar;
            w5.w(BuildConfig.FLAVOR, false, 0.0f, null, null, null, null, s2.i.c(1513827952, new i2(str, 4), rVar), rVar2, 12582918, 126);
        } else {
            rVar2 = rVar;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new m2(str, i10, 9);
        }
    }

    public static final void h0(String str, String str2, r8.a aVar, k2.r rVar, int i10) {
        w5.n(str, str2, 0L, 44, pn.b().f1925c, false, 21, null, aVar, rVar, 1575942 | ((i10 << 18) & 234881024), 164);
    }

    public static final cp h1(double d10, double d11) {
        double d12 = d11 * 0.017453292519943295d;
        double d13 = d10 * 0.017453292519943295d;
        return new cp(Math.cos(d13) * Math.cos(d12), Math.cos(d12) * Math.sin(d13), Math.sin(d12));
    }

    public static final void i(String str, r8.a aVar, r8.c cVar, k2.r rVar, int i10) {
        int i11;
        int i12;
        boolean z3;
        s8.j.f("module", str);
        s8.j.f("close", aVar);
        s8.j.f("open", cVar);
        rVar.d0(2027948678);
        if (rVar.g(str)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i13 = i11 | i10;
        if (rVar.i(cVar)) {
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
            w5.D(aVar, false, s2.i.c(-214952344, new c6(str, cVar, aVar, 7), rVar), rVar, 390);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new k(str, aVar, cVar, i10, 5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void i0(final com.oxprobabillity.hardtack.of r24, y2.r r25, k2.r r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 455
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.e9.i0(com.oxprobabillity.hardtack.of, y2.r, k2.r, int, int):void");
    }

    public static final String i1(y7.f fVar) {
        String str = fVar.f10005f;
        if (str == null) {
            y7.s0 s0Var = fVar.f10004d;
            if (s0Var != null) {
                str = y7.j.o(s0Var.P, new String[0]);
            } else {
                str = null;
            }
            if (str == null) {
                String O = a9.u.O(fVar.f10003c, '_', ' ');
                HardtackApp hardtackApp = h7.f1717a;
                return d8.o.n0(a9.n.q0(O, new char[]{' '}, 6), " ", null, null, new s4(16), 30);
            }
        }
        return str;
    }

    public static final void j(String str, String str2, k2.r rVar, int i10) {
        int i11;
        int i12;
        boolean z3;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        Object d10;
        boolean z14;
        s8.j.f("module", str);
        rVar.d0(372751315);
        if (rVar.g(str)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i13 = i11 | i10;
        if (rVar.g(str2)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i14 = i12 | i13;
        if ((i14 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i14 & 1, z3)) {
            nb nbVar = nb.f1948a;
            List f10 = nb.f();
            if (f10 == null || !f10.isEmpty()) {
                Iterator it = f10.iterator();
                while (it.hasNext()) {
                    if (s8.j.b(((ab) it.next()).f1444a.f1994a, str)) {
                        z10 = true;
                        break;
                    }
                }
            }
            z10 = false;
            int i15 = i14 & 14;
            if (i15 == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean h6 = rVar.h(z10) | z11;
            Object Q = rVar.Q();
            k2.f fVar = k2.m.f5607a;
            if (h6 || Q == fVar) {
                nb nbVar2 = nb.f1948a;
                Q = nb.a(str);
                rVar.m0(Q);
            }
            b8.y0 y0Var = (b8.y0) Q;
            if (y0Var == null) {
                rVar.c0(1731733568);
                w5.w(F1("Book", new Object[0], null, null, 28), false, 0.0f, null, null, null, null, s2.i.c(-102941860, new i2(str, 5), rVar), rVar, 12582912, 126);
                rVar.q(false);
            } else {
                if (str2 == null) {
                    rVar.c0(2144361001);
                    if (i15 == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    Object Q2 = rVar.Q();
                    if (z13 || Q2 == fVar) {
                        try {
                            if (y0Var.z("database.js") != null && y0Var.z("nautilus.js") != null) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            d10 = Boolean.valueOf(z14);
                        } catch (Throwable th) {
                            d10 = za.b.d(th);
                        }
                        Boolean bool = Boolean.FALSE;
                        if (d10 instanceof c8.l) {
                            d10 = bool;
                        }
                        Q2 = (Boolean) d10;
                        rVar.m0(Q2);
                    }
                    z12 = ((Boolean) Q2).booleanValue();
                    rVar.q(false);
                } else {
                    rVar.c0(2144362236);
                    rVar.q(false);
                    z12 = false;
                }
                if (z12) {
                    rVar.c0(1731742188);
                    x5.l(str, y0Var, rVar, i15);
                } else {
                    rVar.c0(1731743179);
                    A0(str, str2, rVar, i14 & 126);
                }
                rVar.q(false);
            }
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new hj(i10, 1, str, str2);
        }
    }

    public static final void j0(final double d10, final boolean z3, y2.r rVar, k2.r rVar2, final int i10) {
        int i11;
        int i12;
        boolean z10;
        y2.r rVar3;
        float f10;
        rVar2.d0(1568299590);
        if (rVar2.c(d10)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i13 = i10 | i11;
        if (rVar2.h(z3)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i14 = i13 | i12;
        boolean z11 = true;
        if ((i14 & 147) != 146) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar2.T(i14 & 1, z10)) {
            final long j7 = pn.b().f1925c;
            final long j9 = pn.b().e;
            if (z3) {
                f10 = -1.0f;
            } else {
                f10 = 1.0f;
            }
            rVar3 = rVar;
            y2.r h6 = c3.h.h(rVar3, f10, 1.0f);
            if ((i14 & 14) != 4) {
                z11 = false;
            }
            boolean f11 = rVar2.f(j7) | z11 | rVar2.f(j9);
            Object Q = rVar2.Q();
            if (f11 || Q == k2.m.f5607a) {
                r8.c cVar = new r8.c() { // from class: com.oxprobabillity.hardtack.vf
                    @Override // r8.c
                    public final Object g(Object obj) {
                        boolean z12;
                        double d11;
                        double d12;
                        int i15;
                        double d13;
                        h3.e eVar = (h3.e) obj;
                        s8.j.f("$this$Canvas", eVar);
                        float b10 = e3.e.b(eVar.c()) / 2;
                        double d14 = 3.141592653589793d;
                        double d15 = (d10 / 29.530588853d) * 2 * 3.141592653589793d;
                        if (d15 < 3.141592653589793d) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        double cos = Math.cos(d15);
                        if (!z12) {
                            cos = -cos;
                        }
                        double d16 = cos;
                        h3.e.g0(eVar, j7, b10, 0L, null, 0, 124);
                        f3.i a10 = f3.l.a();
                        int i16 = 0;
                        while (true) {
                            d11 = 60;
                            double d17 = ((i16 / d11) * d14) - 1.5707963267948966d;
                            d12 = d14;
                            float intBitsToFloat = Float.intBitsToFloat((int) (eVar.V() >> 32));
                            if (z12) {
                                i15 = 1;
                            } else {
                                i15 = -1;
                            }
                            double cos2 = Math.cos(d17) * i15;
                            d13 = b10;
                            float f12 = intBitsToFloat + ((float) (cos2 * d13));
                            float intBitsToFloat2 = Float.intBitsToFloat((int) (eVar.V() & 4294967295L)) + ((float) (Math.sin(d17) * d13));
                            if (i16 == 0) {
                                a10.g(f12, intBitsToFloat2);
                            } else {
                                a10.f(f12, intBitsToFloat2);
                            }
                            if (i16 == 60) {
                                break;
                            }
                            i16++;
                            d14 = d12;
                        }
                        int i17 = 0;
                        while (true) {
                            double d18 = 1.5707963267948966d - ((i17 / d11) * d12);
                            a10.f(Float.intBitsToFloat((int) (eVar.V() >> 32)) + ((float) (Math.cos(d18) * d16 * d13)), Float.intBitsToFloat((int) (eVar.V() & 4294967295L)) + ((float) (Math.sin(d18) * d13)));
                            if (i17 != 60) {
                                i17++;
                            } else {
                                a10.d();
                                h3.e.S(eVar, a10, j9, null, 60);
                                return c8.a0.f1343a;
                            }
                        }
                    }
                };
                rVar2.m0(cVar);
                Q = cVar;
            }
            d1.n.a(h6, (r8.c) Q, rVar2, 0);
        } else {
            rVar3 = rVar;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            final y2.r rVar4 = rVar3;
            u10.f5679d = new r8.e(d10, z3, rVar4, i10) { // from class: com.oxprobabillity.hardtack.wf
                public final /* synthetic */ double P;
                public final /* synthetic */ boolean Q;
                public final /* synthetic */ y2.r R;

                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int G = k2.s.G(385);
                    e9.j0(this.P, this.Q, this.R, (k2.r) obj, G);
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static final boolean j1() {
        nb nbVar = nb.f1948a;
        if (nb.e().isEmpty()) {
            b8 b8Var = b8.f1465a;
            List k10 = b8.k();
            if (k10 == null || !k10.isEmpty()) {
                Iterator it = k10.iterator();
                while (it.hasNext()) {
                    if (!((o7) it.next()).d()) {
                        return true;
                    }
                }
            }
            k2.j1 j1Var = ui.f2238a;
            uk.f2252a.getClass();
            if (ui.o(uk.f()) && ui.o(uk.a())) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static final void k(f1 f1Var, String str, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        k2.r rVar2 = rVar;
        s8.j.f("b", f1Var);
        rVar2.d0(-5677059);
        if (rVar2.g(f1Var)) {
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
        if (rVar2.T(i12 & 1, z3)) {
            y2.r h6 = j1.u1.h(j1.u1.f5062a, 50, 0.0f, 2);
            j1.p1 a10 = j1.n1.a(j1.j.g(14), y2.c.Z, rVar2, 54);
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, h6);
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
            w5.J(str, pn.b().f1930i, 0.0f, null, null, rVar, 6, 28);
            if (1.0f <= 0.0d) {
                k1.a.a("invalid weight; must be greater than zero");
            }
            j1.b1 b1Var = new j1.b1(1.0f, true);
            j1.x a11 = j1.w.a(j1.j.f5013c, y2.c.f9650b0, rVar, 0);
            int hashCode2 = Long.hashCode(rVar.T);
            k2.o1 m11 = rVar.m();
            y2.r c11 = y2.a.c(rVar, b1Var);
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar);
            } else {
                rVar.p0();
            }
            k2.s.D(a11, rVar, eVar);
            k2.s.D(m11, rVar, eVar2);
            a1.a.q(hashCode2, rVar, eVar3, rVar, dVar);
            k2.s.D(c11, rVar, eVar4);
            w5.Q(f1Var.f1612c, null, 0L, null, 1, null, false, 0.0f, rVar, 24576, 238);
            String str2 = f1Var.f1613d;
            m4.z zVar = q8.f2058a;
            rVar2 = rVar;
            w5.i(str2, null, q8.e(), 1, null, rVar2, 3072, 18);
            rVar2.q(true);
            rVar2.q(true);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new a8.t(f1Var, str, i10, 15);
        }
    }

    public static final void k0(int i10, k2.r rVar) {
        boolean z3;
        k2.r rVar2;
        rVar.d0(-1242453703);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            rVar2 = rVar;
            w5.O(sn.X, 0.0f, null, x5.L, rVar2, 3078, 6);
        } else {
            rVar2 = rVar;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new re(i10, 29);
        }
    }

    public static final long k1() {
        return f3.s.b(0.95f, pn.b().f1924b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0287, code lost:
    
        if (r6 == r5) goto L69;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0338  */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void l(final r8.c r34, final r8.e r35, k2.r r36, final int r37) {
        /*
            Method dump skipped, instructions count: 996
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.e9.l(r8.c, r8.e, k2.r, int):void");
    }

    public static final void l0(bg bgVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        rVar.d0(1702264116);
        if (rVar.e(bgVar.ordinal())) {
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
            q0(s2.i.c(-1496462083, new b2.k(5, bgVar), rVar), rVar, 6);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new a9.v(bgVar, i10, 13);
        }
    }

    public static xm l1() {
        return (xm) xm.f2380i.getValue();
    }

    public static final void m(int i10, k2.r rVar) {
        boolean z3;
        k2.r rVar2;
        rVar.d0(-241358693);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            rVar2 = rVar;
            w5.O(sn.f2186f0, 0.0f, null, x5.A, rVar2, 3078, 6);
        } else {
            rVar2 = rVar;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new re(i10, 19);
        }
    }

    public static final void m0(String str, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        k2.r rVar2 = rVar;
        rVar2.d0(-1352624407);
        if (rVar2.g(str)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i12 = i10 | i11;
        if ((i12 & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i12 & 1, z3)) {
            m4.z zVar = q8.f2058a;
            w5.i(str, null, q8.c(), 0, null, rVar2, i12 & 14, 26);
            String F1 = F1("Allow location", new Object[0], null, null, 28);
            Object Q = rVar2.Q();
            if (Q == k2.m.f5607a) {
                Q = new pe(8);
                rVar2.m0(Q);
            }
            w5.d(F1, null, 0L, 0L, false, false, false, null, null, (r8.a) Q, rVar, 805306368, 510);
            rVar2 = rVar;
            wc wcVar = wc.f2330a;
            if (wc.e()) {
                rVar2.c0(1503040129);
                w5.i(F1("Location is off for Hardtack. Turn it on in the Settings app.", new Object[0], null, null, 28), null, q8.e(), 0, null, rVar2, 0, 26);
            } else {
                rVar2.c0(-650311687);
            }
            rVar2.q(false);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new m2(str, i10, 10);
        }
    }

    public static final String m1(y7.e3 e3Var) {
        switch (e3Var.ordinal()) {
            case 0:
                return "turn.straight";
            case BuildConfig.VERSION_CODE /* 1 */:
                return "turn.left";
            case Logger.VERBOSE /* 2 */:
                return "turn.right";
            case Logger.DEBUG /* 3 */:
                return "turn.slightLeft";
            case Logger.INFO /* 4 */:
                return "turn.slightRight";
            case 5:
                return "turn.uTurn";
            case 6:
                return "figure.stairs";
            case 7:
                return "turn.roundabout.clockwise";
            case 8:
                return "turn.roundabout";
            case j1.d.f4947d /* 9 */:
                return "turn.arrive";
            default:
                throw new RuntimeException();
        }
    }

    public static final void n(int i10, k2.r rVar) {
        boolean z3;
        k2.r rVar2;
        rVar.d0(-807796136);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            rVar2 = rVar;
            w5.O(sn.f2185e0, 0.0f, null, x5.f2377z, rVar2, 3078, 6);
        } else {
            rVar2 = rVar;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new re(i10, 16);
        }
    }

    public static final void n0(j9 j9Var, String str, long j7, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        boolean z10;
        int i12;
        int i13;
        int i14;
        k2.r rVar2 = rVar;
        rVar2.d0(-778760328);
        if ((i10 & 6) == 0) {
            if (rVar2.i(j9Var)) {
                i14 = 4;
            } else {
                i14 = 2;
            }
            i11 = i14 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar2.g(str)) {
                i13 = 32;
            } else {
                i13 = 16;
            }
            i11 |= i13;
        }
        if ((i10 & 384) == 0) {
            if (rVar2.f(j7)) {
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
        if (rVar2.T(i11 & 1, z3)) {
            float f10 = 16;
            y2.r z11 = j1.d.z(w5.S(j1.u1.f5062a, f3.s.b(0.13f, j7), f10), f10);
            j1.p1 a10 = j1.n1.a(j1.j.g(12), y2.c.Y, rVar2, 6);
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, z11);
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
            int i15 = i11 >> 3;
            w5.J(str, j7, 21, null, null, rVar2, (i15 & 112) | (i15 & 14) | 384, 24);
            if (1.0f <= 0.0d) {
                k1.a.a("invalid weight; must be greater than zero");
            }
            j1.b1 b1Var = new j1.b1(1.0f, true);
            j1.x a11 = j1.w.a(j1.j.g(4), y2.c.f9650b0, rVar2, 6);
            int hashCode2 = Long.hashCode(rVar2.T);
            k2.o1 m11 = rVar2.m();
            y2.r c11 = y2.a.c(rVar2, b1Var);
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
            String str2 = j9Var.f1813b;
            if (str2 == null) {
                rVar2.c0(336078358);
                z10 = false;
                rVar2.q(false);
                rVar2 = rVar2;
            } else {
                rVar2.c0(336078359);
                m4.z zVar = q8.f2058a;
                rVar2 = rVar;
                w5.Q(str2, q8.f(), 0L, null, 0, null, false, 0.0f, rVar2, 0, 252);
                z10 = false;
                rVar2.q(false);
            }
            String str3 = j9Var.f1814c;
            if (str3 == null) {
                rVar2.c0(336112768);
            } else {
                rVar2.c0(336112769);
                w5.Q(str3, null, 0L, null, 0, null, false, 0.0f, rVar2, 0, 254);
                z10 = false;
            }
            rVar2.q(z10);
            rVar2.c0(1811958231);
            Iterator it = j9Var.f1815d.iterator();
            while (it.hasNext()) {
                w5.Q(a1.a.m("• ", ((n9) it.next()).f1946a), null, 0L, null, 0, null, false, 0.0f, rVar2, 0, 254);
            }
            a1.a.y(rVar2, false, true, true);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new ga(j9Var, str, j7, i10);
        }
    }

    public static final cp n1(float[] fArr, double d10, int i10) {
        double d11 = fArr[i10];
        double d12 = fArr[i10 + 3];
        return new cp((Math.cos(d10) * d11) + (Math.sin(d10) * d12), (Math.cos(d10) * d12) - (Math.sin(d10) * d11), fArr[i10 + 6]);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0057, code lost:
    
        if (com.oxprobabillity.hardtack.ui.o(com.oxprobabillity.hardtack.uk.f()) != false) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void o(r8.a r18, k2.r r19, int r20, int r21) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.e9.o(r8.a, k2.r, int, int):void");
    }

    public static final void o0(int i10, k2.r rVar) {
        boolean z3;
        boolean z10;
        rVar.d0(-2104247942);
        int i11 = 0;
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            if (go.d() == fo.P && !go.c()) {
                z10 = false;
            } else {
                z10 = true;
            }
            Object Q = rVar.Q();
            k2.f fVar = k2.m.f5607a;
            if (Q == fVar) {
                Q = new pe(19);
                rVar.m0(Q);
            }
            a.a.a(z10, (r8.a) Q, rVar, 48, 0);
            int ordinal = go.d().ordinal();
            if (ordinal != 0) {
                if (ordinal != 7) {
                    i11 = 1;
                } else {
                    i11 = 2;
                }
            }
            Integer valueOf = Integer.valueOf(i11);
            y2.r f10 = d1.n.f(j1.u1.f5064c, pn.b().f1923a, f3.y.f3602b);
            Object Q2 = rVar.Q();
            if (Q2 == fVar) {
                Q2 = new vc(23);
                rVar.m0(Q2);
            }
            a1.p.b(valueOf, f10, (r8.c) Q2, null, "onboarding", null, x5.f2373v, rVar, 1597824, 40);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new re(i10, 15);
        }
    }

    public static String o1(String str) {
        Object d10;
        s8.j.f("url", str);
        try {
            d10 = new URI(str).getHost();
        } catch (Throwable th) {
            d10 = za.b.d(th);
        }
        if (d10 instanceof c8.l) {
            d10 = null;
        }
        String str2 = (String) d10;
        if (str2 == null) {
            return BuildConfig.FLAVOR;
        }
        return str2;
    }

    public static final void p(int i10, k2.r rVar) {
        boolean z3;
        k2.r rVar2;
        rVar.d0(-1394874654);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            rVar2 = rVar;
            w5.j("sdcard.fill", F1("The SD card is not in the phone", new Object[0], null, null, 28), F1("What you saved on it comes back as soon as you put the card in.", new Object[0], null, null, 28), null, null, rVar2, 6, 56);
        } else {
            rVar2 = rVar;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new re(i10, 20);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x06d9, code lost:
    
        if (r9 == r5) goto L130;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0676 A[EDGE_INSN: B:102:0x0676->B:103:0x0676 BREAK  A[LOOP:2: B:86:0x0603->B:101:0x065e], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x06bd  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x06d7  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x070f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0835  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0872  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x08a5  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x08eb  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x091f  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x094c  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0b45  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0b8d  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0bbe  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0bef  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0ccd  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0d03  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0d3b  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0de3  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0e50  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0f19  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0f8d  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0f02  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0de7  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0d48  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0d12  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0cd1  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0bf3  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0b91  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0b52  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0935  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x08ef  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x08b2  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0839  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x07f1  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x06dc  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x06c2  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0500  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0267 A[LOOP:1: B:55:0x0265->B:56:0x0267, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x060c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void p0(int r78, k2.r r79) {
        /*
            Method dump skipped, instructions count: 4010
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.e9.p0(int, k2.r):void");
    }

    public static String p1(double d10) {
        return (String) z.c.K(F1("New moon", new Object[0], null, null, 28), F1("Waxing crescent", new Object[0], null, null, 28), F1("First quarter", new Object[0], null, null, 28), F1("Waxing gibbous", new Object[0], null, null, 28), F1("Full moon", new Object[0], null, null, 28), F1("Waning gibbous", new Object[0], null, null, 28), F1("Last quarter", new Object[0], null, null, 28), F1("Waning crescent", new Object[0], null, null, 28)).get(((int) Math.floor(((d10 / 29.530588853d) * 8) + 0.5d)) % 8);
    }

    public static final void q(int i10, k2.r rVar) {
        boolean z3;
        k2.r rVar2 = rVar;
        rVar2.d0(1329490944);
        final int i11 = 1;
        final int i12 = 0;
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i10 & 1, z3)) {
            Object Q = rVar2.Q();
            Object obj = k2.m.f5607a;
            if (Q == obj) {
                Q = new g9(18);
                rVar2.m0(Q);
            }
            final t1 t1Var = (t1) p.i("catalog", (r8.a) Q, rVar2, 54);
            ag agVar = (ag) rVar2.k(w5.f2323a);
            Object Q2 = rVar2.Q();
            if (Q2 == obj) {
                Q2 = k2.s.x(Boolean.FALSE);
                rVar2.m0(Q2);
            }
            k2.z0 z0Var = (k2.z0) Q2;
            k2.j1 j1Var = t1Var.f2206a;
            k2.j1 j1Var2 = t1Var.f2207b;
            String str = (String) j1Var.getValue();
            String str2 = (String) j1Var2.getValue();
            p1 p1Var = p1.f2026a;
            Integer valueOf = Integer.valueOf(p1.d().f1806c.size());
            boolean g5 = rVar2.g(t1Var);
            Object Q3 = rVar2.Q();
            h8.c cVar = null;
            if (g5 || Q3 == obj) {
                Q3 = new b2.c(t1Var, cVar, 8);
                rVar2.m0(Q3);
            }
            k2.s.f(str, str2, valueOf, (r8.e) Q3, rVar2);
            Object Q4 = rVar2.Q();
            if (Q4 == obj) {
                Q4 = new g0(2, cVar, 7);
                rVar2.m0(Q4);
            }
            k2.s.h(c8.a0.f1343a, rVar2, (r8.e) Q4);
            String F1 = F1("All books", new Object[0], null, null, 28);
            s2.d c10 = s2.i.c(535328102, new e(10, t1Var, z0Var), rVar2);
            s2.d c11 = s2.i.c(783240512, new r8.e() { // from class: com.oxprobabillity.hardtack.ob
                @Override // r8.e
                public final Object e(Object obj2, Object obj3) {
                    boolean z10;
                    boolean z11;
                    int i13 = i12;
                    k2.r rVar3 = (k2.r) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    switch (i13) {
                        case 0:
                            if ((intValue & 3) != 2) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (rVar3.T(intValue & 1, z10)) {
                                t1 t1Var2 = t1Var;
                                String str3 = (String) t1Var2.f2206a.getValue();
                                String F12 = e9.F1("Title or topic", new Object[0], null, null, 28);
                                y2.r D = j1.d.D(j1.d.B(y2.o.f9663a, jf.f1825a, 0.0f, 2), 0.0f, 0.0f, 0.0f, 8, 7);
                                boolean g10 = rVar3.g(t1Var2);
                                Object Q5 = rVar3.Q();
                                if (g10 || Q5 == k2.m.f5607a) {
                                    Q5 = new pb(t1Var2, 1);
                                    rVar3.m0(Q5);
                                }
                                w5.z(str3, F12, D, null, null, (r8.c) Q5, rVar3, 384, 24);
                            } else {
                                rVar3.W();
                            }
                            return c8.a0.f1343a;
                        default:
                            if ((intValue & 3) != 2) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (rVar3.T(intValue & 1, z11)) {
                                List list = (List) t1Var.f2208c.getValue();
                                if (list != null && list.isEmpty()) {
                                    rVar3.c0(191347389);
                                    w5.j("magnifyingglass", e9.F1("Nothing found", new Object[0], null, null, 28), e9.F1("Try another word or all languages.", new Object[0], null, null, 28), null, null, rVar3, 6, 56);
                                } else {
                                    rVar3.c0(1636889216);
                                }
                                rVar3.q(false);
                            } else {
                                rVar3.W();
                            }
                            return c8.a0.f1343a;
                    }
                }
            }, rVar2);
            s2.d c12 = s2.i.c(-1157341502, new r8.e() { // from class: com.oxprobabillity.hardtack.ob
                @Override // r8.e
                public final Object e(Object obj2, Object obj3) {
                    boolean z10;
                    boolean z11;
                    int i13 = i11;
                    k2.r rVar3 = (k2.r) obj2;
                    int intValue = ((Integer) obj3).intValue();
                    switch (i13) {
                        case 0:
                            if ((intValue & 3) != 2) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (rVar3.T(intValue & 1, z10)) {
                                t1 t1Var2 = t1Var;
                                String str3 = (String) t1Var2.f2206a.getValue();
                                String F12 = e9.F1("Title or topic", new Object[0], null, null, 28);
                                y2.r D = j1.d.D(j1.d.B(y2.o.f9663a, jf.f1825a, 0.0f, 2), 0.0f, 0.0f, 0.0f, 8, 7);
                                boolean g10 = rVar3.g(t1Var2);
                                Object Q5 = rVar3.Q();
                                if (g10 || Q5 == k2.m.f5607a) {
                                    Q5 = new pb(t1Var2, 1);
                                    rVar3.m0(Q5);
                                }
                                w5.z(str3, F12, D, null, null, (r8.c) Q5, rVar3, 384, 24);
                            } else {
                                rVar3.W();
                            }
                            return c8.a0.f1343a;
                        default:
                            if ((intValue & 3) != 2) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (rVar3.T(intValue & 1, z11)) {
                                List list = (List) t1Var.f2208c.getValue();
                                if (list != null && list.isEmpty()) {
                                    rVar3.c0(191347389);
                                    w5.j("magnifyingglass", e9.F1("Nothing found", new Object[0], null, null, 28), e9.F1("Try another word or all languages.", new Object[0], null, null, 28), null, null, rVar3, 6, 56);
                                } else {
                                    rVar3.c0(1636889216);
                                }
                                rVar3.q(false);
                            } else {
                                rVar3.W();
                            }
                            return c8.a0.f1343a;
                    }
                }
            }, rVar2);
            boolean g10 = rVar2.g(t1Var) | rVar2.g(agVar);
            Object Q5 = rVar2.Q();
            if (g10 || Q5 == obj) {
                Q5 = new b1.k0(14, t1Var, agVar);
                rVar2.m0(Q5);
            }
            w5.s(F1, false, c10, null, c11, c12, (r8.c) Q5, rVar, 1597824, 42);
            rVar2 = rVar;
            if (((Boolean) z0Var.getValue()).booleanValue()) {
                rVar2.c0(2035565281);
                String F12 = F1("Language", new Object[0], null, null, 28);
                List J = z.c.J(new c8.j(BuildConfig.FLAVOR, F1("All languages", new Object[0], null, null, 28)));
                List<c8.j> e = p1.e();
                ArrayList arrayList = new ArrayList(d8.p.T(e, 10));
                for (c8.j jVar : e) {
                    Object obj2 = jVar.P;
                    p1 p1Var2 = p1.f2026a;
                    arrayList.add(new c8.j(obj2, p1.f((String) obj2) + " (" + jVar.Q + ")"));
                }
                ArrayList v0 = d8.o.v0(J, arrayList);
                String str3 = (String) j1Var2.getValue();
                if (str3 == null) {
                    str3 = BuildConfig.FLAVOR;
                }
                Object Q6 = rVar2.Q();
                if (Q6 == obj) {
                    Q6 = new t6(z0Var, 9);
                    rVar2.m0(Q6);
                }
                r8.a aVar = (r8.a) Q6;
                boolean g11 = rVar2.g(t1Var);
                Object Q7 = rVar2.Q();
                if (g11 || Q7 == obj) {
                    Q7 = new pb(t1Var, i12);
                    rVar2.m0(Q7);
                }
                w5.h(F12, v0, str3, aVar, (r8.c) Q7, rVar2, 3072);
            } else {
                rVar2.c0(-1321769502);
            }
            rVar2.q(false);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new b8.b0(i10, 20);
        }
    }

    public static final void q0(s2.d dVar, k2.r rVar, int i10) {
        boolean z3;
        rVar.d0(125870289);
        if ((i10 & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            float f10 = 10;
            float f11 = 26;
            y2.r z10 = j1.d.z(C1(w5.S(c3.h.i(j1.u1.r(j1.d.D(j1.d.B(y2.o.f9663a, f10, 0.0f, 2), 0.0f, 0.0f, 0.0f, f10, 7), 0.0f, 620, 1).e(j1.u1.f5062a), 14, r1.e.a(f11)), pn.b().f1924b, f11)), 18);
            j1.x a10 = j1.w.a(j1.j.g(12), y2.c.f9650b0, rVar, 6);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.r c10 = y2.a.c(rVar, z10);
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
            dVar.c(j1.y.f5088a, rVar, 54);
            rVar.q(true);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new u4(dVar, i10, 2);
        }
    }

    public static final String q1(double d10, int i10) {
        List list = jb.f1817a;
        NumberFormat numberInstance = NumberFormat.getNumberInstance(jb.f().f1658b);
        numberInstance.setGroupingUsed(false);
        numberInstance.setMinimumFractionDigits(i10);
        numberInstance.setMaximumFractionDigits(i10);
        String format = numberInstance.format(d10);
        s8.j.e("format(...)", format);
        return format;
    }

    public static final void r(r8.a aVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        rVar.d0(-612005423);
        if (rVar.i(aVar)) {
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
            w5.n("xmark", F1("Close", new Object[0], null, null, 28), pn.b().f1927f, 40, 0L, false, 21, null, aVar, rVar, ((i12 << 24) & 234881024) | 1575942, 176);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new a1(i10, 3, aVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void r0(java.io.File r24, java.lang.String r25, r8.f r26, k2.r r27, int r28, int r29) {
        /*
            Method dump skipped, instructions count: 618
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.e9.r0(java.io.File, java.lang.String, r8.f, k2.r, int, int):void");
    }

    public static PendingIntent r1(String str) {
        s8.j.f("what", str);
        PendingIntent activity = PendingIntent.getActivity(h7.g(), str.hashCode(), new Intent(h7.g(), (Class<?>) MainActivity.class).putExtra("show", str).addFlags(603979776), 201326592);
        s8.j.e("getActivity(...)", activity);
        return activity;
    }

    public static final void s(int i10, k2.r rVar) {
        boolean z3;
        k2.r rVar2;
        rVar.d0(-1958489229);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            rVar2 = rVar;
            w5.O(sn.Y, 0.0f, null, x5.f2368q, rVar2, 3078, 6);
        } else {
            rVar2 = rVar;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new re(i10, 9);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.lang.String, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v29, types: [java.lang.String, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r6v30, types: [java.lang.String, java.lang.Number] */
    /* JADX WARN: Type inference failed for: r6v31 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void s0(y7.r r28, boolean r29, r8.c r30, k2.r r31, int r32, int r33) {
        /*
            Method dump skipped, instructions count: 1135
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.e9.s0(y7.r, boolean, r8.c, k2.r, int, int):void");
    }

    public static List s1(String str) {
        s8.j.f("xml", str);
        return z8.j.M(z8.j.J(new o8.h(2, new z8.f(new z8.p(new z8.f(a9.l.b(new a9.l("<url[^>]*?priority=\"(\\d+)\"[^>]*>\\s*(https?:[^<\\s]+)\\s*</url>"), str), true, new vc(12)), new vc(13)), false, new v2.d(8)), new w0(11)), new vc(14)));
    }

    public static final void t(y2.r rVar, k2.r rVar2, int i10) {
        int i11;
        boolean z3;
        final boolean z10;
        boolean z11;
        int i12;
        long j7;
        rVar2.d0(-1225629099);
        if (rVar2.g(rVar)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i13 = i11 | i10;
        int i14 = 0;
        if ((i13 & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i13 & 1, z3)) {
            y2.r f10 = d1.n.f(j1.u1.m(rVar, 266), pn.b().f1924b, r1.e.f7867a);
            v3.n0 d10 = j1.q.d(y2.c.T, false);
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
            final long j9 = pn.b().f1927f;
            final long j10 = pn.b().f1926d;
            List K = z.c.K(0, 2, 4, 6);
            ArrayList arrayList = new ArrayList(d8.p.T(K, 10));
            Iterator it = K.iterator();
            while (it.hasNext()) {
                arrayList.add((String) x5.D().get(((Number) it.next()).intValue()));
            }
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i15 = 0;
                while (i15 < size) {
                    Object obj = arrayList.get(i15);
                    i15++;
                    if (((String) obj).length() > 2) {
                        z10 = true;
                        break;
                    }
                }
            }
            z10 = false;
            j1.d0 d0Var = j1.u1.f5064c;
            boolean h6 = rVar2.h(z10) | rVar2.f(j9) | rVar2.f(j10);
            Object Q = rVar2.Q();
            if (!h6 && Q != k2.m.f5607a) {
                z11 = z10;
            } else {
                Q = new r8.c() { // from class: com.oxprobabillity.hardtack.xf
                    @Override // r8.c
                    public final Object g(Object obj2) {
                        int i16;
                        long j11;
                        float f11;
                        h3.e eVar = (h3.e) obj2;
                        s8.j.f("$this$Canvas", eVar);
                        int i17 = 0;
                        while (i17 < 36) {
                            int i18 = i17 % 9;
                            if (i18 != 0) {
                                boolean z12 = true;
                                if (!z10 || !z.c.K(1, 8).contains(Integer.valueOf(i18))) {
                                    double d11 = ((i17 * 10) * 3.141592653589793d) / 180;
                                    if (i17 % 3 != 0) {
                                        z12 = false;
                                    }
                                    if (z12) {
                                        j11 = j9;
                                    } else {
                                        j11 = j10;
                                    }
                                    if (z12) {
                                        f11 = 4.5f;
                                    } else {
                                        f11 = 3.0f;
                                    }
                                    float b10 = f11 * eVar.b();
                                    long V = eVar.V();
                                    double d12 = 116;
                                    i16 = i17;
                                    float sin = (float) (Math.sin(d11) * d12 * eVar.b());
                                    float b11 = (float) ((-Math.cos(d11)) * d12 * eVar.b());
                                    long j12 = j11;
                                    h3.e.g0(eVar, j12, b10, e3.b.f(V, (Float.floatToRawIntBits(b11) & 4294967295L) | (Float.floatToRawIntBits(sin) << 32)), null, 0, 120);
                                    i17 = i16 + 1;
                                }
                            }
                            i16 = i17;
                            i17 = i16 + 1;
                        }
                        return c8.a0.f1343a;
                    }
                };
                z11 = z10;
                rVar2.m0(Q);
            }
            d1.n.a(d0Var, (r8.c) Q, rVar2, 6);
            rVar2.c0(1017330481);
            Iterator it2 = arrayList.iterator();
            int i16 = 0;
            while (it2.hasNext()) {
                int i17 = i16 + 1;
                String str = (String) it2.next();
                y2.r g5 = c3.h.g(j1.u1.f5064c, i16 * 90.0f);
                v3.n0 d11 = j1.q.d(y2.c.Q, false);
                int hashCode2 = Long.hashCode(rVar2.T);
                k2.o1 m11 = rVar2.m();
                y2.r c11 = y2.a.c(rVar2, g5);
                x3.h.O.getClass();
                x3.f fVar2 = x3.g.f9317b;
                rVar2.f0();
                if (rVar2.S) {
                    rVar2.l(fVar2);
                } else {
                    rVar2.p0();
                }
                k2.s.D(d11, rVar2, x3.g.f9320f);
                k2.s.D(m11, rVar2, x3.g.e);
                k2.s.u(rVar2, Integer.valueOf(hashCode2), x3.g.f9321g);
                k2.s.z(rVar2, x3.g.f9322h);
                k2.s.D(c11, rVar2, x3.g.f9319d);
                m4.z zVar = q8.f2058a;
                if (z11) {
                    i12 = 28;
                } else {
                    i12 = 34;
                }
                i4.p0 j11 = q8.j(i12, q8.f2060c);
                if (i16 == 0) {
                    j7 = pn.b().f1931j;
                } else {
                    j7 = pn.b().e;
                }
                w5.Q(str, j11, j7, null, 0, null, false, 0.0f, rVar2, 0, 248);
                rVar2.q(true);
                i16 = i17;
            }
            rVar2.q(false);
            rVar2.q(true);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new yf(rVar, i10, i14);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v33 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void t0(final com.oxprobabillity.hardtack.ki r34, java.lang.String r35, k2.r r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 937
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.e9.t0(com.oxprobabillity.hardtack.ki, java.lang.String, k2.r, int, int):void");
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, s8.t] */
    public static ArrayList t1(long j7, String str, boolean z3, long j9) {
        Iterable iterable;
        Object obj;
        double d10;
        s8.j.f("language", str);
        String b10 = kb.b(str);
        ArrayList arrayList = new ArrayList();
        ?? obj2 = new Object();
        obj2.P = j7;
        v1(j7, obj2, b10, j9, arrayList, "hardtack_{l}_survival", 0.2d);
        List K = z.c.K("zimgit-water_en", "nhs.uk_en_medicines", "zimgit-knots_en", "zimgit-medicine_en");
        if (b10.equals("en")) {
            Iterator it = K.iterator();
            while (it.hasNext()) {
                v1(j7, obj2, b10, j9, arrayList, (String) it.next(), 0.2d);
            }
        }
        ArrayList w12 = w1(j9, b10, "wikipedia_{l}_top");
        if (b10.equals("en")) {
            p1 p1Var = p1.f2026a;
            iterable = p1.a("wikipedia_en_top1m");
        } else {
            iterable = d8.v.P;
        }
        List A0 = d8.o.A0(d8.o.v0(d8.o.v0(w12, iterable), w1(j9, b10, "wikipedia_{l}_all")), new w0(10));
        ListIterator listIterator = A0.listIterator(A0.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                Object previous = listIterator.previous();
                s1 s1Var = (s1) previous;
                ListIterator listIterator2 = listIterator;
                if (s1Var.f2168k <= ((long) (j7 * 0.62d)) && !s8.j.b(s1Var.f2161c, "mini")) {
                    obj = previous;
                    break;
                }
                listIterator = listIterator2;
            } else {
                obj = null;
                break;
            }
        }
        s1 s1Var2 = (s1) obj;
        if (s1Var2 == null) {
            s1Var2 = (s1) d8.o.j0(w1(j9, b10, "wikipedia_{l}_top"));
        }
        if (s1Var2 != null) {
            u1(obj2, j9, arrayList, wk.b(s1Var2));
        }
        if (j7 >= 4000000000L) {
            List list = a.f1423n;
            u1(obj2, j9, arrayList, x5.F().a());
        }
        v1(j7, obj2, b10, j9, arrayList, "wikipedia_{l}_medicine", 0.12d);
        if (!b10.equals("en")) {
            for (String str2 : z.c.K("medlineplus.gov_{l}_all", "ready.gov_{l}_all", "ifixit_{l}_all", "wiktionary_{l}_all", "wikibooks_{l}_all", "wikivoyage_{l}_all")) {
                p1 p1Var2 = p1.f2026a;
                if (!p1.a(a9.u.P(str2, "{l}", b10)).isEmpty()) {
                    v1(j7, obj2, b10, j9, arrayList, str2, 0.09d);
                }
            }
            Iterator it2 = K.iterator();
            while (it2.hasNext()) {
                v1(j7, obj2, b10, j9, arrayList, (String) it2.next(), 0.05d);
            }
        } else {
            v1(j7, obj2, b10, j9, arrayList, "wiktionary_en-simple_all", 0.05d);
        }
        Iterator it3 = z.c.K("zimgit-food-preparation_en", "outdoors.stackexchange.com_en_all", "irp.fas.org_en_military-medicine").iterator();
        while (it3.hasNext()) {
            v1(j7, obj2, b10, j9, arrayList, (String) it3.next(), 0.05d);
        }
        v1(j7, obj2, b10, j9, arrayList, "wikivoyage_{l}_all", 0.05d);
        Iterator it4 = z.c.K("ham.stackexchange.com_en_all", "mechanics.stackexchange.com_en_all", "cd3wdproject.org_en_all", "zimgit-post-disaster_en", "gardening.stackexchange.com_en_all", "medlineplus.gov_en_all", "ifixit_{l}_all", "appropedia_en_all").iterator();
        while (it4.hasNext()) {
            v1(j7, obj2, b10, j9, arrayList, (String) it4.next(), 0.09d);
        }
        if (z3) {
            Iterator it5 = z.c.K("devdocs_en_python", "devdocs_en_c", "devdocs_en_bash", "devdocs_en_git", "archlinux_en_all").iterator();
            while (it5.hasNext()) {
                v1(j7, obj2, b10, j9, arrayList, (String) it5.next(), 0.05d);
            }
            v1(j7, obj2, b10, j9, arrayList, "unix.stackexchange.com_en_all", 0.12d);
        }
        v1(j7, obj2, b10, j9, arrayList, "wiktionary_{l}_all", 0.15d);
        v1(j7, obj2, b10, j9, arrayList, "gutenberg_{l}_all", 0.5d);
        if (!b10.equals("en")) {
            v1(j7, obj2, b10, j9, arrayList, "wikipedia_en_all", 0.6d);
            v1(j7, obj2, b10, j9, arrayList, "gutenberg_en_all", 0.5d);
        }
        if (z3) {
            d10 = 0.5d;
        } else {
            d10 = 0.0d;
        }
        v1(j7, obj2, b10, j9, arrayList, "stackoverflow.com_en_all", d10);
        return arrayList;
    }

    public static final void u(y7.u uVar, y7.u uVar2, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        double d10;
        int i12;
        int i13;
        k2.r rVar2 = rVar;
        s8.j.f("from", uVar);
        s8.j.f("to", uVar2);
        rVar2.d0(-285372368);
        if ((i10 & 6) == 0) {
            if (rVar2.i(uVar)) {
                i13 = 4;
            } else {
                i13 = 2;
            }
            i11 = i13 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar2.i(uVar2)) {
                i12 = 32;
            } else {
                i12 = 16;
            }
            i11 |= i12;
        }
        if ((i11 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i11 & 1, z3)) {
            boolean g5 = rVar2.g(uVar) | rVar2.g(uVar2);
            Object Q = rVar2.Q();
            k2.f fVar = k2.m.f5607a;
            if (g5 || Q == fVar) {
                Q = Double.valueOf(x5.v(uVar, uVar2));
                rVar2.m0(Q);
            }
            final double doubleValue = ((Number) Q).doubleValue();
            final String T = x5.T(x5.x(uVar, uVar2));
            boolean g10 = rVar2.g(T) | rVar2.c(doubleValue);
            Object Q2 = rVar2.Q();
            if (g10 || Q2 == fVar) {
                Q2 = new r8.c() { // from class: com.oxprobabillity.hardtack.me
                    @Override // r8.c
                    public final Object g(Object obj) {
                        f4.a0 a0Var = (f4.a0) obj;
                        s8.j.f("$this$clearAndSetSemantics", a0Var);
                        f4.x.c(a0Var, T + " " + x5.w(doubleValue));
                        return c8.a0.f1343a;
                    }
                };
                rVar2.m0(Q2);
            }
            y2.o oVar = y2.o.f9663a;
            y2.r a10 = f4.p.a(oVar, (r8.c) Q2);
            j1.p1 a11 = j1.n1.a(j1.j.g(7), y2.c.Z, rVar2, 54);
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, a10);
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
            w5.Q(T, q8.b(13, false), 0L, null, 0, null, false, 0.0f, rVar, 0, 252);
            long j7 = pn.b().f1930i;
            float f10 = 16;
            wc wcVar = wc.f2330a;
            Double f11 = wc.f();
            if (f11 != null) {
                d10 = f11.doubleValue();
            } else {
                d10 = 0.0d;
            }
            rVar2 = rVar;
            w5.J("location.north.fill", j7, f10, c3.h.g(oVar, (float) (doubleValue - d10)), null, rVar2, 390, 16);
            rVar2.q(true);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new b1.j1(uVar, uVar2, i10, 4);
        }
    }

    public static final void u0(ni niVar, r8.a aVar, r8.c cVar, r8.a aVar2, k2.r rVar, int i10) {
        int i11;
        int i12;
        int i13;
        boolean z3;
        r8.a aVar3;
        r8.c cVar2;
        r8.a aVar4;
        ni niVar2;
        s8.j.f("close", aVar);
        s8.j.f("saved", cVar);
        s8.j.f("deleted", aVar2);
        rVar.d0(611375493);
        if (rVar.i(niVar)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i14 = i11 | i10;
        if (rVar.i(cVar)) {
            i12 = 256;
        } else {
            i12 = 128;
        }
        int i15 = i14 | i12;
        if (rVar.i(aVar2)) {
            i13 = 2048;
        } else {
            i13 = 1024;
        }
        int i16 = i15 | i13;
        if ((i16 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i16 & 1, z3)) {
            aVar3 = aVar2;
            b1 b1Var = new b1(niVar, cVar, aVar, aVar3, 4);
            niVar2 = niVar;
            cVar2 = cVar;
            aVar4 = aVar;
            w5.D(aVar4, false, s2.i.c(-485037341, b1Var, rVar), rVar, 390);
        } else {
            aVar3 = aVar2;
            cVar2 = cVar;
            aVar4 = aVar;
            niVar2 = niVar;
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new se(niVar2, aVar4, cVar2, aVar3, i10);
        }
    }

    public static final void u1(s8.t tVar, long j7, ArrayList arrayList, of ofVar) {
        long j9 = ofVar.f1999g;
        if (j9 <= Math.min(tVar.P, j7)) {
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    String str = ((of) obj).f1994a;
                    if (a9.u.R(str, "zim:", false)) {
                        str = a9.n.w0(str, ':', str);
                    }
                    String str2 = ofVar.f1994a;
                    if (a9.u.R(str2, "zim:", false)) {
                        str2 = a9.n.w0(str2, ':', str2);
                    }
                    if (str.equals(str2)) {
                        return;
                    }
                }
            }
            arrayList.add(ofVar);
            tVar.P -= j9;
        }
    }

    public static final void v(String str, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        k2.r rVar2;
        s8.j.f("id", str);
        rVar.d0(-567803501);
        if (rVar.g(str)) {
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
            nb nbVar = nb.f1948a;
            ab j7 = nb.j(str);
            if (j7 == null) {
                rVar.c0(-1852834779);
                rVar.q(false);
                rVar2 = rVar;
            } else {
                rVar.c0(-1852834778);
                rVar2 = rVar;
                r0(j7.a(), j7.f1444a.b(), null, rVar2, 0, 4);
                rVar2.q(false);
            }
        } else {
            rVar2 = rVar;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new m2(str, i10, 8);
        }
    }

    public static final void v0(od odVar, r8.c cVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        rVar.d0(804523631);
        if (rVar.i(odVar)) {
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
            q0(s2.i.c(1763222392, new e(14, odVar, cVar), rVar), rVar, 6);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new a8.t(odVar, cVar, i10, 18);
        }
    }

    public static final void v1(long j7, s8.t tVar, String str, long j9, ArrayList arrayList, String str2, double d10) {
        Object obj;
        long min = Math.min((long) (j7 * d10), tVar.P);
        ArrayList w12 = w1(j9, str, str2);
        ListIterator listIterator = w12.listIterator(w12.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                obj = listIterator.previous();
                if (((s1) obj).f2168k <= min) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        s1 s1Var = (s1) obj;
        if (s1Var != null) {
            u1(tVar, j9, arrayList, wk.b(s1Var));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v5 */
    public static final void w(o7 o7Var, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        boolean z10;
        double min;
        long a10;
        int i12;
        String h6;
        long j7;
        k2.r rVar2 = rVar;
        of ofVar = o7Var.f1979a;
        n7 n7Var = o7Var.f1980b;
        long j9 = o7Var.f1981c;
        rVar2.d0(-696401085);
        if (rVar2.i(o7Var)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i13 = i11 | i10;
        if ((i13 & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i13 & 1, z3)) {
            j1.x a11 = j1.w.a(j1.j.g(5), y2.c.f9650b0, rVar2, 6);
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
            k2.s.D(a11, rVar2, x3.g.f9320f);
            k2.s.D(m10, rVar2, x3.g.e);
            k2.s.u(rVar2, Integer.valueOf(hashCode), x3.g.f9321g);
            k2.s.z(rVar2, x3.g.f9322h);
            k2.s.D(c10, rVar2, x3.g.f9319d);
            if (n7Var == n7.T) {
                z10 = true;
            } else {
                z10 = false;
            }
            b8 b8Var = b8.f1465a;
            long s10 = b8.s(o7Var);
            if (ofVar.f2007o && j9 <= 0) {
                rVar2.c0(-1986458199);
                rVar2.q(false);
                i12 = 0;
            } else {
                rVar2.c0(1875579850);
                if (j9 <= 0) {
                    min = 0.0d;
                } else {
                    min = Math.min(1.0d, b8.s(o7Var) / j9);
                }
                if (z10) {
                    a10 = pn.b().f1931j;
                } else {
                    a10 = ofVar.f1995b.a();
                }
                i12 = 0;
                I(min, a10, j1.u1.r(oVar, 0.0f, 220, 1), 24, rVar2, 3456, 0);
                rVar2.q(false);
            }
            if (!o7Var.d()) {
                h6 = F1("Waiting for the SD card", new Object[i12], null, null, 28);
            } else {
                int ordinal = n7Var.ordinal();
                if (ordinal != 0 && ordinal != 1) {
                    if (ordinal != 2) {
                        if (ordinal != 3) {
                            if (ordinal == 4) {
                                h6 = o7Var.f1984g;
                                if (h6 == null) {
                                    h6 = F1("Stopped", new Object[i12], null, null, 28);
                                }
                            } else {
                                throw new RuntimeException();
                            }
                        } else {
                            h6 = F1("Checking the file", new Object[i12], null, null, 28);
                        }
                    } else {
                        h6 = F1("Paused at {0}", new Object[]{h7.h(s10)}, null, null, 28);
                    }
                } else if (j9 > 0) {
                    h6 = F1("{0} of {1}", new Object[]{h7.h(s10), h7.h(j9)}, null, null, 28);
                } else {
                    h6 = h7.h(s10);
                }
            }
            i4.p0 b10 = q8.b(12, i12);
            mh b11 = pn.b();
            if (z10) {
                j7 = b11.f1931j;
            } else {
                j7 = b11.f1927f;
            }
            w5.Q(h6, b10, j7, null, 3, null, false, 0.0f, rVar, 24576, 232);
            rVar2 = rVar;
            rVar2.q(true);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new a9.v(o7Var, i10, 10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void w0(final java.lang.String r28, final java.lang.String r29, final java.lang.String r30, final y7.u r31, final y7.u r32, float r33, final r8.a r34, k2.r r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 512
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.e9.w0(java.lang.String, java.lang.String, java.lang.String, y7.u, y7.u, float, r8.a, k2.r, int, int):void");
    }

    public static final ArrayList w1(long j7, String str, String str2) {
        p1 p1Var = p1.f2026a;
        List a10 = p1.a(a9.u.P(str2, "{l}", str));
        if (a10.isEmpty()) {
            a10 = p1.a(a9.u.P(str2, "{l}", "en"));
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : a10) {
            if (((s1) obj).f2168k <= j7) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final void x(int i10, k2.r rVar) {
        boolean z3;
        k2.r rVar2;
        k2.t1 u10;
        b8.b0 b0Var;
        rVar.d0(-1853874653);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            b8 b8Var = b8.f1465a;
            if (b8.k().isEmpty()) {
                u10 = rVar.u();
                if (u10 != null) {
                    b0Var = new b8.b0(i10, 22);
                    u10.f5679d = b0Var;
                }
                return;
            }
            final boolean n9 = b8.n();
            rVar2 = rVar;
            w5.e(null, 0L, 4, s2.i.c(-1395070029, new r8.f() { // from class: com.oxprobabillity.hardtack.wb
                /* JADX WARN: Removed duplicated region for block: B:24:0x0168  */
                /* JADX WARN: Removed duplicated region for block: B:27:0x0183  */
                /* JADX WARN: Removed duplicated region for block: B:32:0x01d3 A[LOOP:0: B:30:0x01cd->B:32:0x01d3, LOOP_END] */
                /* JADX WARN: Removed duplicated region for block: B:36:0x01f2  */
                /* JADX WARN: Removed duplicated region for block: B:49:0x0190  */
                /* JADX WARN: Removed duplicated region for block: B:50:0x016c  */
                /* JADX WARN: Type inference failed for: r15v1 */
                /* JADX WARN: Type inference failed for: r15v2, types: [y2.r, java.lang.String, java.lang.Number] */
                /* JADX WARN: Type inference failed for: r15v3 */
                @Override // r8.f
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object c(java.lang.Object r28, java.lang.Object r29, java.lang.Object r30) {
                    /*
                        Method dump skipped, instructions count: 579
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.wb.c(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
                }
            }, rVar), rVar2, 3456, 3);
        } else {
            rVar2 = rVar;
            rVar2.W();
        }
        u10 = rVar2.u();
        if (u10 != null) {
            b0Var = new b8.b0(i10, 23);
            u10.f5679d = b0Var;
        }
    }

    public static final void x0(int i10, k2.r rVar) {
        boolean z3;
        rVar.d0(1927919411);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            w5.w(F1("Where to save", new Object[0], null, null, 28), true, 0.0f, null, null, null, null, x5.C, rVar, 12582960, 124);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new re(i10, 21);
        }
    }

    public static void x1() {
        GuidanceService guidanceService = GuidanceService.P;
        if (guidanceService != null) {
            c8.j E1 = E1();
            if (s8.j.b(E1.toString(), GuidanceService.Q)) {
                return;
            }
            GuidanceService.Q = E1.toString();
            ((NotificationManager) guidanceService.getSystemService(NotificationManager.class)).notify(73, guidanceService.a());
        }
    }

    public static final void y(r8.a aVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        int i12;
        s8.j.f("close", aVar);
        rVar.d0(-1972435199);
        if ((i10 & 6) == 0) {
            if (rVar.i(aVar)) {
                i12 = 4;
            } else {
                i12 = 2;
            }
            i11 = i12 | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i11 & 1, z3)) {
            Object Q = rVar.Q();
            if (Q == k2.m.f5607a) {
                Q = new om("emergency");
                rVar.m0(Q);
            }
            om omVar = (om) Q;
            y2.r w10 = j1.d.w(y2.o.f9663a);
            v3.n0 d10 = j1.q.d(y2.c.P, false);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.r c10 = y2.a.c(rVar, w10);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar);
            } else {
                rVar.p0();
            }
            k2.s.D(d10, rVar, x3.g.f9320f);
            k2.s.D(m10, rVar, x3.g.e);
            k2.s.u(rVar, Integer.valueOf(hashCode), x3.g.f9321g);
            k2.s.z(rVar, x3.g.f9322h);
            k2.s.D(c10, rVar, x3.g.f9319d);
            p.c(omVar, s2.i.c(-982617272, new a1(2, aVar), rVar), rVar, 48);
            rVar.q(true);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new ca(i10, 0, aVar);
        }
    }

    public static final void y0(int i10, k2.r rVar) {
        boolean z3;
        k2.r rVar2;
        rVar.d0(-541213768);
        if (i10 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            rVar2 = rVar;
            w5.O(sn.f2195o0, 14, null, x5.B, rVar2, 3126, 4);
        } else {
            rVar2 = rVar;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new re(i10, 17);
        }
    }

    public static void y1(List list, r8.c cVar) {
        s8.j.f("list", list);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            String str = (String) obj;
            s8.j.f("p", str);
            if (h7.g().checkSelfPermission(str) != 0) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            cVar.g(Boolean.TRUE);
            return;
        }
        MainActivity mainActivity = MainActivity.f1420k0;
        if (mainActivity != null) {
            mainActivity.f1421i0 = new b1.f1(cVar, 2);
            mainActivity.f1422j0.D(arrayList.toArray(new String[0]));
        } else {
            cVar.g(Boolean.FALSE);
        }
    }

    public static final void z(float f10, k2.r rVar, int i10, int i11) {
        int i12;
        int i13;
        boolean z3;
        k2.r rVar2;
        rVar.d0(-280895418);
        int i14 = i11 & 1;
        if (i14 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            if (rVar.d(f10)) {
                i13 = 4;
            } else {
                i13 = 2;
            }
            i12 = i13 | i10;
        } else {
            i12 = i10;
        }
        if ((i12 & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i12 & 1, z3)) {
            if (i14 != 0) {
                f10 = 44;
            }
            rVar2 = rVar;
            d1.n.b(g0.d.D(2131165286, rVar), null, c3.h.a(j1.u1.m(y2.o.f9663a, f10), r1.e.f7867a), null, null, 0.0f, rVar2, 56, 120);
        } else {
            rVar2 = rVar;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new d5(f10, i10, i11, 2);
        }
    }

    public static final void z0(final String str, final y2.r rVar, k2.r rVar2, final int i10) {
        int i11;
        boolean z3;
        k2.t1 u10;
        r8.e eVar;
        boolean z10;
        Object d10;
        int i12;
        s8.j.f("text", str);
        rVar2.d0(-780021294);
        if (rVar2.g(str)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i13 = i11 | i10;
        if ((i13 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i13 & 1, z3)) {
            if ((i13 & 14) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            Object Q = rVar2.Q();
            if (z10 || Q == k2.m.f5607a) {
                try {
                    e7.b k10 = f2.a.k(str, d8.c0.I(new c8.j(a7.e.Q, "UTF-8"), new c8.j(a7.e.P, v7.b.M), new c8.j(a7.e.R, 1)));
                    int i14 = k10.P * k10.Q;
                    int[] iArr = new int[i14];
                    for (int i15 = 0; i15 < i14; i15++) {
                        int i16 = k10.P;
                        if (k10.b(i15 % i16, i15 / i16)) {
                            i12 = -16777216;
                        } else {
                            i12 = -1;
                        }
                        iArr[i15] = i12;
                    }
                    d10 = Bitmap.createBitmap(iArr, k10.P, k10.Q, Bitmap.Config.ARGB_8888);
                } catch (Throwable th) {
                    d10 = za.b.d(th);
                }
                if (d10 instanceof c8.l) {
                    d10 = null;
                }
                Bitmap bitmap = (Bitmap) d10;
                if (bitmap != null) {
                    Q = new f3.f(bitmap);
                } else {
                    Q = null;
                }
                rVar2.m0(Q);
            }
            f3.f fVar = (f3.f) Q;
            if (fVar == null) {
                u10 = rVar2.u();
                if (u10 != null) {
                    final int i17 = 0;
                    eVar = new r8.e(str, rVar, i10, i17) { // from class: com.oxprobabillity.hardtack.th
                        public final /* synthetic */ int P;
                        public final /* synthetic */ String Q;
                        public final /* synthetic */ y2.r R;

                        {
                            this.P = i17;
                        }

                        @Override // r8.e
                        public final Object e(Object obj, Object obj2) {
                            int i18 = this.P;
                            k2.r rVar3 = (k2.r) obj;
                            ((Integer) obj2).getClass();
                            switch (i18) {
                                case 0:
                                    e9.z0(this.Q, this.R, rVar3, k2.s.G(49));
                                    break;
                                default:
                                    e9.z0(this.Q, this.R, rVar3, k2.s.G(49));
                                    break;
                            }
                            return c8.a0.f1343a;
                        }
                    };
                    u10.f5679d = eVar;
                }
                return;
            }
            d1.n.c(fVar, F1("QR code", new Object[0], null, null, 28), j1.d.j(j1.d.z(d1.n.f(c3.h.a(rVar, r1.e.a(18)), f3.s.f3583c, f3.y.f3602b), 14), 1.0f), v3.h.f9028b, rVar2, 24576, 104);
        } else {
            rVar2.W();
        }
        u10 = rVar2.u();
        if (u10 != null) {
            final int i18 = 1;
            eVar = new r8.e(str, rVar, i10, i18) { // from class: com.oxprobabillity.hardtack.th
                public final /* synthetic */ int P;
                public final /* synthetic */ String Q;
                public final /* synthetic */ y2.r R;

                {
                    this.P = i18;
                }

                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    int i182 = this.P;
                    k2.r rVar3 = (k2.r) obj;
                    ((Integer) obj2).getClass();
                    switch (i182) {
                        case 0:
                            e9.z0(this.Q, this.R, rVar3, k2.s.G(49));
                            break;
                        default:
                            e9.z0(this.Q, this.R, rVar3, k2.s.G(49));
                            break;
                    }
                    return c8.a0.f1343a;
                }
            };
            u10.f5679d = eVar;
        }
    }

    public static final boolean z1(int[] iArr, r8.c cVar, k2.r rVar) {
        s8.j.f("f", cVar);
        Object Q = rVar.Q();
        Object obj = k2.m.f5607a;
        if (Q == obj) {
            Q = (SensorManager) h7.g().getSystemService(SensorManager.class);
            rVar.m0(Q);
        }
        SensorManager sensorManager = (SensorManager) Q;
        Object Q2 = rVar.Q();
        if (Q2 == obj) {
            c8.r rVar2 = new c8.r(4, new d8.m(iArr));
            while (true) {
                if (rVar2.hasNext()) {
                    Q2 = sensorManager.getDefaultSensor(((Number) rVar2.next()).intValue());
                    if (Q2 != null) {
                        break;
                    }
                } else {
                    Q2 = null;
                    break;
                }
            }
            rVar.m0(Q2);
        }
        Object obj2 = (Sensor) Q2;
        Object B = k2.s.B(cVar, rVar);
        boolean g5 = rVar.g(B) | rVar.i(obj2) | rVar.i(sensorManager) | rVar.e(2);
        Object Q3 = rVar.Q();
        if (g5 || Q3 == obj) {
            Q3 = new q2(obj2, sensorManager, B, 2);
            rVar.m0(Q3);
        }
        k2.s.d(obj2, (r8.c) Q3, rVar);
        if (obj2 != null) {
            return true;
        }
        return false;
    }
}
