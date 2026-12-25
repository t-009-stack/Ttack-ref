package y4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f extends s8.k implements r8.c {
    public final /* synthetic */ w Q;
    public final /* synthetic */ r8.a R;
    public final /* synthetic */ z S;
    public final /* synthetic */ String T;
    public final /* synthetic */ u4.m U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(w wVar, r8.a aVar, z zVar, String str, u4.m mVar) {
        super(1);
        this.Q = wVar;
        this.R = aVar;
        this.S = zVar;
        this.T = str;
        this.U = mVar;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        w wVar = this.Q;
        wVar.f9909g0.addView(wVar, wVar.f9910h0);
        wVar.l(this.R, this.S, this.T, this.U);
        return new c.b(16, wVar);
    }
}
