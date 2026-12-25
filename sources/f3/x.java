package f3;

import x3.c1;
import x3.w0;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class x extends w0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f3592a;

    /* renamed from: b, reason: collision with root package name */
    public final float f3593b;

    /* renamed from: c, reason: collision with root package name */
    public final float f3594c;

    /* renamed from: d, reason: collision with root package name */
    public final float f3595d;
    public final float e;

    /* renamed from: f, reason: collision with root package name */
    public final long f3596f;

    /* renamed from: g, reason: collision with root package name */
    public final o0 f3597g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f3598h;

    /* renamed from: i, reason: collision with root package name */
    public final long f3599i;

    /* renamed from: j, reason: collision with root package name */
    public final long f3600j;

    public x(float f10, float f11, float f12, float f13, float f14, long j7, o0 o0Var, boolean z3, long j9, long j10) {
        this.f3592a = f10;
        this.f3593b = f11;
        this.f3594c = f12;
        this.f3595d = f13;
        this.e = f14;
        this.f3596f = j7;
        this.f3597g = o0Var;
        this.f3598h = z3;
        this.f3599i = j9;
        this.f3600j = j10;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof x) {
                x xVar = (x) obj;
                if (Float.compare(this.f3592a, xVar.f3592a) != 0 || Float.compare(this.f3593b, xVar.f3593b) != 0 || Float.compare(this.f3594c, xVar.f3594c) != 0 || Float.compare(0.0f, 0.0f) != 0 || Float.compare(0.0f, 0.0f) != 0 || Float.compare(this.f3595d, xVar.f3595d) != 0 || Float.compare(0.0f, 0.0f) != 0 || Float.compare(0.0f, 0.0f) != 0 || Float.compare(this.e, xVar.e) != 0 || Float.compare(8.0f, 8.0f) != 0 || !r0.a(this.f3596f, xVar.f3596f) || !s8.j.b(this.f3597g, xVar.f3597g) || this.f3598h != xVar.f3598h || !s.c(this.f3599i, xVar.f3599i) || !s.c(this.f3600j, xVar.f3600j)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [f3.p0, java.lang.Object, y2.q] */
    @Override // x3.w0
    public final y2.q g() {
        ?? qVar = new y2.q();
        qVar.f3564d0 = this.f3592a;
        qVar.f3565e0 = this.f3593b;
        qVar.f3566f0 = this.f3594c;
        qVar.f3567g0 = this.f3595d;
        qVar.f3568h0 = this.e;
        qVar.f3569i0 = 8.0f;
        qVar.f3570j0 = this.f3596f;
        qVar.f3571k0 = this.f3597g;
        qVar.f3572l0 = this.f3598h;
        qVar.f3573m0 = this.f3599i;
        qVar.f3574n0 = this.f3600j;
        qVar.f3575o0 = 3;
        qVar.f3576p0 = new a1.h(8, qVar);
        return qVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        c1 c1Var;
        p0 p0Var = (p0) qVar;
        p0Var.f3564d0 = this.f3592a;
        p0Var.f3565e0 = this.f3593b;
        p0Var.f3566f0 = this.f3594c;
        p0Var.f3567g0 = this.f3595d;
        p0Var.f3568h0 = this.e;
        p0Var.f3569i0 = 8.0f;
        p0Var.f3570j0 = this.f3596f;
        p0Var.f3571k0 = this.f3597g;
        p0Var.f3572l0 = this.f3598h;
        p0Var.f3573m0 = this.f3599i;
        p0Var.f3574n0 = this.f3600j;
        p0Var.f3575o0 = 3;
        a1.h hVar = p0Var.f3576p0;
        if (p0Var.P.f9666c0 && (c1Var = x3.l.t(p0Var, 2).f9265e0) != null) {
            c1Var.v1(hVar, true);
        }
    }

    public final int hashCode() {
        int b10 = a1.a.b(8.0f, a1.a.b(this.e, a1.a.b(0.0f, a1.a.b(0.0f, a1.a.b(this.f3595d, a1.a.b(0.0f, a1.a.b(0.0f, a1.a.b(this.f3594c, a1.a.b(this.f3593b, Float.hashCode(this.f3592a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
        int i10 = r0.f3580c;
        int f10 = a1.a.f((this.f3597g.hashCode() + a1.a.g(this.f3596f, b10, 31)) * 31, 961, this.f3598h);
        int i11 = s.f3587h;
        return a1.a.c(3, a1.a.c(0, a1.a.g(this.f3600j, a1.a.g(this.f3599i, f10, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GraphicsLayerElement(scaleX=");
        sb2.append(this.f3592a);
        sb2.append(", scaleY=");
        sb2.append(this.f3593b);
        sb2.append(", alpha=");
        sb2.append(this.f3594c);
        sb2.append(", translationX=0.0, translationY=0.0, shadowElevation=");
        sb2.append(this.f3595d);
        sb2.append(", rotationX=0.0, rotationY=0.0, rotationZ=");
        sb2.append(this.e);
        sb2.append(", cameraDistance=8.0, transformOrigin=");
        sb2.append((Object) r0.d(this.f3596f));
        sb2.append(", shape=");
        sb2.append(this.f3597g);
        sb2.append(", clip=");
        sb2.append(this.f3598h);
        sb2.append(", renderEffect=null, ambientShadowColor=");
        a1.a.r(this.f3599i, sb2, ", spotShadowColor=");
        sb2.append((Object) s.i(this.f3600j));
        sb2.append(", compositingStrategy=CompositingStrategy(value=0), blendMode=");
        sb2.append((Object) y.B(3));
        sb2.append(", colorFilter=null)");
        return sb2.toString();
    }
}
