package q9;

import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class o extends a {

    /* renamed from: a, reason: collision with root package name */
    public final m9.a f7767a;

    public o(m9.a aVar) {
        this.f7767a = aVar;
    }

    @Override // m9.a
    public void a(s9.o oVar, Object obj) {
        int h6 = h(obj);
        o9.e d10 = d();
        s8.j.f("descriptor", d10);
        s9.o a10 = oVar.a(d10);
        Iterator g5 = g(obj);
        for (int i10 = 0; i10 < h6; i10++) {
            a10.r(d(), i10, this.f7767a, g5.next());
        }
        a10.w(d10);
    }

    @Override // q9.a
    public void j(p9.a aVar, int i10, Object obj) {
        m(i10, obj, aVar.l(d(), i10, this.f7767a, null));
    }

    public abstract void m(int i10, Object obj, Object obj2);
}
