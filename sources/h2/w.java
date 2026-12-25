package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w implements g9.g {
    public final /* synthetic */ int P;
    public final /* synthetic */ w2.p Q;

    public /* synthetic */ w(w2.p pVar, int i10) {
        this.P = i10;
        this.Q = pVar;
    }

    @Override // g9.g
    public final Object k(Object obj, h8.c cVar) {
        switch (this.P) {
            case 0:
                h1.j jVar = (h1.j) obj;
                boolean z3 = jVar instanceof h1.h;
                w2.p pVar = this.Q;
                if (z3) {
                    pVar.add(jVar);
                } else if (jVar instanceof h1.i) {
                    pVar.remove(((h1.i) jVar).f4039a);
                } else if (jVar instanceof h1.d) {
                    pVar.add(jVar);
                } else if (jVar instanceof h1.e) {
                    pVar.remove(((h1.e) jVar).f4038a);
                } else if (jVar instanceof h1.m) {
                    pVar.add(jVar);
                } else if (jVar instanceof h1.n) {
                    pVar.remove(((h1.n) jVar).f4043a);
                } else if (jVar instanceof h1.l) {
                    pVar.remove(((h1.l) jVar).f4041a);
                }
                return c8.a0.f1343a;
            default:
                h1.j jVar2 = (h1.j) obj;
                boolean z10 = jVar2 instanceof h1.m;
                w2.p pVar2 = this.Q;
                if (z10) {
                    pVar2.add(jVar2);
                } else if (jVar2 instanceof h1.n) {
                    pVar2.remove(((h1.n) jVar2).f4043a);
                } else if (jVar2 instanceof h1.l) {
                    pVar2.remove(((h1.l) jVar2).f4041a);
                } else if (jVar2 instanceof h1.b) {
                    pVar2.add(jVar2);
                } else if (jVar2 instanceof h1.c) {
                    pVar2.remove(((h1.c) jVar2).f4037a);
                } else if (jVar2 instanceof h1.a) {
                    pVar2.remove(((h1.a) jVar2).f4036a);
                }
                return c8.a0.f1343a;
        }
    }
}
