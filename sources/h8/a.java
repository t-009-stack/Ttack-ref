package h8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class a implements f {
    public final g P;

    public a(g gVar) {
        this.P = gVar;
    }

    @Override // h8.h
    public /* bridge */ f C(g gVar) {
        return f2.f.m(this, gVar);
    }

    @Override // h8.h
    public final /* bridge */ h G(h hVar) {
        return f2.f.H(this, hVar);
    }

    @Override // h8.f
    public final g getKey() {
        return this.P;
    }

    @Override // h8.h
    public /* bridge */ h l(g gVar) {
        return f2.f.D(this, gVar);
    }

    @Override // h8.h
    public final Object n(Object obj, r8.e eVar) {
        return eVar.e(obj, this);
    }
}
