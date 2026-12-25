package t6;

import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Objects;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b implements ParameterizedType, Serializable {
    public final Type P;
    public final Type Q;
    public final Type[] R;

    public b(Type type, Type type2, Type... typeArr) {
        Type a10;
        boolean z3;
        Objects.requireNonNull(type2);
        if (type2 instanceof Class) {
            Class cls = (Class) type2;
            boolean z10 = true;
            if (!Modifier.isStatic(cls.getModifiers()) && cls.getEnclosingClass() != null) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (type == null && !z3) {
                z10 = false;
            }
            d.b(z10);
        }
        if (type == null) {
            a10 = null;
        } else {
            a10 = d.a(type);
        }
        this.P = a10;
        this.Q = d.a(type2);
        Type[] typeArr2 = (Type[]) typeArr.clone();
        this.R = typeArr2;
        int length = typeArr2.length;
        for (int i10 = 0; i10 < length; i10++) {
            Objects.requireNonNull(this.R[i10]);
            d.c(this.R[i10]);
            Type[] typeArr3 = this.R;
            typeArr3[i10] = d.a(typeArr3[i10]);
        }
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof ParameterizedType) && d.d(this, (ParameterizedType) obj)) {
            return true;
        }
        return false;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type[] getActualTypeArguments() {
        return (Type[]) this.R.clone();
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getOwnerType() {
        return this.P;
    }

    @Override // java.lang.reflect.ParameterizedType
    public final Type getRawType() {
        return this.Q;
    }

    public final int hashCode() {
        int i10;
        int hashCode = Arrays.hashCode(this.R) ^ this.Q.hashCode();
        Type type = this.P;
        if (type != null) {
            i10 = type.hashCode();
        } else {
            i10 = 0;
        }
        return i10 ^ hashCode;
    }

    public final String toString() {
        Type[] typeArr = this.R;
        int length = typeArr.length;
        Type type = this.Q;
        if (length == 0) {
            return d.j(type);
        }
        StringBuilder sb2 = new StringBuilder((length + 1) * 30);
        sb2.append(d.j(type));
        sb2.append("<");
        sb2.append(d.j(typeArr[0]));
        for (int i10 = 1; i10 < length; i10++) {
            sb2.append(", ");
            sb2.append(d.j(typeArr[i10]));
        }
        sb2.append(">");
        return sb2.toString();
    }
}
