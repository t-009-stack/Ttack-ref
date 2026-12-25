package y3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j2 extends s8.k implements r8.a {
    public final /* synthetic */ int Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j2(Object obj, Object obj2, Object obj3, int i10) {
        super(0);
        this.Q = i10;
        this.R = obj;
        this.S = obj2;
        this.T = obj3;
    }

    @Override // r8.a
    public final Object a() {
        switch (this.Q) {
            case 0:
                a aVar = (a) this.R;
                aVar.removeOnAttachStateChangeListener((f3.d) this.S);
                b1.z zVar = (b1.z) this.T;
                s8.j.f("listener", zVar);
                f2.f.r(aVar).f8501a.remove(zVar);
                return c8.a0.f1343a;
            default:
                f2.f fVar = ((u9.e) this.R).f8848b;
                s8.j.c(fVar);
                return fVar.i(((u9.a) this.T).f8827h.f8900d, ((u9.j) this.S).a());
        }
    }
}
