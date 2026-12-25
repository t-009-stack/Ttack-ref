package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z extends d {

    /* renamed from: i, reason: collision with root package name */
    public final a f5091i;

    public z(a aVar) {
        this.f5091i = aVar;
    }

    @Override // j1.d
    public final int i(int i10, int i11, u4.m mVar, v3.c1 c1Var, int i12) {
        int d02 = c1Var.d0(this.f5091i.f4929a);
        if (d02 != Integer.MIN_VALUE) {
            int i13 = i12 - d02;
            if (mVar == u4.m.Q) {
                return (i10 - i11) - i13;
            }
            return i13;
        }
        return 0;
    }

    @Override // j1.d
    public final Integer k(v3.c1 c1Var) {
        return Integer.valueOf(c1Var.d0(this.f5091i.f4929a));
    }
}
