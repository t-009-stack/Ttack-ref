package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class c implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ y2.i Q;

    public /* synthetic */ c(y2.i iVar, int i10) {
        this.P = i10;
        this.Q = iVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                return Integer.valueOf(this.Q.a(0, ((Integer) obj).intValue()));
            default:
                return new u4.j((0 << 32) | (4294967295L & this.Q.a(0, (int) (((u4.l) obj).f8678a & 4294967295L))));
        }
    }
}
