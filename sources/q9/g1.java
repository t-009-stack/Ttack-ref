package q9;

import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g1 extends t0 {

    /* renamed from: a, reason: collision with root package name */
    public int[] f7732a;

    /* renamed from: b, reason: collision with root package name */
    public int f7733b;

    @Override // q9.t0
    public final Object a() {
        int[] copyOf = Arrays.copyOf(this.f7732a, this.f7733b);
        s8.j.e("copyOf(...)", copyOf);
        return new c8.u(copyOf);
    }

    @Override // q9.t0
    public final void b(int i10) {
        int[] iArr = this.f7732a;
        if (iArr.length < i10) {
            int length = iArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            int[] copyOf = Arrays.copyOf(iArr, i10);
            s8.j.e("copyOf(...)", copyOf);
            this.f7732a = copyOf;
        }
    }

    @Override // q9.t0
    public final int d() {
        return this.f7733b;
    }
}
