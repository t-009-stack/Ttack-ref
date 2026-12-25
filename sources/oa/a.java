package oa;

import f2.g;
import ja.f;
import ja.h;
import la.d;
import wa.e;

/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: c, reason: collision with root package name */
    public static final byte[] f7134c = e.a("HPKE-v1");

    /* renamed from: a, reason: collision with root package name */
    public final na.a f7135a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7136b;

    public a(short s10) {
        h bVar;
        if (s10 != 1) {
            if (s10 != 2) {
                if (s10 == 3) {
                    bVar = new d();
                } else {
                    throw new IllegalArgumentException("invalid kdf id");
                }
            } else {
                bVar = new la.a();
                f2.a.m(bVar);
                f.a();
                bVar.reset();
            }
        } else {
            bVar = new la.b();
        }
        this.f7135a = new na.a(bVar);
        this.f7136b = bVar.c();
    }

    public final byte[] a(byte[] bArr, byte[] bArr2, String str, byte[] bArr3, int i10) {
        byte[] p5;
        if (i10 <= 65536) {
            short s10 = (short) i10;
            byte[] r4 = g.r(g.t(new byte[]{(byte) (s10 >>> 8), (byte) s10}, f7134c, bArr2, e.a(str)), bArr3);
            byte[] p8 = g.p(bArr);
            if (r4 == null) {
                p5 = new byte[0];
            } else {
                p5 = g.p(r4);
            }
            na.a aVar = this.f7135a;
            pa.a aVar2 = (pa.a) aVar.f6917c;
            byte[] p10 = g.p(p8);
            aVar2.b(new h3.c(p10, p10.length));
            aVar.f6918d = g.p(p5);
            aVar.f6916b = 0;
            aVar.e = new byte[aVar.f6915a];
            byte[] bArr4 = new byte[i10];
            aVar.f(i10, bArr4);
            return bArr4;
        }
        throw new IllegalArgumentException("Expand length cannot be larger than 2^16");
    }

    public final byte[] b(byte[] bArr, byte[] bArr2, String str, byte[] bArr3) {
        if (bArr == null) {
            bArr = new byte[this.f7136b];
        }
        return this.f7135a.e(bArr, g.t(f7134c, bArr2, e.a(str), bArr3));
    }
}
