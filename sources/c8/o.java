package c8;

import java.io.Serializable;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o implements g, Serializable {
    public r8.a P;
    public volatile Object Q;
    public final Object R;

    public o(r8.a aVar, Object obj) {
        s8.j.f("initializer", aVar);
        this.P = aVar;
        this.Q = x.f1344a;
        this.R = obj == null ? this : obj;
    }

    @Override // c8.g
    public final boolean a() {
        if (this.Q != x.f1344a) {
            return true;
        }
        return false;
    }

    @Override // c8.g
    public final Object getValue() {
        Object obj;
        Object obj2 = this.Q;
        x xVar = x.f1344a;
        if (obj2 != xVar) {
            return obj2;
        }
        synchronized (this.R) {
            obj = this.Q;
            if (obj == xVar) {
                r8.a aVar = this.P;
                s8.j.c(aVar);
                obj = aVar.a();
                this.Q = obj;
                this.P = null;
            }
        }
        return obj;
    }

    public final String toString() {
        if (a()) {
            return String.valueOf(getValue());
        }
        return "Lazy value not initialized yet.";
    }
}
