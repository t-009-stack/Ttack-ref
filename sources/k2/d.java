package k2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d extends s2.b {

    /* renamed from: a, reason: collision with root package name */
    public d9.k f5545a;

    /* renamed from: b, reason: collision with root package name */
    public r8.c f5546b;

    @Override // s2.b
    public final void a() {
        this.f5546b = null;
        this.f5545a = null;
    }

    @Override // s2.b
    public final void b(Throwable th) {
        d9.k kVar = this.f5545a;
        if (kVar != null) {
            kVar.q(za.b.d(th));
        }
    }
}
