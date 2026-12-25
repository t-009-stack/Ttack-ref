package m4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d implements d0 {
    public final int P;

    public d(int i10) {
        this.P = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof d) && this.P == ((d) obj).P) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.P);
    }

    public final String toString() {
        return a1.a.o(new StringBuilder("AndroidFontResolveInterceptor(fontWeightAdjustment="), this.P, ')');
    }
}
