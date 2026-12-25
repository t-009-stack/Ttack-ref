package d1;

import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.oxprobabillity.hardtack.td;
import com.oxprobabillity.hardtack.wd;
import java.util.ArrayList;
import x3.a2;
import y3.l2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class f extends x3.k implements x3.r1, p3.e, x3.v1, a2, x3.i, x3.g1, o3.c {
    public static final o1 A0 = new Object();

    /* renamed from: f0, reason: collision with root package name */
    public h1.k f2482f0;

    /* renamed from: g0, reason: collision with root package name */
    public b1 f2483g0;

    /* renamed from: h0, reason: collision with root package name */
    public boolean f2484h0;

    /* renamed from: i0, reason: collision with root package name */
    public String f2485i0;

    /* renamed from: j0, reason: collision with root package name */
    public f4.j f2486j0;

    /* renamed from: k0, reason: collision with root package name */
    public boolean f2487k0;

    /* renamed from: l0, reason: collision with root package name */
    public r8.a f2488l0;

    /* renamed from: m0, reason: collision with root package name */
    public final m0 f2489m0;

    /* renamed from: n0, reason: collision with root package name */
    public b1 f2490n0;

    /* renamed from: o0, reason: collision with root package name */
    public r3.l0 f2491o0;

    /* renamed from: p0, reason: collision with root package name */
    public x3.j f2492p0;

    /* renamed from: q0, reason: collision with root package name */
    public h1.m f2493q0;

    /* renamed from: r0, reason: collision with root package name */
    public h1.h f2494r0;

    /* renamed from: s0, reason: collision with root package name */
    public final y0.a0 f2495s0;

    /* renamed from: t0, reason: collision with root package name */
    public long f2496t0;

    /* renamed from: u0, reason: collision with root package name */
    public h1.m f2497u0;
    public h1.k v0;

    /* renamed from: w0, reason: collision with root package name */
    public boolean f2498w0;

    /* renamed from: x0, reason: collision with root package name */
    public b2.s f2499x0;

    /* renamed from: y0, reason: collision with root package name */
    public d9.p1 f2500y0;

    /* renamed from: z0, reason: collision with root package name */
    public final o1 f2501z0;

    public f(h1.k kVar, b1 b1Var, boolean z3, boolean z10, String str, f4.j jVar, r8.a aVar) {
        this.f2482f0 = kVar;
        this.f2483g0 = b1Var;
        this.f2484h0 = z3;
        this.f2485i0 = str;
        this.f2486j0 = jVar;
        this.f2487k0 = z10;
        this.f2488l0 = aVar;
        this.f2489m0 = new m0(kVar, 0, new a8.b1(1, this, f.class, "onFocusChange", "onFocusChange(Z)V", 0, 0, 3));
        y0.a0 a0Var = y0.o.f9595a;
        this.f2495s0 = new y0.a0();
        this.f2496t0 = 0L;
        h1.k kVar2 = this.f2482f0;
        this.v0 = kVar2;
        this.f2498w0 = kVar2 == null;
        this.f2501z0 = A0;
    }

    @Override // x3.v1
    public final void D(f4.a0 a0Var) {
        f4.j jVar = this.f2486j0;
        if (jVar != null) {
            f4.x.f(a0Var, jVar.f3621a);
        }
        String str = this.f2485i0;
        a aVar = new a(this, 1);
        y8.d[] dVarArr = f4.x.f3704a;
        a0Var.a(f4.m.f3638b, new f4.a(str, aVar));
        if (this.f2487k0) {
            this.f2489m0.D(a0Var);
        } else {
            a0Var.a(f4.v.f3684i, c8.a0.f1343a);
        }
        R0(a0Var);
    }

    @Override // y2.q
    public final boolean D0() {
        return false;
    }

    @Override // o3.c
    public final void F() {
        b2.s sVar = this.f2499x0;
        if (sVar != null) {
            sVar.E();
        }
    }

    @Override // y2.q
    public final void G0() {
        K();
        if (!this.f2498w0) {
            Y0();
        }
        if (this.f2487k0) {
            O0(this.f2489m0);
        }
    }

    @Override // y2.q
    public final void H0() {
        U0();
        if (this.v0 == null) {
            this.f2482f0 = null;
        }
        x3.j jVar = this.f2492p0;
        if (jVar != null) {
            P0(jVar);
        }
        this.f2492p0 = null;
    }

    @Override // x3.g1
    public final void K() {
        if (this.f2484h0) {
            x3.l.r(this, new a(this, 0));
        }
    }

    public abstract r3.l0 S0();

    /* JADX WARN: Removed duplicated region for block: B:18:0x0079 A[RETURN] */
    @Override // p3.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean T(android.view.KeyEvent r11) {
        /*
            r10 = this;
            r10.Y0()
            long r0 = p3.c.b(r11)
            boolean r2 = r10.f2487k0
            r3 = 3
            r4 = 0
            y0.a0 r5 = r10.f2495s0
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L4b
            int r2 = p3.c.c(r11)
            r8 = 2
            if (r2 != r8) goto L4b
            boolean r2 = d1.n.p(r11)
            if (r2 == 0) goto L4b
            boolean r2 = r5.b(r0)
            if (r2 != 0) goto L41
            h1.m r2 = new h1.m
            long r8 = r10.f2496t0
            r2.<init>(r8)
            r5.h(r0, r2)
            h1.k r0 = r10.f2482f0
            if (r0 == 0) goto L3f
            d9.x r0 = r10.C0()
            d1.d r1 = new d1.d
            r5 = 2
            r1.<init>(r10, r2, r4, r5)
            d9.z.r(r0, r4, r4, r1, r3)
        L3f:
            r0 = r6
            goto L42
        L41:
            r0 = r7
        L42:
            boolean r10 = r10.a1(r11)
            if (r10 != 0) goto L79
            if (r0 == 0) goto L7a
            goto L79
        L4b:
            boolean r2 = r10.f2487k0
            if (r2 == 0) goto L7a
            int r2 = p3.c.c(r11)
            if (r2 != r6) goto L7a
            boolean r2 = d1.n.p(r11)
            if (r2 == 0) goto L7a
            java.lang.Object r0 = r5.g(r0)
            h1.m r0 = (h1.m) r0
            if (r0 == 0) goto L77
            h1.k r1 = r10.f2482f0
            if (r1 == 0) goto L74
            d9.x r1 = r10.C0()
            d1.d r2 = new d1.d
            r5 = 3
            r2.<init>(r10, r0, r4, r5)
            d9.z.r(r1, r4, r4, r2, r3)
        L74:
            r10.b1(r11)
        L77:
            if (r0 == 0) goto L7a
        L79:
            return r6
        L7a:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: d1.f.T(android.view.KeyEvent):boolean");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, s8.q] */
    public final boolean T0() {
        ?? obj = new Object();
        x3.l.y(this, f1.w1.f3458e0, new w(obj, 0));
        if (!obj.P) {
            int i10 = z.f2638b;
            ViewParent parent = x3.l.x(this).getParent();
            while (parent != null && (parent instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) parent;
                if (!viewGroup.shouldDelayChildPressedState()) {
                    parent = viewGroup.getParent();
                } else {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public final void U0() {
        h1.k kVar = this.f2482f0;
        y0.a0 a0Var = this.f2495s0;
        if (kVar != null) {
            h1.m mVar = this.f2493q0;
            if (mVar != null) {
                kVar.b(new h1.l(mVar));
            }
            h1.m mVar2 = this.f2497u0;
            if (mVar2 != null) {
                kVar.b(new h1.l(mVar2));
            }
            h1.h hVar = this.f2494r0;
            if (hVar != null) {
                kVar.b(new h1.i(hVar));
            }
            Object[] objArr = a0Var.f9547c;
            long[] jArr = a0Var.f9545a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j7 = jArr[i10];
                    if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j7) < 128) {
                                kVar.b(new h1.l((h1.m) objArr[(i10 << 3) + i12]));
                            }
                            j7 >>= 8;
                        }
                        if (i11 != 8) {
                            break;
                        }
                    }
                    if (i10 == length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        }
        this.f2493q0 = null;
        this.f2497u0 = null;
        this.f2494r0 = null;
        a0Var.a();
    }

    public final void V0(boolean z3) {
        h1.m mVar;
        d9.l0 l0Var;
        h1.k kVar = this.f2482f0;
        if (kVar != null) {
            d9.p1 p1Var = this.f2500y0;
            h8.c cVar = null;
            if (p1Var != null && p1Var.c()) {
                d9.p1 p1Var2 = this.f2500y0;
                if (p1Var2 != null) {
                    p1Var2.e(null);
                }
            } else {
                if (z3) {
                    mVar = this.f2497u0;
                } else {
                    mVar = this.f2493q0;
                }
                if (mVar != null) {
                    h1.l lVar = new h1.l(mVar);
                    d9.b1 b1Var = (d9.b1) ((i9.d) C0()).P.C(d9.u.Q);
                    if (b1Var != null) {
                        l0Var = b1Var.m(new b1.k0(25, kVar, lVar));
                    } else {
                        l0Var = null;
                    }
                    d9.z.r(C0(), null, null, new a1.e0(kVar, lVar, l0Var, cVar, 9), 3);
                }
            }
            if (z3) {
                this.f2497u0 = null;
            } else {
                this.f2493q0 = null;
            }
        }
    }

    public final void W0(long j7, boolean z3) {
        h1.m mVar;
        h1.k kVar = this.f2482f0;
        if (kVar != null) {
            d9.p1 p1Var = this.f2500y0;
            if (p1Var != null && p1Var.c()) {
                p1Var.e(null);
                d9.z.r(C0(), null, null, new wd(p1Var, j7, kVar, (h8.c) null), 3);
            } else {
                if (z3) {
                    mVar = this.f2497u0;
                } else {
                    mVar = this.f2493q0;
                }
                if (mVar != null) {
                    d9.z.r(C0(), null, null, new c(mVar, kVar, (h8.c) null), 3);
                }
            }
            if (z3) {
                this.f2497u0 = null;
            } else {
                this.f2493q0 = null;
            }
        }
    }

    public final void X0(long j7, boolean z3) {
        h1.k kVar = this.f2482f0;
        if (kVar != null) {
            h1.m mVar = new h1.m(j7);
            if (T0()) {
                this.f2500y0 = d9.z.r(C0(), null, null, new td(kVar, mVar, z3, this, null), 3);
                return;
            }
            if (z3) {
                this.f2497u0 = mVar;
            } else {
                this.f2493q0 = mVar;
            }
            d9.z.r(C0(), null, null, new c(kVar, mVar, (h8.c) null), 3);
        }
    }

    public final void Y0() {
        b1 b1Var;
        if (this.f2492p0 == null) {
            if (this.f2484h0) {
                b1Var = this.f2490n0;
            } else {
                b1Var = this.f2483g0;
            }
            if (b1Var != null) {
                if (this.f2482f0 == null) {
                    this.f2482f0 = new h1.k();
                }
                this.f2489m0.T0(this.f2482f0);
                h1.k kVar = this.f2482f0;
                s8.j.c(kVar);
                x3.j a10 = b1Var.a(kVar);
                O0(a10);
                this.f2492p0 = a10;
            }
        }
    }

    public abstract boolean a1(KeyEvent keyEvent);

    public abstract void b1(KeyEvent keyEvent);

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0072, code lost:
    
        if (r3.f2492p0 == null) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c1(h1.k r4, d1.b1 r5, boolean r6, boolean r7, java.lang.String r8, f4.j r9, r8.a r10) {
        /*
            r3 = this;
            h1.k r0 = r3.v0
            boolean r0 = s8.j.b(r0, r4)
            r1 = 1
            r2 = 0
            if (r0 != 0) goto L13
            r3.U0()
            r3.v0 = r4
            r3.f2482f0 = r4
            r4 = r1
            goto L14
        L13:
            r4 = r2
        L14:
            d1.b1 r0 = r3.f2483g0
            boolean r0 = s8.j.b(r0, r5)
            if (r0 != 0) goto L1f
            r3.f2483g0 = r5
            r4 = r1
        L1f:
            boolean r5 = r3.f2484h0
            if (r5 == r6) goto L2b
            r3.f2484h0 = r6
            if (r6 == 0) goto L2a
            r3.K()
        L2a:
            r4 = r1
        L2b:
            boolean r5 = r3.f2487k0
            d1.m0 r6 = r3.f2489m0
            if (r5 == r7) goto L42
            if (r7 == 0) goto L37
            r3.O0(r6)
            goto L3d
        L37:
            r3.P0(r6)
            r3.U0()
        L3d:
            x3.l.m(r3)
            r3.f2487k0 = r7
        L42:
            java.lang.String r5 = r3.f2485i0
            boolean r5 = s8.j.b(r5, r8)
            if (r5 != 0) goto L4f
            r3.f2485i0 = r8
            x3.l.m(r3)
        L4f:
            f4.j r5 = r3.f2486j0
            boolean r5 = s8.j.b(r5, r9)
            if (r5 != 0) goto L5c
            r3.f2486j0 = r9
            x3.l.m(r3)
        L5c:
            r3.f2488l0 = r10
            boolean r5 = r3.f2498w0
            h1.k r7 = r3.v0
            if (r7 != 0) goto L66
            r8 = r1
            goto L67
        L66:
            r8 = r2
        L67:
            if (r5 == r8) goto L75
            if (r7 != 0) goto L6c
            r2 = r1
        L6c:
            r3.f2498w0 = r2
            if (r2 != 0) goto L75
            x3.j r5 = r3.f2492p0
            if (r5 != 0) goto L75
            goto L76
        L75:
            r1 = r4
        L76:
            if (r1 == 0) goto L8b
            x3.j r4 = r3.f2492p0
            if (r4 != 0) goto L80
            boolean r5 = r3.f2498w0
            if (r5 != 0) goto L8b
        L80:
            if (r4 == 0) goto L85
            r3.P0(r4)
        L85:
            r4 = 0
            r3.f2492p0 = r4
            r3.Y0()
        L8b:
            h1.k r3 = r3.f2482f0
            r6.T0(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d1.f.c1(h1.k, d1.b1, boolean, boolean, java.lang.String, f4.j, r8.a):void");
    }

    @Override // x3.r1
    public void e0() {
        h1.h hVar;
        h1.k kVar = this.f2482f0;
        if (kVar != null && (hVar = this.f2494r0) != null) {
            kVar.b(new h1.i(hVar));
        }
        this.f2494r0 = null;
        r3.l0 l0Var = this.f2491o0;
        if (l0Var != null) {
            l0Var.e0();
        }
    }

    @Override // o3.c
    public final void g(d2.h hVar, r3.m mVar) {
        ArrayList arrayList = (ArrayList) hVar.f2681c;
        Y0();
        if (this.f2487k0) {
            if (this.f2499x0 == null) {
                this.f2499x0 = new b2.s(10, this);
            }
            b2.s sVar = this.f2499x0;
            if (sVar != null) {
                r8.a aVar = this.f2488l0;
                f fVar = (f) sVar.Q;
                int i10 = 0;
                if (mVar == r3.m.Q) {
                    o3.b bVar = (o3.b) sVar.R;
                    if (bVar == null) {
                        int size = arrayList.size();
                        for (int i11 = 0; i11 < size; i11++) {
                            o3.b bVar2 = (o3.b) arrayList.get(i11);
                            if (!bVar2.f7045h && bVar2.f7042d) {
                                o3.b bVar3 = (o3.b) arrayList.get(0);
                                sVar.R = bVar3;
                                fVar.X0(bVar3.f7041c, true);
                                bVar3.f7046i = true;
                                return;
                            }
                        }
                        return;
                    }
                    long j7 = bVar.f7041c;
                    int size2 = arrayList.size();
                    for (int i12 = 0; i12 < size2; i12++) {
                        o3.b bVar4 = (o3.b) arrayList.get(i12);
                        if (bVar4.f7045h && bVar4.f7042d) {
                            if (Math.abs(e3.b.d(e3.b.e(((o3.b) arrayList.get(0)).f7041c, j7))) > ((l2) x3.l.h(fVar, y3.e1.f9710s)).d()) {
                                sVar.E();
                                return;
                            }
                            return;
                        }
                    }
                    int size3 = arrayList.size();
                    for (int i13 = 0; i13 < size3; i13++) {
                        o3.b bVar5 = (o3.b) arrayList.get(i13);
                        if (bVar5.f7046i || !bVar5.f7045h || bVar5.f7042d) {
                            int size4 = arrayList.size();
                            while (i10 < size4) {
                                if (((o3.b) arrayList.get(i10)).f7046i) {
                                    sVar.E();
                                    return;
                                }
                                i10++;
                            }
                            return;
                        }
                    }
                    ((o3.b) arrayList.get(0)).f7046i = true;
                    fVar.W0(j7, true);
                    aVar.a();
                    sVar.R = null;
                    return;
                }
                if (mVar == r3.m.R && ((o3.b) sVar.R) != null) {
                    int size5 = arrayList.size();
                    while (i10 < size5) {
                        o3.b bVar6 = (o3.b) arrayList.get(i10);
                        if (bVar6.f7046i && !bVar6.equals((o3.b) sVar.R)) {
                            sVar.E();
                            return;
                        }
                        i10++;
                    }
                }
            }
        }
    }

    @Override // p3.e
    public final boolean h(KeyEvent keyEvent) {
        return false;
    }

    @Override // x3.v1
    public final boolean j0() {
        return true;
    }

    @Override // x3.a2
    public final Object l() {
        return this.f2501z0;
    }

    @Override // x3.r1
    public void y(r3.l lVar, r3.m mVar, long j7) {
        r3.l0 S0;
        long h6 = f2.b.h(j7);
        this.f2496t0 = (Float.floatToRawIntBits((int) (h6 & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (h6 >> 32)) << 32);
        Y0();
        if (this.f2487k0 && mVar == r3.m.Q) {
            int i10 = lVar.f7915f;
            h8.c cVar = null;
            if (i10 == 4) {
                d9.z.r(C0(), null, null, new e(this, cVar, 0), 3);
            } else if (i10 == 5) {
                d9.z.r(C0(), null, null, new e(this, cVar, 1), 3);
            }
        }
        if (this.f2491o0 == null && (S0 = S0()) != null) {
            O0(S0);
            this.f2491o0 = S0;
        }
        r3.l0 l0Var = this.f2491o0;
        if (l0Var != null) {
            l0Var.y(lVar, mVar, j7);
        }
    }

    public void Z0() {
    }

    public void R0(f4.a0 a0Var) {
    }
}
