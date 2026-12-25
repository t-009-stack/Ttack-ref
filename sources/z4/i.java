package z4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public Object f10610a;

    /* renamed from: b, reason: collision with root package name */
    public l f10611b;

    /* renamed from: c, reason: collision with root package name */
    public m f10612c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f10613d;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            r4.f10613d = r0
            z4.l r1 = r4.f10611b
            r2 = 0
            if (r1 == 0) goto L1d
            z4.k r1 = r1.Q
            r1.getClass()
            if (r5 != 0) goto L11
            java.lang.Object r5 = z4.h.V
        L11:
            f2.h r3 = z4.h.U
            boolean r5 = r3.H(r1, r2, r5)
            if (r5 == 0) goto L1d
            z4.h.c(r1)
            goto L1e
        L1d:
            r0 = 0
        L1e:
            if (r0 == 0) goto L26
            r4.f10610a = r2
            r4.f10611b = r2
            r4.f10612c = r2
        L26:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: z4.i.a(java.lang.Object):boolean");
    }

    public final boolean b(Throwable th) {
        boolean z3 = true;
        this.f10613d = true;
        l lVar = this.f10611b;
        if (lVar == null || !lVar.Q.i(th)) {
            z3 = false;
        }
        if (z3) {
            this.f10610a = null;
            this.f10611b = null;
            this.f10612c = null;
        }
        return z3;
    }

    public final void finalize() {
        m mVar;
        l lVar = this.f10611b;
        if (lVar != null) {
            k kVar = lVar.Q;
            if (!kVar.isDone()) {
                kVar.i(new b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f10610a, 1));
            }
        }
        if (!this.f10613d && (mVar = this.f10612c) != null) {
            mVar.j(null);
        }
    }
}
