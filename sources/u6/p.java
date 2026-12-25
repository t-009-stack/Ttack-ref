package u6;

import java.lang.reflect.Field;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p extends o {

    /* renamed from: b, reason: collision with root package name */
    public final t6.p f8763b;

    public p(t6.p pVar, LinkedHashMap linkedHashMap) {
        super(linkedHashMap);
        this.f8763b = pVar;
    }

    @Override // u6.o
    public final Object a() {
        return this.f8763b.A();
    }

    @Override // u6.o
    public final void c(Object obj, z6.b bVar, n nVar) {
        Field field = nVar.f8752b;
        Object read = nVar.f8757h.read(bVar);
        if (read == null && nVar.f8760k) {
            return;
        }
        if (!nVar.f8761l) {
            field.set(obj, read);
            return;
        }
        throw new RuntimeException(a1.a.m("Cannot set value of 'static final' ", w6.c.d(field, false)));
    }

    @Override // u6.o
    public final Object b(Object obj) {
        return obj;
    }
}
