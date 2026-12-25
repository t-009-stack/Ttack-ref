package t6;

import d2.s1;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q extends u {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Method f8603b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8604c;

    public q(Method method, Object obj) {
        this.f8603b = method;
        this.f8604c = obj;
    }

    @Override // t6.u
    public final Object a(Class cls) {
        String p5 = s1.p(cls);
        if (p5 == null) {
            return this.f8603b.invoke(this.f8604c, cls);
        }
        throw new AssertionError("UnsafeAllocator is used for non-instantiable type: ".concat(p5));
    }
}
