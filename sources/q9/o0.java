package q9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o0 implements m9.a {

    /* renamed from: a, reason: collision with root package name */
    public final m9.a f7768a;

    /* renamed from: b, reason: collision with root package name */
    public final y0 f7769b;

    public o0(m9.a aVar) {
        s8.j.f("serializer", aVar);
        this.f7768a = aVar;
        this.f7769b = new y0(aVar.d());
    }

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        if (obj != null) {
            oVar.s(this.f7768a, obj);
        } else {
            oVar.p();
        }
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        if (bVar.h()) {
            return bVar.A(this.f7768a);
        }
        return null;
    }

    @Override // m9.a
    public final o9.e d() {
        return this.f7769b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && o0.class == obj.getClass() && s8.j.b(this.f7768a, ((o0) obj).f7768a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f7768a.hashCode();
    }
}
