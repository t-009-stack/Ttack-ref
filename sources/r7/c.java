package r7;

import a7.j;
import a7.p;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final e7.b f7992a;

    /* renamed from: b, reason: collision with root package name */
    public final p f7993b;

    /* renamed from: c, reason: collision with root package name */
    public final p f7994c;

    /* renamed from: d, reason: collision with root package name */
    public final p f7995d;
    public final p e;

    /* renamed from: f, reason: collision with root package name */
    public final int f7996f;

    /* renamed from: g, reason: collision with root package name */
    public final int f7997g;

    /* renamed from: h, reason: collision with root package name */
    public final int f7998h;

    /* renamed from: i, reason: collision with root package name */
    public final int f7999i;

    public c(e7.b bVar, p pVar, p pVar2, p pVar3, p pVar4) {
        boolean z3 = pVar == null || pVar2 == null;
        boolean z10 = pVar3 == null || pVar4 == null;
        if (z3 && z10) {
            throw j.a();
        }
        if (z3) {
            pVar = new p(0.0f, pVar3.f157b);
            pVar2 = new p(0.0f, pVar4.f157b);
        } else if (z10) {
            int i10 = bVar.P;
            pVar3 = new p(i10 - 1, pVar.f157b);
            pVar4 = new p(i10 - 1, pVar2.f157b);
        }
        this.f7992a = bVar;
        this.f7993b = pVar;
        this.f7994c = pVar2;
        this.f7995d = pVar3;
        this.e = pVar4;
        this.f7996f = (int) Math.min(pVar.f156a, pVar2.f156a);
        this.f7997g = (int) Math.max(pVar3.f156a, pVar4.f156a);
        this.f7998h = (int) Math.min(pVar.f157b, pVar3.f157b);
        this.f7999i = (int) Math.max(pVar2.f157b, pVar4.f157b);
    }

    public c(c cVar) {
        this.f7992a = cVar.f7992a;
        this.f7993b = cVar.f7993b;
        this.f7994c = cVar.f7994c;
        this.f7995d = cVar.f7995d;
        this.e = cVar.e;
        this.f7996f = cVar.f7996f;
        this.f7997g = cVar.f7997g;
        this.f7998h = cVar.f7998h;
        this.f7999i = cVar.f7999i;
    }
}
