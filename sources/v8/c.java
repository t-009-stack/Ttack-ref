package v8;

import java.io.Serializable;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c extends d implements Serializable {
    @Override // v8.d
    public final int a(int i10) {
        return d.Q.a(i10);
    }

    @Override // v8.d
    public final int b() {
        return d.Q.b();
    }

    @Override // v8.d
    public final long c() {
        return d.Q.c();
    }

    @Override // v8.d
    public final long d(long j7) {
        throw null;
    }

    @Override // v8.d
    public final long e(long j7) {
        return d.Q.e(j7);
    }

    public final double f() {
        double nextDouble;
        a aVar = d.Q;
        aVar.getClass();
        if (Double.isInfinite(0.3999999999999999d) && Math.abs(0.8d) <= Double.MAX_VALUE && Math.abs(1.2d) <= Double.MAX_VALUE) {
            double d10 = 2;
            double nextDouble2 = ((1.2d / d10) - (0.8d / d10)) * aVar.f().nextDouble();
            nextDouble = 0.8d + nextDouble2 + nextDouble2;
        } else {
            nextDouble = 0.8d + (aVar.f().nextDouble() * 0.3999999999999999d);
        }
        if (nextDouble >= 1.2d) {
            return Math.nextAfter(1.2d, Double.NEGATIVE_INFINITY);
        }
        return nextDouble;
    }
}
