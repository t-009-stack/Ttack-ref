package a8;

import java.security.MessageDigest;
import java.security.SecureRandom;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final SecureRandom f189a = new SecureRandom();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [ra.a, java.lang.Object, ja.a] */
    public static byte[] a(boolean z3, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        qa.a aVar = new qa.a();
        h3.c cVar = new h3.c(bArr, bArr.length);
        ?? obj = new Object();
        obj.R = cVar;
        obj.Q = f2.g.p(bArr2);
        obj.P = null;
        aVar.d(z3, obj);
        byte[] bArr4 = new byte[aVar.c(bArr3.length)];
        aVar.a(aVar.f(bArr3, bArr4, bArr3.length), bArr4);
        return bArr4;
    }

    public static byte[] b(ra.h hVar, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        s8.j.f("key", hVar);
        s8.j.f("info", bArr2);
        try {
            oa.b bVar = new oa.b();
            ra.i L = hVar.L();
            na.a aVar = bVar.f7137a;
            aVar.getClass();
            if (bArr.length == aVar.f6916b) {
                if (bArr.length == 32) {
                    ra.i iVar = new ra.i(bArr);
                    h3.c cVar = (h3.c) aVar.f6918d;
                    cVar.n(hVar);
                    byte[] bArr5 = new byte[cVar.k()];
                    cVar.g(iVar, bArr5);
                    return ((o0) bVar.a(aVar.a(bArr5, f2.g.r(bArr, aVar.b(L))), bArr2).P).b(bArr3, bArr4, bArr4.length, false);
                }
                throw new IllegalArgumentException("'buf' must have length 32");
            }
            throw new IllegalArgumentException("'pkEncoded' has invalid length");
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] c(byte[]... bArr) {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        s8.j.c(messageDigest);
        for (byte[] bArr2 : bArr) {
            messageDigest.update(bArr2);
        }
        byte[] digest = messageDigest.digest();
        s8.j.e("run(...)", digest);
        return digest;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0099 A[Catch: Exception -> 0x00ab, TryCatch #0 {Exception -> 0x00ab, blocks: (B:5:0x000a, B:7:0x002c, B:9:0x0042, B:11:0x004d, B:17:0x0099, B:24:0x00a3, B:25:0x00aa, B:26:0x0073, B:29:0x0080, B:31:0x0055, B:34:0x005c, B:39:0x006e), top: B:4:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a3 A[Catch: Exception -> 0x00ab, TryCatch #0 {Exception -> 0x00ab, blocks: (B:5:0x000a, B:7:0x002c, B:9:0x0042, B:11:0x004d, B:17:0x0099, B:24:0x00a3, B:25:0x00aa, B:26:0x0073, B:29:0x0080, B:31:0x0055, B:34:0x005c, B:39:0x006e), top: B:4:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0073 A[Catch: Exception -> 0x00ab, TryCatch #0 {Exception -> 0x00ab, blocks: (B:5:0x000a, B:7:0x002c, B:9:0x0042, B:11:0x004d, B:17:0x0099, B:24:0x00a3, B:25:0x00aa, B:26:0x0073, B:29:0x0080, B:31:0x0055, B:34:0x005c, B:39:0x006e), top: B:4:0x000a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean d(byte[] r13, byte[] r14, byte[] r15) {
        /*
            Method dump skipped, instructions count: 181
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a8.f.d(byte[], byte[], byte[]):boolean");
    }
}
