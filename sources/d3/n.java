package d3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n extends s8.k implements r8.c {
    public final /* synthetic */ a9.l Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(a9.l lVar, int i10) {
        super(1);
        this.Q = lVar;
        this.R = i10;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        Boolean valueOf = Boolean.valueOf(((c0) obj).V0(this.R));
        this.Q.Q = valueOf;
        return valueOf;
    }
}
