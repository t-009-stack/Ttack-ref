package d2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t1 implements s1.w0 {

    /* renamed from: b, reason: collision with root package name */
    public i4.o0 f2745b;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1 f2747d;

    /* renamed from: a, reason: collision with root package name */
    public boolean f2744a = true;

    /* renamed from: c, reason: collision with root package name */
    public y f2746c = z.f2804d;

    public t1(v1 v1Var) {
        this.f2747d = v1Var;
    }

    @Override // s1.w0
    public final void a() {
        f();
    }

    @Override // s1.w0
    public final void d(long j7, y yVar) {
        long j9;
        s1.h1 d10;
        s1.h1 d11;
        v1 v1Var = this.f2747d;
        k2.j1 j1Var = v1Var.f2778q;
        if (v1Var.k() && ((s1.e0) j1Var.getValue()) == null) {
            j1Var.setValue(s1.e0.R);
            v1Var.f2780s = -1;
            this.f2744a = true;
            this.f2746c = yVar;
            v1Var.o();
            s1.q0 q0Var = v1Var.f2766d;
            if (q0Var != null && (d11 = q0Var.d()) != null && d11.c(j7)) {
                if (v1Var.n().f6871a.Q.length() != 0) {
                    v1Var.h(false);
                    long c10 = v1.c(v1Var, n4.v.a(v1Var.n(), null, i4.o0.f4776b, 5), j7, true, false, this.f2746c, true);
                    j9 = j7;
                    v1Var.f2776o = new i4.o0(c10);
                    this.f2745b = new i4.o0(c10);
                } else {
                    return;
                }
            } else {
                j9 = j7;
                s1.q0 q0Var2 = v1Var.f2766d;
                if (q0Var2 != null && (d10 = q0Var2.d()) != null) {
                    int v10 = v1Var.f2764b.v(d10.b(j9, true));
                    n4.v e = v1.e(v1Var.n().f6871a, i4.f0.b(v10, v10));
                    v1Var.h(false);
                    m3.a aVar = v1Var.f2771j;
                    if (aVar != null) {
                        aVar.a(9);
                    }
                    v1Var.f2765c.g(e);
                    v1Var.f2783v = new i4.o0(e.f6872b);
                }
                this.f2744a = false;
            }
            v1Var.q(s1.f0.P);
            v1Var.f2775n = j9;
            v1Var.f2779r.setValue(new e3.b(j9));
            v1Var.f2777p = 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00d8  */
    @Override // s1.w0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(long r9) {
        /*
            r8 = this;
            d2.v1 r0 = r8.f2747d
            boolean r1 = r0.k()
            if (r1 == 0) goto Ldd
            n4.v r1 = r0.n()
            i4.g r1 = r1.f6871a
            java.lang.String r1 = r1.Q
            int r1 = r1.length()
            if (r1 != 0) goto L18
            goto Ldd
        L18:
            long r1 = r0.f2777p
            long r9 = e3.b.f(r1, r9)
            r0.f2777p = r9
            s1.q0 r9 = r0.f2766d
            r10 = 0
            if (r9 == 0) goto Lda
            s1.h1 r9 = r9.d()
            if (r9 == 0) goto Lda
            long r1 = r0.f2775n
            long r3 = r0.f2777p
            long r1 = e3.b.f(r1, r3)
            e3.b r3 = new e3.b
            r3.<init>(r1)
            k2.j1 r1 = r0.f2779r
            r1.setValue(r3)
            i4.o0 r1 = r0.f2776o
            if (r1 != 0) goto L8e
            e3.b r1 = r0.i()
            s8.j.c(r1)
            long r1 = r1.f3041a
            boolean r1 = r9.c(r1)
            if (r1 != 0) goto L8e
            n4.p r1 = r0.f2764b
            long r2 = r0.f2775n
            r4 = 1
            int r2 = r9.b(r2, r4)
            int r1 = r1.v(r2)
            n4.p r2 = r0.f2764b
            e3.b r3 = r0.i()
            s8.j.c(r3)
            long r5 = r3.f3041a
            int r9 = r9.b(r5, r4)
            int r9 = r2.v(r9)
            if (r1 != r9) goto L76
            d2.y r9 = d2.z.f2804d
        L74:
            r6 = r9
            goto L79
        L76:
            d2.y r9 = d2.z.e
            goto L74
        L79:
            n4.v r1 = r0.n()
            e3.b r9 = r0.i()
            s8.j.c(r9)
            long r2 = r9.f3041a
            r5 = 0
            r7 = 1
            r4 = 0
            long r1 = d2.v1.c(r0, r1, r2, r4, r5, r6, r7)
            goto Lc9
        L8e:
            i4.o0 r1 = r0.f2776o
            if (r1 == 0) goto L99
            long r1 = r1.f4778a
            r3 = 32
            long r1 = r1 >> r3
            int r1 = (int) r1
            goto L9f
        L99:
            long r1 = r0.f2775n
            int r1 = r9.b(r1, r10)
        L9f:
            e3.b r2 = r0.i()
            s8.j.c(r2)
            long r2 = r2.f3041a
            int r9 = r9.b(r2, r10)
            i4.o0 r2 = r0.f2776o
            if (r2 != 0) goto Lb3
            if (r1 != r9) goto Lb3
            goto Ldd
        Lb3:
            n4.v r1 = r0.n()
            e3.b r9 = r0.i()
            s8.j.c(r9)
            long r2 = r9.f3041a
            d2.y r6 = r8.f2746c
            r7 = 1
            r4 = 0
            r5 = 0
            long r1 = d2.v1.c(r0, r1, r2, r4, r5, r6, r7)
        Lc9:
            i4.o0 r9 = new i4.o0
            r9.<init>(r1)
            r8.f2745b = r9
            i4.o0 r9 = r0.f2776o
            boolean r9 = i4.o0.a(r1, r9)
            if (r9 != 0) goto Lda
            r8.f2744a = r10
        Lda:
            r0.t(r10)
        Ldd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d2.t1.e(long):void");
    }

    public final void f() {
        long j7;
        s1.f0 f0Var;
        boolean z3;
        boolean z10;
        v1 v1Var = this.f2747d;
        v1Var.f2778q.setValue(null);
        v1Var.f2779r.setValue(null);
        this.f2746c = z.f2804d;
        boolean z11 = true;
        v1Var.t(true);
        i4.o0 o0Var = this.f2745b;
        if (o0Var != null) {
            j7 = o0Var.f4778a;
        } else {
            j7 = v1Var.n().f6872b;
        }
        boolean c10 = i4.o0.c(j7);
        if (c10) {
            f0Var = s1.f0.R;
        } else {
            f0Var = s1.f0.Q;
        }
        v1Var.q(f0Var);
        s1.q0 q0Var = v1Var.f2766d;
        if (q0Var != null) {
            if (!c10 && f1.w(v1Var, true)) {
                z10 = true;
            } else {
                z10 = false;
            }
            q0Var.f8405m.setValue(Boolean.valueOf(z10));
        }
        s1.q0 q0Var2 = v1Var.f2766d;
        if (q0Var2 != null) {
            if (!c10 && f1.w(v1Var, false)) {
                z3 = true;
            } else {
                z3 = false;
            }
            q0Var2.f8406n.setValue(Boolean.valueOf(z3));
        }
        s1.q0 q0Var3 = v1Var.f2766d;
        if (q0Var3 != null) {
            if (!c10 || !f1.w(v1Var, true)) {
                z11 = false;
            }
            q0Var3.f8407o.setValue(Boolean.valueOf(z11));
        }
        if (this.f2744a) {
            v1.b(v1Var, v1Var.f2776o);
        }
        v1Var.f2776o = null;
    }

    @Override // s1.w0
    public final void onCancel() {
        f();
    }

    @Override // s1.w0
    public final void b() {
    }

    @Override // s1.w0
    public final void c() {
    }
}
