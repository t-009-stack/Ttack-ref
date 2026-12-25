package b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f2 {

    /* renamed from: a, reason: collision with root package name */
    public final d0 f600a;

    /* renamed from: b, reason: collision with root package name */
    public s f601b;

    /* renamed from: c, reason: collision with root package name */
    public s f602c;

    /* renamed from: d, reason: collision with root package name */
    public s f603d;
    public final float e;

    public f2(d0 d0Var) {
        this.f600a = d0Var;
        this.e = d0Var.m();
    }

    public final s a(long j7, s sVar, s sVar2) {
        if (this.f602c == null) {
            this.f602c = sVar.c();
        }
        s sVar3 = this.f602c;
        if (sVar3 != null) {
            int b10 = sVar3.b();
            for (int i10 = 0; i10 < b10; i10++) {
                s sVar4 = this.f602c;
                if (sVar4 != null) {
                    sVar.getClass();
                    sVar4.e(this.f600a.z(sVar2.a(i10), j7), i10);
                } else {
                    s8.j.k("velocityVector");
                    throw null;
                }
            }
            s sVar5 = this.f602c;
            if (sVar5 != null) {
                return sVar5;
            }
            s8.j.k("velocityVector");
            throw null;
        }
        s8.j.k("velocityVector");
        throw null;
    }
}
