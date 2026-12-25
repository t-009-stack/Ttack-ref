package k2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c0 extends r1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f5542b = 1;

    /* renamed from: c, reason: collision with root package name */
    public final Object f5543c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(r8.a aVar) {
        super(aVar);
        f fVar = f.V;
        this.f5543c = fVar;
    }

    @Override // k2.r1
    public final s1 a(Object obj) {
        boolean z3;
        boolean z10;
        switch (this.f5542b) {
            case 0:
                if (obj == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                return new s1(this, obj, z3, null, true);
            default:
                if (obj == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                return new s1(this, obj, z10, (p2) this.f5543c, true);
        }
    }

    @Override // k2.r1
    public x2 b() {
        switch (this.f5542b) {
            case 0:
                return (d0) this.f5543c;
            default:
                return super.b();
        }
    }

    public c0(r8.c cVar) {
        super(new f.c(20));
        this.f5543c = new d0(cVar);
    }
}
