package u6;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final String f8751a;

    /* renamed from: b, reason: collision with root package name */
    public final Field f8752b;

    /* renamed from: c, reason: collision with root package name */
    public final String f8753c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f8754d;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Method f8755f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f8756g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ r6.u f8757h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ r6.l f8758i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ y6.a f8759j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f8760k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f8761l;

    public n(String str, Field field, boolean z3, boolean z10, Method method, boolean z11, r6.u uVar, r6.l lVar, y6.a aVar, boolean z12, boolean z13) {
        this.f8755f = method;
        this.f8756g = z11;
        this.f8757h = uVar;
        this.f8758i = lVar;
        this.f8759j = aVar;
        this.f8760k = z12;
        this.f8761l = z13;
        this.f8751a = str;
        this.f8752b = field;
        this.f8753c = field.getName();
        this.f8754d = z3;
        this.e = z10;
    }

    public final void a(z6.c cVar, Object obj) {
        Object obj2;
        if (this.f8754d) {
            Method method = this.f8755f;
            if (method != null) {
                try {
                    obj2 = method.invoke(obj, null);
                } catch (InvocationTargetException e) {
                    throw new RuntimeException(e2.a.t("Accessor ", w6.c.d(method, false), " threw exception"), e.getCause());
                }
            } else {
                obj2 = this.f8752b.get(obj);
            }
            if (obj2 == obj) {
                return;
            }
            cVar.n(this.f8751a);
            boolean z3 = this.f8756g;
            r6.u uVar = this.f8757h;
            if (!z3) {
                uVar = new k(this.f8758i, uVar, this.f8759j.f9928b);
            }
            uVar.write(cVar, obj2);
        }
    }
}
