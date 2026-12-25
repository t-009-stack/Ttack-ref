package s8;

import java.io.Serializable;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class k implements g, Serializable {
    public final int P;

    public k(int i10) {
        this.P = i10;
    }

    @Override // s8.g
    public final int b() {
        return this.P;
    }

    public final String toString() {
        u.f8510a.getClass();
        String a10 = v.a(this);
        j.e("renderLambdaToString(...)", a10);
        return a10;
    }
}
