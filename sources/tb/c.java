package tb;

import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f8616a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f8617b;

    public c(String str, Object obj) {
        this.f8616a = str;
        this.f8617b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            c cVar = (c) obj;
            Object obj2 = cVar.f8617b;
            if (!this.f8616a.equals(cVar.f8616a)) {
                return false;
            }
            Object obj3 = this.f8617b;
            if (obj3 != null) {
                if (obj3 instanceof Object[]) {
                    return Arrays.deepEquals((Object[]) obj3, (Object[]) obj2);
                }
                return obj3.equals(obj2);
            }
            if (obj2 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int hashCode = this.f8616a.hashCode() * 31;
        Object obj = this.f8617b;
        if (obj != null) {
            i10 = obj.hashCode();
        } else {
            i10 = 0;
        }
        return hashCode + i10;
    }

    public final String toString() {
        return String.format("%s: %s", this.f8616a, this.f8617b);
    }
}
