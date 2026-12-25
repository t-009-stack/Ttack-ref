package j8;

import s8.j;
import s8.u;
import s8.v;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class i extends c implements s8.g {
    public final int S;

    public i(int i10, h8.c cVar) {
        super(cVar);
        this.S = i10;
    }

    @Override // s8.g
    public final int b() {
        return this.S;
    }

    @Override // j8.a
    public final String toString() {
        if (this.P == null) {
            u.f8510a.getClass();
            String a10 = v.a(this);
            j.e("renderLambdaToString(...)", a10);
            return a10;
        }
        return super.toString();
    }
}
