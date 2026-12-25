package i7;

import a1.p1;
import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final p1 f4853a;

    public b(int i10) {
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                this.f4853a = new p1(26, g7.a.f3920o);
                return;
            case Logger.VERBOSE /* 2 */:
                this.f4853a = new p1(26, g7.a.f3917l);
                return;
            default:
                this.f4853a = new p1(26, g7.a.f3918m);
                return;
        }
    }

    public int a(int i10, int i11, int i12, byte[] bArr, int i13) {
        int i14;
        int i15 = i11 + i12;
        if (i13 == 0) {
            i14 = 1;
        } else {
            i14 = 2;
        }
        int[] iArr = new int[i15 / i14];
        for (int i16 = 0; i16 < i15; i16++) {
            if (i13 == 0 || i16 % 2 == i13 - 1) {
                iArr[i16 / i14] = bArr[i16 + i10] & 255;
            }
        }
        try {
            int G = this.f4853a.G(i12 / i14, iArr);
            for (int i17 = 0; i17 < i11; i17++) {
                if (i13 == 0 || i17 % 2 == i13 - 1) {
                    bArr[i17 + i10] = (byte) iArr[i17 / i14];
                }
            }
            return G;
        } catch (g7.c unused) {
            throw a7.c.a();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0429, code lost:
    
        r15 = r0;
        r28 = r1;
        r20 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0756, code lost:
    
        if (r8.length() <= 0) goto L460;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0758, code lost:
    
        r7.j();
        ((java.lang.StringBuilder) r7.Q).append((java.lang.CharSequence) r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0762, code lost:
    
        if (r14 == false) goto L474;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0768, code lost:
    
        if (r12.contains(0) != false) goto L473;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x076e, code lost:
    
        if (r12.contains(4) == false) goto L466;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0775, code lost:
    
        if (r12.contains(1) != false) goto L472;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x077b, code lost:
    
        if (r12.contains(5) == false) goto L471;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x077e, code lost:
    
        r27 = 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x07a9, code lost:
    
        r22 = r7.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x07b3, code lost:
    
        if (r11.isEmpty() == false) goto L490;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x07b5, code lost:
    
        r11 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x07b6, code lost:
    
        r20 = new e7.d(r19, r22, r11, null, -1, -1, r27);
        r20.e = java.lang.Integer.valueOf(r28);
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x07cb, code lost:
    
        return r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0781, code lost:
    
        r27 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0784, code lost:
    
        r27 = 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x078b, code lost:
    
        if (r12.contains(0) != false) goto L486;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0791, code lost:
    
        if (r12.contains(4) == false) goto L479;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0798, code lost:
    
        if (r12.contains(1) != false) goto L485;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x079e, code lost:
    
        if (r12.contains(5) == false) goto L484;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x07a1, code lost:
    
        r27 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x07a4, code lost:
    
        r27 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x07a7, code lost:
    
        r27 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x03c2, code lost:
    
        throw a7.f.a();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:171:0x03b2. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:206:0x043f. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0418 A[LOOP:15: B:113:0x036e->B:128:0x0418, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0416 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public e7.d b(e7.b r30) {
        /*
            Method dump skipped, instructions count: 2064
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i7.b.b(e7.b):e7.d");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a A[Catch: c | f -> 0x0052, TryCatch #0 {c | f -> 0x0052, blocks: (B:10:0x0011, B:11:0x0026, B:13:0x002a, B:14:0x002d, B:16:0x0031, B:18:0x003b, B:20:0x0041, B:25:0x0046), top: B:9:0x0011 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public e7.d c(e7.b r9, java.util.Map r10) {
        /*
            r8 = this;
            k2.t0 r0 = new k2.t0
            r0.<init>(r9)
            r9 = 0
            e7.d r8 = r8.d(r0, r10)     // Catch: a7.c -> Lb a7.f -> Lf
            return r8
        Lb:
            r1 = move-exception
            r2 = r1
            r1 = r9
            goto L11
        Lf:
            r1 = move-exception
            r2 = r9
        L11:
            r0.j()     // Catch: java.lang.Throwable -> L52
            r0.f5674c = r9     // Catch: java.lang.Throwable -> L52
            r0.f5675d = r9     // Catch: java.lang.Throwable -> L52
            r9 = 1
            r0.f5672a = r9     // Catch: java.lang.Throwable -> L52
            r0.i()     // Catch: java.lang.Throwable -> L52
            r0.h()     // Catch: java.lang.Throwable -> L52
            java.lang.Object r9 = r0.f5673b     // Catch: java.lang.Throwable -> L52
            e7.b r9 = (e7.b) r9     // Catch: java.lang.Throwable -> L52
            r3 = 0
        L26:
            int r4 = r9.P     // Catch: java.lang.Throwable -> L52
            if (r3 >= r4) goto L46
            int r4 = r3 + 1
            r5 = r4
        L2d:
            int r6 = r9.Q     // Catch: java.lang.Throwable -> L52
            if (r5 >= r6) goto L44
            boolean r6 = r9.b(r3, r5)     // Catch: java.lang.Throwable -> L52
            boolean r7 = r9.b(r5, r3)     // Catch: java.lang.Throwable -> L52
            if (r6 == r7) goto L41
            r9.a(r5, r3)     // Catch: java.lang.Throwable -> L52
            r9.a(r3, r5)     // Catch: java.lang.Throwable -> L52
        L41:
            int r5 = r5 + 1
            goto L2d
        L44:
            r3 = r4
            goto L26
        L46:
            e7.d r8 = r8.d(r0, r10)     // Catch: java.lang.Throwable -> L52
            v7.e r9 = new v7.e     // Catch: java.lang.Throwable -> L52
            r9.<init>()     // Catch: java.lang.Throwable -> L52
            r8.f3081g = r9     // Catch: java.lang.Throwable -> L52
            return r8
        L52:
            if (r1 == 0) goto L55
            throw r1
        L55:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: i7.b.c(e7.b, java.util.Map):e7.d");
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x0379 A[LOOP:21: B:142:0x021e->B:171:0x0379, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0346 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public e7.d d(k2.t0 r24, java.util.Map r25) {
        /*
            Method dump skipped, instructions count: 912
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: i7.b.d(k2.t0, java.util.Map):e7.d");
    }
}
