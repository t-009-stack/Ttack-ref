package bc;

import wb.f;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f1154a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1155b;

    /* renamed from: c, reason: collision with root package name */
    public int f1156c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f1157d = 0;
    public int e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f1158f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f1159g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f1160h = 0;

    public a(int i10, wb.a aVar) {
        this.f1155b = i10;
        this.f1154a = aVar.a(i10);
    }

    public final void a(int i10, int i11) {
        int i12;
        if (i10 >= 0 && i10 < this.e) {
            int min = Math.min(this.f1158f - this.f1157d, i11);
            this.f1159g = i11 - min;
            this.f1160h = i10;
            int i13 = (this.f1157d - i10) - 1;
            byte[] bArr = this.f1154a;
            if (i13 < 0) {
                int i14 = this.f1155b;
                int i15 = i13 + i14;
                int min2 = Math.min(i14 - i15, min);
                System.arraycopy(bArr, i15, bArr, this.f1157d, min2);
                this.f1157d += min2;
                min -= min2;
                if (min != 0) {
                    i13 = 0;
                } else {
                    return;
                }
            }
            do {
                int min3 = Math.min(min, this.f1157d - i13);
                System.arraycopy(bArr, i13, bArr, this.f1157d, min3);
                i12 = this.f1157d + min3;
                this.f1157d = i12;
                min -= min3;
            } while (min > 0);
            if (this.e < i12) {
                this.e = i12;
                return;
            }
            return;
        }
        throw new f();
    }
}
