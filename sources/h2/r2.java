package h2;

import java.time.LocalDate;
import java.util.Locale;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r2 {

    /* renamed from: a, reason: collision with root package name */
    public final x8.d f4331a;

    /* renamed from: b, reason: collision with root package name */
    public final Locale f4332b;

    /* renamed from: c, reason: collision with root package name */
    public final i2.y f4333c;

    /* renamed from: d, reason: collision with root package name */
    public final k2.j1 f4334d;
    public final k2.j1 e;

    /* renamed from: f, reason: collision with root package name */
    public final k2.j1 f4335f;

    /* renamed from: g, reason: collision with root package name */
    public final k2.j1 f4336g;

    public r2(Long l10, Long l11, x8.d dVar, int i10, j5 j5Var, Locale locale) {
        i2.z e;
        this.f4331a = dVar;
        this.f4332b = locale;
        i2.y yVar = new i2.y(locale);
        this.f4333c = yVar;
        this.f4334d = k2.s.x(j5Var);
        if (l11 != null) {
            e = yVar.a(l11.longValue());
            if (!dVar.a(e.f4636a)) {
                i2.v b10 = yVar.b();
                e = yVar.e(LocalDate.of(b10.P, b10.Q, 1));
            }
        } else {
            i2.v b11 = yVar.b();
            e = yVar.e(LocalDate.of(b11.P, b11.Q, 1));
        }
        this.e = k2.s.x(e);
        i2.v vVar = null;
        if (l10 != null) {
            i2.v d10 = this.f4333c.d(l10.longValue());
            if (dVar.a(d10.P)) {
                vVar = d10;
            }
        }
        this.f4335f = k2.s.x(vVar);
        this.f4336g = k2.s.x(new x2(i10));
    }

    public final int a() {
        return ((x2) this.f4336g.getValue()).f4452a;
    }

    public final Long b() {
        i2.v vVar = (i2.v) this.f4335f.getValue();
        if (vVar != null) {
            return Long.valueOf(vVar.S);
        }
        return null;
    }
}
