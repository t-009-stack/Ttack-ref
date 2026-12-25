package o1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h implements n1.q {

    /* renamed from: a, reason: collision with root package name */
    public final b f6990a;

    public h(b bVar) {
        this.f6990a = bVar;
    }

    @Override // n1.q
    public final int a() {
        return this.f6990a.m();
    }

    @Override // n1.q
    public final int b() {
        return Math.min(r1.m() - 1, ((f) d8.o.o0(this.f6990a.l().f7012a)).f6977a);
    }

    @Override // n1.q
    public final boolean c() {
        return !this.f6990a.l().f7012a.isEmpty();
    }

    @Override // n1.q
    public final int d() {
        int i10;
        b bVar = this.f6990a;
        if (bVar.l().f7012a.size() == 0) {
            return 0;
        }
        int C = f2.g.C(bVar.l());
        int i11 = bVar.l().f7013b + bVar.l().f7014c;
        if (i11 == 0 || (i10 = C / i11) < 1) {
            return 1;
        }
        return i10;
    }

    @Override // n1.q
    public final int e() {
        return Math.max(0, this.f6990a.e);
    }
}
