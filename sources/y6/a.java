package y6;

import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.List;
import java.util.Objects;
import t6.b;
import t6.d;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Class f9927a;

    /* renamed from: b, reason: collision with root package name */
    public final Type f9928b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9929c;

    public a(Type type) {
        Objects.requireNonNull(type);
        Type a10 = d.a(type);
        this.f9928b = a10;
        this.f9927a = d.g(a10);
        this.f9929c = a10.hashCode();
    }

    public static a a(Type... typeArr) {
        TypeVariable[] typeParameters = List.class.getTypeParameters();
        int length = typeParameters.length;
        int length2 = typeArr.length;
        if (length2 == length) {
            for (int i10 = 0; i10 < length; i10++) {
                Type type = typeArr[i10];
                Class<?> g5 = d.g(type);
                TypeVariable typeVariable = typeParameters[i10];
                for (Type type2 : typeVariable.getBounds()) {
                    if (!d.g(type2).isAssignableFrom(g5)) {
                        throw new IllegalArgumentException("Type argument " + type + " does not satisfy bounds for type variable " + typeVariable + " declared by " + List.class);
                    }
                }
            }
            return new a(new b(null, List.class, typeArr));
        }
        throw new IllegalArgumentException(List.class.getName() + " requires " + length + " type arguments, but got " + length2);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            if (d.d(this.f9928b, ((a) obj).f9928b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.f9929c;
    }

    public final String toString() {
        return d.j(this.f9928b);
    }
}
