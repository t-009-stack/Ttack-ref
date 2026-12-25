package androidx.lifecycle;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public o f491a;

    /* renamed from: b, reason: collision with root package name */
    public r f492b;

    public final void a(t tVar, n nVar) {
        o a10 = nVar.a();
        o oVar = this.f491a;
        s8.j.f("state1", oVar);
        if (a10.compareTo(oVar) < 0) {
            oVar = a10;
        }
        this.f491a = oVar;
        this.f492b.g(tVar, nVar);
        this.f491a = a10;
    }
}
