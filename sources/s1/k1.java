package s1;

import com.oxprobabillity.hardtack.j2;
import com.oxprobabillity.hardtack.xa;
import com.oxprobabillity.hardtack.zl;
import j1.g2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import k2.t1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k1 {

    /* renamed from: a, reason: collision with root package name */
    public final k2.j1 f8358a = k2.s.x(null);

    /* renamed from: b, reason: collision with root package name */
    public i4.g f8359b;

    /* renamed from: c, reason: collision with root package name */
    public final w2.p f8360c;

    public k1(i4.g gVar) {
        g2 g2Var = new g2(25);
        gVar.getClass();
        i4.d dVar = new i4.d(gVar);
        ArrayList arrayList = dVar.R;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            List list = (List) g2Var.g(((i4.c) arrayList.get(i10)).a(Integer.MIN_VALUE));
            ArrayList arrayList3 = new ArrayList(list.size());
            int size2 = list.size();
            for (int i11 = 0; i11 < size2; i11++) {
                i4.e eVar = (i4.e) list.get(i11);
                arrayList3.add(new i4.c(eVar.f4692a, eVar.f4693b, eVar.f4694c, eVar.f4695d));
            }
            d8.t.W(arrayList3, arrayList2);
        }
        arrayList.clear();
        arrayList.addAll(arrayList2);
        this.f8359b = dVar.f();
        this.f8360c = new w2.p();
    }

    public static i4.e c(i4.e eVar, i4.l0 l0Var) {
        int c10 = l0Var.f4762b.c(r3.f4783f - 1, false);
        if (eVar.f4693b >= c10) {
            return null;
        }
        return i4.e.a(eVar, null, Math.min(eVar.f4694c, c10), 11);
    }

    public final void a(int i10, k2.r rVar) {
        int i11;
        boolean z3;
        char c10;
        boolean z10;
        int i12;
        boolean z11;
        boolean z12;
        boolean z13;
        i4.g0 g0Var;
        i4.g0 g0Var2;
        i4.g0 g0Var3;
        rVar.d0(1154651354);
        char c11 = 2;
        if (rVar.i(this)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i13 = i11 | i10;
        boolean z14 = false;
        if ((i13 & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i13 & 1, z3)) {
            y3.r0 r0Var = (y3.r0) rVar.k(y3.e1.f9709r);
            i4.g gVar = this.f8359b;
            List a10 = gVar.a(gVar.Q.length());
            int size = a10.size();
            int i14 = 0;
            while (i14 < size) {
                i4.e eVar = (i4.e) a10.get(i14);
                int i15 = eVar.f4693b;
                Object obj = eVar.f4692a;
                if (i15 != eVar.f4694c) {
                    rVar.c0(725478935);
                    Object Q = rVar.Q();
                    Object obj2 = k2.m.f5607a;
                    Object obj3 = Q;
                    if (Q == obj2) {
                        Object kVar = new h1.k();
                        rVar.m0(kVar);
                        obj3 = kVar;
                    }
                    h1.k kVar2 = (h1.k) obj3;
                    c10 = c11;
                    y2.r n9 = f3.y.n(y2.o.f9663a, new h(5, this, eVar));
                    Object Q2 = rVar.Q();
                    Object obj4 = Q2;
                    if (Q2 == obj2) {
                        Object g2Var = new g2(26);
                        rVar.m0(g2Var);
                        obj4 = g2Var;
                    }
                    y2.r o10 = d1.n.o(f4.p.b(n9, z14, (r8.c) obj4).e(new m1(new e0.h(6, this, eVar))), kVar2);
                    r3.r.f7928a.getClass();
                    y2.r g5 = r3.t.g(o10, r3.t.f7931c);
                    boolean i16 = rVar.i(this) | rVar.g(eVar) | rVar.i(r0Var);
                    Object Q3 = rVar.Q();
                    Object obj5 = Q3;
                    if (i16 || Q3 == obj2) {
                        Object zlVar = new zl(this, eVar, r0Var);
                        rVar.m0(zlVar);
                        obj5 = zlVar;
                    }
                    j1.q.a(d1.n.m(g5, kVar2, false, null, null, null, (r8.a) obj5, 508), rVar, 0);
                    i4.n nVar = (i4.n) obj;
                    i4.m0 a11 = nVar.a();
                    if (a11 != null) {
                        if (a11.f4768a == null && a11.f4769b == null && a11.f4770c == null && a11.f4771d == null) {
                            i12 = 716130110;
                            z10 = false;
                        } else {
                            rVar.c0(726303039);
                            Object Q4 = rVar.Q();
                            Object obj6 = Q4;
                            if (Q4 == obj2) {
                                Object r0Var2 = new r0(kVar2);
                                rVar.m0(r0Var2);
                                obj6 = r0Var2;
                            }
                            r0 r0Var3 = (r0) obj6;
                            Object Q5 = rVar.Q();
                            i4.g0 g0Var4 = null;
                            boolean z15 = false;
                            Object obj7 = Q5;
                            if (Q5 == obj2) {
                                Object xaVar = new xa(r0Var3, z15 ? 1 : 0, 25);
                                rVar.m0(xaVar);
                                obj7 = xaVar;
                            }
                            k2.s.h(c8.a0.f1343a, rVar, (r8.e) obj7);
                            k2.g1 g1Var = r0Var3.f8422b;
                            k2.g1 g1Var2 = r0Var3.f8422b;
                            if ((g1Var.h() & 2) != 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            Boolean valueOf = Boolean.valueOf(z11);
                            if ((g1Var2.h() & 1) != 0) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            Boolean valueOf2 = Boolean.valueOf(z12);
                            if ((g1Var2.h() & 4) != 0) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            Boolean valueOf3 = Boolean.valueOf(z13);
                            i4.m0 a12 = nVar.a();
                            if (a12 != null) {
                                g0Var = a12.f4768a;
                            } else {
                                g0Var = null;
                            }
                            i4.m0 a13 = nVar.a();
                            if (a13 != null) {
                                g0Var2 = a13.f4769b;
                            } else {
                                g0Var2 = null;
                            }
                            i4.m0 a14 = nVar.a();
                            if (a14 != null) {
                                g0Var3 = a14.f4770c;
                            } else {
                                g0Var3 = null;
                            }
                            i4.m0 a15 = nVar.a();
                            if (a15 != null) {
                                g0Var4 = a15.f4771d;
                            }
                            Object[] objArr = {valueOf, valueOf2, valueOf3, g0Var, g0Var2, g0Var3, g0Var4};
                            boolean i17 = rVar.i(this) | rVar.g(eVar);
                            Object Q6 = rVar.Q();
                            Object obj8 = Q6;
                            if (i17 || Q6 == obj2) {
                                Object hVar = new h(this, eVar, r0Var3);
                                rVar.m0(hVar);
                                obj8 = hVar;
                            }
                            b(objArr, (r8.c) obj8, rVar, (i13 << 6) & 896);
                            z10 = false;
                            rVar.q(z10);
                        }
                    } else {
                        z10 = false;
                        i12 = 716130110;
                    }
                    rVar.c0(i12);
                    rVar.q(z10);
                } else {
                    c10 = c11;
                    z10 = z14;
                    rVar.c0(716130110);
                }
                rVar.q(z10);
                i14++;
                z14 = z10;
                c11 = c10;
            }
        } else {
            rVar.W();
        }
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new k2.t(this, i10, 7);
        }
    }

    public final void b(Object[] objArr, r8.c cVar, k2.r rVar, int i10) {
        int i11;
        int i12;
        boolean z3;
        int i13;
        int i14;
        int i15;
        rVar.d0(-2083052099);
        if ((i10 & 48) == 0) {
            if (rVar.i(cVar)) {
                i15 = 32;
            } else {
                i15 = 16;
            }
            i11 = i15 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 384) == 0) {
            if (rVar.i(this)) {
                i14 = 256;
            } else {
                i14 = 128;
            }
            i11 |= i14;
        }
        rVar.a0(-358306546, Integer.valueOf(objArr.length));
        boolean z10 = false;
        if (rVar.e(objArr.length)) {
            i12 = 4;
        } else {
            i12 = 0;
        }
        int i16 = i11 | i12;
        for (Object obj : objArr) {
            if (rVar.i(obj)) {
                i13 = 4;
            } else {
                i13 = 0;
            }
            i16 |= i13;
        }
        rVar.q(false);
        if ((i16 & 14) == 0) {
            i16 |= 2;
        }
        if ((i16 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i16 & 1, z3)) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(cVar);
            if (objArr.length > 0) {
                arrayList.ensureCapacity(arrayList.size() + objArr.length);
                Collections.addAll(arrayList, objArr);
            }
            Object[] array = arrayList.toArray(new Object[arrayList.size()]);
            boolean i17 = rVar.i(this);
            if ((i16 & 112) == 32) {
                z10 = true;
            }
            boolean z11 = i17 | z10;
            Object Q = rVar.Q();
            if (z11 || Q == k2.m.f5607a) {
                Q = new o(this, cVar, 1);
                rVar.m0(Q);
            }
            k2.s.e(array, (r8.c) Q, rVar);
        } else {
            rVar.W();
        }
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new j2(this, objArr, cVar, i10, 9);
        }
    }
}
