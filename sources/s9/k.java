package s9;

import c8.a0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k extends j8.h implements r8.f {
    public int R;
    public /* synthetic */ c8.b S;
    public final /* synthetic */ m T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(m mVar, h8.c cVar) {
        super(3, cVar);
        this.T = mVar;
    }

    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        k kVar = new k(this.T, (h8.c) obj3);
        kVar.S = (c8.b) obj;
        return kVar.o(a0.f1343a);
    }

    @Override // j8.a
    public final Object o(Object obj) {
        m mVar = this.T;
        f3.g gVar = mVar.f8519a;
        c8.b bVar = this.S;
        i8.a aVar = i8.a.P;
        int i10 = this.R;
        if (i10 != 0) {
            if (i10 == 1) {
                za.b.H(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            za.b.H(obj);
            byte w10 = gVar.w();
            if (w10 == 1) {
                return mVar.d(true);
            }
            if (w10 == 0) {
                return mVar.d(false);
            }
            if (w10 == 6) {
                this.S = null;
                this.R = 1;
                obj = m.a(mVar, bVar, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (w10 == 8) {
                    return mVar.c();
                }
                f3.g.n(gVar, "Can't begin reading element, unexpected token", 0, 6);
                throw null;
            }
        }
        return (r9.l) obj;
    }
}
