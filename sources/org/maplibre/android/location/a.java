package org.maplibre.android.location;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f7147a;

    /* renamed from: b, reason: collision with root package name */
    public final a0 f7148b;

    public a(int i10, a0 a0Var) {
        this.f7147a = i10;
        this.f7148b = a0Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                a0 a0Var = aVar.f7148b;
                if (this.f7147a == aVar.f7147a) {
                    a0 a0Var2 = this.f7148b;
                    if (a0Var2 != null) {
                        return a0Var2.equals(a0Var);
                    }
                    if (a0Var == null) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i10;
        int i11 = this.f7147a * 31;
        a0 a0Var = this.f7148b;
        if (a0Var != null) {
            i10 = a0Var.hashCode();
        } else {
            i10 = 0;
        }
        return i11 + i10;
    }
}
