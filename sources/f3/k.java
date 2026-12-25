package f3;

import android.graphics.PathMeasure;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final PathMeasure f3544a;

    public k(PathMeasure pathMeasure) {
        this.f3544a = pathMeasure;
    }

    public final boolean a(float f10, float f11, i iVar) {
        if (iVar != null) {
            return this.f3544a.getSegment(f10, f11, iVar.f3537a, true);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }
}
