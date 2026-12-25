package q9;

import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class v0 extends o {

    /* renamed from: b, reason: collision with root package name */
    public final u0 f7805b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(m9.a aVar) {
        super(aVar);
        s8.j.f("primitiveSerializer", aVar);
        this.f7805b = new u0(aVar.d());
    }

    @Override // q9.o, m9.a
    public final void a(s9.o oVar, Object obj) {
        int h6 = h(obj);
        u0 u0Var = this.f7805b;
        s8.j.f("descriptor", u0Var);
        s9.o a10 = oVar.a(u0Var);
        o(a10, obj, h6);
        a10.w(u0Var);
    }

    @Override // q9.a, m9.a
    public final Object c(p9.b bVar) {
        return i(bVar);
    }

    @Override // m9.a
    public final o9.e d() {
        return this.f7805b;
    }

    @Override // q9.a
    public final Object e() {
        return (t0) k(n());
    }

    @Override // q9.a
    public final int f(Object obj) {
        t0 t0Var = (t0) obj;
        s8.j.f("<this>", t0Var);
        return t0Var.d();
    }

    @Override // q9.a
    public final Iterator g(Object obj) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    @Override // q9.a
    public final Object l(Object obj) {
        t0 t0Var = (t0) obj;
        s8.j.f("<this>", t0Var);
        return t0Var.a();
    }

    @Override // q9.o
    public final void m(int i10, Object obj, Object obj2) {
        s8.j.f("<this>", (t0) obj);
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    public abstract Object n();

    public abstract void o(s9.o oVar, Object obj, int i10);
}
