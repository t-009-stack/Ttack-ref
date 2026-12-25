package a1;

import b1.s1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h0 extends s8.k implements r8.f {
    public final /* synthetic */ r8.c Q;
    public final /* synthetic */ s1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(r8.c cVar, s1 s1Var) {
        super(3);
        this.Q = cVar;
        this.R = s1Var;
    }

    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        long j7;
        v3.p0 p0Var = (v3.p0) obj;
        v3.c1 e = ((v3.m0) obj2).e(((u4.a) obj3).f8670a);
        if (p0Var.o()) {
            if (!((Boolean) this.Q.g(this.R.f668d.getValue())).booleanValue()) {
                j7 = 0;
                return p0Var.x0((int) (j7 >> 32), (int) (4294967295L & j7), d8.w.P, new g0(e, 0));
            }
        }
        j7 = (e.P << 32) | (e.Q & 4294967295L);
        return p0Var.x0((int) (j7 >> 32), (int) (4294967295L & j7), d8.w.P, new g0(e, 0));
    }
}
