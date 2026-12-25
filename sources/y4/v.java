package y4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v extends s8.k implements r8.a {
    public final /* synthetic */ s8.t Q;
    public final /* synthetic */ w R;
    public final /* synthetic */ u4.k S;
    public final /* synthetic */ long T;
    public final /* synthetic */ long U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(s8.t tVar, w wVar, u4.k kVar, long j7, long j9) {
        super(0);
        this.Q = tVar;
        this.R = wVar;
        this.S = kVar;
        this.T = j7;
        this.U = j9;
    }

    @Override // r8.a
    public final Object a() {
        w wVar = this.R;
        this.Q.P = wVar.getPositionProvider().t(this.S, this.T, wVar.getParentLayoutDirection(), this.U);
        return c8.a0.f1343a;
    }
}
