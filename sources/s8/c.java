package s8;

import java.io.Serializable;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class c implements y8.a, Serializable {
    public transient y8.a P;
    public final Object Q;
    public final Class R;
    public final String S;
    public final String T;
    public final boolean U;

    public c(Object obj, Class cls, String str, String str2, boolean z3) {
        this.Q = obj;
        this.R = cls;
        this.S = str;
        this.T = str2;
        this.U = z3;
    }

    public abstract y8.a d();

    public final d f() {
        boolean z3 = this.U;
        Class cls = this.R;
        if (z3) {
            u.f8510a.getClass();
            return new n(cls);
        }
        return u.a(cls);
    }
}
