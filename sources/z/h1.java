package z;

import android.util.Size;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h1 extends z {
    public final Object S;
    public final s0 T;
    public final int U;
    public final int V;

    public h1(x0 x0Var, Size size, s0 s0Var) {
        super(x0Var);
        this.S = new Object();
        if (size == null) {
            this.U = this.Q.b();
            this.V = this.Q.a();
        } else {
            this.U = size.getWidth();
            this.V = size.getHeight();
        }
        this.T = s0Var;
    }

    @Override // z.z, z.x0
    public final int a() {
        return this.V;
    }

    @Override // z.z, z.x0
    public final int b() {
        return this.U;
    }

    @Override // z.z, z.x0
    public final s0 k() {
        return this.T;
    }
}
