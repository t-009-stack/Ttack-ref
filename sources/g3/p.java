package g3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p extends s8.k implements r8.c {
    public final /* synthetic */ int Q;
    public final /* synthetic */ q R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(q qVar, int i10) {
        super(1);
        this.Q = i10;
        this.R = qVar;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        switch (this.Q) {
            case 0:
                double doubleValue = ((Number) obj).doubleValue();
                return Double.valueOf(this.R.f3863n.c(f2.e.j(doubleValue, r8.e, r8.f3855f)));
            default:
                return Double.valueOf(f2.e.j(this.R.f3860k.c(((Number) obj).doubleValue()), r8.e, r8.f3855f));
        }
    }
}
