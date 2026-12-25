package f3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g0 extends y {

    /* renamed from: c, reason: collision with root package name */
    public final e3.d f3533c;

    /* renamed from: d, reason: collision with root package name */
    public final i f3534d;

    public g0(e3.d dVar) {
        i iVar;
        this.f3533c = dVar;
        if (!h0.j.A(dVar)) {
            iVar = l.a();
            i.c(iVar, dVar);
        } else {
            iVar = null;
        }
        this.f3534d = iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        if (s8.j.b(this.f3533c, ((g0) obj).f3533c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f3533c.hashCode();
    }

    @Override // f3.y
    public final e3.c m() {
        e3.d dVar = this.f3533c;
        return new e3.c(dVar.f3046a, dVar.f3047b, dVar.f3048c, dVar.f3049d);
    }
}
