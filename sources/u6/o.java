package u6;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class o extends r6.u {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f8762a;

    public o(LinkedHashMap linkedHashMap) {
        this.f8762a = linkedHashMap;
    }

    public abstract Object a();

    public abstract Object b(Object obj);

    public abstract void c(Object obj, z6.b bVar, n nVar);

    @Override // r6.u
    public final Object read(z6.b bVar) {
        if (bVar.O() == 9) {
            bVar.K();
            return null;
        }
        Object a10 = a();
        try {
            bVar.e();
            while (bVar.v()) {
                n nVar = (n) this.f8762a.get(bVar.I());
                if (nVar != null && nVar.e) {
                    c(a10, bVar, nVar);
                }
                bVar.U();
            }
            bVar.m();
            return b(a10);
        } catch (IllegalAccessException e) {
            f2.f fVar = w6.c.f9196a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
        } catch (IllegalStateException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // r6.u
    public final void write(z6.c cVar, Object obj) {
        if (obj == null) {
            cVar.p();
            return;
        }
        cVar.g();
        try {
            Iterator it = this.f8762a.values().iterator();
            while (it.hasNext()) {
                ((n) it.next()).a(cVar, obj);
            }
            cVar.m();
        } catch (IllegalAccessException e) {
            f2.f fVar = w6.c.f9196a;
            throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
        }
    }
}
