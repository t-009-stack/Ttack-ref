package sb;

import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c extends b {
    @Override // sb.b, sb.e
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            return Arrays.deepEquals((Object[]) this.f8539c, (Object[]) ((c) obj).f8539c);
        }
        return false;
    }

    @Override // sb.b, sb.e
    public final int hashCode() {
        return Arrays.deepHashCode((Object[]) this.f8539c);
    }

    @Override // sb.b, sb.e
    public final String toString() {
        Object[] objArr = (Object[]) this.f8539c;
        StringBuilder sb2 = new StringBuilder("[");
        for (int i10 = 0; i10 < objArr.length; i10++) {
            Object obj = objArr[i10];
            if (obj instanceof Object[]) {
                sb2.append(new b((Object[]) obj));
            } else {
                sb2.append(a.f8538a.f(obj));
            }
            if (i10 != objArr.length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
