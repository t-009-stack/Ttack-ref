package z;

import androidx.camera.core.ImageProcessingUtil;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class t0 implements y {
    public final /* synthetic */ int P;
    public final /* synthetic */ x0 Q;

    public /* synthetic */ t0(x0 x0Var, x0 x0Var2, int i10) {
        this.P = i10;
        this.Q = x0Var2;
    }

    @Override // z.y
    public final void c(z zVar) {
        int i10 = this.P;
        x0 x0Var = this.Q;
        switch (i10) {
            case 0:
                int i11 = ImageProcessingUtil.f421a;
                if (x0Var != null) {
                    x0Var.close();
                    return;
                }
                return;
            default:
                int i12 = ImageProcessingUtil.f421a;
                x0Var.close();
                return;
        }
    }
}
