package d2;

import java.util.ArrayList;
import java.util.ListIterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d1 {

    /* renamed from: a, reason: collision with root package name */
    public final h1 f2651a;
    public m3.a e;

    /* renamed from: f, reason: collision with root package name */
    public r8.c f2655f;

    /* renamed from: k, reason: collision with root package name */
    public e3.b f2660k;

    /* renamed from: l, reason: collision with root package name */
    public v3.u f2661l;

    /* renamed from: t, reason: collision with root package name */
    public t0 f2669t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f2670u;

    /* renamed from: v, reason: collision with root package name */
    public d9.x f2671v;

    /* renamed from: w, reason: collision with root package name */
    public s f2672w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f2673x;

    /* renamed from: b, reason: collision with root package name */
    public final k2.j1 f2652b = k2.s.x(null);

    /* renamed from: c, reason: collision with root package name */
    public final k2.j1 f2653c = k2.s.x(Boolean.TRUE);

    /* renamed from: d, reason: collision with root package name */
    public r8.c f2654d = new f0(this, 7);

    /* renamed from: g, reason: collision with root package name */
    public final x3.j1 f2656g = new x3.j1(2);

    /* renamed from: h, reason: collision with root package name */
    public final d3.v f2657h = new d3.v();

    /* renamed from: i, reason: collision with root package name */
    public final k2.j1 f2658i = k2.s.x(Boolean.FALSE);

    /* renamed from: j, reason: collision with root package name */
    public final k2.f0 f2659j = k2.s.q(new b0(this, 3));

    /* renamed from: m, reason: collision with root package name */
    public final k2.j1 f2662m = new k2.j1(c8.a0.f1343a, k2.f.S);

    /* renamed from: n, reason: collision with root package name */
    public final k2.j1 f2663n = k2.s.x(new e3.b(0));

    /* renamed from: o, reason: collision with root package name */
    public final k2.j1 f2664o = k2.s.x(new e3.b(0));

    /* renamed from: p, reason: collision with root package name */
    public final k2.j1 f2665p = k2.s.x(null);

    /* renamed from: q, reason: collision with root package name */
    public final k2.j1 f2666q = k2.s.x(null);

    /* renamed from: r, reason: collision with root package name */
    public final k2.j1 f2667r = k2.s.x(null);

    /* renamed from: s, reason: collision with root package name */
    public final k2.j1 f2668s = k2.s.x(null);

    public d1(h1 h1Var) {
        this.f2651a = h1Var;
        h1Var.e = new f0(this, 8);
        h1Var.f2690f = new y0(0, this);
        h1Var.f2691g = new z0(this);
        h1Var.f2692h = new b0(this, 4);
        h1Var.f2693i = new f0(this, 1);
        h1Var.f2694j = new f0(this, 2);
    }

    public final long a(v3.u uVar, long j7) {
        v3.u uVar2 = this.f2661l;
        if (uVar2 != null && uVar2.F()) {
            return j().t(uVar, j7);
        }
        return 9205357640488583168L;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b() {
        /*
            r13 = this;
            d2.x r0 = r13.f()
            r1 = 0
            if (r0 == 0) goto L11
            d2.h1 r0 = r13.f2651a
            y0.a0 r2 = r0.a()
            int r2 = r2.e
            if (r2 != 0) goto L14
        L11:
            r0 = r1
            goto La2
        L14:
            i4.d r2 = new i4.d
            r2.<init>()
            v3.u r3 = r13.j()
            java.util.ArrayList r3 = r0.c(r3)
            int r4 = r3.size()
            java.util.ListIterator r4 = r3.listIterator(r4)
        L29:
            boolean r5 = r4.hasPrevious()
            r6 = -1
            if (r5 == 0) goto L53
            java.lang.Object r5 = r4.previous()
            d2.o r5 = (d2.o) r5
            y0.a0 r7 = r0.a()
            long r8 = r5.f2719a
            java.lang.Object r5 = r7.e(r8)
            d2.x r5 = (d2.x) r5
            if (r5 == 0) goto L29
            d2.w r7 = r5.f2793a
            int r7 = r7.f2789b
            d2.w r5 = r5.f2794b
            int r5 = r5.f2789b
            if (r7 == r5) goto L29
            int r4 = r4.nextIndex()
            goto L54
        L53:
            r4 = r6
        L54:
            if (r4 == r6) goto L9e
            int r5 = r3.size()
            r6 = 0
            r7 = r6
        L5c:
            if (r7 >= r5) goto L9e
            java.lang.Object r8 = r3.get(r7)
            d2.o r8 = (d2.o) r8
            y0.a0 r9 = r0.a()
            long r10 = r8.f2719a
            java.lang.Object r9 = r9.e(r10)
            d2.x r9 = (d2.x) r9
            if (r9 == 0) goto L9b
            i4.g r8 = r8.d()
            d2.w r10 = r9.f2793a
            int r10 = r10.f2789b
            d2.w r9 = r9.f2794b
            int r9 = r9.f2789b
            long r9 = i4.f0.b(r10, r9)
            if (r7 < r4) goto L86
            r11 = 1
            goto L87
        L86:
            r11 = r6
        L87:
            int r12 = i4.o0.f(r9)
            int r9 = i4.o0.e(r9)
            r2.b(r8, r12, r9)
            if (r11 != 0) goto L9b
            r8 = 10
            java.lang.StringBuilder r9 = r2.P
            r9.append(r8)
        L9b:
            int r7 = r7 + 1
            goto L5c
        L9e:
            i4.g r0 = r2.f()
        La2:
            if (r0 == 0) goto Lb6
            java.lang.String r2 = r0.Q
            int r2 = r2.length()
            if (r2 <= 0) goto Lad
            r1 = r0
        Lad:
            if (r1 == 0) goto Lb6
            r8.c r13 = r13.f2655f
            if (r13 == 0) goto Lb6
            r13.g(r1)
        Lb6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d2.d1.b():void");
    }

    public final o c(w wVar) {
        return (o) this.f2651a.f2688c.e(wVar.f2790c);
    }

    public final c8.j d() {
        int i10;
        int i11;
        int i12;
        boolean z3;
        if (f() != null) {
            h1 h1Var = this.f2651a;
            if (!h1Var.f2687b.isEmpty()) {
                i4.d dVar = new i4.d();
                ArrayList c10 = h1Var.c(j());
                ListIterator listIterator = c10.listIterator(c10.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        x xVar = (x) h1Var.a().e(((o) listIterator.previous()).f2719a);
                        if (xVar != null && xVar.f2793a.f2789b != xVar.f2794b.f2789b) {
                            i10 = listIterator.nextIndex();
                            break;
                        }
                    } else {
                        i10 = -1;
                        break;
                    }
                }
                if (i10 != -1) {
                    int size = c10.size();
                    i11 = -1;
                    i12 = -1;
                    for (int i13 = 0; i13 < size; i13++) {
                        o oVar = (o) c10.get(i13);
                        x xVar2 = (x) h1Var.a().e(oVar.f2719a);
                        if (xVar2 != null) {
                            i4.g d10 = oVar.d();
                            long b10 = i4.f0.b(xVar2.f2793a.f2789b, xVar2.f2794b.f2789b);
                            if (i13 >= i10) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (i11 == -1) {
                                i11 = i4.o0.f(b10);
                                dVar.b(d10, 0, i4.o0.f(b10));
                            }
                            dVar.b(d10, i4.o0.f(b10), i4.o0.e(b10));
                            StringBuilder sb2 = dVar.P;
                            if (!z3) {
                                sb2.append('\n');
                            } else {
                                i12 = sb2.length();
                                dVar.b(d10, i4.o0.e(b10), d10.Q.length());
                            }
                        }
                    }
                } else {
                    i11 = -1;
                    i12 = -1;
                }
                i4.g f10 = dVar.f();
                if (i11 != -1 && i12 != -1) {
                    return new c8.j(f10, new i4.o0(i4.f0.b(i11, i12)));
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public final s1.e0 e() {
        return (s1.e0) this.f2667r.getValue();
    }

    public final x f() {
        return (x) this.f2652b.getValue();
    }

    public final boolean g() {
        return ((Boolean) this.f2653c.getValue()).booleanValue();
    }

    public final boolean h() {
        x f10 = f();
        if (f10 != null) {
            w wVar = f10.f2794b;
            w wVar2 = f10.f2793a;
            if (!s8.j.b(wVar2, wVar)) {
                if (wVar2.f2790c != wVar.f2790c) {
                    v3.u j7 = j();
                    h1 h1Var = this.f2651a;
                    ArrayList c10 = h1Var.c(j7);
                    int size = c10.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        x xVar = (x) h1Var.a().e(((o) c10.get(i10)).f2719a);
                        if (xVar != null && xVar.f2793a.f2789b != xVar.f2794b.f2789b) {
                            return true;
                        }
                    }
                } else {
                    return true;
                }
            }
        }
        return false;
    }

    public final void i() {
        m3.a aVar;
        y0.a0 a0Var = y0.o.f9595a;
        s8.j.d("null cannot be cast to non-null type androidx.collection.LongObjectMap<V of androidx.collection.LongObjectMapKt.emptyLongObjectMap>", a0Var);
        this.f2651a.f2695k.setValue(a0Var);
        this.f2673x = false;
        o();
        if (f() != null) {
            this.f2654d.g(null);
            if (g() && (aVar = this.e) != null) {
                aVar.a(9);
            }
        }
    }

    public final v3.u j() {
        v3.u uVar = this.f2661l;
        if (uVar != null) {
            if (!uVar.F()) {
                i1.b.a("unattached coordinates");
            }
            return uVar;
        }
        i1.b.b("null coordinates");
        throw new RuntimeException();
    }

    public final void k(boolean z3) {
        k2.j1 j1Var = this.f2653c;
        if (((Boolean) j1Var.getValue()).booleanValue() != z3) {
            j1Var.setValue(Boolean.valueOf(z3));
            o();
        }
    }

    public final void l(x xVar) {
        this.f2652b.setValue(xVar);
        if (xVar != null) {
            m();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0075, code lost:
    
        if (d2.f1.p(r10, r11) == false) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m() {
        /*
            r20 = this;
            r0 = r20
            d2.x r1 = r0.f()
            v3.u r2 = r0.f2661l
            r3 = 0
            if (r1 == 0) goto L14
            d2.w r4 = r1.f2793a
            if (r4 == 0) goto L14
            d2.o r4 = r0.c(r4)
            goto L15
        L14:
            r4 = r3
        L15:
            if (r1 == 0) goto L20
            d2.w r5 = r1.f2794b
            if (r5 == 0) goto L20
            d2.o r5 = r0.c(r5)
            goto L21
        L20:
            r5 = r3
        L21:
            if (r4 == 0) goto L28
            v3.u r6 = r4.c()
            goto L29
        L28:
            r6 = r3
        L29:
            if (r5 == 0) goto L30
            v3.u r7 = r5.c()
            goto L31
        L30:
            r7 = r3
        L31:
            k2.j1 r8 = r0.f2666q
            k2.j1 r9 = r0.f2665p
            if (r1 == 0) goto Lab
            if (r2 == 0) goto Lab
            boolean r10 = r2.F()
            if (r10 == 0) goto Lab
            if (r6 != 0) goto L44
            if (r7 != 0) goto L44
            goto Lab
        L44:
            e3.c r10 = d2.f1.A(r2)
            r13 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            if (r6 == 0) goto L78
            r15 = 1
            r16 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            long r11 = r4.a(r1, r15)
            long r18 = r11 & r13
            int r4 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            if (r4 != 0) goto L60
            goto L7d
        L60:
            long r11 = r2.t(r6, r11)
            e3.b r4 = new e3.b
            r4.<init>(r11)
            s1.e0 r6 = r0.e()
            s1.e0 r15 = s1.e0.Q
            if (r6 == r15) goto L7e
            boolean r6 = d2.f1.p(r10, r11)
            if (r6 == 0) goto L7d
            goto L7e
        L78:
            r16 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
        L7d:
            r4 = r3
        L7e:
            r9.setValue(r4)
            if (r7 == 0) goto La7
            r4 = 0
            long r4 = r5.a(r1, r4)
            long r11 = r4 & r13
            int r1 = (r11 > r16 ? 1 : (r11 == r16 ? 0 : -1))
            if (r1 != 0) goto L8f
            goto La7
        L8f:
            long r1 = r2.t(r7, r4)
            e3.b r4 = new e3.b
            r4.<init>(r1)
            s1.e0 r0 = r0.e()
            s1.e0 r5 = s1.e0.R
            if (r0 == r5) goto La6
            boolean r0 = d2.f1.p(r10, r1)
            if (r0 == 0) goto La7
        La6:
            r3 = r4
        La7:
            r8.setValue(r3)
            return
        Lab:
            r9.setValue(r3)
            r8.setValue(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d2.d1.m():void");
    }

    public final boolean n(long j7, long j9, boolean z3, y yVar) {
        s1.e0 e0Var;
        x f10;
        ArrayList arrayList;
        t0 t0Var;
        int i10;
        int i11;
        int i12;
        int i13;
        i4.l0 l0Var;
        long j10;
        ArrayList arrayList2;
        long e;
        int i14;
        j jVar;
        j jVar2;
        u0 u0Var;
        long j11;
        w wVar;
        j m10;
        j jVar3;
        j jVar4;
        j jVar5;
        boolean z10;
        j jVar6;
        int i15;
        j jVar7;
        j jVar8;
        u0 u0Var2;
        int i16;
        int i17;
        int i18;
        w wVar2;
        int s10;
        int i19;
        w wVar3;
        w wVar4;
        if (z3) {
            e0Var = s1.e0.Q;
        } else {
            e0Var = s1.e0.R;
        }
        this.f2667r.setValue(e0Var);
        this.f2668s.setValue(new e3.b(j7));
        v3.u j12 = j();
        h1 h1Var = this.f2651a;
        ArrayList c10 = h1Var.c(j12);
        int i20 = y0.n.f9593a;
        y0.y yVar2 = new y0.y(6);
        int size = c10.size();
        for (int i21 = 0; i21 < size; i21++) {
            yVar2.e(((o) c10.get(i21)).f2719a, i21);
        }
        b8.a aVar = new b8.a(9, yVar2);
        long j13 = 9223372034707292159L;
        if ((j9 & 9223372034707292159L) == 9205357640488583168L) {
            f10 = null;
        } else {
            f10 = f();
        }
        u0 u0Var3 = new u0(j7, j9, j12, z3, f10, aVar);
        int size2 = c10.size();
        int i22 = 0;
        while (true) {
            arrayList = u0Var3.f2759h;
            if (i22 >= size2) {
                break;
            }
            o oVar = (o) c10.get(i22);
            v3.u c11 = oVar.c();
            if (c11 == null || (l0Var = (i4.l0) oVar.f2721c.a()) == null) {
                u0Var2 = u0Var3;
                i14 = size2;
                i15 = i22;
                arrayList2 = c10;
                j10 = j13;
            } else {
                j10 = j13;
                long t3 = u0Var3.f2755c.t(c11, 0L);
                long e10 = e3.b.e(u0Var3.f2753a, t3);
                arrayList2 = c10;
                long j14 = u0Var3.f2754b;
                if ((j14 & j10) == 9205357640488583168L) {
                    e = 9205357640488583168L;
                } else {
                    e = e3.b.e(j14, t3);
                }
                long j15 = oVar.f2719a;
                long j16 = l0Var.f4763c;
                float f11 = (int) (j16 >> 32);
                float f12 = (int) (j16 & 4294967295L);
                i14 = size2;
                int i23 = i22;
                int i24 = (int) (e10 >> 32);
                if (Float.intBitsToFloat(i24) < 0.0f) {
                    jVar = j.P;
                } else if (Float.intBitsToFloat(i24) > f11) {
                    jVar = j.R;
                } else {
                    jVar = j.Q;
                }
                j jVar9 = jVar;
                int i25 = (int) (e10 & 4294967295L);
                if (Float.intBitsToFloat(i25) < 0.0f) {
                    jVar2 = j.P;
                } else if (Float.intBitsToFloat(i25) > f12) {
                    jVar2 = j.R;
                } else {
                    jVar2 = j.Q;
                }
                j jVar10 = jVar2;
                boolean z11 = u0Var3.f2756d;
                x xVar = u0Var3.e;
                if (z11) {
                    if (xVar != null) {
                        wVar4 = xVar.f2794b;
                    } else {
                        wVar4 = null;
                    }
                    u0Var = u0Var3;
                    j11 = j15;
                    m10 = f1.m(jVar9, jVar10, u0Var, j11, wVar4);
                    jVar6 = m10;
                    i15 = i23;
                    jVar3 = jVar9;
                    jVar5 = jVar3;
                    jVar4 = jVar10;
                    jVar7 = jVar6;
                    z10 = z11;
                    jVar8 = jVar4;
                } else {
                    u0Var = u0Var3;
                    j11 = j15;
                    if (xVar != null) {
                        wVar = xVar.f2793a;
                    } else {
                        wVar = null;
                    }
                    m10 = f1.m(jVar9, jVar10, u0Var, j11, wVar);
                    jVar3 = jVar9;
                    jVar4 = jVar10;
                    jVar5 = m10;
                    z10 = z11;
                    jVar6 = jVar3;
                    i15 = i23;
                    jVar7 = jVar4;
                    jVar8 = jVar5;
                }
                u0Var2 = u0Var;
                j y5 = f1.y(jVar3, jVar4);
                if (y5 == j.Q || y5 != m10) {
                    int length = l0Var.f4761a.f4750a.Q.length();
                    b8.a aVar2 = u0Var2.f2757f;
                    if (z10) {
                        int s11 = f1.s(e10, l0Var);
                        if (xVar != null && (wVar3 = xVar.f2794b) != null) {
                            i19 = s11;
                            int compare = aVar2.compare(Long.valueOf(wVar3.f2790c), Long.valueOf(j11));
                            if (compare < 0) {
                                length = 0;
                            } else if (compare <= 0) {
                                length = wVar3.f2789b;
                            }
                        } else {
                            i19 = s11;
                            length = i19;
                        }
                        i18 = length;
                        i17 = i19;
                    } else {
                        int s12 = f1.s(e10, l0Var);
                        if (xVar != null && (wVar2 = xVar.f2793a) != null) {
                            i16 = s12;
                            int compare2 = aVar2.compare(Long.valueOf(wVar2.f2790c), Long.valueOf(j11));
                            if (compare2 < 0) {
                                length = 0;
                            } else if (compare2 <= 0) {
                                length = wVar2.f2789b;
                            }
                            i17 = length;
                        } else {
                            i16 = s12;
                            i17 = i16;
                        }
                        i18 = i16;
                    }
                    if ((e & j10) == 9205357640488583168L) {
                        s10 = -1;
                    } else {
                        s10 = f1.s(e, l0Var);
                    }
                    int i26 = u0Var2.f2762k + 2;
                    u0Var2.f2762k = i26;
                    long j17 = j11;
                    u uVar = new u(j17, i26, i17, i18, s10, l0Var);
                    u0Var2.f2760i = u0Var2.a(u0Var2.f2760i, jVar5, jVar8);
                    u0Var2.f2761j = u0Var2.a(u0Var2.f2761j, jVar6, jVar7);
                    u0Var2.f2758g.e(j17, arrayList.size());
                    arrayList.add(uVar);
                }
            }
            i22 = i15 + 1;
            size2 = i14;
            u0Var3 = u0Var2;
            j13 = j10;
            c10 = arrayList2;
        }
        u0 u0Var4 = u0Var3;
        int i27 = u0Var4.f2762k + 1;
        int size3 = arrayList.size();
        if (size3 != 0) {
            if (size3 != 1) {
                int i28 = u0Var4.f2760i;
                if (i28 == -1) {
                    i12 = i27;
                } else {
                    i12 = i28;
                }
                int i29 = u0Var4.f2761j;
                if (i29 == -1) {
                    i13 = i27;
                } else {
                    i13 = i29;
                }
                t0Var = new n(u0Var4.f2758g, arrayList, i12, i13, u0Var4.f2756d, u0Var4.e);
            } else {
                u uVar2 = (u) d8.o.y0(arrayList);
                int i30 = u0Var4.f2760i;
                if (i30 == -1) {
                    i10 = i27;
                } else {
                    i10 = i30;
                }
                int i31 = u0Var4.f2761j;
                if (i31 == -1) {
                    i11 = i27;
                } else {
                    i11 = i31;
                }
                t0Var = new k1(u0Var4.f2756d, i10, i11, u0Var4.e, uVar2);
            }
        } else {
            t0Var = null;
        }
        if (t0Var == null || !t0Var.e(this.f2669t)) {
            return false;
        }
        x a10 = yVar.a(t0Var);
        if (!s8.j.b(a10, f())) {
            if (g()) {
                ArrayList arrayList3 = h1Var.f2687b;
                int size4 = arrayList3.size();
                int i32 = 0;
                while (true) {
                    if (i32 >= size4) {
                        break;
                    }
                    if (((o) arrayList3.get(i32)).d().Q.length() > 0) {
                        m3.a aVar3 = this.e;
                        if (aVar3 != null) {
                            aVar3.a(9);
                        }
                    } else {
                        i32++;
                    }
                }
            }
            h1Var.f2695k.setValue(t0Var.h(a10));
            this.f2654d.g(a10);
            this.f2670u = false;
        }
        this.f2669t = t0Var;
        return true;
    }

    public final void o() {
        d9.p1 p1Var;
        if (((Boolean) this.f2658i.getValue()).booleanValue()) {
            boolean z3 = this.f2673x;
            x3.j1 j1Var = this.f2656g;
            if (z3 && g()) {
                if (((e3.c) this.f2659j.getValue()) != null) {
                    j1Var.f();
                }
            } else {
                y1.j jVar = (y1.j) j1Var.f9349a;
                if (jVar != null && (p1Var = jVar.f9641j0) != null) {
                    p1Var.e(null);
                    jVar.f9641j0 = null;
                }
            }
        }
    }
}
