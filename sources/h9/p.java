package h9;

import g9.b0;
import g9.t;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p extends t implements b0 {
    @Override // g9.b0
    public final Object getValue() {
        Integer valueOf;
        synchronized (this) {
            Object[] objArr = this.W;
            s8.j.c(objArr);
            valueOf = Integer.valueOf(((Number) objArr[((int) ((this.X + ((int) ((n() + this.Z) - this.X))) - 1)) & (objArr.length - 1)]).intValue());
        }
        return valueOf;
    }

    public final void v(int i10) {
        synchronized (this) {
            Object[] objArr = this.W;
            s8.j.c(objArr);
            p(Integer.valueOf(((Number) objArr[((int) ((this.X + ((int) ((n() + this.Z) - this.X))) - 1)) & (objArr.length - 1)]).intValue() + i10));
        }
    }
}
