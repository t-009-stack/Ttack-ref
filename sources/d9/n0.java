package d9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n0 implements y0 {
    public final boolean P;

    public n0(boolean z3) {
        this.P = z3;
    }

    @Override // d9.y0
    public final boolean c() {
        return this.P;
    }

    @Override // d9.y0
    public final k1 d() {
        return null;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("Empty{");
        if (this.P) {
            str = "Active";
        } else {
            str = "New";
        }
        return e2.a.k(sb2, str, '}');
    }
}
