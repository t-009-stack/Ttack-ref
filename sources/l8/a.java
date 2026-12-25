package l8;

import java.lang.reflect.Method;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final Method f6250a;

    /* renamed from: b, reason: collision with root package name */
    public static final Method f6251b;

    static {
        Method method;
        Method method2;
        Class<?> cls;
        Method[] methods = Throwable.class.getMethods();
        j.c(methods);
        int length = methods.length;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            method = null;
            if (i11 < length) {
                method2 = methods[i11];
                if (j.b(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    j.e("getParameterTypes(...)", parameterTypes);
                    if (parameterTypes.length == 1) {
                        cls = parameterTypes[0];
                    } else {
                        cls = null;
                    }
                    if (j.b(cls, Throwable.class)) {
                        break;
                    }
                }
                i11++;
            } else {
                method2 = null;
                break;
            }
        }
        f6250a = method2;
        int length2 = methods.length;
        while (true) {
            if (i10 >= length2) {
                break;
            }
            Method method3 = methods[i10];
            if (j.b(method3.getName(), "getSuppressed")) {
                method = method3;
                break;
            }
            i10++;
        }
        f6251b = method;
    }
}
