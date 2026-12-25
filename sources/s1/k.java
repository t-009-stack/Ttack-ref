package s1;

import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class k implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ d2.h1 Q;

    public /* synthetic */ k(d2.h1 h1Var, int i10) {
        this.P = i10;
        this.Q = h1Var;
    }

    @Override // r8.a
    public final Object a() {
        int i10 = this.P;
        d2.h1 h1Var = this.Q;
        switch (i10) {
            case 0:
                AtomicLong atomicLong = h1Var.f2689d;
                long andIncrement = atomicLong.getAndIncrement();
                while (andIncrement == 0) {
                    andIncrement = atomicLong.getAndIncrement();
                }
                return Long.valueOf(andIncrement);
            default:
                AtomicLong atomicLong2 = h1Var.f2689d;
                long andIncrement2 = atomicLong2.getAndIncrement();
                while (andIncrement2 == 0) {
                    andIncrement2 = atomicLong2.getAndIncrement();
                }
                return Long.valueOf(andIncrement2);
        }
    }
}
