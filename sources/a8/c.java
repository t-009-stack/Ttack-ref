package a8;

import java.security.SecureRandom;
import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c {

    /* renamed from: g, reason: collision with root package name */
    public static final byte[] f159g;

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f160a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f161b;

    /* renamed from: c, reason: collision with root package name */
    public final long f162c;

    /* renamed from: d, reason: collision with root package name */
    public final String f163d;
    public final byte[] e;

    /* renamed from: f, reason: collision with root package name */
    public final g1 f164f;

    static {
        byte[] bytes = "hardtack-card-1".getBytes(a9.b.f263a);
        s8.j.e("getBytes(...)", bytes);
        f159g = bytes;
    }

    public c(byte[] bArr, byte[] bArr2, long j7, String str, byte[] bArr3) {
        this.f160a = bArr;
        this.f161b = bArr2;
        this.f162c = j7;
        this.f163d = str;
        this.e = bArr3;
        SecureRandom secureRandom = f.f189a;
        byte[] bytes = "hardtack-user-1".getBytes(a9.b.f263a);
        s8.j.e("getBytes(...)", bytes);
        byte[] copyOf = Arrays.copyOf(f.c(bytes, bArr), 16);
        s8.j.e("copyOf(...)", copyOf);
        this.f164f = new g1(u8.b.G(copyOf));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            if (Arrays.equals(this.e, ((c) obj).e)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.e);
    }
}
