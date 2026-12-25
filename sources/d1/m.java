package d1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f2544a;

    /* renamed from: b, reason: collision with root package name */
    public final f3.p f2545b;

    /* renamed from: c, reason: collision with root package name */
    public final float f2546c;

    /* renamed from: d, reason: collision with root package name */
    public final f3.o0 f2547d;

    public m(long j7, f3.c0 c0Var, f3.o0 o0Var, int i10) {
        j7 = (i10 & 1) != 0 ? f3.s.f3586g : j7;
        c0Var = (i10 & 2) != 0 ? null : c0Var;
        this.f2544a = j7;
        this.f2545b = c0Var;
        this.f2546c = 1.0f;
        this.f2547d = o0Var;
    }

    public final boolean equals(Object obj) {
        m mVar;
        if (obj instanceof m) {
            mVar = (m) obj;
        } else {
            mVar = null;
        }
        if (mVar == null || !f3.s.c(this.f2544a, mVar.f2544a) || !s8.j.b(this.f2545b, mVar.f2545b) || this.f2546c != mVar.f2546c || !s8.j.b(this.f2547d, mVar.f2547d)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [d1.o, y2.q] */
    @Override // x3.w0
    public final y2.q g() {
        ?? qVar = new y2.q();
        qVar.f2558d0 = this.f2544a;
        qVar.f2559e0 = this.f2545b;
        qVar.f2560f0 = this.f2546c;
        qVar.f2561g0 = this.f2547d;
        qVar.f2562h0 = 9205357640488583168L;
        return qVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        o oVar = (o) qVar;
        oVar.f2558d0 = this.f2544a;
        oVar.f2559e0 = this.f2545b;
        oVar.f2560f0 = this.f2546c;
        f3.o0 o0Var = oVar.f2561g0;
        f3.o0 o0Var2 = this.f2547d;
        if (!s8.j.b(o0Var, o0Var2)) {
            oVar.f2561g0 = o0Var2;
            x3.l.m(oVar);
        }
        x3.l.k(oVar);
    }

    public final int hashCode() {
        int i10;
        int i11 = f3.s.f3587h;
        int hashCode = Long.hashCode(this.f2544a) * 31;
        f3.p pVar = this.f2545b;
        if (pVar != null) {
            i10 = pVar.hashCode();
        } else {
            i10 = 0;
        }
        return this.f2547d.hashCode() + a1.a.b(this.f2546c, (hashCode + i10) * 31, 31);
    }
}
