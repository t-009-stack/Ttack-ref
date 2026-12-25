package pa;

import h3.c;
import ja.h;
import java.util.Hashtable;

/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public Object f7606a;

    /* renamed from: b, reason: collision with root package name */
    public int f7607b;

    /* renamed from: c, reason: collision with root package name */
    public int f7608c;

    /* renamed from: d, reason: collision with root package name */
    public wa.a f7609d;
    public wa.a e;

    /* renamed from: f, reason: collision with root package name */
    public byte[] f7610f;

    /* renamed from: g, reason: collision with root package name */
    public byte[] f7611g;

    static {
        Hashtable hashtable = new Hashtable();
        hashtable.put("GOST3411", 32);
        hashtable.put("MD2", 16);
        hashtable.put("MD4", 64);
        hashtable.put("MD5", 64);
        hashtable.put("RIPEMD128", 64);
        hashtable.put("RIPEMD160", 64);
        hashtable.put("SHA-1", 64);
        hashtable.put("SHA-224", 64);
        hashtable.put("SHA-256", 64);
        hashtable.put("SHA-384", 128);
        hashtable.put("SHA-512", 128);
        hashtable.put("Tiger", 64);
        hashtable.put("Whirlpool", 64);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [ja.h, java.lang.Object] */
    public final int a(byte[] bArr) {
        ?? r02 = this.f7606a;
        byte[] bArr2 = this.f7611g;
        int i10 = this.f7608c;
        r02.d(i10, bArr2);
        wa.a aVar = this.e;
        if (aVar != null) {
            ((wa.a) r02).e(aVar);
            r02.update(bArr2, i10, r02.c());
        } else {
            r02.update(bArr2, 0, bArr2.length);
        }
        int d10 = r02.d(0, bArr);
        while (i10 < bArr2.length) {
            bArr2[i10] = 0;
            i10++;
        }
        wa.a aVar2 = this.f7609d;
        if (aVar2 != null) {
            ((wa.a) r02).e(aVar2);
            return d10;
        }
        byte[] bArr3 = this.f7610f;
        r02.update(bArr3, 0, bArr3.length);
        return d10;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [ja.h, java.lang.Object] */
    public final void b(c cVar) {
        byte[] bArr = this.f7611g;
        byte[] bArr2 = this.f7610f;
        ?? r22 = this.f7606a;
        r22.reset();
        byte[] bArr3 = (byte[]) cVar.Q;
        int length = bArr3.length;
        int i10 = this.f7608c;
        if (length > i10) {
            r22.update(bArr3, 0, length);
            r22.d(0, bArr2);
            length = this.f7607b;
        } else {
            System.arraycopy(bArr3, 0, bArr2, 0, length);
        }
        while (length < bArr2.length) {
            bArr2[length] = 0;
            length++;
        }
        System.arraycopy(bArr2, 0, bArr, 0, i10);
        for (int i11 = 0; i11 < i10; i11++) {
            bArr2[i11] = (byte) (bArr2[i11] ^ 54);
        }
        for (int i12 = 0; i12 < i10; i12++) {
            bArr[i12] = (byte) (bArr[i12] ^ 92);
        }
        wa.a a10 = ((wa.a) r22).a();
        this.e = a10;
        ((h) a10).update(bArr, 0, i10);
        r22.update(bArr2, 0, bArr2.length);
        this.f7609d = ((wa.a) r22).a();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [ja.h, java.lang.Object] */
    public final void c(byte[] bArr, int i10, int i11) {
        this.f7606a.update(bArr, i10, i11);
    }
}
