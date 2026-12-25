package i4;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k0 {

    /* renamed from: a, reason: collision with root package name */
    public final g f4750a;

    /* renamed from: b, reason: collision with root package name */
    public final p0 f4751b;

    /* renamed from: c, reason: collision with root package name */
    public final List f4752c;

    /* renamed from: d, reason: collision with root package name */
    public final int f4753d;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final int f4754f;

    /* renamed from: g, reason: collision with root package name */
    public final u4.c f4755g;

    /* renamed from: h, reason: collision with root package name */
    public final u4.m f4756h;

    /* renamed from: i, reason: collision with root package name */
    public final m4.o f4757i;

    /* renamed from: j, reason: collision with root package name */
    public final long f4758j;

    public k0(g gVar, p0 p0Var, List list, int i10, boolean z3, int i11, u4.c cVar, u4.m mVar, m4.o oVar, long j7) {
        this.f4750a = gVar;
        this.f4751b = p0Var;
        this.f4752c = list;
        this.f4753d = i10;
        this.e = z3;
        this.f4754f = i11;
        this.f4755g = cVar;
        this.f4756h = mVar;
        this.f4757i = oVar;
        this.f4758j = j7;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof k0) {
                k0 k0Var = (k0) obj;
                if (s8.j.b(this.f4750a, k0Var.f4750a) && s8.j.b(this.f4751b, k0Var.f4751b) && s8.j.b(this.f4752c, k0Var.f4752c) && this.f4753d == k0Var.f4753d && this.e == k0Var.e && this.f4754f == k0Var.f4754f && s8.j.b(this.f4755g, k0Var.f4755g) && this.f4756h == k0Var.f4756h && s8.j.b(this.f4757i, k0Var.f4757i) && u4.a.b(this.f4758j, k0Var.f4758j)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Long.hashCode(this.f4758j) + ((this.f4757i.hashCode() + ((this.f4756h.hashCode() + ((this.f4755g.hashCode() + a1.a.c(this.f4754f, a1.a.f((((this.f4752c.hashCode() + a1.a.d(this.f4750a.hashCode() * 31, 31, this.f4751b)) * 31) + this.f4753d) * 31, 31, this.e), 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TextLayoutInput(text=" + ((Object) this.f4750a) + ", style=" + this.f4751b + ", placeholders=" + this.f4752c + ", maxLines=" + this.f4753d + ", softWrap=" + this.e + ", overflow=" + ((Object) f2.c.S(this.f4754f)) + ", density=" + this.f4755g + ", layoutDirection=" + this.f4756h + ", fontFamilyResolver=" + this.f4757i + ", constraints=" + ((Object) u4.a.k(this.f4758j)) + ')';
    }
}
