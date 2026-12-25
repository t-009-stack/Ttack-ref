package t6;

import java.io.Serializable;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Objects;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c implements WildcardType, Serializable {
    public final Type P;
    public final Type Q;

    public c(Type[] typeArr, Type[] typeArr2) {
        boolean z3;
        boolean z10;
        if (typeArr2.length <= 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        d.b(z3);
        if (typeArr.length == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        d.b(z10);
        if (typeArr2.length == 1) {
            Objects.requireNonNull(typeArr2[0]);
            d.c(typeArr2[0]);
            d.b(typeArr[0] == Object.class);
            this.Q = d.a(typeArr2[0]);
            this.P = Object.class;
            return;
        }
        Objects.requireNonNull(typeArr[0]);
        d.c(typeArr[0]);
        this.Q = null;
        this.P = d.a(typeArr[0]);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof WildcardType) && d.d(this, (WildcardType) obj)) {
            return true;
        }
        return false;
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        Type type = this.Q;
        if (type != null) {
            return new Type[]{type};
        }
        return d.f8596a;
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getUpperBounds() {
        return new Type[]{this.P};
    }

    public final int hashCode() {
        int i10;
        Type type = this.Q;
        if (type != null) {
            i10 = type.hashCode() + 31;
        } else {
            i10 = 1;
        }
        return (this.P.hashCode() + 31) ^ i10;
    }

    public final String toString() {
        Type type = this.Q;
        if (type != null) {
            return "? super " + d.j(type);
        }
        Type type2 = this.P;
        if (type2 == Object.class) {
            return "?";
        }
        return "? extends " + d.j(type2);
    }
}
