package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b0 extends d {
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof b0) {
                y2.i iVar = y2.c.Y;
                if (!iVar.equals(iVar)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Float.hashCode(-1.0f);
    }

    @Override // j1.d
    public final int i(int i10, int i11, u4.m mVar, v3.c1 c1Var, int i12) {
        return Math.round((1 - 1.0f) * ((i10 - i11) / 2.0f));
    }

    public final String toString() {
        return "VerticalCrossAxisAlignment(vertical=" + y2.c.Y + ')';
    }
}
