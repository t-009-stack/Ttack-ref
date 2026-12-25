package y7;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l {

    /* renamed from: b, reason: collision with root package name */
    public static final y f10066b = new Object();

    /* renamed from: a, reason: collision with root package name */
    public Object f10067a;

    public l(int i10) {
        this.f10067a = new byte[i10];
    }

    public static final int c(byte[] bArr, k kVar, int i10) {
        return bArr[kVar.f10049b + i10] & 255;
    }

    public k a(k kVar) {
        if (kVar.a() == 0) {
            return new k((byte[]) this.f10067a, 0, 0);
        }
        try {
            ya.b bVar = new ya.b(new ByteArrayInputStream(kVar.f10048a, kVar.f10049b, kVar.a()));
            int i10 = 0;
            while (true) {
                try {
                    byte[] bArr = (byte[]) this.f10067a;
                    if (i10 == bArr.length) {
                        if (i10 < 67108864) {
                            byte[] copyOf = Arrays.copyOf(bArr, Math.max(i10 * 2, (int) Math.min(kVar.a() * 6, 67108864L)));
                            s8.j.e("copyOf(...)", copyOf);
                            this.f10067a = copyOf;
                        } else {
                            throw new a("brotli", 1);
                        }
                    }
                    byte[] bArr2 = (byte[]) this.f10067a;
                    int read = bVar.read(bArr2, i10, bArr2.length - i10);
                    if (read >= 0) {
                        i10 += read;
                    } else {
                        if (i10 != 0) {
                            k kVar2 = new k((byte[]) this.f10067a, 0, i10);
                            bVar.close();
                            return kVar2;
                        }
                        throw new a("brotli", 1);
                    }
                } finally {
                }
            }
        } catch (IOException unused) {
            throw new a("brotli", 1);
        } catch (IllegalStateException unused2) {
            throw new a("brotli", 1);
        } catch (IndexOutOfBoundsException unused3) {
            throw new a("brotli", 1);
        }
    }

    public int b() {
        return ((k2.o0) this.f10067a).f5617b / 2;
    }

    public l() {
        this.f10067a = new k2.o0(64, 2);
    }
}
