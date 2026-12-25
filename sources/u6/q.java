package u6;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q extends o {
    public static final HashMap e;

    /* renamed from: b, reason: collision with root package name */
    public final Constructor f8764b;

    /* renamed from: c, reason: collision with root package name */
    public final Object[] f8765c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f8766d;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(Byte.TYPE, (byte) 0);
        hashMap.put(Short.TYPE, (short) 0);
        hashMap.put(Integer.TYPE, 0);
        hashMap.put(Long.TYPE, 0L);
        hashMap.put(Float.TYPE, Float.valueOf(0.0f));
        hashMap.put(Double.TYPE, Double.valueOf(0.0d));
        hashMap.put(Character.TYPE, (char) 0);
        hashMap.put(Boolean.TYPE, Boolean.FALSE);
        e = hashMap;
    }

    public q(Class cls, LinkedHashMap linkedHashMap) {
        super(linkedHashMap);
        this.f8766d = new HashMap();
        f2.f fVar = w6.c.f9196a;
        Constructor o10 = fVar.o(cls);
        this.f8764b = o10;
        w6.c.e(o10);
        String[] s10 = fVar.s(cls);
        for (int i10 = 0; i10 < s10.length; i10++) {
            this.f8766d.put(s10[i10], Integer.valueOf(i10));
        }
        Class<?>[] parameterTypes = this.f8764b.getParameterTypes();
        this.f8765c = new Object[parameterTypes.length];
        for (int i11 = 0; i11 < parameterTypes.length; i11++) {
            this.f8765c[i11] = e.get(parameterTypes[i11]);
        }
    }

    @Override // u6.o
    public final Object a() {
        return (Object[]) this.f8765c.clone();
    }

    @Override // u6.o
    public final Object b(Object obj) {
        Object[] objArr = (Object[]) obj;
        Constructor constructor = this.f8764b;
        try {
            return constructor.newInstance(objArr);
        } catch (IllegalAccessException e10) {
            f2.f fVar = w6.c.f9196a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e10);
        } catch (IllegalArgumentException | InstantiationException e11) {
            throw new RuntimeException("Failed to invoke constructor '" + w6.c.b(constructor) + "' with args " + Arrays.toString(objArr), e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException("Failed to invoke constructor '" + w6.c.b(constructor) + "' with args " + Arrays.toString(objArr), e12.getCause());
        }
    }

    @Override // u6.o
    public final void c(Object obj, z6.b bVar, n nVar) {
        Object[] objArr = (Object[]) obj;
        String str = nVar.f8753c;
        Integer num = (Integer) this.f8766d.get(str);
        if (num != null) {
            int intValue = num.intValue();
            Object read = nVar.f8757h.read(bVar);
            if (read == null && nVar.f8760k) {
                StringBuilder m10 = e2.a.m("null is not allowed as value for record component '", str, "' of primitive type; at path ");
                m10.append(bVar.o());
                throw new RuntimeException(m10.toString());
            }
            objArr[intValue] = read;
            return;
        }
        throw new IllegalStateException("Could not find the index in the constructor '" + w6.c.b(this.f8764b) + "' for field with name '" + str + "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
    }
}
