package l1;

import android.os.Trace;
import com.oxprobabillity.hardtack.u7;
import d1.g1;
import d9.p1;
import f1.k2;
import h2.b2;
import h2.k1;
import j1.g2;
import k2.j1;
import k2.z0;
import n1.l0;
import n1.n0;
import n1.o0;
import x3.f0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w implements k2 {

    /* renamed from: x, reason: collision with root package name */
    public static final l0.a f6083x = v2.m.b(new i4.a0(17), new g2(3));

    /* renamed from: a, reason: collision with root package name */
    public final a f6084a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f6085b;

    /* renamed from: c, reason: collision with root package name */
    public p f6086c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f6087d;
    public final s e;

    /* renamed from: f, reason: collision with root package name */
    public final j1 f6088f;

    /* renamed from: g, reason: collision with root package name */
    public final h1.k f6089g;

    /* renamed from: h, reason: collision with root package name */
    public float f6090h;

    /* renamed from: i, reason: collision with root package name */
    public final f1.m f6091i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f6092j;

    /* renamed from: k, reason: collision with root package name */
    public f0 f6093k;

    /* renamed from: l, reason: collision with root package name */
    public final u f6094l;

    /* renamed from: m, reason: collision with root package name */
    public final n1.e f6095m;

    /* renamed from: n, reason: collision with root package name */
    public final n1.w f6096n;

    /* renamed from: o, reason: collision with root package name */
    public final f1.a f6097o;

    /* renamed from: p, reason: collision with root package name */
    public final o0 f6098p;

    /* renamed from: q, reason: collision with root package name */
    public final h3.c f6099q;

    /* renamed from: r, reason: collision with root package name */
    public final l0 f6100r;

    /* renamed from: s, reason: collision with root package name */
    public final z0 f6101s;

    /* renamed from: t, reason: collision with root package name */
    public final j1 f6102t;

    /* renamed from: u, reason: collision with root package name */
    public final j1 f6103u;

    /* renamed from: v, reason: collision with root package name */
    public final z0 f6104v;

    /* renamed from: w, reason: collision with root package name */
    public final l0.a f6105w;

    /* JADX WARN: Type inference failed for: r0v0, types: [l1.a, java.lang.Object] */
    public w(int i10, int i11) {
        ?? obj = new Object();
        obj.f5988a = -1;
        obj.f5990c = -1;
        this.f6084a = obj;
        this.e = new s(i10, i11, 0);
        this.f6088f = new j1(z.f6106a, k2.f.S);
        this.f6089g = new h1.k();
        this.f6091i = new f1.m(new k1(10, this));
        this.f6092j = true;
        this.f6094l = new u(this, 0);
        this.f6095m = new n1.e();
        this.f6096n = new n1.w();
        this.f6097o = new f1.a(1);
        this.f6098p = new o0(new com.oxprobabillity.hardtack.c(this, i10));
        this.f6099q = new h3.c(10, this);
        this.f6100r = new l0();
        this.f6101s = n1.m.h();
        Boolean bool = Boolean.FALSE;
        this.f6102t = k2.s.x(bool);
        this.f6103u = k2.s.x(bool);
        this.f6104v = n1.m.h();
        this.f6105w = new l0.a(7);
    }

    public static Object f(w wVar, int i10, j8.i iVar) {
        wVar.getClass();
        Object d10 = wVar.d(g1.P, new u7(wVar, i10, null), iVar);
        if (d10 == i8.a.P) {
            return d10;
        }
        return c8.a0.f1343a;
    }

    public static Object j(w wVar, int i10, j8.i iVar) {
        wVar.getClass();
        Object d10 = wVar.d(g1.P, new b2(wVar, i10, (h8.c) null), iVar);
        if (d10 == i8.a.P) {
            return d10;
        }
        return c8.a0.f1343a;
    }

    @Override // f1.k2
    public final boolean a() {
        return ((Boolean) this.f6103u.getValue()).booleanValue();
    }

    @Override // f1.k2
    public final boolean b() {
        return this.f6091i.b();
    }

    @Override // f1.k2
    public final boolean c() {
        return ((Boolean) this.f6102t.getValue()).booleanValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0069, code lost:
    
        if (r5.f6091i.d(r6, r7, r0) != r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006b, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0059, code lost:
    
        if (r5.f6095m.i(r0) == r1) goto L23;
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
            boolean r0 = r8 instanceof l1.v
            if (r0 == 0) goto L13
            r0 = r8
            l1.v r0 = (l1.v) r0
            int r1 = r0.W
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.W = r1
            goto L18
        L13:
            l1.v r0 = new l1.v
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
            k2.j1 r8 = r5.f6088f
            java.lang.Object r8 = r8.getValue()
            l1.p r2 = l1.z.f6106a
            if (r8 != r2) goto L5c
            r0.S = r6
            r8 = r7
            j8.i r8 = (j8.i) r8
            r0.T = r8
            r0.W = r4
            n1.e r8 = r5.f6095m
            java.lang.Object r8 = r8.i(r0)
            if (r8 != r1) goto L5c
            goto L6b
        L5c:
            r8 = 0
            r0.S = r8
            r0.T = r8
            r0.W = r3
            f1.m r5 = r5.f6091i
            java.lang.Object r5 = r5.d(r6, r7, r0)
            if (r5 != r1) goto L6c
        L6b:
            return r1
        L6c:
            c8.a0 r5 = c8.a0.f1343a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: l1.w.d(d1.g1, r8.e, j8.c):java.lang.Object");
    }

    @Override // f1.k2
    public final float e(float f10) {
        return this.f6091i.e(f10);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List, java.util.Collection, java.lang.Object] */
    public final void g(p pVar, boolean z3, boolean z10) {
        int i10;
        boolean z11;
        String str;
        long j7;
        long j9;
        Object obj;
        boolean z12;
        int i11;
        r8.c cVar;
        ?? r22 = pVar.f6047k;
        int i12 = pVar.f6050n;
        int i13 = pVar.f6039b;
        q qVar = pVar.f6038a;
        this.f6098p.e = r22.size();
        l0.a aVar = this.f6105w;
        s sVar = this.e;
        if (!z3 && this.f6085b) {
            this.f6086c = pVar;
            w2.f e = w2.q.e();
            if (e != null) {
                cVar = e.e();
            } else {
                cVar = null;
            }
            w2.f h6 = w2.q.h(e);
            try {
                if (((Number) ((b1.n) aVar.R).Q.getValue()).floatValue() != 0.0f && qVar != null && qVar.f6055a == sVar.f6074b.h() && i13 == sVar.f6075c.h()) {
                    p1 p1Var = (p1) aVar.Q;
                    if (p1Var != null) {
                        p1Var.e(null);
                    }
                    aVar.R = new b1.n(b1.e.f585j, Float.valueOf(0.0f), null, 60);
                }
                return;
            } finally {
                w2.q.k(e, h6, cVar);
            }
        }
        boolean z13 = true;
        if (z3) {
            this.f6085b = true;
        }
        if (qVar != null) {
            i10 = qVar.f6055a;
        } else {
            i10 = 0;
        }
        if (i10 == 0 && i13 == 0) {
            z11 = false;
        } else {
            z11 = true;
        }
        this.f6103u.setValue(Boolean.valueOf(z11));
        this.f6102t.setValue(Boolean.valueOf(pVar.f6040c));
        this.f6090h -= pVar.f6041d;
        this.f6088f.setValue(pVar);
        if (z10) {
            sVar.getClass();
            if (i13 < 0.0f) {
                z13 = false;
            }
            if (!z13) {
                i1.b.c("scrollOffset should be non-negative");
            }
            sVar.f6075c.i(i13);
        } else {
            q qVar2 = (q) d8.o.j0(r22);
            q qVar3 = (q) d8.o.q0(r22);
            if (qVar2 != null) {
                str = "scrollOffset should be non-negative";
                j7 = qVar2.f6055a;
            } else {
                str = "scrollOffset should be non-negative";
                j7 = -1;
            }
            Trace.setCounter("firstVisibleItem:index", j7);
            if (qVar3 != null) {
                j9 = qVar3.f6055a;
            } else {
                j9 = -1;
            }
            Trace.setCounter("lastVisibleItem:index", j9);
            sVar.getClass();
            if (qVar != null) {
                obj = qVar.f6063j;
            } else {
                obj = null;
            }
            sVar.e = obj;
            if (sVar.f6076d || i12 > 0) {
                sVar.f6076d = true;
                if (i13 >= 0.0f) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (!z12) {
                    i1.b.c(str);
                }
                if (qVar != null) {
                    i11 = qVar.f6055a;
                } else {
                    i11 = 0;
                }
                sVar.a(i11, i13);
            }
            if (this.f6092j) {
                a aVar2 = this.f6084a;
                int i14 = aVar2.f5988a;
                boolean z14 = aVar2.f5989b;
                if (i14 != -1 && !r22.isEmpty() && i14 != a.b(pVar, z14)) {
                    aVar2.f5988a = -1;
                    n0 n0Var = (n0) aVar2.e;
                    if (n0Var != null) {
                        n0Var.cancel();
                    }
                    aVar2.e = null;
                }
                int i15 = aVar2.f5990c;
                if (i15 != -1 && aVar2.f5991d != 0.0f && i15 != i12 && !r22.isEmpty()) {
                    if (aVar2.f5991d >= 0.0f) {
                        z13 = false;
                    }
                    int b10 = a.b(pVar, z13);
                    if (b10 >= 0 && b10 < i12) {
                        aVar2.f5988a = b10;
                        aVar2.e = h3.c.v(this.f6099q, b10);
                    }
                }
                aVar2.f5990c = i12;
            }
        }
        if (z3) {
            aVar.H(pVar.f6042f, pVar.f6045i, pVar.f6044h);
        }
    }

    public final p h() {
        return (p) this.f6088f.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Collection, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.List, java.lang.Object] */
    public final void i(float f10, p pVar) {
        boolean z3;
        n0 n0Var;
        n0 n0Var2;
        if (this.f6092j) {
            ?? r02 = pVar.f6047k;
            ?? r12 = pVar.f6047k;
            boolean isEmpty = r02.isEmpty();
            a aVar = this.f6084a;
            if (!isEmpty) {
                if (f10 < 0.0f) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                int b10 = a.b(pVar, z3);
                if (b10 >= 0 && b10 < pVar.f6050n) {
                    if (b10 != aVar.f5988a) {
                        if (aVar.f5989b != z3) {
                            aVar.f5988a = -1;
                            n0 n0Var3 = (n0) aVar.e;
                            if (n0Var3 != null) {
                                n0Var3.cancel();
                            }
                            aVar.e = null;
                        }
                        aVar.f5989b = z3;
                        aVar.f5988a = b10;
                        aVar.e = h3.c.v(this.f6099q, b10);
                    }
                    if (z3) {
                        q qVar = (q) d8.o.o0(r12);
                        if (((qVar.f6066m + qVar.f6067n) + pVar.f6054r) - pVar.f6049m < (-f10) && (n0Var2 = (n0) aVar.e) != null) {
                            n0Var2.a();
                        }
                    } else if (pVar.f6048l - ((q) d8.o.h0(r12)).f6066m < f10 && (n0Var = (n0) aVar.e) != null) {
                        n0Var.a();
                    }
                }
            }
            aVar.f5991d = f10;
        }
    }

    public final void k(int i10) {
        s sVar = this.e;
        if (sVar.f6074b.h() != i10 || sVar.f6075c.h() != 0) {
            n1.w wVar = this.f6096n;
            wVar.d();
            wVar.f6794b = null;
        }
        sVar.a(i10, 0);
        sVar.e = null;
        f0 f0Var = this.f6093k;
        if (f0Var != null) {
            f0Var.k();
        }
    }
}
