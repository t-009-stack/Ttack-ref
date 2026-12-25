package la;

import f2.h;
import ja.f;

/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d extends a {
    public d() {
        f2.a.m(this);
        f.a();
        reset();
    }

    @Override // wa.a
    public final wa.a a() {
        a aVar = new a(this);
        f2.a.m(aVar);
        f.a();
        return aVar;
    }

    @Override // ja.h
    public final String b() {
        return "SHA-512";
    }

    @Override // ja.h
    public final int c() {
        return 64;
    }

    @Override // ja.h
    public final int d(int i10, byte[] bArr) {
        m();
        h.d0(this.f6270f, i10, bArr);
        h.d0(this.f6271g, i10 + 8, bArr);
        h.d0(this.f6272h, i10 + 16, bArr);
        h.d0(this.f6273i, i10 + 24, bArr);
        h.d0(this.f6274j, i10 + 32, bArr);
        h.d0(this.f6275k, i10 + 40, bArr);
        h.d0(this.f6276l, i10 + 48, bArr);
        h.d0(this.f6277m, i10 + 56, bArr);
        reset();
        return 64;
    }

    @Override // wa.a
    public final void e(wa.a aVar) {
        l((d) aVar);
    }

    @Override // la.a, ja.h
    public final void reset() {
        super.reset();
        this.f6270f = 7640891576956012808L;
        this.f6271g = -4942790177534073029L;
        this.f6272h = 4354685564936845355L;
        this.f6273i = -6534734903238641935L;
        this.f6274j = 5840696475078001361L;
        this.f6275k = -7276294671716946913L;
        this.f6276l = 2270897969802886507L;
        this.f6277m = 6620516959819538809L;
    }
}
