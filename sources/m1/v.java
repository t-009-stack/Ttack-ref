package m1;

import com.oxprobabillity.hardtack.m5;
import f1.k2;
import f1.n1;
import h2.k1;
import i4.a0;
import j1.g2;
import k2.j1;
import k2.z0;
import n1.l0;
import n1.n0;
import n1.o0;
import x3.f0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v implements k2 {

    /* renamed from: w, reason: collision with root package name */
    public static final l0.a f6541w = v2.m.b(new a0(19), new g2(5));

    /* renamed from: a, reason: collision with root package name */
    public final l1.a f6542a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f6543b;

    /* renamed from: c, reason: collision with root package name */
    public n f6544c;

    /* renamed from: d, reason: collision with root package name */
    public final l1.s f6545d;
    public final j1 e;

    /* renamed from: f, reason: collision with root package name */
    public final h1.k f6546f;

    /* renamed from: g, reason: collision with root package name */
    public float f6547g;

    /* renamed from: h, reason: collision with root package name */
    public final f1.m f6548h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f6549i;

    /* renamed from: j, reason: collision with root package name */
    public f0 f6550j;

    /* renamed from: k, reason: collision with root package name */
    public final l1.u f6551k;

    /* renamed from: l, reason: collision with root package name */
    public final n1.e f6552l;

    /* renamed from: m, reason: collision with root package name */
    public final n1.w f6553m;

    /* renamed from: n, reason: collision with root package name */
    public final f1.a f6554n;

    /* renamed from: o, reason: collision with root package name */
    public final o0 f6555o;

    /* renamed from: p, reason: collision with root package name */
    public final h3.c f6556p;

    /* renamed from: q, reason: collision with root package name */
    public final l0 f6557q;

    /* renamed from: r, reason: collision with root package name */
    public final z0 f6558r;

    /* renamed from: s, reason: collision with root package name */
    public final z0 f6559s;

    /* renamed from: t, reason: collision with root package name */
    public final j1 f6560t;

    /* renamed from: u, reason: collision with root package name */
    public final j1 f6561u;

    /* renamed from: v, reason: collision with root package name */
    public final l0.a f6562v;

    /* JADX WARN: Type inference failed for: r0v0, types: [l1.a, java.lang.Object] */
    public v(int i10, int i11) {
        ?? obj = new Object();
        obj.f5988a = -1;
        obj.e = new m2.e(new n0[16]);
        obj.f5990c = -1;
        this.f6542a = obj;
        this.f6545d = new l1.s(i10, i11, 1);
        this.e = new j1(x.f6563a, k2.f.S);
        this.f6546f = new h1.k();
        this.f6548h = new f1.m(new k1(13, this));
        this.f6549i = true;
        this.f6551k = new l1.u(this, 1);
        this.f6552l = new n1.e();
        this.f6553m = new n1.w();
        this.f6554n = new f1.a(1);
        this.f6555o = new o0(new m5(this, i10, 3));
        this.f6556p = new h3.c(19, this);
        this.f6557q = new l0();
        this.f6558r = n1.m.h();
        this.f6559s = n1.m.h();
        Boolean bool = Boolean.FALSE;
        this.f6560t = k2.s.x(bool);
        this.f6561u = k2.s.x(bool);
        this.f6562v = new l0.a(7);
    }

    @Override // f1.k2
    public final boolean a() {
        return ((Boolean) this.f6561u.getValue()).booleanValue();
    }

    @Override // f1.k2
    public final boolean b() {
        return this.f6548h.b();
    }

    @Override // f1.k2
    public final boolean c() {
        return ((Boolean) this.f6560t.getValue()).booleanValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0069, code lost:
    
        if (r5.f6548h.d(r6, r7, r0) != r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006b, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0059, code lost:
    
        if (r5.f6552l.i(r0) == r1) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // f1.k2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(d1.g1 r6, r8.e r7, j8.c r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof m1.u
            if (r0 == 0) goto L13
            r0 = r8
            m1.u r0 = (m1.u) r0
            int r1 = r0.W
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.W = r1
            goto L18
        L13:
            m1.u r0 = new m1.u
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.U
            i8.a r1 = i8.a.P
            int r2 = r0.W
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L32
            if (r2 != r3) goto L2a
            za.b.H(r8)
            goto L6c
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            j8.i r6 = r0.T
            r7 = r6
            r8.e r7 = (r8.e) r7
            d1.g1 r6 = r0.S
            za.b.H(r8)
            goto L5c
        L3d:
            za.b.H(r8)
            k2.j1 r8 = r5.e
            java.lang.Object r8 = r8.getValue()
            m1.n r2 = m1.x.f6563a
            if (r8 != r2) goto L5c
            r0.S = r6
            r8 = r7
            j8.i r8 = (j8.i) r8
            r0.T = r8
            r0.W = r4
            n1.e r8 = r5.f6552l
            java.lang.Object r8 = r8.i(r0)
            if (r8 != r1) goto L5c
            goto L6b
        L5c:
            r8 = 0
            r0.S = r8
            r0.T = r8
            r0.W = r3
            f1.m r5 = r5.f6548h
            java.lang.Object r5 = r5.d(r6, r7, r0)
            if (r5 != r1) goto L6c
        L6b:
            return r1
        L6c:
            c8.a0 r5 = c8.a0.f1343a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: m1.v.d(d1.g1, r8.e, j8.c):java.lang.Object");
    }

    @Override // f1.k2
    public final float e(float f10) {
        return this.f6548h.e(f10);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0090  */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.List, java.util.Collection, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(m1.n r12, boolean r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m1.v.f(m1.n, boolean, boolean):void");
    }

    public final n g() {
        return (n) this.e.getValue();
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.Collection, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.List, java.lang.Object] */
    public final void h(float f10, n nVar) {
        boolean z3;
        long j7;
        if (this.f6549i) {
            l1.a aVar = this.f6542a;
            m2.e eVar = (m2.e) aVar.e;
            if (!nVar.f6508m.isEmpty()) {
                int i10 = 0;
                if (f10 < 0.0f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                int c10 = l1.a.c(nVar, z3);
                int a10 = l1.a.a(nVar, z3);
                if (a10 >= 0) {
                    n1 n1Var = nVar.f6512q;
                    ?? r72 = nVar.f6508m;
                    if (a10 < nVar.f6511p) {
                        if (c10 != aVar.f5988a && c10 >= 0) {
                            if (aVar.f5989b != z3) {
                                Object[] objArr = eVar.P;
                                int i11 = eVar.R;
                                for (int i12 = 0; i12 < i11; i12++) {
                                    ((n0) objArr[i12]).cancel();
                                }
                            }
                            aVar.f5989b = z3;
                            aVar.f5988a = c10;
                            eVar.g();
                            eVar.d(this.f6556p.u(c10), eVar.R);
                        }
                        if (z3) {
                            o oVar = (o) d8.o.o0(r72);
                            if (n1Var == n1.P) {
                                j7 = oVar.f6527n & 4294967295L;
                            } else {
                                j7 = oVar.f6527n >> 32;
                            }
                            int i13 = (int) j7;
                            if (((f2.b.z(oVar, n1Var) + i13) + nVar.f6514s) - nVar.f6510o < (-f10)) {
                                Object[] objArr2 = eVar.P;
                                int i14 = eVar.R;
                                while (i10 < i14) {
                                    ((n0) objArr2[i10]).a();
                                    i10++;
                                }
                            }
                        } else {
                            if (nVar.f6509n - f2.b.z((o) d8.o.h0(r72), n1Var) < f10) {
                                Object[] objArr3 = eVar.P;
                                int i15 = eVar.R;
                                while (i10 < i15) {
                                    ((n0) objArr3[i10]).a();
                                    i10++;
                                }
                            }
                        }
                    }
                }
            }
            aVar.f5991d = f10;
        }
    }
}
