package i2;

import h2.p4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class c1 implements s8.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p4 f4569a;

    public c1(p4 p4Var) {
        this.f4569a = p4Var;
    }

    public final float a() {
        return ((Number) this.f4569a.get()).floatValue();
    }

    @Override // s8.f
    public final c8.e b() {
        return this.f4569a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c1) {
            return this.f4569a.equals(((s8.f) obj).b());
        }
        return false;
    }

    public final int hashCode() {
        return this.f4569a.hashCode();
    }
}
