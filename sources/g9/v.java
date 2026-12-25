package g9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v extends h9.d {

    /* renamed from: a, reason: collision with root package name */
    public long f3935a;

    /* renamed from: b, reason: collision with root package name */
    public d9.k f3936b;

    @Override // h9.d
    public final boolean a(h9.b bVar) {
        t tVar = (t) bVar;
        if (this.f3935a >= 0) {
            return false;
        }
        long j7 = tVar.X;
        if (j7 < tVar.Y) {
            tVar.Y = j7;
        }
        this.f3935a = j7;
        return true;
    }

    @Override // h9.d
    public final h8.c[] b(h9.b bVar) {
        long j7 = this.f3935a;
        this.f3935a = -1L;
        this.f3936b = null;
        return ((t) bVar).u(j7);
    }
}
