package f3;

import v3.c1;
import x3.v1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p0 extends y2.q implements x3.w, v1 {

    /* renamed from: d0, reason: collision with root package name */
    public float f3564d0;

    /* renamed from: e0, reason: collision with root package name */
    public float f3565e0;

    /* renamed from: f0, reason: collision with root package name */
    public float f3566f0;

    /* renamed from: g0, reason: collision with root package name */
    public float f3567g0;

    /* renamed from: h0, reason: collision with root package name */
    public float f3568h0;

    /* renamed from: i0, reason: collision with root package name */
    public float f3569i0;

    /* renamed from: j0, reason: collision with root package name */
    public long f3570j0;

    /* renamed from: k0, reason: collision with root package name */
    public o0 f3571k0;

    /* renamed from: l0, reason: collision with root package name */
    public boolean f3572l0;

    /* renamed from: m0, reason: collision with root package name */
    public long f3573m0;

    /* renamed from: n0, reason: collision with root package name */
    public long f3574n0;

    /* renamed from: o0, reason: collision with root package name */
    public int f3575o0;

    /* renamed from: p0, reason: collision with root package name */
    public a1.h f3576p0;

    @Override // x3.v1
    public final void D(f4.a0 a0Var) {
        if (!this.f3572l0) {
            return;
        }
        f4.x.h(a0Var, this.f3571k0);
    }

    @Override // y2.q
    public final boolean D0() {
        return false;
    }

    @Override // x3.w
    public final v3.o0 d(v3.p0 p0Var, v3.m0 m0Var, long j7) {
        c1 e = m0Var.e(j7);
        return p0Var.x0(e.P, e.Q, d8.w.P, new a1.f(2, e, this));
    }

    @Override // x3.v1
    public final boolean e() {
        return false;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SimpleGraphicsLayerModifier(scaleX=");
        sb2.append(this.f3564d0);
        sb2.append(", scaleY=");
        sb2.append(this.f3565e0);
        sb2.append(", alpha = ");
        sb2.append(this.f3566f0);
        sb2.append(", translationX=0.0, translationY=0.0, shadowElevation=");
        sb2.append(this.f3567g0);
        sb2.append(", rotationX=0.0, rotationY=0.0, rotationZ=");
        sb2.append(this.f3568h0);
        sb2.append(", cameraDistance=");
        sb2.append(this.f3569i0);
        sb2.append(", transformOrigin=");
        sb2.append((Object) r0.d(this.f3570j0));
        sb2.append(", shape=");
        sb2.append(this.f3571k0);
        sb2.append(", clip=");
        sb2.append(this.f3572l0);
        sb2.append(", renderEffect=null, ambientShadowColor=");
        a1.a.r(this.f3573m0, sb2, ", spotShadowColor=");
        a1.a.r(this.f3574n0, sb2, ", compositingStrategy=CompositingStrategy(value=0), blendMode=");
        sb2.append((Object) y.B(this.f3575o0));
        sb2.append(", colorFilter=null)");
        return sb2.toString();
    }
}
