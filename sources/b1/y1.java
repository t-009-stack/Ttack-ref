package b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y1 implements x {

    /* renamed from: a, reason: collision with root package name */
    public final int f711a;

    /* renamed from: b, reason: collision with root package name */
    public final int f712b;

    /* renamed from: c, reason: collision with root package name */
    public final y f713c;

    public y1(int i10, int i11, y yVar) {
        this.f711a = i10;
        this.f712b = i11;
        this.f713c = yVar;
    }

    @Override // b1.m
    public final a2 a(z1 z1Var) {
        return new j2(this.f711a, this.f712b, this.f713c);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof y1) {
            y1 y1Var = (y1) obj;
            if (y1Var.f711a == this.f711a && y1Var.f712b == this.f712b && s8.j.b(y1Var.f713c, this.f713c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f713c.hashCode() + (this.f711a * 31)) * 31) + this.f712b;
    }

    @Override // b1.x, b1.m
    public final c2 a(z1 z1Var) {
        return new j2(this.f711a, this.f712b, this.f713c);
    }
}
