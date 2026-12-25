package n1;

import k2.j1;
import k2.u2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j0 implements u2 {
    public final int P;
    public final int Q;
    public final j1 R;
    public int S;

    public j0(int i10, int i11, int i12) {
        this.P = i11;
        this.Q = i12;
        int i13 = (i10 / i11) * i11;
        this.R = new j1(f2.e.T(Math.max(i13 - i12, 0), i13 + i11 + i12), k2.f.V);
        this.S = i10;
    }

    public final void a(int i10) {
        if (i10 != this.S) {
            this.S = i10;
            int i11 = this.P;
            int i12 = (i10 / i11) * i11;
            int i13 = this.Q;
            this.R.setValue(f2.e.T(Math.max(i12 - i13, 0), i12 + i11 + i13));
        }
    }

    @Override // k2.u2
    public final Object getValue() {
        return (x8.d) this.R.getValue();
    }
}
