package sb;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class b extends e {

    /* renamed from: c, reason: collision with root package name */
    public final Object f8539c;

    public b(Object obj) {
        Object obj2;
        if (obj instanceof String) {
            String str = (String) obj;
            int length = str.length();
            obj2 = str;
            if (length > 1) {
                char charAt = str.charAt(0);
                obj2 = str;
                if (charAt == '\"') {
                    char charAt2 = str.charAt(str.length() - 1);
                    obj2 = str;
                    if (charAt2 == '\"') {
                        obj2 = str.substring(1, str.length() - 1);
                    }
                }
            }
        } else {
            boolean z3 = obj instanceof Number;
            obj2 = obj;
            if (z3) {
                obj2 = Float.valueOf(((Number) obj).floatValue());
            }
        }
        this.f8539c = obj2;
    }

    @Override // sb.e
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        Object obj2 = ((b) obj).f8539c;
        Object obj3 = this.f8539c;
        if (obj3 != null) {
            return obj3.equals(obj2);
        }
        if (obj2 == null) {
            return true;
        }
        return false;
    }

    @Override // sb.e
    public final Object[] f() {
        return new Object[]{"literal", this.f8539c};
    }

    public final Object g() {
        Object obj = this.f8539c;
        if (!(obj instanceof tb.c)) {
            if (obj instanceof b) {
                return ((b) obj).g();
            }
            return obj;
        }
        throw new IllegalArgumentException("PropertyValue are not allowed as an expression literal, use value instead.");
    }

    @Override // sb.e
    public int hashCode() {
        int i10;
        int hashCode = super.hashCode() * 31;
        Object obj = this.f8539c;
        if (obj != null) {
            i10 = obj.hashCode();
        } else {
            i10 = 0;
        }
        return hashCode + i10;
    }

    @Override // sb.e
    public String toString() {
        Object obj = this.f8539c;
        if (obj instanceof String) {
            return "\"" + obj + "\"";
        }
        return obj.toString();
    }
}
