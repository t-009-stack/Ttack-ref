package c8;

import java.io.Serializable;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b0 implements g, Serializable {
    public r8.a P;
    public Object Q;

    @Override // c8.g
    public final boolean a() {
        if (this.Q != x.f1344a) {
            return true;
        }
        return false;
    }

    @Override // c8.g
    public final Object getValue() {
        if (this.Q == x.f1344a) {
            r8.a aVar = this.P;
            s8.j.c(aVar);
            this.Q = aVar.a();
            this.P = null;
        }
        return this.Q;
    }

    public final String toString() {
        if (a()) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
