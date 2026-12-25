package na;

import d8.l;
import f2.f;
import f2.g;
import h3.c;
import ja.h;
import ra.i;
import s8.j;
import wa.e;

/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public int f6915a;

    /* renamed from: b, reason: collision with root package name */
    public int f6916b;

    /* renamed from: c, reason: collision with root package name */
    public Object f6917c;

    /* renamed from: d, reason: collision with root package name */
    public Object f6918d;
    public Object e;

    /* JADX WARN: Type inference failed for: r0v0, types: [pa.a, java.lang.Object] */
    public a(h hVar) {
        int g5 = hVar.g();
        ?? obj = new Object();
        obj.f7606a = hVar;
        int c10 = hVar.c();
        obj.f7607b = c10;
        obj.f7608c = g5;
        obj.f7610f = new byte[g5];
        obj.f7611g = new byte[g5 + c10];
        this.f6917c = obj;
        this.f6915a = hVar.c();
    }

    public byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] r4 = g.r(e.a("KEM"), new byte[]{(byte) 0, (byte) 32});
        return ((oa.a) this.e).a(((oa.a) this.e).b(null, r4, "eae_prk", bArr), r4, "shared_secret", bArr2, this.f6915a);
    }

    public byte[] b(f fVar) {
        return g.p(((i) fVar).V);
    }

    public int c(long j7) {
        int i10 = this.f6915a + 1;
        long[] jArr = (long[]) this.f6917c;
        int length = jArr.length;
        if (i10 > length) {
            int i11 = length * 2;
            long[] jArr2 = new long[i11];
            int[] iArr = new int[i11];
            l.U(jArr, jArr2, 0, 0, jArr.length);
            l.W(0, 0, 14, (int[]) this.f6918d, iArr);
            this.f6917c = jArr2;
            this.f6918d = iArr;
        }
        int i12 = this.f6915a;
        this.f6915a = i12 + 1;
        int length2 = ((int[]) this.e).length;
        if (this.f6916b >= length2) {
            int i13 = length2 * 2;
            int[] iArr2 = new int[i13];
            int i14 = 0;
            while (i14 < i13) {
                int i15 = i14 + 1;
                iArr2[i14] = i15;
                i14 = i15;
            }
            l.W(0, 0, 14, (int[]) this.e, iArr2);
            this.e = iArr2;
        }
        int i16 = this.f6916b;
        int[] iArr3 = (int[]) this.e;
        this.f6916b = iArr3[i16];
        long[] jArr3 = (long[]) this.f6917c;
        jArr3[i12] = j7;
        ((int[]) this.f6918d)[i12] = i16;
        iArr3[i16] = i12;
        while (i12 > 0) {
            int i17 = ((i12 + 1) >> 1) - 1;
            if (j.h(jArr3[i17], j7) <= 0) {
                break;
            }
            g(i17, i12);
            i12 = i17;
        }
        return i16;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [ja.h, java.lang.Object] */
    public void d() {
        pa.a aVar = (pa.a) this.f6917c;
        int i10 = this.f6916b;
        int i11 = this.f6915a;
        int i12 = (i10 / i11) + 1;
        if (i12 < 256) {
            if (i10 != 0) {
                aVar.c((byte[]) this.e, 0, i11);
            }
            byte[] bArr = (byte[]) this.f6918d;
            aVar.c(bArr, 0, bArr.length);
            aVar.f7606a.f((byte) i12);
            aVar.a((byte[]) this.e);
            return;
        }
        throw new RuntimeException("HKDF cannot generate more than 255 blocks of HashLen size");
    }

    public byte[] e(byte[] bArr, byte[] bArr2) {
        int i10 = this.f6915a;
        pa.a aVar = (pa.a) this.f6917c;
        if (bArr == null) {
            aVar.b(new c(new byte[i10], i10));
        } else {
            aVar.b(new c(bArr, bArr.length));
        }
        aVar.c(bArr2, 0, bArr2.length);
        byte[] bArr3 = new byte[i10];
        aVar.a(bArr3);
        return bArr3;
    }

    public void f(int i10, byte[] bArr) {
        int i11 = this.f6916b;
        int i12 = i11 + i10;
        int i13 = this.f6915a;
        if (i12 <= i13 * 255) {
            if (i11 % i13 == 0) {
                d();
            }
            int i14 = this.f6916b % i13;
            int min = Math.min(i13 - i14, i10);
            System.arraycopy((byte[]) this.e, i14, bArr, 0, min);
            this.f6916b += min;
            int i15 = i10 - min;
            while (i15 > 0) {
                d();
                int min2 = Math.min(i13, i15);
                System.arraycopy((byte[]) this.e, 0, bArr, min, min2);
                this.f6916b += min2;
                i15 -= min2;
                min += min2;
            }
            return;
        }
        throw new RuntimeException("HKDF may only be used for 255 * HashLen bytes of output");
    }

    public void g(int i10, int i11) {
        long[] jArr = (long[]) this.f6917c;
        int[] iArr = (int[]) this.f6918d;
        int[] iArr2 = (int[]) this.e;
        long j7 = jArr[i10];
        jArr[i10] = jArr[i11];
        jArr[i11] = j7;
        int i12 = iArr[i10];
        int i13 = iArr[i11];
        iArr[i10] = i13;
        iArr[i11] = i12;
        iArr2[i13] = i10;
        iArr2[i12] = i11;
    }
}
