package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l5 {

    /* renamed from: a, reason: collision with root package name */
    public final r1.d f4287a;

    /* renamed from: b, reason: collision with root package name */
    public final r1.d f4288b;

    /* renamed from: c, reason: collision with root package name */
    public final r1.d f4289c;

    /* renamed from: d, reason: collision with root package name */
    public final r1.d f4290d;
    public final r1.d e;

    /* renamed from: f, reason: collision with root package name */
    public final r1.d f4291f;

    /* renamed from: g, reason: collision with root package name */
    public final r1.d f4292g;

    /* renamed from: h, reason: collision with root package name */
    public final r1.d f4293h;

    public l5() {
        r1.d dVar = k5.f4235a;
        r1.d dVar2 = k5.f4236b;
        r1.d dVar3 = k5.f4237c;
        r1.d dVar4 = k5.f4238d;
        r1.d dVar5 = k5.f4239f;
        r1.d dVar6 = k5.e;
        r1.d dVar7 = k5.f4240g;
        r1.d dVar8 = k5.f4241h;
        this.f4287a = dVar;
        this.f4288b = dVar2;
        this.f4289c = dVar3;
        this.f4290d = dVar4;
        this.e = dVar5;
        this.f4291f = dVar6;
        this.f4292g = dVar7;
        this.f4293h = dVar8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l5)) {
            return false;
        }
        l5 l5Var = (l5) obj;
        if (s8.j.b(this.f4287a, l5Var.f4287a) && s8.j.b(this.f4288b, l5Var.f4288b) && s8.j.b(this.f4289c, l5Var.f4289c) && s8.j.b(this.f4290d, l5Var.f4290d) && s8.j.b(this.e, l5Var.e) && s8.j.b(this.f4291f, l5Var.f4291f) && s8.j.b(this.f4292g, l5Var.f4292g) && s8.j.b(this.f4293h, l5Var.f4293h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f4293h.hashCode() + ((this.f4292g.hashCode() + ((this.f4291f.hashCode() + ((this.e.hashCode() + ((this.f4290d.hashCode() + ((this.f4289c.hashCode() + ((this.f4288b.hashCode() + (this.f4287a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(extraSmall=" + this.f4287a + ", small=" + this.f4288b + ", medium=" + this.f4289c + ", large=" + this.f4290d + ", largeIncreased=" + this.f4291f + ", extraLarge=" + this.e + ", extralargeIncreased=" + this.f4292g + ", extraExtraLarge=" + this.f4293h + ')';
    }
}
