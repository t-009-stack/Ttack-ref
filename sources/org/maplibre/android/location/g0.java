package org.maplibre.android.location;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f7170a;

    /* renamed from: b, reason: collision with root package name */
    public final q f7171b;
    public long e;

    /* renamed from: d, reason: collision with root package name */
    public boolean f7173d = true;

    /* renamed from: c, reason: collision with root package name */
    public final f0 f7172c = new f0(this);

    public g0(q qVar, x xVar) {
        this.f7171b = qVar;
        this.f7170a = xVar.f7276j0;
        this.e = xVar.f7277k0;
    }

    public final void a(boolean z3) {
        if (z3 != this.f7173d) {
            this.f7173d = z3;
            if (this.f7170a) {
                this.f7171b.a(z3);
            }
        }
    }
}
