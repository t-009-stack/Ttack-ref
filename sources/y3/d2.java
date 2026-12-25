package y3;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d2 {

    /* renamed from: a, reason: collision with root package name */
    public final f4.n f9689a;

    /* renamed from: b, reason: collision with root package name */
    public final y0.x f9690b;

    public d2(f4.r rVar, y0.k kVar) {
        this.f9689a = rVar.f3667d;
        this.f9690b = new y0.x(f4.r.j(4, rVar).size());
        List j7 = f4.r.j(4, rVar);
        int size = j7.size();
        for (int i10 = 0; i10 < size; i10++) {
            f4.r rVar2 = (f4.r) j7.get(i10);
            if (kVar.a(rVar2.f3669g)) {
                this.f9690b.a(rVar2.f3669g);
            }
        }
    }
}
