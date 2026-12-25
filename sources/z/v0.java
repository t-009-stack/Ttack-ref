package z;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v0 extends z {
    public final w0[] S;
    public final int T;
    public final int U;

    public v0(x0 x0Var, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10, int i11) {
        super(x0Var);
        this.S = new w0[]{new u0(i10, byteBuffer), new u0(byteBuffer2, i10), new u0(byteBuffer3, i10)};
        this.T = i10;
        this.U = i11;
    }

    @Override // z.z, z.x0
    public final int a() {
        return this.U;
    }

    @Override // z.z, z.x0
    public final int b() {
        return this.T;
    }

    @Override // z.z, z.x0
    public final w0[] f() {
        return this.S;
    }
}
