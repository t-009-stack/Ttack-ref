package v3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r1 extends s8.k implements r8.e {
    public final /* synthetic */ int Q;
    public final /* synthetic */ m[] R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r1(m[] mVarArr, int i10) {
        super(2);
        this.Q = i10;
        this.R = mVarArr;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.Q) {
            case 0:
                return Float.valueOf(x.d((b1) obj, true, this.R, ((Number) obj2).floatValue()));
            default:
                return Float.valueOf(x.d((b1) obj, false, this.R, ((Number) obj2).floatValue()));
        }
    }
}
