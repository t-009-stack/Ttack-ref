package v3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class x0 extends y2.q implements x3.v {

    /* renamed from: d0, reason: collision with root package name */
    public r8.c f9086d0;

    /* renamed from: e0, reason: collision with root package name */
    public long f9087e0;

    @Override // y2.q
    public final boolean D0() {
        return true;
    }

    @Override // x3.v
    public final void n(long j7) {
        if (!u4.l.a(this.f9087e0, j7)) {
            this.f9086d0.g(new u4.l(j7));
            this.f9087e0 = j7;
        }
    }
}
