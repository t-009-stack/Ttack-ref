package k2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5628a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5629b;

    public /* synthetic */ q(int i10, Object obj) {
        this.f5628a = i10;
        this.f5629b = obj;
    }

    public final void a() {
        switch (this.f5628a) {
            case 0:
                r rVar = (r) this.f5629b;
                rVar.A--;
                return;
            default:
                w2.t tVar = (w2.t) this.f5629b;
                tVar.f9178k--;
                return;
        }
    }

    public final void b() {
        switch (this.f5628a) {
            case 0:
                ((r) this.f5629b).A++;
                return;
            default:
                ((w2.t) this.f5629b).f9178k++;
                return;
        }
    }
}
