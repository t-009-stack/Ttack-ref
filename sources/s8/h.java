package s8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class h extends c implements g, y8.a, c8.e {
    public final int V;

    public h(int i10, Class cls, String str, String str2, int i11) {
        this(i10, b.P, cls, str, str2, i11, 0);
    }

    @Override // s8.g
    public final int b() {
        return this.V;
    }

    @Override // s8.c
    public final y8.a d() {
        u.f8510a.getClass();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [y8.a] */
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof h) {
                h hVar = (h) obj;
                if (this.S.equals(hVar.S) && this.T.equals(hVar.T) && j.b(this.Q, hVar.Q) && f().equals(hVar.f())) {
                    return true;
                }
                return false;
            }
            if (obj instanceof h) {
                ?? r02 = this.P;
                if (r02 == 0) {
                    d();
                    this.P = this;
                } else {
                    this = r02;
                }
                return obj.equals(this);
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        f();
        return this.T.hashCode() + a1.a.e(f().hashCode() * 31, 31, this.S);
    }

    public final String toString() {
        y8.a aVar = this.P;
        if (aVar == null) {
            d();
            this.P = this;
            aVar = this;
        }
        if (aVar != this) {
            return aVar.toString();
        }
        String str = this.S;
        if ("<init>".equals(str)) {
            return "constructor (Kotlin reflection is not available)";
        }
        return e2.a.t("function ", str, " (Kotlin reflection is not available)");
    }

    public h(int i10, Object obj, Class cls, String str, String str2, int i11, int i12) {
        super(obj, cls, str, str2, (i11 & 1) == 1);
        this.V = i10;
    }
}
