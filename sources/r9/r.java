package r9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r extends b0 {
    public final boolean P;
    public final String Q;

    public r(Object obj, boolean z3) {
        s8.j.f("body", obj);
        this.P = z3;
        this.Q = obj.toString();
    }

    @Override // r9.b0
    public final String a() {
        return this.Q;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && r.class == obj.getClass()) {
                r rVar = (r) obj;
                if (this.P == rVar.P && s8.j.b(this.Q, rVar.Q)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.Q.hashCode() + (Boolean.hashCode(this.P) * 31);
    }

    @Override // r9.b0
    public final String toString() {
        boolean z3 = this.P;
        String str = this.Q;
        if (z3) {
            StringBuilder sb2 = new StringBuilder();
            s9.q.a(sb2, str);
            return sb2.toString();
        }
        return str;
    }
}
