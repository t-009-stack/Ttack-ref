package n0;

import android.view.Surface;
import f0.v0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class h implements i0.a {
    public final /* synthetic */ k P;
    public final /* synthetic */ j Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ z.g S;
    public final /* synthetic */ z.g T;

    public /* synthetic */ h(k kVar, j jVar, int i10, z.g gVar, z.g gVar2) {
        this.P = kVar;
        this.Q = jVar;
        this.R = i10;
        this.S = gVar;
        this.T = gVar2;
    }

    @Override // i0.a
    /* renamed from: apply */
    public final q6.a mo0apply(Object obj) {
        boolean z3;
        j jVar = this.Q;
        Surface surface = (Surface) obj;
        k kVar = this.P;
        kVar.getClass();
        surface.getClass();
        try {
            jVar.d();
            l lVar = new l(surface, this.R, kVar.f6698g.f3225a, this.S, this.T);
            lVar.Z.Q.a(new f(jVar, 1), f2.g.w());
            if (jVar.f6692r == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            f2.c.m("Consumer can only be linked once.", z3);
            jVar.f6692r = lVar;
            return i0.i.c(lVar);
        } catch (v0 e) {
            return new i0.k(1, e);
        }
    }
}
