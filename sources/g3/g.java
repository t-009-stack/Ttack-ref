package g3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public final c f3840a;

    /* renamed from: b, reason: collision with root package name */
    public final c f3841b;

    /* renamed from: c, reason: collision with root package name */
    public final c f3842c;

    /* renamed from: d, reason: collision with root package name */
    public final float[] f3843d;

    public g(c cVar, c cVar2, c cVar3, float[] fArr) {
        this.f3840a = cVar;
        this.f3841b = cVar2;
        this.f3842c = cVar3;
        this.f3843d = fArr;
    }

    public long a(long j7) {
        float h6 = f3.s.h(j7);
        float g5 = f3.s.g(j7);
        float e = f3.s.e(j7);
        float d10 = f3.s.d(j7);
        c cVar = this.f3841b;
        long d11 = cVar.d(h6, g5, e);
        float intBitsToFloat = Float.intBitsToFloat((int) (d11 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (d11 & 4294967295L));
        float e10 = cVar.e(h6, g5, e);
        float[] fArr = this.f3843d;
        if (fArr != null) {
            intBitsToFloat *= fArr[0];
            intBitsToFloat2 *= fArr[1];
            e10 *= fArr[2];
        }
        float f10 = intBitsToFloat;
        float f11 = intBitsToFloat2;
        return this.f3842c.f(f10, f11, e10, d10, this.f3840a);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public g(g3.c r9, g3.c r10, int r11) {
        /*
            r8 = this;
            long r0 = r9.f3812b
            long r2 = g3.b.f3807a
            boolean r0 = g3.b.a(r0, r2)
            if (r0 == 0) goto Lf
            g3.c r0 = g3.j.a(r9)
            goto L10
        Lf:
            r0 = r9
        L10:
            long r4 = r10.f3812b
            boolean r1 = g3.b.a(r4, r2)
            if (r1 == 0) goto L1d
            g3.c r1 = g3.j.a(r10)
            goto L1e
        L1d:
            r1 = r10
        L1e:
            r4 = 3
            if (r11 != r4) goto L69
            long r5 = r9.f3812b
            boolean r11 = g3.b.a(r5, r2)
            long r5 = r10.f3812b
            boolean r2 = g3.b.a(r5, r2)
            if (r11 == 0) goto L32
            if (r2 == 0) goto L32
            goto L69
        L32:
            if (r11 != 0) goto L36
            if (r2 == 0) goto L69
        L36:
            if (r11 == 0) goto L39
            goto L3a
        L39:
            r9 = r10
        L3a:
            g3.q r9 = (g3.q) r9
            g3.s r9 = r9.f3854d
            float[] r3 = g3.j.e
            if (r11 == 0) goto L47
            float[] r11 = r9.a()
            goto L48
        L47:
            r11 = r3
        L48:
            if (r2 == 0) goto L4e
            float[] r3 = r9.a()
        L4e:
            r9 = 0
            r2 = r11[r9]
            r5 = r3[r9]
            float r2 = r2 / r5
            r5 = 1
            r6 = r11[r5]
            r7 = r3[r5]
            float r6 = r6 / r7
            r7 = 2
            r11 = r11[r7]
            r3 = r3[r7]
            float r11 = r11 / r3
            float[] r3 = new float[r4]
            r3[r9] = r2
            r3[r5] = r6
            r3[r7] = r11
            goto L6a
        L69:
            r3 = 0
        L6a:
            r8.<init>(r10, r0, r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g3.g.<init>(g3.c, g3.c, int):void");
    }
}
