package h2;

import com.oxprobabillity.hardtack.xa;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f7 extends y2.q implements x3.w {

    /* renamed from: d0, reason: collision with root package name */
    public h1.k f4129d0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f4130e0;

    /* renamed from: f0, reason: collision with root package name */
    public b1.y0 f4131f0;

    /* renamed from: g0, reason: collision with root package name */
    public boolean f4132g0;

    /* renamed from: h0, reason: collision with root package name */
    public b1.d f4133h0;

    /* renamed from: i0, reason: collision with root package name */
    public b1.d f4134i0;

    /* renamed from: j0, reason: collision with root package name */
    public float f4135j0;

    /* renamed from: k0, reason: collision with root package name */
    public float f4136k0;

    @Override // y2.q
    public final boolean D0() {
        return false;
    }

    @Override // y2.q
    public final void G0() {
        d9.z.r(C0(), null, null, new xa(this, null, 18), 3);
    }

    @Override // x3.w
    public final v3.o0 d(v3.p0 p0Var, v3.m0 m0Var, long j7) {
        boolean z3;
        float f10;
        float f11;
        boolean z10;
        Float f12;
        Float f13;
        boolean z11 = false;
        if (m0Var.f(u4.a.h(j7)) != 0 && m0Var.Z(u4.a.g(j7)) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (this.f4132g0) {
            f10 = j2.x.f5429n;
        } else if (!z3 && !this.f4130e0) {
            f10 = v6.f4408b;
        } else {
            f10 = v6.f4407a;
        }
        float z12 = p0Var.z(f10);
        b1.d dVar = this.f4134i0;
        if (dVar != null) {
            f11 = ((Number) dVar.d()).floatValue();
        } else {
            f11 = z12;
        }
        int i10 = (int) f11;
        if (i10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (i10 >= 0) {
            z11 = true;
        }
        if (!(z10 & z11)) {
            u4.i.a("width and height must be >= 0");
        }
        v3.c1 e = m0Var.e(u4.b.h(i10, i10, i10, i10));
        float z13 = p0Var.z((v6.f4410d - p0Var.z0(z12)) / 2.0f);
        float z14 = p0Var.z((v6.f4409c - v6.f4407a) - v6.e);
        boolean z15 = this.f4132g0;
        if (z15 && this.f4130e0) {
            z13 = z14 - p0Var.z(j2.x.f5436u);
        } else if (z15 && !this.f4130e0) {
            z13 = p0Var.z(j2.x.f5436u);
        } else if (this.f4130e0) {
            z13 = z14;
        }
        b1.d dVar2 = this.f4134i0;
        h8.c cVar = null;
        if (dVar2 != null) {
            f12 = (Float) dVar2.e.getValue();
        } else {
            f12 = null;
        }
        if (f12 == null || f12.floatValue() != z12) {
            d9.z.r(C0(), null, null, new e7(this, z12, cVar, 0), 3);
        }
        b1.d dVar3 = this.f4133h0;
        if (dVar3 != null) {
            f13 = (Float) dVar3.e.getValue();
        } else {
            f13 = null;
        }
        if (f13 == null || f13.floatValue() != z13) {
            d9.z.r(C0(), null, null, new e7(this, z13, cVar, 1), 3);
        }
        if (Float.isNaN(this.f4136k0) && Float.isNaN(this.f4135j0)) {
            this.f4136k0 = z12;
            this.f4135j0 = z13;
        }
        return p0Var.x0(i10, i10, d8.w.P, new f1.c3(e, this, z13));
    }
}
