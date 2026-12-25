package z;

import android.graphics.Matrix;
import android.media.Image;
import f0.q2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a implements x0 {
    public final Image P;
    public final s.r0[] Q;
    public final f R;

    public a(Image image) {
        this.P = image;
        Image.Plane[] planes = image.getPlanes();
        if (planes != null) {
            this.Q = new s.r0[planes.length];
            for (int i10 = 0; i10 < planes.length; i10++) {
                this.Q[i10] = new s.r0(29, planes[i10]);
            }
        } else {
            this.Q = new s.r0[0];
        }
        this.R = new f(q2.f3266b, image.getTimestamp(), 0, new Matrix(), 0);
    }

    @Override // z.x0
    public final int a() {
        return this.P.getHeight();
    }

    @Override // z.x0
    public final int b() {
        return this.P.getWidth();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.P.close();
    }

    @Override // z.x0
    public final w0[] f() {
        return this.Q;
    }

    @Override // z.x0
    public final int getFormat() {
        return this.P.getFormat();
    }

    @Override // z.x0
    public final s0 k() {
        return this.R;
    }
}
