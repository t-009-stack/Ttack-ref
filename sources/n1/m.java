package n1;

import android.view.View;
import com.oxprobabillity.hardtack.j2;
import com.oxprobabillity.hardtack.j5;
import com.oxprobabillity.hardtack.q3;
import com.oxprobabillity.hardtack.u4;
import com.oxprobabillity.hardtack.zl;
import com.oxprobabillity.hardtack.zn;
import f1.n1;
import h2.k1;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import k2.j1;
import k2.r1;
import k2.t1;
import k2.v2;
import v3.m1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public static final q3 f6761a = new q3(6);

    public static final void a(final r8.a aVar, final y2.r rVar, final o0 o0Var, final e0 e0Var, k2.r rVar2, final int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z3;
        rVar2.d0(1055276397);
        if (rVar2.i(aVar)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i15 = i11 | i10;
        if (rVar2.g(rVar)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i16 = i15 | i12;
        if (rVar2.g(o0Var)) {
            i13 = 256;
        } else {
            i13 = 128;
        }
        int i17 = i16 | i13;
        if (rVar2.g(e0Var)) {
            i14 = 2048;
        } else {
            i14 = 1024;
        }
        int i18 = i17 | i14;
        if ((i18 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i18 & 1, z3)) {
            final k2.z0 B = k2.s.B(aVar, rVar2);
            c(s2.i.c(-933153643, new r8.f() { // from class: n1.b0
                @Override // r8.f
                public final Object c(Object obj, Object obj2, Object obj3) {
                    y2.r e;
                    v2.c cVar = (v2.c) obj;
                    k2.r rVar3 = (k2.r) obj2;
                    ((Integer) obj3).getClass();
                    Object Q = rVar3.Q();
                    k2.f fVar = k2.m.f5607a;
                    if (Q == fVar) {
                        Q = new z(cVar, new zn(B, 7));
                        rVar3.m0(Q);
                    }
                    final z zVar = (z) Q;
                    Object Q2 = rVar3.Q();
                    if (Q2 == fVar) {
                        Q2 = new m1(new l0.a(zVar));
                        rVar3.m0(Q2);
                    }
                    final m1 m1Var = (m1) Q2;
                    final o0 o0Var2 = o0.this;
                    if (o0Var2 != null) {
                        rVar3.c0(1743490539);
                        rVar3.c0(887527095);
                        final c1 c1Var = e1.f6738a;
                        if (c1Var != null) {
                            rVar3.c0(1345554384);
                            rVar3.q(false);
                        } else {
                            rVar3.c0(1345603457);
                            View view = (View) rVar3.k(y3.k0.f9749f);
                            boolean g5 = rVar3.g(view);
                            Object Q3 = rVar3.Q();
                            if (g5 || Q3 == fVar) {
                                Object tag = view.getTag(2131296339);
                                if (tag instanceof c1) {
                                    Q3 = (c1) tag;
                                } else {
                                    Q3 = null;
                                }
                                if (Q3 == null) {
                                    Q3 = new b(view);
                                    view.setTag(2131296339, Q3);
                                }
                                rVar3.m0(Q3);
                            }
                            c1Var = (c1) Q3;
                            rVar3.q(false);
                        }
                        rVar3.q(false);
                        Object[] objArr = {o0Var2, zVar, m1Var, c1Var};
                        boolean g10 = rVar3.g(o0Var2) | rVar3.i(zVar) | rVar3.i(m1Var) | rVar3.i(c1Var);
                        Object Q4 = rVar3.Q();
                        if (g10 || Q4 == fVar) {
                            Q4 = new r8.c() { // from class: n1.d0
                                @Override // r8.c
                                public final Object g(Object obj4) {
                                    k2.t0 t0Var = new k2.t0(zVar, m1Var, c1Var);
                                    o0 o0Var3 = o0.this;
                                    o0Var3.f6770c = t0Var;
                                    return new c.b(10, o0Var3);
                                }
                            };
                            rVar3.m0(Q4);
                        }
                        k2.s.e(objArr, (r8.c) Q4, rVar3);
                    } else {
                        rVar3.c0(1737291469);
                    }
                    rVar3.q(false);
                    int i19 = p0.f6778a;
                    y2.r rVar4 = rVar;
                    if (o0Var2 != null && (e = rVar4.e(new h1(o0Var2))) != null) {
                        rVar4 = e;
                    }
                    boolean g11 = rVar3.g(zVar);
                    e0 e0Var2 = e0Var;
                    boolean g12 = g11 | rVar3.g(e0Var2);
                    Object Q5 = rVar3.Q();
                    if (g12 || Q5 == fVar) {
                        Q5 = new x(1, zVar, e0Var2);
                        rVar3.m0(Q5);
                    }
                    v3.x.a(m1Var, rVar4, (r8.e) Q5, rVar3, 8);
                    return c8.a0.f1343a;
                }
            }, rVar2), rVar2, 6);
        } else {
            rVar2.W();
        }
        t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new r8.e(rVar, o0Var, e0Var, i10) { // from class: n1.c0
                public final /* synthetic */ y2.r Q;
                public final /* synthetic */ o0 R;
                public final /* synthetic */ e0 S;

                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int G = k2.s.G(1);
                    m.a(r8.a.this, this.Q, this.R, this.S, (k2.r) obj, G);
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static final void b(Object obj, int i10, l0 l0Var, s2.d dVar, k2.r rVar, int i11) {
        int i12;
        boolean z3;
        r8.c cVar;
        int i13;
        int i14;
        int i15;
        int i16;
        rVar.d0(872548579);
        if ((i11 & 6) == 0) {
            if (rVar.i(obj)) {
                i16 = 4;
            } else {
                i16 = 2;
            }
            i12 = i16 | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            if (rVar.e(i10)) {
                i15 = 32;
            } else {
                i15 = 16;
            }
            i12 |= i15;
        }
        if ((i11 & 384) == 0) {
            if (rVar.i(l0Var)) {
                i14 = 256;
            } else {
                i14 = 128;
            }
            i12 |= i14;
        }
        if ((i11 & 3072) == 0) {
            if (rVar.i(dVar)) {
                i13 = 2048;
            } else {
                i13 = 1024;
            }
            i12 |= i13;
        }
        if ((i12 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i12 & 1, z3)) {
            boolean g5 = rVar.g(obj) | rVar.g(l0Var);
            Object Q = rVar.Q();
            Object obj2 = k2.m.f5607a;
            if (g5 || Q == obj2) {
                Q = new k0(obj, l0Var);
                rVar.m0(Q);
            }
            k0 k0Var = (k0) Q;
            k0Var.f6753c = i10;
            j1 j1Var = k0Var.f6756g;
            r1 r1Var = v3.a1.f9000a;
            k0 k0Var2 = (k0) rVar.k(r1Var);
            w2.f e = w2.q.e();
            if (e != null) {
                cVar = e.e();
            } else {
                cVar = null;
            }
            w2.f h6 = w2.q.h(e);
            try {
                if (k0Var2 != ((k0) j1Var.getValue())) {
                    j1Var.setValue(k0Var2);
                    if (k0Var.f6754d > 0) {
                        k0 k0Var3 = k0Var.e;
                        if (k0Var3 != null) {
                            k0Var3.b();
                        }
                        if (k0Var2 != null) {
                            k0Var2.a();
                        } else {
                            k0Var2 = null;
                        }
                        k0Var.e = k0Var2;
                    }
                }
                w2.q.k(e, h6, cVar);
                boolean g10 = rVar.g(k0Var);
                Object Q2 = rVar.Q();
                if (g10 || Q2 == obj2) {
                    Q2 = new k1(16, k0Var);
                    rVar.m0(Q2);
                }
                k2.s.d(k0Var, (r8.c) Q2, rVar);
                k2.s.a(r1Var.a(k0Var), dVar, rVar, ((i12 >> 6) & 112) | 8);
            } catch (Throwable th) {
                w2.q.k(e, h6, cVar);
                throw th;
            }
        } else {
            rVar.W();
        }
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new j5(obj, i10, l0Var, dVar, i11);
        }
    }

    public static final void c(s2.d dVar, k2.r rVar, int i10) {
        boolean z3;
        rVar.d0(-709502251);
        if ((i10 & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            v2 v2Var = v2.j.f8996a;
            v2.g gVar = (v2.g) rVar.k(v2Var);
            v2.e f10 = v2.m.f(rVar);
            Object[] objArr = {gVar};
            l0.a aVar = new l0.a(25, new i4.a0(20), new d2.d0(28, gVar, f10));
            boolean i11 = rVar.i(gVar) | rVar.i(f10);
            Object Q = rVar.Q();
            if (i11 || Q == k2.m.f5607a) {
                Q = new zl(16, gVar, f10);
                rVar.m0(Q);
            }
            z0 z0Var = (z0) v2.m.e(objArr, aVar, (r8.a) Q, rVar, 0);
            k2.s.a(v2Var.a(z0Var), s2.i.c(-412824043, new x(2, dVar, z0Var), rVar), rVar, 56);
        } else {
            rVar.W();
        }
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new u4(dVar, i10, 6);
        }
    }

    public static final void d(a0 a0Var, Object obj, int i10, Object obj2, k2.r rVar, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z3;
        rVar.d0(1439843069);
        if (rVar.g(a0Var)) {
            i12 = 4;
        } else {
            i12 = 2;
        }
        int i16 = i12 | i11;
        if (rVar.g(obj)) {
            i13 = 32;
        } else {
            i13 = 16;
        }
        int i17 = i16 | i13;
        if (rVar.e(i10)) {
            i14 = 256;
        } else {
            i14 = 128;
        }
        int i18 = i17 | i14;
        if (rVar.g(obj2)) {
            i15 = 2048;
        } else {
            i15 = 1024;
        }
        int i19 = i18 | i15;
        if ((i19 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i19 & 1, z3)) {
            ((v2.c) obj).a(obj2, s2.i.c(980966366, new b1.j1(a0Var, i10, obj2, 13), rVar), rVar, 48);
        } else {
            rVar.W();
        }
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new j2(a0Var, obj, i10, obj2, i11);
        }
    }

    public static final int e(int i10, m2.e eVar) {
        int i11 = eVar.R - 1;
        int i12 = 0;
        while (i12 < i11) {
            int i13 = ((i11 - i12) / 2) + i12;
            Object[] objArr = eVar.P;
            int i14 = ((i) objArr[i13]).f6745a;
            if (i14 != i10) {
                if (i14 < i10) {
                    i12 = i13 + 1;
                    if (i10 < ((i) objArr[i12]).f6745a) {
                    }
                } else {
                    i11 = i13 - 1;
                }
            }
            return i13;
        }
        return i12;
    }

    public static final List f(i0 i0Var, int i10, int i11, ArrayList arrayList, y0.v vVar, int i12, int i13, int i14, r8.c cVar) {
        int i15;
        y0.v vVar2;
        g0 g0Var;
        long j7;
        long j9;
        int i16;
        Object obj;
        int i17;
        int max;
        long j10;
        if (i0Var != null && !arrayList.isEmpty() && (i15 = vVar.f9613b) != 0) {
            int i18 = -1;
            if (i11 - i10 >= 0 && i15 != 0) {
                x8.d T = f2.e.T(0, i15);
                int i19 = T.P;
                int i20 = T.Q;
                int i21 = -1;
                if (i19 <= i20) {
                    while (vVar.c(i19) <= i10) {
                        i21 = vVar.c(i19);
                        if (i19 == i20) {
                            break;
                        }
                        i19++;
                    }
                }
                if (i21 == -1) {
                    vVar2 = y0.j.f9580a;
                } else {
                    y0.v vVar3 = y0.j.f9580a;
                    vVar2 = new y0.v(1);
                    vVar2.a(i21);
                }
            } else {
                vVar2 = y0.j.f9580a;
            }
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList(arrayList.size());
            int size = arrayList.size();
            for (int i22 = 0; i22 < size; i22++) {
                Object obj2 = arrayList.get(i22);
                int index = ((g0) obj2).getIndex();
                int[] iArr = vVar.f9612a;
                int i23 = vVar.f9613b;
                int i24 = 0;
                while (true) {
                    if (i24 >= i23) {
                        break;
                    }
                    if (iArr[i24] == index) {
                        arrayList3.add(obj2);
                        break;
                    }
                    i24++;
                }
            }
            int[] iArr2 = vVar2.f9612a;
            int i25 = vVar2.f9613b;
            int i26 = 0;
            while (i26 < i25) {
                int i27 = iArr2[i26];
                int size2 = arrayList.size();
                int i28 = 0;
                int i29 = 0;
                while (true) {
                    if (i29 < size2) {
                        Object obj3 = arrayList.get(i29);
                        i29++;
                        if (((g0) obj3).getIndex() == i27) {
                            break;
                        }
                        i28++;
                    } else {
                        i28 = i18;
                        break;
                    }
                }
                if (i28 == i18) {
                    g0Var = (g0) cVar.g(Integer.valueOf(i27));
                } else {
                    g0Var = (g0) arrayList.remove(i28);
                }
                int f10 = g0Var.f();
                if (i28 == i18) {
                    j7 = 4294967295L;
                    i16 = Integer.MIN_VALUE;
                } else {
                    long h6 = g0Var.h(0);
                    if (g0Var.c()) {
                        j7 = 4294967295L;
                        j9 = h6 & 4294967295L;
                    } else {
                        j7 = 4294967295L;
                        j9 = h6 >> 32;
                    }
                    i16 = (int) j9;
                }
                int size3 = arrayList3.size();
                int i30 = 0;
                while (true) {
                    if (i30 < size3) {
                        obj = arrayList3.get(i30);
                        if (((g0) obj).getIndex() != i27) {
                            break;
                        }
                        i30++;
                    } else {
                        obj = null;
                        break;
                    }
                }
                g0 g0Var2 = (g0) obj;
                if (g0Var2 != null) {
                    long h10 = g0Var2.h(0);
                    if (g0Var2.c()) {
                        j10 = h10 & j7;
                    } else {
                        j10 = h10 >> 32;
                    }
                    i17 = (int) j10;
                } else {
                    i17 = Integer.MIN_VALUE;
                }
                if (i16 == Integer.MIN_VALUE) {
                    max = -i12;
                } else {
                    max = Math.max(-i12, i16);
                }
                if (i17 != Integer.MIN_VALUE) {
                    max = Math.min(max, i17 - f10);
                }
                g0Var.d();
                g0Var.e(max, i13, i14);
                arrayList2.add(g0Var);
                i26++;
                i18 = -1;
            }
            return arrayList2;
        }
        return d8.v.P;
    }

    public static final List g(a0 a0Var, l0 l0Var, f1.a aVar) {
        boolean z3;
        x8.b bVar;
        m2.e eVar = aVar.f3319a;
        if (eVar.R != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3 && l0Var.P.isEmpty()) {
            return d8.v.P;
        }
        ArrayList arrayList = new ArrayList();
        if (aVar.f3319a.R != 0) {
            int i10 = eVar.R;
            if (i10 != 0) {
                Object[] objArr = eVar.P;
                int i11 = ((k) objArr[0]).f6749a;
                for (int i12 = 0; i12 < i10; i12++) {
                    int i13 = ((k) objArr[i12]).f6749a;
                    if (i13 < i11) {
                        i11 = i13;
                    }
                }
                if (i11 < 0) {
                    i1.b.a("negative minIndex");
                }
                int i14 = eVar.R;
                if (i14 != 0) {
                    Object[] objArr2 = eVar.P;
                    int i15 = ((k) objArr2[0]).f6750b;
                    for (int i16 = 0; i16 < i14; i16++) {
                        int i17 = ((k) objArr2[i16]).f6750b;
                        if (i17 > i15) {
                            i15 = i17;
                        }
                    }
                    bVar = new x8.b(i11, Math.min(i15, a0Var.a() - 1), 1);
                } else {
                    throw new NoSuchElementException("MutableVector is empty.");
                }
            } else {
                throw new NoSuchElementException("MutableVector is empty.");
            }
        } else {
            bVar = x8.d.S;
        }
        int size = l0Var.P.size();
        for (int i18 = 0; i18 < size; i18++) {
            k0 k0Var = (k0) l0Var.get(i18);
            int i19 = i(a0Var, k0Var.f6751a, k0Var.f6753c);
            int i20 = bVar.P;
            if ((i19 > bVar.Q || i20 > i19) && i19 >= 0 && i19 < a0Var.a()) {
                arrayList.add(Integer.valueOf(i19));
            }
        }
        int i21 = bVar.P;
        int i22 = bVar.Q;
        if (i21 <= i22) {
            while (true) {
                arrayList.add(Integer.valueOf(i21));
                if (i21 == i22) {
                    break;
                }
                i21++;
            }
        }
        return arrayList;
    }

    public static k2.z0 h() {
        return new j1(c8.a0.f1343a, k2.f.S);
    }

    public static final int i(a0 a0Var, Object obj, int i10) {
        int d10;
        if (obj != null && a0Var.a() != 0 && ((i10 >= a0Var.a() || !obj.equals(a0Var.b(i10))) && (d10 = a0Var.d(obj)) != -1)) {
            return d10;
        }
        return i10;
    }

    public static final y2.r m(q qVar, f1.a aVar, boolean z3, n1 n1Var) {
        return new l(qVar, aVar, z3, n1Var);
    }

    public static final y2.r n(y2.r rVar, y8.c cVar, u0 u0Var, n1 n1Var, boolean z3, boolean z10) {
        return rVar.e(new v0(cVar, u0Var, n1Var, z3, z10));
    }

    public static final List o(int i10, int i11, ArrayList arrayList, List list) {
        if (arrayList.isEmpty()) {
            return d8.v.P;
        }
        ArrayList I0 = d8.o.I0(list);
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            g0 g0Var = (g0) arrayList.get(i12);
            int index = g0Var.getIndex();
            if (i10 <= index && index <= i11) {
                I0.add(g0Var);
            }
        }
        d8.s.V(I0, f6761a);
        return I0;
    }

    public Object j(int i10) {
        i b10 = k().b(i10);
        return b10.f6747c.getType().g(Integer.valueOf(i10 - b10.f6745a));
    }

    public abstract d2.h k();

    public Object l(int i10) {
        Object g5;
        i b10 = k().b(i10);
        int i11 = i10 - b10.f6745a;
        r8.c key = b10.f6747c.getKey();
        if (key != null && (g5 = key.g(Integer.valueOf(i11))) != null) {
            return g5;
        }
        return new g(i10);
    }
}
