package t6;

import d2.s1;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r extends u {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Method f8605b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f8606c;

    public r(int i10, Method method) {
        this.f8605b = method;
        this.f8606c = i10;
    }

    @Override // t6.u
    public final Object a(Class cls) {
        String p5 = s1.p(cls);
        if (p5 == null) {
            return this.f8605b.invoke(null, cls, Integer.valueOf(this.f8606c));
        }
        throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(p5));
    }
}
