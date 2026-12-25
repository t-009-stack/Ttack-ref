package i4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m extends n {

    /* renamed from: a, reason: collision with root package name */
    public final String f4766a;

    /* renamed from: b, reason: collision with root package name */
    public final m0 f4767b;

    public m(String str, m0 m0Var) {
        this.f4766a = str;
        this.f4767b = m0Var;
    }

    @Override // i4.n
    public final m0 a() {
        return this.f4767b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (s8.j.b(this.f4766a, mVar.f4766a) && s8.j.b(this.f4767b, mVar.f4767b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int hashCode = this.f4766a.hashCode() * 31;
        m0 m0Var = this.f4767b;
        if (m0Var != null) {
            i10 = m0Var.hashCode();
        } else {
            i10 = 0;
        }
        return (hashCode + i10) * 31;
    }

    public final String toString() {
        return e2.a.k(new StringBuilder("LinkAnnotation.Url(url="), this.f4766a, ')');
    }
}
