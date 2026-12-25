package c2;

import i4.f0;
import i4.p0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: h, reason: collision with root package name */
    public static b f1189h;

    /* renamed from: a, reason: collision with root package name */
    public final u4.m f1190a;

    /* renamed from: b, reason: collision with root package name */
    public final p0 f1191b;

    /* renamed from: c, reason: collision with root package name */
    public final u4.d f1192c;

    /* renamed from: d, reason: collision with root package name */
    public final m4.o f1193d;
    public final p0 e;

    /* renamed from: f, reason: collision with root package name */
    public float f1194f = Float.NaN;

    /* renamed from: g, reason: collision with root package name */
    public float f1195g = Float.NaN;

    public b(u4.m mVar, p0 p0Var, u4.d dVar, m4.o oVar) {
        this.f1190a = mVar;
        this.f1191b = p0Var;
        this.f1192c = dVar;
        this.f1193d = oVar;
        this.e = f0.h(p0Var, mVar);
    }

    public final long a(long j7, int i10) {
        float f10 = this.f1195g;
        float f11 = this.f1194f;
        int i11 = 0;
        if (Float.isNaN(f10) || Float.isNaN(f11)) {
            String str = c.f1196a;
            long b10 = u4.b.b(0, 0, 15);
            p0 p0Var = this.e;
            u4.d dVar = this.f1192c;
            float b11 = f0.a(str, p0Var, b10, dVar, this.f1193d, 1, 96).b();
            float b12 = f0.a(c.f1197b, this.e, u4.b.b(0, 0, 15), dVar, this.f1193d, 2, 96).b() - b11;
            this.f1195g = b11;
            this.f1194f = b12;
            f11 = b12;
            f10 = b11;
        }
        if (i10 != 1) {
            int round = Math.round((f11 * (i10 - 1)) + f10);
            if (round >= 0) {
                i11 = round;
            }
            int g5 = u4.a.g(j7);
            if (i11 > g5) {
                i11 = g5;
            }
        } else {
            i11 = u4.a.i(j7);
        }
        return u4.b.a(u4.a.j(j7), u4.a.h(j7), i11, u4.a.g(j7));
    }
}
