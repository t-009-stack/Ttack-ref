package m4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e0 implements n {

    /* renamed from: a, reason: collision with root package name */
    public final int f6574a;

    /* renamed from: b, reason: collision with root package name */
    public final z f6575b;

    /* renamed from: c, reason: collision with root package name */
    public final y f6576c;

    public e0(int i10, z zVar, y yVar) {
        this.f6574a = i10;
        this.f6575b = zVar;
        this.f6576c = yVar;
    }

    @Override // m4.n
    public final int a() {
        return 0;
    }

    @Override // m4.n
    public final int b() {
        return 0;
    }

    @Override // m4.n
    public final z c() {
        return this.f6575b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e0) {
            e0 e0Var = (e0) obj;
            if (this.f6574a == e0Var.f6574a && s8.j.b(this.f6575b, e0Var.f6575b) && this.f6576c.equals(e0Var.f6576c)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.f6576c.f6598a.hashCode() + a1.a.c(0, a1.a.c(0, ((this.f6574a * 31) + this.f6575b.P) * 31, 31), 31);
    }

    public final String toString() {
        return "ResourceFont(resId=" + this.f6574a + ", weight=" + this.f6575b + ", style=" + ((Object) v.a(0)) + ", loadingStrategy=Blocking)";
    }
}
