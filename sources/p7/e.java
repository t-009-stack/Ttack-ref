package p7;

import a8.u0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class e extends d {
    public abstract void i(StringBuilder sb2, int i10);

    public abstract int j(int i10);

    public final void k(StringBuilder sb2, int i10, int i11) {
        int l10 = u0.l(i10, i11, (e7.a) ((u0) this.f7592b).R);
        i(sb2, l10);
        int j7 = j(l10);
        int i12 = 100000;
        for (int i13 = 0; i13 < 5; i13++) {
            if (j7 / i12 == 0) {
                sb2.append('0');
            }
            i12 /= 10;
        }
        sb2.append(j7);
    }
}
