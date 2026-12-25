package l1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class h implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ h(int i10, Object obj) {
        this.P = i10;
        this.Q = obj;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [o9.e, java.lang.Object] */
    @Override // r8.c
    public final Object g(Object obj) {
        Integer num = (Integer) obj;
        switch (this.P) {
            case 0:
                num.intValue();
                return this.Q;
            default:
                int intValue = num.intValue();
                StringBuilder sb2 = new StringBuilder();
                ?? r22 = this.Q;
                sb2.append(r22.e(intValue));
                sb2.append(": ");
                sb2.append(r22.j(intValue).b());
                return sb2.toString();
        }
    }
}
