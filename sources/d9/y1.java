package d9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y1 extends i9.q {
    public final ThreadLocal T;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public y1(h8.c r3, h8.h r4) {
        /*
            r2 = this;
            d9.z1 r0 = d9.z1.P
            h8.f r1 = r4.C(r0)
            if (r1 != 0) goto Ld
            h8.h r0 = r4.G(r0)
            goto Le
        Ld:
            r0 = r4
        Le:
            r2.<init>(r3, r0)
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            r2.T = r0
            h8.h r3 = r3.h()
            h8.d r0 = h8.d.P
            h8.f r3 = r3.C(r0)
            boolean r3 = r3 instanceof d9.t
            if (r3 != 0) goto L31
            r3 = 0
            java.lang.Object r3 = i9.b.n(r4, r3)
            i9.b.g(r4, r3)
            r2.p0(r4, r3)
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d9.y1.<init>(h8.c, h8.h):void");
    }

    @Override // i9.q
    public final void m0() {
        o0();
    }

    public final boolean n0() {
        boolean z3;
        if (this.threadLocalIsSet && this.T.get() == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.T.remove();
        return !z3;
    }

    public final void o0() {
        if (this.threadLocalIsSet) {
            c8.j jVar = (c8.j) this.T.get();
            if (jVar != null) {
                i9.b.g((h8.h) jVar.P, jVar.Q);
            }
            this.T.remove();
        }
    }

    public final void p0(h8.h hVar, Object obj) {
        this.threadLocalIsSet = true;
        this.T.set(new c8.j(hVar, obj));
    }

    @Override // i9.q, d9.i1
    public final void x(Object obj) {
        o0();
        Object t3 = z.t(obj);
        h8.c cVar = this.S;
        h8.h h6 = cVar.h();
        y1 y1Var = null;
        Object n9 = i9.b.n(h6, null);
        if (n9 != i9.b.f4865d) {
            y1Var = z.y(cVar, h6, n9);
        }
        try {
            cVar.q(t3);
            if (y1Var != null && !y1Var.n0()) {
                return;
            }
            i9.b.g(h6, n9);
        } catch (Throwable th) {
            if (y1Var == null || y1Var.n0()) {
                i9.b.g(h6, n9);
            }
            throw th;
        }
    }
}
