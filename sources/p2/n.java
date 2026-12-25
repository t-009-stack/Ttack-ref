package p2;

import k3.e0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n extends l {
    public final e0 S;

    public n(e0 e0Var) {
        this.S = e0Var;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.R;
        this.R = i10 + 2;
        Object[] objArr = this.P;
        return new b(this.S, objArr[i10], objArr[i10 + 1]);
    }
}
