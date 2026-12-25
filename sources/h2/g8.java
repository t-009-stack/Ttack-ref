package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g8 implements y4.y {
    public final int P;

    public g8(int i10) {
        this.P = i10;
    }

    @Override // y4.y
    public final long t(u4.k kVar, long j7, u4.m mVar, long j9) {
        int i10 = (int) (j9 >> 32);
        int d10 = ((kVar.d() - i10) / 2) + kVar.f8674a;
        if (d10 < 0) {
            d10 = kVar.f8674a;
        } else if (d10 + i10 > ((int) (j7 >> 32))) {
            d10 = kVar.f8676c - i10;
        }
        int i11 = kVar.f8675b - ((int) (j9 & 4294967295L));
        int i12 = this.P;
        int i13 = i11 - i12;
        if (i13 < 0) {
            i13 = kVar.f8677d + i12;
        }
        return (d10 << 32) | (i13 & 4294967295L);
    }
}
