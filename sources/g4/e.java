package g4;

import y0.l;
import y0.w;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final w f3900a;

    /* renamed from: b, reason: collision with root package name */
    public d f3901b;

    /* renamed from: c, reason: collision with root package name */
    public long f3902c;

    /* renamed from: d, reason: collision with root package name */
    public long f3903d;
    public long e;

    /* renamed from: f, reason: collision with root package name */
    public long f3904f;

    /* renamed from: g, reason: collision with root package name */
    public float[] f3905g;

    public e() {
        w wVar = l.f9588a;
        this.f3900a = new w();
        this.f3902c = -1L;
        this.f3903d = 0L;
        this.e = 0L;
    }

    public final void a(d dVar, long j7, long j9, float[] fArr, long j10) {
        boolean z3;
        long j11 = dVar.f3898g;
        if (j10 - j11 <= 0 && j11 != Long.MIN_VALUE) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (z3) {
            dVar.f3898g = j10;
            dVar.a(dVar.e, dVar.f3897f, j7, j9, fArr);
        }
    }
}
