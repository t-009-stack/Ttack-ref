package q9;

import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d1 extends t0 {

    /* renamed from: a, reason: collision with root package name */
    public byte[] f7717a;

    /* renamed from: b, reason: collision with root package name */
    public int f7718b;

    @Override // q9.t0
    public final Object a() {
        byte[] copyOf = Arrays.copyOf(this.f7717a, this.f7718b);
        s8.j.e("copyOf(...)", copyOf);
        return new c8.s(copyOf);
    }

    @Override // q9.t0
    public final void b(int i10) {
        byte[] bArr = this.f7717a;
        if (bArr.length < i10) {
            int length = bArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            byte[] copyOf = Arrays.copyOf(bArr, i10);
            s8.j.e("copyOf(...)", copyOf);
            this.f7717a = copyOf;
        }
    }

    @Override // q9.t0
    public final int d() {
        return this.f7718b;
    }
}
