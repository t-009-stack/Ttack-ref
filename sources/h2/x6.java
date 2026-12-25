package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class x6 implements f3.t, s8.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p4 f4454a;

    public x6(p4 p4Var) {
        this.f4454a = p4Var;
    }

    @Override // f3.t
    public final long a() {
        return ((f3.s) this.f4454a.get()).f3588a;
    }

    @Override // s8.f
    public final c8.e b() {
        return this.f4454a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof f3.t) && (obj instanceof s8.f)) {
            return this.f4454a.equals(((s8.f) obj).b());
        }
        return false;
    }

    public final int hashCode() {
        return this.f4454a.hashCode();
    }
}
