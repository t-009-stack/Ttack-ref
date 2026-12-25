package androidx.lifecycle;

import com.github.luben.zstd.BuildConfig;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class w {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f502a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f503b = new HashMap();

    public static void a(Constructor constructor, s sVar) {
        try {
            s8.j.c(constructor.newInstance(sVar));
            throw new ClassCastException();
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InstantiationException e10) {
            throw new RuntimeException(e10);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException(e11);
        }
    }

    public static int b(Class cls) {
        Constructor<?> constructor;
        boolean z3;
        boolean z10;
        boolean z11;
        String str;
        HashMap hashMap = f502a;
        Integer num = (Integer) hashMap.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int i10 = 1;
        if (cls.getCanonicalName() != null) {
            ArrayList arrayList = null;
            try {
                Package r32 = cls.getPackage();
                String canonicalName = cls.getCanonicalName();
                if (r32 != null) {
                    str = r32.getName();
                } else {
                    str = BuildConfig.FLAVOR;
                }
                s8.j.c(str);
                if (str.length() != 0) {
                    s8.j.c(canonicalName);
                    canonicalName = canonicalName.substring(str.length() + 1);
                    s8.j.e("substring(...)", canonicalName);
                }
                s8.j.c(canonicalName);
                String concat = a9.u.P(canonicalName, ".", "_").concat("_LifecycleAdapter");
                if (str.length() != 0) {
                    concat = str + '.' + concat;
                }
                constructor = Class.forName(concat).getDeclaredConstructor(cls);
                if (!constructor.isAccessible()) {
                    constructor.setAccessible(true);
                }
            } catch (ClassNotFoundException unused) {
                constructor = null;
            } catch (NoSuchMethodException e) {
                throw new RuntimeException(e);
            }
            HashMap hashMap2 = f503b;
            if (constructor != null) {
                hashMap2.put(cls, z.c.J(constructor));
            } else {
                d dVar = d.f472c;
                HashMap hashMap3 = dVar.f474b;
                Boolean bool = (Boolean) hashMap3.get(cls);
                if (bool != null) {
                    z3 = bool.booleanValue();
                } else {
                    try {
                        Method[] declaredMethods = cls.getDeclaredMethods();
                        int length = declaredMethods.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 < length) {
                                if (((d0) declaredMethods[i11].getAnnotation(d0.class)) != null) {
                                    dVar.a(cls, declaredMethods);
                                    z3 = true;
                                    break;
                                }
                                i11++;
                            } else {
                                hashMap3.put(cls, Boolean.FALSE);
                                z3 = false;
                                break;
                            }
                        }
                    } catch (NoClassDefFoundError e10) {
                        throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e10);
                    }
                }
                if (!z3) {
                    Class superclass = cls.getSuperclass();
                    if (superclass != null && s.class.isAssignableFrom(superclass)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        s8.j.c(superclass);
                        if (b(superclass) != 1) {
                            Object obj = hashMap2.get(superclass);
                            s8.j.c(obj);
                            arrayList = new ArrayList((Collection) obj);
                        }
                    }
                    c8.r i12 = s8.j.i(cls.getInterfaces());
                    while (true) {
                        if (i12.hasNext()) {
                            Class cls2 = (Class) i12.next();
                            if (cls2 != null && s.class.isAssignableFrom(cls2)) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z11) {
                                s8.j.c(cls2);
                                if (b(cls2) == 1) {
                                    break;
                                }
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                Object obj2 = hashMap2.get(cls2);
                                s8.j.c(obj2);
                                arrayList.addAll((Collection) obj2);
                            }
                        } else if (arrayList != null) {
                            hashMap2.put(cls, arrayList);
                        }
                    }
                }
            }
            i10 = 2;
        }
        hashMap.put(cls, Integer.valueOf(i10));
        return i10;
    }
}
