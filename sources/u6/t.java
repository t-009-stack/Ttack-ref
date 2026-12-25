package u6;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t implements r6.v {
    public final /* synthetic */ Class P;
    public final /* synthetic */ Class Q;
    public final /* synthetic */ r6.u R;

    public t(Class cls, Class cls2, r6.u uVar) {
        this.P = cls;
        this.Q = cls2;
        this.R = uVar;
    }

    @Override // r6.v
    public final r6.u create(r6.l lVar, y6.a aVar) {
        Class cls = aVar.f9927a;
        if (cls != this.P && cls != this.Q) {
            return null;
        }
        return this.R;
    }

    public final String toString() {
        return "Factory[type=" + this.Q.getName() + "+" + this.P.getName() + ",adapter=" + this.R + "]";
    }
}
