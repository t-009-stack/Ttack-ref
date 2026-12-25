package ac;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.CheckedInputStream;
import l5.a0;
import wb.f;
import wb.r;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final f f296a;

    /* renamed from: b, reason: collision with root package name */
    public long f297b;

    /* renamed from: c, reason: collision with root package name */
    public long f298c;

    /* renamed from: d, reason: collision with root package name */
    public long f299d;
    public long e;

    /* renamed from: f, reason: collision with root package name */
    public final a0 f300f;

    public a() {
        f fVar = new f();
        this.f297b = 0L;
        this.f298c = 0L;
        this.f299d = 0L;
        this.e = 0L;
        this.f296a = fVar;
        try {
            this.f300f = new xb.a(1);
        } catch (NoSuchAlgorithmException unused) {
            this.f300f = new xb.a(0);
        }
    }

    public final void a(long j7, long j9) {
        this.f297b += (3 + j7) & (-4);
        this.f298c += j9;
        this.f299d += f2.a.x(j9) + f2.a.x(j7);
        this.e = this.e + 1;
        if (this.f297b >= 0 && this.f298c >= 0 && ((f2.a.x(r5) + 1 + this.f299d + 7) & (-4)) <= 17179869184L) {
            if (((f2.a.x(this.e) + 1 + this.f299d + 7) & (-4)) + this.f297b + 12 + 12 >= 0) {
                ByteBuffer allocate = ByteBuffer.allocate(16);
                allocate.putLong(j7);
                allocate.putLong(j9);
                byte[] array = allocate.array();
                a0 a0Var = this.f300f;
                a0Var.getClass();
                a0Var.f(array, 0, array.length);
                return;
            }
        }
        throw this.f296a;
    }

    public final void b(InputStream inputStream) {
        CRC32 crc32 = new CRC32();
        crc32.update(0);
        CheckedInputStream checkedInputStream = new CheckedInputStream(inputStream, crc32);
        if (f2.a.j(checkedInputStream) == this.e) {
            a aVar = new a();
            for (long j7 = 0; j7 < this.e; j7++) {
                try {
                    aVar.a(f2.a.j(checkedInputStream), f2.a.j(checkedInputStream));
                    if (aVar.f297b > this.f297b || aVar.f298c > this.f298c || aVar.f299d > this.f299d) {
                        throw new IOException("XZ Index is corrupt");
                    }
                } catch (r unused) {
                    throw new IOException("XZ Index is corrupt");
                }
            }
            if (aVar.f297b == this.f297b && aVar.f298c == this.f298c && aVar.f299d == this.f299d && Arrays.equals(aVar.f300f.a(), this.f300f.a())) {
                DataInputStream dataInputStream = new DataInputStream(checkedInputStream);
                for (int x10 = (int) (3 & (4 - (((f2.a.x(this.e) + 1) + this.f299d) + 4))); x10 > 0; x10--) {
                    if (dataInputStream.readUnsignedByte() != 0) {
                        throw new IOException("XZ Index is corrupt");
                    }
                }
                long value = crc32.getValue();
                for (int i10 = 0; i10 < 4; i10++) {
                    if (((value >>> (i10 * 8)) & 255) != dataInputStream.readUnsignedByte()) {
                        throw new IOException("XZ Index is corrupt");
                    }
                }
                return;
            }
            throw new IOException("XZ Index is corrupt");
        }
        throw new IOException("XZ Block Header or the start of XZ Index is corrupt");
    }
}
