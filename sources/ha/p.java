package ha;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f4514a;

    /* renamed from: b, reason: collision with root package name */
    public int f4515b;

    /* renamed from: c, reason: collision with root package name */
    public int f4516c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f4517d;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public p f4518f;

    /* renamed from: g, reason: collision with root package name */
    public p f4519g;

    public p() {
        this.f4514a = new byte[8192];
        this.e = true;
        this.f4517d = false;
    }

    public final p a() {
        p pVar = this.f4518f;
        if (pVar == this) {
            pVar = null;
        }
        p pVar2 = this.f4519g;
        s8.j.c(pVar2);
        pVar2.f4518f = this.f4518f;
        p pVar3 = this.f4518f;
        s8.j.c(pVar3);
        pVar3.f4519g = this.f4519g;
        this.f4518f = null;
        this.f4519g = null;
        return pVar;
    }

    public final void b(p pVar) {
        s8.j.f("segment", pVar);
        pVar.f4519g = this;
        pVar.f4518f = this.f4518f;
        p pVar2 = this.f4518f;
        s8.j.c(pVar2);
        pVar2.f4519g = pVar;
        this.f4518f = pVar;
    }

    public final p c() {
        this.f4517d = true;
        return new p(this.f4514a, this.f4515b, this.f4516c, true);
    }

    public final void d(p pVar, int i10) {
        s8.j.f("sink", pVar);
        if (pVar.e) {
            int i11 = pVar.f4516c;
            int i12 = i11 + i10;
            if (i12 > 8192) {
                if (!pVar.f4517d) {
                    int i13 = pVar.f4515b;
                    if (i12 - i13 <= 8192) {
                        byte[] bArr = pVar.f4514a;
                        d8.l.X(bArr, 0, i13, bArr, i11, 2);
                        pVar.f4516c -= pVar.f4515b;
                        pVar.f4515b = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            byte[] bArr2 = pVar.f4514a;
            int i14 = pVar.f4516c;
            int i15 = this.f4515b;
            d8.l.R(i14, i15, i15 + i10, this.f4514a, bArr2);
            pVar.f4516c += i10;
            this.f4515b += i10;
            return;
        }
        throw new IllegalStateException("only owner can write");
    }

    public p(byte[] bArr, int i10, int i11, boolean z3) {
        s8.j.f("data", bArr);
        this.f4514a = bArr;
        this.f4515b = i10;
        this.f4516c = i11;
        this.f4517d = z3;
        this.e = false;
    }
}
