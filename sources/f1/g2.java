package f1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class g2 extends s8.a implements r8.e {
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g2(int i10, Object obj, Class cls, String str, String str2, int i11, int i12) {
        super(i10, i11, cls, obj, str, str2);
        this.W = i12;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.W) {
            case 0:
                long j7 = ((u4.q) obj).f8684a;
                j2 j2Var = (j2) this.P;
                d9.z.r(j2Var.f3382z0.c(), null, null, new h2(j2Var, j7, null, 1), 3);
                return c8.a0.f1343a;
            default:
                int intValue = ((Number) obj2).intValue();
                ((s2.d) this.P).d(intValue, (k2.r) obj);
                return c8.a0.f1343a;
        }
    }
}
