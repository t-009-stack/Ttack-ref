package q9;

import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m1 extends t0 {

    /* renamed from: a, reason: collision with root package name */
    public short[] f7760a;

    /* renamed from: b, reason: collision with root package name */
    public int f7761b;

    @Override // q9.t0
    public final Object a() {
        short[] copyOf = Arrays.copyOf(this.f7760a, this.f7761b);
        s8.j.e("copyOf(...)", copyOf);
        return new c8.z(copyOf);
    }

    @Override // q9.t0
    public final void b(int i10) {
        short[] sArr = this.f7760a;
        if (sArr.length < i10) {
            int length = sArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            short[] copyOf = Arrays.copyOf(sArr, i10);
            s8.j.e("copyOf(...)", copyOf);
            this.f7760a = copyOf;
        }
    }

    @Override // q9.t0
    public final int d() {
        return this.f7761b;
    }
}
