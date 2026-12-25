package b8;

import android.content.res.TypedArray;
import org.maplibre.android.geometry.LatLng;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final double f862a;

    /* renamed from: b, reason: collision with root package name */
    public final double f863b;

    /* renamed from: c, reason: collision with root package name */
    public final double f864c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f865d;

    public a0(TypedArray typedArray) {
        this.f862a = -1.0d;
        this.f863b = -1.0d;
        this.f864c = -1.0d;
        if (typedArray != null) {
            this.f862a = typedArray.getFloat(7, 0.0f);
            this.f865d = new LatLng(typedArray.getFloat(13, 0.0f), typedArray.getFloat(14, 0.0f));
            typedArray.getFloat(8, 0.0f);
            this.f863b = typedArray.getFloat(15, 0.0f);
            typedArray.getFloat(12, 0.0f);
            typedArray.getFloat(9, 36.869896f);
            this.f864c = typedArray.getFloat(16, 0.0f);
        }
    }

    public double a(double d10, long j7) {
        double d11 = j7;
        r0 r0Var = (r0) this.f865d;
        double d12 = r0Var.f990b;
        double d13 = r0Var.f991c;
        double d14 = 1;
        return ((d12 + d14) * d11) / (((((d10 * d13) + d14) - d13) * d12) + d11);
    }

    public a0(p pVar, r0 r0Var) {
        s8.j.f("database", pVar);
        this.f865d = r0Var;
        double d10 = pVar.f974d;
        this.f862a = d10;
        double max = Math.max(pVar.f975f / d10, 1.0d);
        this.f863b = max;
        this.f864c = Math.max(pVar.e / max, 0.5d);
    }
}
