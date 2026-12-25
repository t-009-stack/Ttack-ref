package d1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final float f2601a;

    /* renamed from: b, reason: collision with root package name */
    public final f3.q0 f2602b;

    public u(float f10, f3.q0 q0Var) {
        this.f2601a = f10;
        this.f2602b = q0Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof u) {
                u uVar = (u) obj;
                if (!u4.f.b(this.f2601a, uVar.f2601a) || !this.f2602b.equals(uVar.f2602b)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f2602b.hashCode() + (Float.hashCode(this.f2601a) * 31);
    }

    public final String toString() {
        return "BorderStroke(width=" + ((Object) u4.f.c(this.f2601a)) + ", brush=" + this.f2602b + ')';
    }
}
