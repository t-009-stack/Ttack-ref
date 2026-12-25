package b8;

import com.github.luben.zstd.ZstdInputStreamNoFinalizer;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.SequenceInputStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.zip.CRC32;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final m f1034a;

    /* renamed from: b, reason: collision with root package name */
    public final long f1035b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f1036c;

    /* renamed from: d, reason: collision with root package name */
    public final w0 f1037d;
    public long e;

    /* renamed from: f, reason: collision with root package name */
    public InputStream f1038f;

    /* renamed from: g, reason: collision with root package name */
    public byte[] f1039g;

    /* renamed from: h, reason: collision with root package name */
    public int f1040h;

    /* renamed from: i, reason: collision with root package name */
    public long f1041i;

    public x(m mVar, long j7, boolean z3) {
        long j9;
        int i10;
        byte b10;
        long j10;
        s8.j.f("file", mVar);
        this.f1034a = mVar;
        this.f1035b = j7;
        this.f1036c = z3;
        w0 w0Var = null;
        if (!z3) {
            byte[] e = mVar.e(j7, 1036);
            if (e.length >= 24) {
                byte b11 = e[12];
                int i11 = ((b11 & 255) + 1) * 4;
                int i12 = i11 + 12;
                byte b12 = e[13];
                if (b11 != 0 && i12 <= e.length && (b12 & 63) == 0) {
                    int[] iArr = {64, 128};
                    int i13 = 14;
                    for (int i14 = 0; i14 < 2; i14++) {
                        if ((iArr[i14] & b12) != 0) {
                            while (i13 < i12 && e[i13] < 0) {
                                i13++;
                            }
                            i13++;
                        }
                    }
                    int i15 = i11 + 8;
                    if (i13 + 3 <= i15 && e[i13] == 33 && e[i13 + 1] == 1 && (b10 = e[(i10 = i13 + 2)]) >= 0 && b10 < 41) {
                        CRC32 crc32 = new CRC32();
                        crc32.update(e, 12, i11 - 4);
                        if (crc32.getValue() == d1.l(e, i15, 4, e.length)) {
                            byte[] copyOf = Arrays.copyOf(e, i12);
                            s8.j.e("copyOf(...)", copyOf);
                            byte b13 = e[i10];
                            if (b13 == 40) {
                                j10 = 4294967295L;
                            } else {
                                j10 = ((b13 & 1) | 2) << ((b13 / 2) + 11);
                            }
                            w0Var = new w0(j10, copyOf, i12, i10);
                        }
                    }
                }
            }
        }
        this.f1037d = w0Var;
        if (w0Var != null) {
            j9 = w0Var.f1030a;
        } else {
            j9 = 0;
        }
        this.e = Math.min(65536L, j9);
        this.f1039g = new byte[65536];
        this.f1041i = -1L;
    }

    public final void a(long j7) {
        long j9 = this.f1041i;
        if (j9 < 0) {
            j9 = 2147483639;
        }
        if (j9 > 8388608) {
            j9 = Math.max(Math.min(j7, 8388608L), Math.min(this.f1039g.length * 2, j9));
        }
        this.f1039g = d1.o((int) j9, this.f1039g);
    }

    public final long b(long j7, int i10) {
        int i11 = this.f1040h;
        if (j7 > i11) {
            return -1L;
        }
        return d1.l(this.f1039g, (int) j7, i10, i11);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005c A[Catch: all -> 0x0047, OutOfMemoryError -> 0x004b, RuntimeException -> 0x004d, IOException -> 0x0050, a1 -> 0x0053, TryCatch #3 {RuntimeException -> 0x004d, blocks: (B:10:0x0027, B:12:0x002b, B:14:0x0031, B:16:0x0039, B:17:0x0058, B:19:0x005c, B:21:0x0060, B:23:0x0067, B:25:0x006c, B:26:0x006f, B:28:0x0075, B:29:0x0082, B:31:0x009d, B:33:0x00a3, B:34:0x00aa, B:36:0x007f, B:38:0x00ab), top: B:9:0x0027, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0067 A[Catch: all -> 0x0047, OutOfMemoryError -> 0x004b, RuntimeException -> 0x004d, IOException -> 0x0050, a1 -> 0x0053, TryCatch #3 {RuntimeException -> 0x004d, blocks: (B:10:0x0027, B:12:0x002b, B:14:0x0031, B:16:0x0039, B:17:0x0058, B:19:0x005c, B:21:0x0060, B:23:0x0067, B:25:0x006c, B:26:0x006f, B:28:0x0075, B:29:0x0082, B:31:0x009d, B:33:0x00a3, B:34:0x00aa, B:36:0x007f, B:38:0x00ab), top: B:9:0x0027, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(long r19) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b8.x.c(long):void");
    }

    public final void d() {
        InputStream inputStream = this.f1038f;
        if (inputStream == null) {
            return;
        }
        this.f1038f = null;
        try {
            inputStream.close();
        } catch (IOException unused) {
        }
    }

    public final InputStream e() {
        InputStream lVar;
        InputStream sVar;
        int nextInt;
        long j7;
        boolean z3 = this.f1036c;
        long j9 = this.f1035b;
        m mVar = this.f1034a;
        if (z3) {
            mVar.getClass();
            sVar = new ZstdInputStreamNoFinalizer(new l(j9, mVar));
        } else {
            w0 w0Var = this.f1037d;
            if (w0Var != null) {
                long j10 = this.e;
                int i10 = w0Var.f1031b;
                s8.j.f("file", mVar);
                byte[] bArr = (byte[]) w0Var.f1033d;
                byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                s8.j.e("copyOf(...)", copyOf);
                int i11 = w0Var.f1032c;
                Iterator it = new x8.b(0, 40, 1).iterator();
                do {
                    x8.c cVar = (x8.c) it;
                    if (cVar.R) {
                        nextInt = cVar.nextInt();
                        if (nextInt == 40) {
                            j7 = 4294967295L;
                        } else {
                            j7 = ((nextInt & 1) | 2) << ((nextInt / 2) + 11);
                        }
                    } else {
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                } while (j7 < j10);
                copyOf[i11] = (byte) nextInt;
                new CRC32().update(copyOf, 12, i10 - 16);
                for (int i12 = 0; i12 < 4; i12++) {
                    copyOf[(i10 - 4) + i12] = (byte) (r1.getValue() >> (i12 * 8));
                }
                lVar = new SequenceInputStream(new ByteArrayInputStream(copyOf), new l(j9 + copyOf.length, mVar));
            } else {
                mVar.getClass();
                lVar = new l(j9, mVar);
            }
            sVar = new wb.s(new BufferedInputStream(lVar, 65536));
        }
        this.f1038f = sVar;
        int i13 = this.f1040h;
        if (i13 > 0) {
            int min = Math.min(i13, 65536);
            byte[] bArr2 = new byte[min];
            while (i13 > 0) {
                int read = sVar.read(bArr2, 0, Math.min(i13, min));
                if (read > 0) {
                    i13 -= read;
                } else {
                    throw new a1("cluster ends early", (Exception) null);
                }
            }
        }
        return sVar;
    }
}
