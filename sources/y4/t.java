package y4;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f9898a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f9899b;

    /* renamed from: c, reason: collision with root package name */
    public final a0 f9900c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f9901d;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final String f9902f;

    public t(int i10) {
        boolean z3;
        if ((i10 & 4) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        a0 a0Var = a0.P;
        this.f9898a = true;
        this.f9899b = true;
        this.f9900c = a0Var;
        this.f9901d = z3;
        this.e = true;
        this.f9902f = BuildConfig.FLAVOR;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof t) {
                t tVar = (t) obj;
                if (this.f9898a != tVar.f9898a || this.f9899b != tVar.f9899b || this.f9900c != tVar.f9900c || this.f9901d != tVar.f9901d || this.e != tVar.e) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + a1.a.f((this.f9900c.hashCode() + a1.a.f(Boolean.hashCode(this.f9898a) * 31, 31, this.f9899b)) * 31, 31, this.f9901d);
    }
}
