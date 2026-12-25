package q9;

import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j1 extends t0 {

    /* renamed from: a, reason: collision with root package name */
    public long[] f7748a;

    /* renamed from: b, reason: collision with root package name */
    public int f7749b;

    @Override // q9.t0
    public final Object a() {
        long[] copyOf = Arrays.copyOf(this.f7748a, this.f7749b);
        s8.j.e("copyOf(...)", copyOf);
        return new c8.w(copyOf);
    }

    @Override // q9.t0
    public final void b(int i10) {
        long[] jArr = this.f7748a;
        if (jArr.length < i10) {
            int length = jArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            long[] copyOf = Arrays.copyOf(jArr, i10);
            s8.j.e("copyOf(...)", copyOf);
            this.f7748a = copyOf;
        }
    }

    @Override // q9.t0
    public final int d() {
        return this.f7749b;
    }
}
