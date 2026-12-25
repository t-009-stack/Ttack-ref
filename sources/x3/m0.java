package x3;

import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m0 implements v3.o0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9358a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f9359b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map f9360c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r8.c f9361d;
    public final /* synthetic */ r8.c e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n0 f9362f;

    public m0(int i10, int i11, Map map, r8.c cVar, r8.c cVar2, n0 n0Var) {
        this.f9358a = i10;
        this.f9359b = i11;
        this.f9360c = map;
        this.f9361d = cVar;
        this.e = cVar2;
        this.f9362f = n0Var;
    }

    @Override // v3.o0
    public final int a() {
        return this.f9359b;
    }

    @Override // v3.o0
    public final int b() {
        return this.f9358a;
    }

    @Override // v3.o0
    public final Map d() {
        return this.f9360c;
    }

    @Override // v3.o0
    public final void e() {
        this.e.g(this.f9362f.f9363a0);
    }

    @Override // v3.o0
    public final r8.c f() {
        return this.f9361d;
    }
}
