package a7;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g extends h {

    /* renamed from: c, reason: collision with root package name */
    public final h f141c;

    public g(h hVar) {
        super(hVar.f142a, hVar.f143b);
        this.f141c = hVar;
    }

    @Override // a7.h
    public final byte[] a() {
        byte[] a10 = this.f141c.a();
        int i10 = this.f142a * this.f143b;
        byte[] bArr = new byte[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            bArr[i11] = (byte) (255 - (a10[i11] & 255));
        }
        return bArr;
    }

    @Override // a7.h
    public final byte[] b(int i10, byte[] bArr) {
        byte[] b10 = this.f141c.b(i10, bArr);
        for (int i11 = 0; i11 < this.f142a; i11++) {
            b10[i11] = (byte) (255 - (b10[i11] & 255));
        }
        return b10;
    }

    @Override // a7.h
    public final boolean c() {
        return this.f141c.c();
    }

    @Override // a7.h
    public final h d() {
        return new g(this.f141c.d());
    }
}
