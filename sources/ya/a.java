package ya;

import java.io.ByteArrayInputStream;
import x3.j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: d, reason: collision with root package name */
    public ByteArrayInputStream f10358d;
    public boolean e;

    /* renamed from: f, reason: collision with root package name */
    public long f10359f;

    /* renamed from: g, reason: collision with root package name */
    public int f10360g;

    /* renamed from: h, reason: collision with root package name */
    public int f10361h;

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f10355a = new byte[4160];

    /* renamed from: b, reason: collision with root package name */
    public final int[] f10356b = new int[1040];

    /* renamed from: c, reason: collision with root package name */
    public final j1 f10357c = new Object();

    /* renamed from: i, reason: collision with root package name */
    public int f10362i = 0;

    public static void a(a aVar, boolean z3) {
        if (aVar.e) {
            int i10 = ((aVar.f10361h << 2) + ((aVar.f10360g + 7) >> 3)) - 8;
            int i11 = aVar.f10362i;
            if (i10 <= i11) {
                if (z3 && i10 != i11) {
                    throw new RuntimeException("Unused bytes after end");
                }
                return;
            }
            throw new RuntimeException("Read after end");
        }
    }

    public static void b(a aVar) {
        int i10 = aVar.f10360g;
        if (i10 >= 32) {
            int[] iArr = aVar.f10356b;
            aVar.f10361h = aVar.f10361h + 1;
            aVar.f10359f = (iArr[r3] << 32) | (aVar.f10359f >>> 32);
            aVar.f10360g = i10 - 32;
        }
    }

    public static int c(a aVar) {
        int i10;
        if (aVar.e) {
            i10 = (aVar.f10362i + 3) >> 2;
        } else {
            i10 = 1024;
        }
        return i10 - aVar.f10361h;
    }

    public static int d(a aVar, int i10) {
        b(aVar);
        long j7 = aVar.f10359f;
        int i11 = aVar.f10360g;
        int i12 = ((int) (j7 >>> i11)) & ((1 << i10) - 1);
        aVar.f10360g = i11 + i10;
        return i12;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0036, code lost:
    
        r7.e = true;
        r7.f10362i = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003b, code lost:
    
        r2 = r2 + 3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void e(ya.a r7) {
        /*
            int r0 = r7.f10361h
            byte[] r1 = r7.f10355a
            r2 = 1015(0x3f7, float:1.422E-42)
            if (r0 > r2) goto La
            goto L7d
        La:
            boolean r2 = r7.e
            if (r2 == 0) goto L1e
            int r7 = c(r7)
            r0 = -2
            if (r7 < r0) goto L16
            goto L7d
        L16:
            ya.c r7 = new ya.c
            java.lang.String r0 = "No more input"
            r7.<init>(r0)
            throw r7
        L1e:
            int r0 = r0 << 2
            int r2 = 4096 - r0
            r3 = 0
            java.lang.System.arraycopy(r1, r0, r1, r3, r2)
            r7.f10361h = r3
        L28:
            r0 = 4096(0x1000, float:5.74E-42)
            if (r2 >= r0) goto L49
            java.io.ByteArrayInputStream r0 = r7.f10358d     // Catch: java.io.IOException -> L40
            int r4 = 4096 - r2
            int r0 = r0.read(r1, r2, r4)     // Catch: java.io.IOException -> L40
            if (r0 > 0) goto L3e
            r0 = 1
            r7.e = r0     // Catch: java.io.IOException -> L40
            r7.f10362i = r2     // Catch: java.io.IOException -> L40
            int r2 = r2 + 3
            goto L49
        L3e:
            int r2 = r2 + r0
            goto L28
        L40:
            r7 = move-exception
            ya.c r0 = new ya.c
            java.lang.String r1 = "Failed to read input"
            r0.<init>(r1, r7)
            throw r0
        L49:
            x3.j1 r7 = r7.f10357c
            int r0 = r2 >> 2
        L4d:
            if (r3 >= r0) goto L7d
            java.lang.Object r1 = r7.f9350b
            int[] r1 = (int[]) r1
            java.lang.Object r2 = r7.f9349a
            byte[] r2 = (byte[]) r2
            int r4 = r3 * 4
            r5 = r2[r4]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r6 = r4 + 1
            r6 = r2[r6]
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r6 = r6 << 8
            r5 = r5 | r6
            int r6 = r4 + 2
            r6 = r2[r6]
            r6 = r6 & 255(0xff, float:3.57E-43)
            int r6 = r6 << 16
            r5 = r5 | r6
            int r4 = r4 + 3
            r2 = r2[r4]
            r2 = r2 & 255(0xff, float:3.57E-43)
            int r2 = r2 << 24
            r2 = r2 | r5
            r1[r3] = r2
            int r3 = r3 + 1
            goto L4d
        L7d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ya.a.e(ya.a):void");
    }
}
