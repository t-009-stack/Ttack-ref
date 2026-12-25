package d2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class i0 implements p, s8.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r8.a f2696a;

    public i0(r8.a aVar) {
        this.f2696a = aVar;
    }

    @Override // d2.p
    public final /* synthetic */ long a() {
        return ((e3.b) this.f2696a.a()).f3041a;
    }

    @Override // s8.f
    public final c8.e b() {
        return this.f2696a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof p) && (obj instanceof s8.f)) {
            return s8.j.b(this.f2696a, ((s8.f) obj).b());
        }
        return false;
    }

    public final int hashCode() {
        return this.f2696a.hashCode();
    }
}
