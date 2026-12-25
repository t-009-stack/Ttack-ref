package a8;

import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import java.security.SecureRandom;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d1 {

    /* renamed from: t, reason: collision with root package name */
    public static final byte[] f169t;

    /* renamed from: a, reason: collision with root package name */
    public final a f170a;

    /* renamed from: b, reason: collision with root package name */
    public final p f171b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f172c;

    /* renamed from: d, reason: collision with root package name */
    public final o f173d;
    public final b e;

    /* renamed from: f, reason: collision with root package name */
    public final ra.h f174f;

    /* renamed from: g, reason: collision with root package name */
    public u0 f175g;

    /* renamed from: h, reason: collision with root package name */
    public final long f176h;

    /* renamed from: i, reason: collision with root package name */
    public r f177i;

    /* renamed from: j, reason: collision with root package name */
    public t f178j;

    /* renamed from: k, reason: collision with root package name */
    public u f179k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f180l;

    /* renamed from: m, reason: collision with root package name */
    public final byte[] f181m;

    /* renamed from: n, reason: collision with root package name */
    public byte[] f182n;

    /* renamed from: o, reason: collision with root package name */
    public byte[] f183o;

    /* renamed from: p, reason: collision with root package name */
    public byte[] f184p;

    /* renamed from: q, reason: collision with root package name */
    public long f185q;

    /* renamed from: r, reason: collision with root package name */
    public long f186r;

    /* renamed from: s, reason: collision with root package name */
    public byte[] f187s;

    static {
        byte[] bytes = "HTK1".getBytes(a9.b.f263a);
        s8.j.e("getBytes(...)", bytes);
        f169t = bytes;
    }

    public d1(a aVar, p pVar, boolean z3, o oVar, b bVar) {
        ra.h hVar = new ra.h(f.f189a);
        s8.j.f("me", oVar);
        s8.j.f("node", bVar);
        this.f170a = aVar;
        this.f171b = pVar;
        this.f172c = z3;
        this.f173d = oVar;
        this.e = bVar;
        this.f174f = hVar;
        this.f176h = System.nanoTime();
        this.f181m = f2.g.p(hVar.L().V);
        this.f182n = new byte[0];
        this.f184p = new byte[0];
        this.f187s = new byte[0];
    }

    public static final byte[] a(byte[] bArr, d1 d1Var, String str) {
        byte[] p5;
        SecureRandom secureRandom = f.f189a;
        Charset charset = a9.b.f263a;
        byte[] bytes = "hardtack-link-1".getBytes(charset);
        s8.j.e("getBytes(...)", bytes);
        byte[] bArr2 = d1Var.f182n;
        byte[] bytes2 = str.getBytes(charset);
        s8.j.e("getBytes(...)", bytes2);
        byte[] l02 = d8.l.l0(bArr2, bytes2);
        byte[] bArr3 = new byte[32];
        na.a aVar = new na.a(new la.b());
        byte[] p8 = f2.g.p(bArr);
        if (bytes.length == 0) {
            p5 = null;
        } else {
            p5 = f2.g.p(bytes);
        }
        byte[] p10 = f2.g.p(l02);
        pa.a aVar2 = (pa.a) aVar.f6917c;
        byte[] e = aVar.e(f2.g.p(p5), f2.g.p(p8));
        aVar2.b(new h3.c(e, e.length));
        aVar.f6918d = f2.g.p(p10);
        aVar.f6916b = 0;
        aVar.e = new byte[aVar.f6915a];
        aVar.f(32, bArr3);
        return bArr3;
    }

    public static byte[] d(long j7) {
        byte b10;
        byte[] bArr = new byte[12];
        for (int i10 = 0; i10 < 12; i10++) {
            if (i10 < 4) {
                b10 = 0;
            } else {
                b10 = (byte) (j7 >>> ((i10 - 4) * 8));
            }
            bArr[i10] = b10;
        }
        return bArr;
    }

    public final byte[] b(boolean z3, byte[] bArr) {
        byte b10;
        byte[] bytes = "hardtack-hello-1".getBytes(a9.b.f263a);
        s8.j.e("getBytes(...)", bytes);
        byte[] l02 = d8.l.l0(bytes, this.f182n);
        if (z3) {
            b10 = 1;
        } else {
            b10 = 2;
        }
        return d8.l.l0(d8.l.l0(l02, new byte[]{b10}), bArr);
    }

    public final void c() {
        if (!this.f180l) {
            this.f180l = true;
            a aVar = this.f170a;
            aVar.c(null);
            aVar.b(null);
            aVar.close();
            u uVar = this.f179k;
            if (uVar != null) {
                uVar.a();
            }
        }
    }

    public final void e(a1 a1Var, byte[] bArr) {
        s8.j.f("body", bArr);
        int ordinal = a1Var.ordinal();
        byte[] bArr2 = this.f183o;
        if (bArr2 == null || this.f180l) {
            return;
        }
        SecureRandom secureRandom = f.f189a;
        byte[] a10 = f.a(true, bArr2, d(this.f185q), d8.l.l0(new byte[]{(byte) ordinal}, bArr));
        this.f185q++;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int min = Math.min(a10.length, 65535);
        byteArrayOutputStream.write(min >> 8);
        byteArrayOutputStream.write(min & 255);
        byteArrayOutputStream.write(a10, 0, min);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        s8.j.e("toByteArray(...)", byteArray);
        this.f170a.a(byteArray);
    }
}
