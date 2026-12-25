package y4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a extends s8.k implements r8.c {
    public final /* synthetic */ int Q;
    public final /* synthetic */ u R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(u uVar, int i10) {
        super(1);
        this.Q = i10;
        this.R = uVar;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        switch (this.Q) {
            case 0:
                u uVar = this.R;
                uVar.show();
                return new c.b(15, uVar);
            default:
                u uVar2 = this.R;
                if (uVar2.U.f9898a) {
                    uVar2.T.a();
                }
                return c8.a0.f1343a;
        }
    }
}
