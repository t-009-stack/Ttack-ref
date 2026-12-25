package v3;

import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d0 implements o0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9010a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f9011b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f9012c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r8.c f9013d;
    public final /* synthetic */ e0 e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j0 f9014f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r8.c f9015g;

    public d0(int i10, int i11, Map map, r8.c cVar, e0 e0Var, j0 j0Var, r8.c cVar2) {
        this.f9010a = i10;
        this.f9011b = i11;
        this.f9012c = map;
        this.f9013d = cVar;
        this.e = e0Var;
        this.f9014f = j0Var;
        this.f9015g = cVar2;
    }

    @Override // v3.o0
    public final int a() {
        return this.f9011b;
    }

    @Override // v3.o0
    public final int b() {
        return this.f9010a;
    }

    @Override // v3.o0
    public final Map d() {
        return this.f9012c;
    }

    @Override // v3.o0
    public final void e() {
        x3.r rVar;
        x3.f0 f0Var = this.f9014f.P;
        boolean o10 = this.e.o();
        r8.c cVar = this.f9015g;
        if (o10 && (rVar = f0Var.v0.f9444c.H0) != null) {
            cVar.g(rVar.f9363a0);
        } else {
            cVar.g(f0Var.v0.f9444c.f9363a0);
        }
    }

    @Override // v3.o0
    public final r8.c f() {
        return this.f9013d;
    }
}
