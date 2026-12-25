package z;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u0 implements w0 {
    public final /* synthetic */ int P = 0;
    public final ByteBuffer Q;
    public final int R;

    public u0(int i10, ByteBuffer byteBuffer) {
        this.R = i10;
        this.Q = byteBuffer;
    }

    @Override // z.w0
    public final int p() {
        switch (this.P) {
            case 0:
                return this.R;
            default:
                return this.R;
        }
    }

    @Override // z.w0
    public final int q() {
        switch (this.P) {
            case 0:
                return 1;
            default:
                return 2;
        }
    }

    @Override // z.w0
    public final ByteBuffer t() {
        switch (this.P) {
            case 0:
                return this.Q;
            default:
                return this.Q;
        }
    }

    public u0(ByteBuffer byteBuffer, int i10) {
        this.Q = byteBuffer;
        this.R = i10;
    }
}
