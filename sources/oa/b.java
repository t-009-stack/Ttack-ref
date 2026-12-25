package oa;

import a8.o0;
import b1.e2;
import b2.s;
import f2.g;
import ja.d;
import ja.f;
import java.security.SecureRandom;
import java.util.Arrays;
import ra.h;
import ra.i;
import wa.e;

/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final na.a f7137a;

    /* renamed from: b, reason: collision with root package name */
    public final a f7138b = new a(1);

    /* renamed from: c, reason: collision with root package name */
    public final short f7139c;

    /* JADX WARN: Type inference failed for: r0v1, types: [na.a, java.lang.Object] */
    public b() {
        ?? obj = new Object();
        obj.e = new a((short) 1);
        obj.f6918d = new h3.c(7, false);
        obj.f6915a = 32;
        obj.f6916b = 32;
        h3.c cVar = new h3.c(24, false);
        obj.f6917c = cVar;
        SecureRandom b10 = f.b();
        cVar.Q = b10 == null ? f.b() : b10;
        ((d) f.f5500c.get()).getClass();
        this.f7137a = obj;
        this.f7139c = (short) 32;
    }

    public final e2 a(byte[] bArr, byte[] bArr2) {
        boolean equals = Arrays.equals((byte[]) null, (byte[]) null);
        if ((!equals) == (!Arrays.equals((byte[]) null, (byte[]) null))) {
            if (equals) {
                byte[] t3 = g.t(e.a("HPKE"), new byte[]{(byte) 0, (byte) 32}, new byte[]{(byte) 0, (byte) 1}, new byte[]{(byte) 0, (byte) 3});
                a aVar = this.f7138b;
                byte[] s10 = g.s(new byte[]{0}, aVar.b(null, t3, "psk_id_hash", null), aVar.b(null, t3, "info_hash", bArr2));
                byte[] b10 = aVar.b(bArr, t3, "secret", null);
                return new e2(new o0(this.f7138b.a(b10, t3, "key", s10, this.f7139c), this.f7138b.a(b10, t3, "base_nonce", s10, 12)), aVar, aVar.a(b10, t3, "exp", s10, aVar.f7136b), t3);
            }
            throw new IllegalArgumentException("PSK input provided when not needed");
        }
        throw new IllegalArgumentException("Inconsistent PSK inputs");
    }

    public final c b(i iVar, byte[] bArr) {
        na.a aVar = this.f7137a;
        h hVar = new h((SecureRandom) ((h3.c) aVar.f6917c).Q);
        s sVar = new s(25, hVar.L(), hVar);
        h3.c cVar = (h3.c) aVar.f6918d;
        cVar.n((f2.f) sVar.R);
        byte[] bArr2 = new byte[cVar.k()];
        cVar.g(iVar, bArr2);
        byte[] b10 = aVar.b((f2.f) sVar.Q);
        byte[][] bArr3 = {aVar.a(bArr2, g.r(b10, g.p(iVar.V))), b10};
        return new c(a(bArr3[0], bArr), bArr3[1]);
    }
}
