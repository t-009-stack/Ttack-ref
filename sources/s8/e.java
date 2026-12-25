package s8;

import d8.c0;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e implements y8.b, d {

    /* renamed from: b, reason: collision with root package name */
    public static final Map f8506b;

    /* renamed from: a, reason: collision with root package name */
    public final Class f8507a;

    static {
        List K = z.c.K(r8.a.class, r8.c.class, r8.e.class, r8.f.class, r8.g.class, r8.h.class, r8.i.class, s2.c.class, r8.j.class, s2.c.class, s2.c.class, s2.c.class, r8.b.class, s2.c.class, s2.c.class, s2.c.class, s2.c.class, s2.c.class, s2.c.class, s2.c.class, s2.c.class, s2.c.class, r8.d.class);
        ArrayList arrayList = new ArrayList(d8.p.T(K, 10));
        int i10 = 0;
        for (Object obj : K) {
            int i11 = i10 + 1;
            if (i10 >= 0) {
                arrayList.add(new c8.j((Class) obj, Integer.valueOf(i10)));
                i10 = i11;
            } else {
                z.c.P();
                throw null;
            }
        }
        f8506b = c0.O(arrayList);
    }

    public e(Class cls) {
        j.f("jClass", cls);
        this.f8507a = cls;
    }

    @Override // s8.d
    public final Class a() {
        return this.f8507a;
    }

    public final String b() {
        String e;
        Class cls = this.f8507a;
        j.f("jClass", cls);
        String str = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (cls.isLocalClass()) {
            String simpleName = cls.getSimpleName();
            Method enclosingMethod = cls.getEnclosingMethod();
            if (enclosingMethod != null) {
                return a9.n.t0(simpleName, enclosingMethod.getName() + '$');
            }
            Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
            if (enclosingConstructor != null) {
                return a9.n.t0(simpleName, enclosingConstructor.getName() + '$');
            }
            return a9.n.s0(simpleName, '$', simpleName);
        }
        if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (e = w.e(componentType.getName())) != null) {
                str = e.concat("Array");
            }
            if (str == null) {
                return "Array";
            }
            return str;
        }
        String e10 = w.e(cls.getName());
        if (e10 == null) {
            return cls.getSimpleName();
        }
        return e10;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof e) && f2.b.k(this).equals(f2.b.k((y8.b) obj))) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return f2.b.k(this).hashCode();
    }

    public final String toString() {
        return this.f8507a.toString() + " (Kotlin reflection is not available)";
    }
}
