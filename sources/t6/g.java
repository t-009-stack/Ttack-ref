package t6;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g extends r6.u {

    /* renamed from: a, reason: collision with root package name */
    public r6.u f8597a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f8598b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f8599c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r6.l f8600d;
    public final /* synthetic */ y6.a e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h f8601f;

    public g(h hVar, boolean z3, boolean z10, r6.l lVar, y6.a aVar) {
        this.f8601f = hVar;
        this.f8598b = z3;
        this.f8599c = z10;
        this.f8600d = lVar;
        this.e = aVar;
    }

    @Override // r6.u
    public final Object read(z6.b bVar) {
        if (this.f8598b) {
            bVar.U();
            return null;
        }
        r6.u uVar = this.f8597a;
        if (uVar == null) {
            uVar = this.f8600d.d(this.f8601f, this.e);
            this.f8597a = uVar;
        }
        return uVar.read(bVar);
    }

    @Override // r6.u
    public final void write(z6.c cVar, Object obj) {
        if (this.f8599c) {
            cVar.p();
            return;
        }
        r6.u uVar = this.f8597a;
        if (uVar == null) {
            uVar = this.f8600d.d(this.f8601f, this.e);
            this.f8597a = uVar;
        }
        uVar.write(cVar, obj);
    }
}
