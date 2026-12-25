package q9;

import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l extends t0 {

    /* renamed from: a, reason: collision with root package name */
    public char[] f7752a;

    /* renamed from: b, reason: collision with root package name */
    public int f7753b;

    @Override // q9.t0
    public final Object a() {
        char[] copyOf = Arrays.copyOf(this.f7752a, this.f7753b);
        s8.j.e("copyOf(...)", copyOf);
        return copyOf;
    }

    @Override // q9.t0
    public final void b(int i10) {
        char[] cArr = this.f7752a;
        if (cArr.length < i10) {
            int length = cArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            char[] copyOf = Arrays.copyOf(cArr, i10);
            s8.j.e("copyOf(...)", copyOf);
            this.f7752a = copyOf;
        }
    }

    @Override // q9.t0
    public final int d() {
        return this.f7753b;
    }
}
