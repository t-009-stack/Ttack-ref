package la;

import f2.h;
import ja.f;

/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c extends a {
    @Override // wa.a
    public final wa.a a() {
        a aVar = new a(this);
        f2.a.m(aVar);
        f.a();
        return aVar;
    }

    @Override // ja.h
    public final String b() {
        return "SHA-384";
    }

    @Override // ja.h
    public final int c() {
        return 48;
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
        reset();
        return 48;
    }

    @Override // wa.a
    public final void e(wa.a aVar) {
        l((c) aVar);
    }

    @Override // la.a, ja.h
    public final void reset() {
        super.reset();
        this.f6270f = -3766243637369397544L;
        this.f6271g = 7105036623409894663L;
        this.f6272h = -7973340178411365097L;
        this.f6273i = 1526699215303891257L;
        this.f6274j = 7436329637833083697L;
        this.f6275k = -8163818279084223215L;
        this.f6276l = -2662702644619276377L;
        this.f6277m = 5167115440072839076L;
    }
}
