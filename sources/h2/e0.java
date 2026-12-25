package h2;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e0 extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final l f4116a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f4117b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4118c;

    /* renamed from: d, reason: collision with root package name */
    public final b1.y0 f4119d;

    public e0(l lVar, boolean z3, int i10, b1.y0 y0Var) {
        this.f4116a = lVar;
        this.f4117b = z3;
        this.f4118c = i10;
        this.f4119d = y0Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof e0) {
                e0 e0Var = (e0) obj;
                if (s8.j.b(this.f4116a, e0Var.f4116a) && this.f4117b == e0Var.f4117b && this.f4118c == e0Var.f4118c && this.f4119d.equals(e0Var.f4119d)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override // x3.w0
    public final y2.q g() {
        return new i0(this.f4116a, this.f4117b, this.f4118c, this.f4119d);
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        i0 i0Var = (i0) qVar;
        l lVar = this.f4116a;
        i0Var.f4176f0 = lVar;
        i0Var.f4177g0 = this.f4117b;
        b1.y0 y0Var = this.f4119d;
        i0Var.f4179i0 = y0Var;
        int i10 = i0Var.f4178h0;
        int i11 = this.f4118c;
        if (i10 == i11) {
            return;
        }
        i0Var.f4178h0 = i11;
        d9.z.r(i0Var.C0(), null, null, new b2.c(lVar, y0Var, (h8.c) null, 27), 3);
    }

    public final int hashCode() {
        return this.f4119d.hashCode() + a1.a.c(this.f4118c, a1.a.f(this.f4116a.hashCode() * 31, 31, this.f4117b), 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("ClockDialModifier(state=");
        sb2.append(this.f4116a);
        sb2.append(", autoSwitchToMinute=");
        sb2.append(this.f4117b);
        sb2.append(", selection=");
        int i10 = this.f4118c;
        if (i10 == 0) {
            str = "Hour";
        } else if (i10 == 1) {
            str = "Minute";
        } else {
            str = BuildConfig.FLAVOR;
        }
        sb2.append((Object) str);
        sb2.append(", animationSpec=");
        sb2.append(this.f4119d);
        sb2.append(')');
        return sb2.toString();
    }
}
