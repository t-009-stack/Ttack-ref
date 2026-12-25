package b8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d extends d1 {

    /* renamed from: b, reason: collision with root package name */
    public final m f884b;

    /* renamed from: c, reason: collision with root package name */
    public final long f885c;

    /* renamed from: d, reason: collision with root package name */
    public final long f886d;

    public d(m mVar, long j7, long j9) {
        s8.j.f("file", mVar);
        this.f884b = mVar;
        this.f885c = j7;
        this.f886d = j9;
    }

    @Override // b8.d1
    public final long h() {
        return this.f886d;
    }

    @Override // b8.d1
    public final byte[] k(long j7, int i10) {
        return this.f884b.c(this.f885c + j7, i10);
    }
}
