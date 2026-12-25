package b8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c extends d1 {

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f873b;

    public c(byte[] bArr) {
        this.f873b = bArr;
    }

    @Override // b8.d1
    public final long h() {
        return this.f873b.length;
    }

    @Override // b8.d1
    public final byte[] k(long j7, int i10) {
        int i11 = (int) j7;
        return d8.l.Z(this.f873b, i11, i10 + i11);
    }
}
