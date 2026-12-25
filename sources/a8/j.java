package a8;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final i f209a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f210b;

    /* renamed from: c, reason: collision with root package name */
    public final long f211c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f212d;
    public final b e;

    public j(i iVar, byte[] bArr, long j7) {
        this.f209a = iVar;
        this.f210b = bArr;
        this.f211c = j7;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(1);
        byteArrayOutputStream.write(iVar.P);
        int i10 = 24;
        int Q = f2.h.Q(24, 0, -8);
        if (Q <= 24) {
            while (true) {
                byteArrayOutputStream.write((int) (j7 >> i10));
                if (i10 == Q) {
                    break;
                } else {
                    i10 -= 8;
                }
            }
        }
        byteArrayOutputStream.write(bArr, 0, bArr.length);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        s8.j.e("toByteArray(...)", byteArray);
        this.f212d = byteArray;
        byte[] copyOf = Arrays.copyOf(f.c(byteArray), 16);
        s8.j.e("copyOf(...)", copyOf);
        this.e = new b(copyOf);
    }

    public final g1 a() {
        if (this.f209a == i.S) {
            byte[] bArr = this.f210b;
            if (bArr.length >= 16) {
                byte[] copyOf = Arrays.copyOf(bArr, 16);
                s8.j.e("copyOf(...)", copyOf);
                if (copyOf.length == 16) {
                    return new g1(u8.b.G(copyOf));
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public final boolean b(long j7) {
        long j9;
        long j10 = this.f211c * 1000;
        long j11 = j7 - j10;
        if (this.f209a == i.R) {
            j9 = 86400000;
        } else {
            j9 = 259200000;
        }
        if (j11 < j9 && j10 - j7 < 86400000) {
            return true;
        }
        return false;
    }
}
