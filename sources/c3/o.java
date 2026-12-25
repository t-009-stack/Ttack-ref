package c3;

import f3.o0;
import f3.s;
import x3.c1;
import x3.w0;
import y2.q;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o extends w0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f1329a;

    /* renamed from: b, reason: collision with root package name */
    public final o0 f1330b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f1331c;

    /* renamed from: d, reason: collision with root package name */
    public final long f1332d;
    public final long e;

    public o(float f10, o0 o0Var, boolean z3, long j7, long j9) {
        this.f1329a = f10;
        this.f1330b = o0Var;
        this.f1331c = z3;
        this.f1332d = j7;
        this.e = j9;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof o) {
                o oVar = (o) obj;
                if (!u4.f.b(this.f1329a, oVar.f1329a) || !s8.j.b(this.f1330b, oVar.f1330b) || this.f1331c != oVar.f1331c || !s.c(this.f1332d, oVar.f1332d) || !s.c(this.e, oVar.e)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // x3.w0
    public final q g() {
        return new f3.o(new a1.h(6, this));
    }

    @Override // x3.w0
    public final void h(q qVar) {
        c1 c1Var;
        f3.o oVar = (f3.o) qVar;
        a1.h hVar = new a1.h(6, this);
        oVar.f3563d0 = hVar;
        if (oVar.P.f9666c0 && (c1Var = x3.l.t(oVar, 2).f9265e0) != null) {
            c1Var.v1(hVar, true);
        }
    }

    public final int hashCode() {
        int f10 = a1.a.f((this.f1330b.hashCode() + (Float.hashCode(this.f1329a) * 31)) * 31, 31, this.f1331c);
        int i10 = s.f3587h;
        return Long.hashCode(this.e) + a1.a.g(this.f1332d, f10, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ShadowGraphicsLayerElement(elevation=");
        sb2.append((Object) u4.f.c(this.f1329a));
        sb2.append(", shape=");
        sb2.append(this.f1330b);
        sb2.append(", clip=");
        sb2.append(this.f1331c);
        sb2.append(", ambientColor=");
        a1.a.r(this.f1332d, sb2, ", spotColor=");
        sb2.append((Object) s.i(this.e));
        sb2.append(')');
        return sb2.toString();
    }
}
