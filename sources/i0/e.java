package i0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class e implements z4.j {
    public final /* synthetic */ int P;
    public final /* synthetic */ q6.a Q;

    public /* synthetic */ e(q6.a aVar, int i10) {
        this.P = i10;
        this.Q = aVar;
    }

    @Override // z4.j
    public final Object b(z4.i iVar) {
        switch (this.P) {
            case 0:
                h0.a w10 = f2.g.w();
                q6.a aVar = this.Q;
                i.f(false, aVar, iVar, w10);
                return "nonCancellationPropagating[" + aVar + "]";
            default:
                a3.a aVar2 = new a3.a(14, iVar);
                h0.a w11 = f2.g.w();
                q6.a aVar3 = this.Q;
                aVar3.a(aVar2, w11);
                return "transformVoidFuture [" + aVar3 + "]";
        }
    }
}
