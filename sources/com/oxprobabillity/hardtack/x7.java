package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class x7 extends j8.i implements r8.e {
    public int T;
    public final /* synthetic */ long U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x7(long j7, h8.c cVar) {
        super(2, cVar);
        this.U = j7;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        return ((x7) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        return new x7(this.U, cVar);
    }

    @Override // j8.a
    public final Object o(Object obj) {
        i8.a aVar = i8.a.P;
        int i10 = this.T;
        if (i10 != 0) {
            if (i10 == 1) {
                za.b.H(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            za.b.H(obj);
            long max = Math.max(1000L, (this.U - System.currentTimeMillis()) + 500);
            this.T = 1;
            if (d9.z.g(max, this) == aVar) {
                return aVar;
            }
        }
        b8.f1479p = null;
        b8 b8Var = b8.f1465a;
        b8.r();
        return c8.a0.f1343a;
    }
}
