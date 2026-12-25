package s8;

import java.io.Serializable;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class a implements g, Serializable {
    public final Object P;
    public final Class Q;
    public final String R;
    public final String S;
    public final boolean T = false;
    public final int U;
    public final int V;

    public a(int i10, int i11, Class cls, Object obj, String str, String str2) {
        this.P = obj;
        this.Q = cls;
        this.R = str;
        this.S = str2;
        this.U = i10;
        this.V = i11 >> 1;
    }

    @Override // s8.g
    public final int b() {
        return this.U;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.T == aVar.T && this.U == aVar.U && this.V == aVar.V && this.P.equals(aVar.P) && this.Q.equals(aVar.Q) && this.R.equals(aVar.R) && this.S.equals(aVar.S)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i10;
        int e = a1.a.e(a1.a.e((this.Q.hashCode() + (this.P.hashCode() * 31)) * 31, 31, this.R), 31, this.S);
        if (this.T) {
            i10 = 1231;
        } else {
            i10 = 1237;
        }
        return ((((e + i10) * 31) + this.U) * 31) + this.V;
    }

    public final String toString() {
        u.f8510a.getClass();
        return v.a(this);
    }
}
