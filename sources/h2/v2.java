package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v2 implements f3.t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4403a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4404b;

    public /* synthetic */ v2(int i10, Object obj) {
        this.f4403a = i10;
        this.f4404b = obj;
    }

    @Override // f3.t
    public final long a() {
        switch (this.f4403a) {
            case 0:
                w2 w2Var = (w2) this.f4404b;
                long a10 = w2Var.f4418i0.a();
                if (a10 == 16) {
                    f5 f5Var = (f5) x3.l.h(w2Var, h5.f4164a);
                    if (f5Var != null) {
                        long j7 = f5Var.f4128a;
                        if (j7 != 16) {
                            return j7;
                        }
                    }
                    return ((f3.s) x3.l.h(w2Var, s0.f4347a)).f3588a;
                }
                return a10;
            default:
                return ((i5) this.f4404b).f4191c;
        }
    }
}
