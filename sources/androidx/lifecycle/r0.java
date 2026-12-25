package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class r0 {

    /* renamed from: a, reason: collision with root package name */
    public static final List f488a = z.c.K(Application.class, j0.class);

    /* renamed from: b, reason: collision with root package name */
    public static final List f489b = z.c.J(j0.class);

    public static final Constructor a(Class cls, List list) {
        s8.j.f("signature", list);
        c8.r i10 = s8.j.i(cls.getConstructors());
        while (i10.hasNext()) {
            Constructor constructor = (Constructor) i10.next();
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            s8.j.e("getParameterTypes(...)", parameterTypes);
            List p02 = d8.l.p0(parameterTypes);
            if (list.equals(p02)) {
                return constructor;
            }
            if (list.size() == p02.size() && p02.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    public static final s0 b(Class cls, Constructor constructor, Object... objArr) {
        try {
            return (s0) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Failed to access " + cls, e);
        } catch (InstantiationException e10) {
            throw new RuntimeException(a1.a.l("A ", cls, " cannot be instantiated."), e10);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e11.getCause());
        }
    }
}
