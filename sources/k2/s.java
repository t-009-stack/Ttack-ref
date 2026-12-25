package k2;

import com.oxprobabillity.hardtack.p6;
import com.oxprobabillity.hardtack.q3;
import com.oxprobabillity.hardtack.we;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public static final q3 f5660a = new q3(4);

    /* renamed from: b, reason: collision with root package name */
    public static final Object f5661b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static final i0 f5662c = new Object();

    public static final p A(r rVar) {
        b2 b2Var;
        r rVar2;
        rVar.Z(206, u.e);
        if (rVar.S) {
            j2.z(rVar.I);
        }
        Object I = rVar.I();
        if (I instanceof b2) {
            b2Var = (b2) I;
        } else {
            b2Var = null;
        }
        if (b2Var == null) {
            rVar2 = rVar;
            b2Var = new b2(new o(new p(rVar2, rVar.T, rVar.f5647q, rVar.C, rVar.f5638h.f5726i0)), -1);
            rVar2.n0(b2Var);
        } else {
            rVar2 = rVar;
        }
        a2 a2Var = b2Var.f5540a;
        s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl.CompositionContextHolder", a2Var);
        p pVar = ((o) a2Var).P;
        pVar.f5623f.setValue(rVar2.m());
        rVar2.q(false);
        return pVar;
    }

    public static final z0 B(Object obj, r rVar) {
        Object Q = rVar.Q();
        if (Q == m.f5607a) {
            Q = x(obj);
            rVar.m0(Q);
        }
        z0 z0Var = (z0) Q;
        z0Var.setValue(obj);
        return z0Var;
    }

    public static final void C(j2 j2Var, int i10, Object obj) {
        int h6 = j2Var.h(i10);
        Object[] objArr = j2Var.f5570c;
        Object obj2 = objArr[h6];
        objArr[h6] = m.f5607a;
        if (obj == obj2) {
            return;
        }
        u.a("Slot table is out of sync (expected " + obj + ", got " + obj2 + ')');
    }

    public static final void D(Object obj, r rVar, r8.e eVar) {
        if (!rVar.S && s8.j.b(rVar.Q(), obj)) {
            return;
        }
        rVar.m0(obj);
        rVar.b(obj, eVar);
    }

    public static final a1.p1 E(r8.a aVar) {
        return new a1.p1(new p6(aVar, null));
    }

    public static final int F(y0.v vVar) {
        int c10;
        int i10 = vVar.f9613b;
        int c11 = vVar.c(0);
        while (vVar.f9613b != 0 && vVar.c(0) == c11) {
            vVar.f(0, vVar.d());
            vVar.e(vVar.f9613b - 1);
            int i11 = vVar.f9613b;
            int i12 = i11 >>> 1;
            int i13 = 0;
            while (i13 < i12) {
                int c12 = vVar.c(i13);
                int i14 = (i13 + 1) * 2;
                int i15 = i14 - 1;
                int c13 = vVar.c(i15);
                if (i14 < i11 && (c10 = vVar.c(i14)) > c13) {
                    if (c10 > c12) {
                        vVar.f(i13, c10);
                        vVar.f(i14, c12);
                        i13 = i14;
                    }
                } else if (c13 > c12) {
                    vVar.f(i13, c13);
                    vVar.f(i15, c12);
                    i13 = i15;
                }
            }
        }
        return c11;
    }

    public static final int G(int i10) {
        int i11 = 306783378 & i10;
        int i12 = 613566756 & i10;
        return (i10 & (-920350135)) | (i12 >> 1) | i11 | ((i11 << 1) & i12);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [p2.e, s2.g] */
    public static final s2.h H(s1[] s1VarArr, o1 o1Var, o1 o1Var2) {
        s2.h hVar = s2.h.S;
        ?? eVar = new p2.e(hVar);
        eVar.V = hVar;
        for (s1 s1Var : s1VarArr) {
            r1 r1Var = s1Var.f5667a;
            if (s1Var.f5671f || !((s2.h) o1Var).containsKey(r1Var)) {
                eVar.put(r1Var, r1Var.c(s1Var, (x2) ((s2.h) o1Var2).get(r1Var)));
            }
        }
        return eVar.build();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(k2.s1 r11, r8.e r12, k2.r r13, int r14) {
        /*
            r0 = -149765515(0xfffffffff712c275, float:-2.9766383E33)
            r13.d0(r0)
            k2.o0 r0 = r13.f5654x
            k2.o1 r1 = r13.m()
            r2 = 201(0xc9, float:2.82E-43)
            k2.c1 r3 = k2.u.f5683b
            r13.Z(r2, r3)
            java.lang.Object r2 = r13.Q()
            k2.f r3 = k2.m.f5607a
            boolean r3 = s8.j.b(r2, r3)
            r4 = 0
            if (r3 == 0) goto L22
            r2 = r4
            goto L29
        L22:
            java.lang.String r3 = "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>"
            s8.j.d(r3, r2)
            k2.x2 r2 = (k2.x2) r2
        L29:
            k2.r1 r3 = r11.f5667a
            k2.x2 r5 = r3.c(r11, r2)
            boolean r2 = r5.equals(r2)
            if (r2 != 0) goto L38
            r13.m0(r5)
        L38:
            boolean r6 = r13.S
            r7 = 1
            r8 = 0
            if (r6 == 0) goto L55
            boolean r2 = r11.f5671f
            if (r2 != 0) goto L4b
            r2 = r1
            s2.h r2 = (s2.h) r2
            boolean r2 = r2.containsKey(r3)
            if (r2 != 0) goto L51
        L4b:
            s2.h r1 = (s2.h) r1
            s2.h r1 = r1.c(r3, r5)
        L51:
            r13.J = r7
        L53:
            r2 = r8
            goto L97
        L55:
            k2.f2 r6 = r13.G
            int r9 = r6.f5559g
            int[] r10 = r6.f5555b
            java.lang.Object r6 = r6.b(r9, r10)
            java.lang.String r9 = "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap"
            s8.j.d(r9, r6)
            k2.o1 r6 = (k2.o1) r6
            boolean r9 = r13.F()
            if (r9 == 0) goto L6e
            if (r2 != 0) goto L7c
        L6e:
            boolean r9 = r11.f5671f
            if (r9 != 0) goto L8a
            r9 = r1
            s2.h r9 = (s2.h) r9
            boolean r9 = r9.containsKey(r3)
            if (r9 != 0) goto L7c
            goto L8a
        L7c:
            if (r2 == 0) goto L83
            boolean r2 = r13.f5653w
            if (r2 != 0) goto L83
            goto L88
        L83:
            boolean r2 = r13.f5653w
            if (r2 == 0) goto L88
            goto L90
        L88:
            r1 = r6
            goto L90
        L8a:
            s2.h r1 = (s2.h) r1
            s2.h r1 = r1.c(r3, r5)
        L90:
            boolean r2 = r13.f5655y
            if (r2 != 0) goto L96
            if (r6 == r1) goto L53
        L96:
            r2 = r7
        L97:
            if (r2 == 0) goto La0
            boolean r3 = r13.S
            if (r3 != 0) goto La0
            r13.O(r1)
        La0:
            boolean r3 = r13.f5653w
            r0.d(r3)
            r13.f5653w = r2
            r13.K = r1
            r2 = 202(0xca, float:2.83E-43)
            k2.c1 r3 = k2.u.f5684c
            r13.X(r3, r2, r1, r8)
            int r1 = r14 >> 3
            r1 = r1 & 14
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r12.e(r13, r1)
            r13.q(r8)
            r13.q(r8)
            int r0 = r0.c()
            if (r0 == 0) goto Lc8
            goto Lc9
        Lc8:
            r7 = r8
        Lc9:
            r13.f5653w = r7
            r13.K = r4
            k2.t1 r13 = r13.u()
            if (r13 == 0) goto Ldc
            b1.j1 r0 = new b1.j1
            r1 = 9
            r0.<init>(r11, r12, r14, r1)
            r13.f5679d = r0
        Ldc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.s.a(k2.s1, r8.e, k2.r, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v4, types: [k2.o1, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(k2.s1[] r8, r8.e r9, k2.r r10, int r11) {
        /*
            r0 = 415205898(0x18bf8a0a, float:4.9511727E-24)
            r10.d0(r0)
            k2.o0 r0 = r10.f5654x
            k2.o1 r1 = r10.m()
            r2 = 201(0xc9, float:2.82E-43)
            k2.c1 r3 = k2.u.f5683b
            r10.Z(r2, r3)
            boolean r2 = r10.S
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L27
            s2.h r2 = s2.h.S
            s2.h r2 = H(r8, r1, r2)
            s2.h r1 = r10.l0(r1, r2)
            r10.J = r3
        L25:
            r2 = r4
            goto L74
        L27:
            k2.f2 r2 = r10.G
            int r5 = r2.f5559g
            java.lang.Object r2 = r2.h(r5, r4)
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap"
            s8.j.d(r5, r2)
            k2.o1 r2 = (k2.o1) r2
            k2.f2 r6 = r10.G
            int r7 = r6.f5559g
            java.lang.Object r6 = r6.h(r7, r3)
            s8.j.d(r5, r6)
            k2.o1 r6 = (k2.o1) r6
            s2.h r5 = H(r8, r1, r6)
            boolean r7 = r10.F()
            if (r7 == 0) goto L65
            boolean r7 = r10.f5655y
            if (r7 != 0) goto L65
            boolean r6 = r6.equals(r5)
            if (r6 != 0) goto L58
            goto L65
        L58:
            int r1 = r10.f5642l
            k2.f2 r5 = r10.G
            int r5 = r5.s()
            int r5 = r5 + r1
            r10.f5642l = r5
            r1 = r2
            goto L25
        L65:
            s2.h r1 = r10.l0(r1, r5)
            boolean r5 = r10.f5655y
            if (r5 != 0) goto L73
            boolean r2 = s8.j.b(r1, r2)
            if (r2 != 0) goto L25
        L73:
            r2 = r3
        L74:
            if (r2 == 0) goto L7d
            boolean r5 = r10.S
            if (r5 != 0) goto L7d
            r10.O(r1)
        L7d:
            boolean r5 = r10.f5653w
            r0.d(r5)
            r10.f5653w = r2
            r10.K = r1
            r2 = 202(0xca, float:2.83E-43)
            k2.c1 r5 = k2.u.f5684c
            r10.X(r5, r2, r1, r4)
            int r1 = r11 >> 3
            r1 = r1 & 14
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r9.e(r10, r1)
            r10.q(r4)
            r10.q(r4)
            int r0 = r0.c()
            if (r0 == 0) goto La5
            goto La6
        La5:
            r3 = r4
        La6:
            r10.f5653w = r3
            r0 = 0
            r10.K = r0
            k2.t1 r10 = r10.u()
            if (r10 == 0) goto Lba
            b1.j1 r0 = new b1.j1
            r1 = 10
            r0.<init>(r8, r9, r11, r1)
            r10.f5679d = r0
        Lba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.s.b(k2.s1[], r8.e, k2.r, int):void");
    }

    public static final void c(Object obj, Object obj2, r8.c cVar, r rVar) {
        boolean g5 = rVar.g(obj) | rVar.g(obj2);
        Object Q = rVar.Q();
        if (g5 || Q == m.f5607a) {
            Q = new g0(cVar);
            rVar.m0(Q);
        }
    }

    public static final void d(Object obj, r8.c cVar, r rVar) {
        boolean g5 = rVar.g(obj);
        Object Q = rVar.Q();
        if (g5 || Q == m.f5607a) {
            Q = new g0(cVar);
            rVar.m0(Q);
        }
    }

    public static final void e(Object[] objArr, r8.c cVar, r rVar) {
        boolean z3 = false;
        for (Object obj : Arrays.copyOf(objArr, objArr.length)) {
            z3 |= rVar.g(obj);
        }
        Object Q = rVar.Q();
        if (!z3 && Q != m.f5607a) {
            return;
        }
        rVar.m0(new g0(cVar));
    }

    public static final void f(Object obj, Object obj2, Integer num, r8.e eVar, r rVar) {
        h8.h hVar = rVar.R;
        boolean g5 = rVar.g(obj) | rVar.g(obj2) | rVar.g(num);
        Object Q = rVar.Q();
        if (g5 || Q == m.f5607a) {
            Q = new u0(hVar, eVar);
            rVar.m0(Q);
        }
    }

    public static final void g(Object obj, Object obj2, r8.e eVar, r rVar) {
        h8.h hVar = rVar.R;
        boolean g5 = rVar.g(obj) | rVar.g(obj2);
        Object Q = rVar.Q();
        if (g5 || Q == m.f5607a) {
            Q = new u0(hVar, eVar);
            rVar.m0(Q);
        }
    }

    public static final void h(Object obj, r rVar, r8.e eVar) {
        h8.h hVar = rVar.R;
        boolean g5 = rVar.g(obj);
        Object Q = rVar.Q();
        if (g5 || Q == m.f5607a) {
            Q = new u0(hVar, eVar);
            rVar.m0(Q);
        }
    }

    public static final void i(r8.a aVar, r rVar) {
        l2.l0 l0Var = rVar.M.f6110b.f6107h;
        l0Var.Z(l2.b0.f6120c);
        f2.b.C(l0Var, 0, aVar);
    }

    public static final void j(List list, int i10, int i11) {
        int r4 = r(list, i10);
        if (r4 < 0) {
            r4 = -(r4 + 1);
        }
        while (r4 < list.size() && ((p0) list.get(r4)).f5626b < i11) {
        }
    }

    public static final void k(y0.v vVar, int i10) {
        if (vVar.f9613b != 0 && (vVar.c(0) == i10 || vVar.c(vVar.f9613b - 1) == i10)) {
            return;
        }
        int i11 = vVar.f9613b;
        vVar.a(i10);
        while (i11 > 0) {
            int i12 = ((i11 + 1) >>> 1) - 1;
            int c10 = vVar.c(i12);
            if (i10 <= c10) {
                break;
            }
            vVar.f(i11, c10);
            i11 = i12;
        }
        vVar.f(i11, i10);
    }

    public static void l(j2 j2Var, List list, z zVar) {
        Object obj;
        t1 t1Var;
        if (!list.isEmpty()) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                int c10 = j2Var.c((a) list.get(i10));
                int N = j2Var.N(j2Var.r(c10), j2Var.f5569b);
                if (N < j2Var.g(j2Var.r(c10 + 1), j2Var.f5569b)) {
                    obj = j2Var.f5570c[j2Var.h(N)];
                } else {
                    obj = m.f5607a;
                }
                if (obj instanceof t1) {
                    t1Var = (t1) obj;
                } else {
                    t1Var = null;
                }
                if (t1Var != null) {
                    t1Var.f5676a = zVar;
                }
            }
        }
    }

    public static final void m(f2 f2Var, ArrayList arrayList, int i10) {
        boolean l10 = f2Var.l(i10);
        int[] iArr = f2Var.f5555b;
        if (l10) {
            arrayList.add(f2Var.n(i10));
            return;
        }
        int i11 = iArr[(i10 * 5) + 3] + i10;
        for (int i12 = i10 + 1; i12 < i11; i12 += iArr[(i12 * 5) + 3]) {
            m(f2Var, arrayList, i12);
        }
    }

    public static final d9.x n(r rVar) {
        return new d2(rVar.R);
    }

    public static final m2.e o() {
        a8.u0 u0Var = q2.f5631b;
        m2.e eVar = (m2.e) u0Var.m();
        if (eVar == null) {
            m2.e eVar2 = new m2.e(new q[0]);
            u0Var.K(eVar2);
            return eVar2;
        }
        return eVar;
    }

    public static final f0 p(p2 p2Var, r8.a aVar) {
        a8.u0 u0Var = q2.f5630a;
        return new f0(p2Var, aVar);
    }

    public static final f0 q(r8.a aVar) {
        a8.u0 u0Var = q2.f5630a;
        return new f0(null, aVar);
    }

    public static final int r(List list, int i10) {
        int size = list.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) >>> 1;
            int g5 = s8.j.g(((p0) list.get(i12)).f5626b, i10);
            if (g5 < 0) {
                i11 = i12 + 1;
            } else if (g5 > 0) {
                size = i12 - 1;
            } else {
                return i12;
            }
        }
        return -(i11 + 1);
    }

    public static final long s(r rVar) {
        return rVar.T;
    }

    public static final e t(h8.h hVar) {
        e eVar = (e) hVar.C(f.R);
        if (eVar != null) {
            return eVar;
        }
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
    }

    public static final void u(r rVar, Integer num, r8.e eVar) {
        if (rVar.S) {
            rVar.b(num, eVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List v(j2 j2Var, int i10, j2 j2Var2, boolean z3, boolean z10, boolean z11) {
        boolean z12;
        d8.v vVar;
        boolean z13;
        boolean z14;
        int i11;
        int i12;
        int i13;
        int u10 = j2Var.u(i10);
        int i14 = i10 + u10;
        int f10 = j2Var.f(i10);
        int f11 = j2Var.f(i14);
        int i15 = f11 - f10;
        if (i10 >= 0 && (j2Var.f5569b[(j2Var.r(i10) * 5) + 1] & 201326592) != 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        j2Var2.w(u10);
        j2Var2.x(i15, j2Var2.f5586t);
        if (j2Var.f5573g < i14) {
            j2Var.B(i14);
        }
        if (j2Var.f5577k < f11) {
            j2Var.C(f11, i14);
        }
        int[] iArr = j2Var2.f5569b;
        int i16 = j2Var2.f5586t;
        int i17 = i16 * 5;
        d8.l.S(i17, i10 * 5, i14 * 5, j2Var.f5569b, iArr);
        Object[] objArr = j2Var2.f5570c;
        int i18 = j2Var2.f5575i;
        System.arraycopy(j2Var.f5570c, f10, objArr, i18, i15);
        int i19 = j2Var2.f5588v;
        iArr[i17 + 2] = i19;
        int i20 = i16 - i10;
        int i21 = i16 + u10;
        int g5 = i18 - j2Var2.g(i16, iArr);
        int i22 = j2Var2.f5579m;
        int i23 = j2Var2.f5578l;
        int length = objArr.length;
        boolean z15 = z12;
        int i24 = i22;
        int i25 = i16;
        while (i25 < i21) {
            if (i25 != i16) {
                int i26 = (i25 * 5) + 2;
                iArr[i26] = iArr[i26] + i20;
            }
            int[] iArr2 = iArr;
            int g10 = j2Var2.g(i25, iArr) + g5;
            if (i24 < i25) {
                i12 = i16;
                i13 = 0;
            } else {
                i12 = i16;
                i13 = j2Var2.f5577k;
            }
            iArr2[(i25 * 5) + 4] = j2.i(g10, i13, i23, length);
            if (i25 == i24) {
                i24++;
            }
            i25++;
            i16 = i12;
            iArr = iArr2;
        }
        int[] iArr3 = iArr;
        j2Var2.f5579m = i24;
        int b10 = i2.b(j2Var.f5571d, i10, j2Var.p());
        int b11 = i2.b(j2Var.f5571d, i14, j2Var.p());
        if (b10 < b11) {
            ArrayList arrayList = j2Var.f5571d;
            ArrayList arrayList2 = new ArrayList(b11 - b10);
            for (int i27 = b10; i27 < b11; i27++) {
                a aVar = (a) arrayList.get(i27);
                aVar.f5535a += i20;
                arrayList2.add(aVar);
            }
            j2Var2.f5571d.addAll(i2.b(j2Var2.f5571d, j2Var2.f5586t, j2Var2.p()), arrayList2);
            arrayList.subList(b10, b11).clear();
            vVar = arrayList2;
        } else {
            vVar = d8.v.P;
        }
        if (!vVar.isEmpty()) {
            HashMap hashMap = j2Var.e;
            HashMap hashMap2 = j2Var2.e;
            if (hashMap != null && hashMap2 != null) {
                int size = vVar.size();
                for (int i28 = 0; i28 < size; i28++) {
                }
            }
        }
        int i29 = j2Var2.f5588v;
        j2Var2.O(i19);
        int E = j2Var.E(i10, j2Var.f5569b);
        if (!z11) {
            z13 = false;
        } else if (z3) {
            if (E >= 0) {
                z14 = true;
            } else {
                z14 = false;
            }
            if (z14) {
                j2Var.P();
                j2Var.a(E - j2Var.f5586t);
                j2Var.P();
            }
            j2Var.a(i10 - j2Var.f5586t);
            boolean H = j2Var.H();
            if (z14) {
                j2Var.M();
                j2Var.j();
                j2Var.M();
                j2Var.j();
            }
            z13 = H;
        } else {
            boolean I = j2Var.I(i10, u10);
            j2Var.J(f10, i15, i10 - 1);
            z13 = I;
        }
        if (z13) {
            u.a("Unexpectedly removed anchors");
        }
        int i30 = j2Var2.f5581o;
        int i31 = iArr3[i17 + 1];
        if ((1073741824 & i31) != 0) {
            i11 = 1;
        } else {
            i11 = i31 & 67108863;
        }
        j2Var2.f5581o = i30 + i11;
        if (z10) {
            j2Var2.f5586t = i21;
            j2Var2.f5575i = i18 + i15;
        }
        if (z15) {
            j2Var2.T(i19);
        }
        return vVar;
    }

    public static final f1 w(float f10) {
        return new f1(f10);
    }

    public static j1 x(Object obj) {
        return new j1(obj, f.V);
    }

    public static final Object y(o1 o1Var, r1 r1Var) {
        s8.j.d("null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>", r1Var);
        s2.h hVar = (s2.h) o1Var;
        Object obj = hVar.get(r1Var);
        if (obj == null) {
            obj = r1Var.b();
        }
        return ((x2) obj).a(hVar);
    }

    public static final void z(r rVar, r8.c cVar) {
        rVar.b(c8.a0.f1343a, new we(cVar));
    }
}
