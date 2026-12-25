package g4;

import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final long f3887a;

    /* renamed from: b, reason: collision with root package name */
    public final long f3888b;

    /* renamed from: c, reason: collision with root package name */
    public final long f3889c;

    /* renamed from: d, reason: collision with root package name */
    public final long f3890d;
    public final long e;

    /* renamed from: f, reason: collision with root package name */
    public final float[] f3891f;

    /* renamed from: g, reason: collision with root package name */
    public final n1.d f3892g;

    public c(long j7, long j9, long j10, long j11, long j12, float[] fArr, n1.d dVar) {
        this.f3887a = j7;
        this.f3888b = j9;
        this.f3889c = j10;
        this.f3890d = j11;
        this.e = j12;
        this.f3891f = fArr;
        this.f3892g = dVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 1
            if (r6 != r7) goto L5
            goto L65
        L5:
            r1 = 0
            if (r7 == 0) goto L66
            java.lang.Class<g4.c> r2 = g4.c.class
            java.lang.Class r3 = r7.getClass()
            if (r2 == r3) goto L11
            goto L66
        L11:
            g4.c r7 = (g4.c) r7
            long r2 = r6.f3887a
            long r4 = r7.f3887a
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L1c
            goto L66
        L1c:
            long r2 = r6.f3888b
            long r4 = r7.f3888b
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L25
            goto L66
        L25:
            long r2 = r6.e
            long r4 = r7.e
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L2e
            goto L66
        L2e:
            long r2 = r6.f3889c
            long r4 = r7.f3889c
            boolean r2 = u4.j.a(r2, r4)
            if (r2 != 0) goto L39
            goto L66
        L39:
            long r2 = r6.f3890d
            long r4 = r7.f3890d
            boolean r2 = u4.j.a(r2, r4)
            if (r2 != 0) goto L44
            goto L66
        L44:
            float[] r2 = r7.f3891f
            float[] r3 = r6.f3891f
            if (r3 != 0) goto L50
            if (r2 != 0) goto L4e
            r2 = r0
            goto L57
        L4e:
            r2 = r1
            goto L57
        L50:
            if (r2 != 0) goto L53
            goto L4e
        L53:
            boolean r2 = r3.equals(r2)
        L57:
            if (r2 != 0) goto L5a
            goto L66
        L5a:
            n1.d r6 = r6.f3892g
            n1.d r7 = r7.f3892g
            boolean r6 = r6.equals(r7)
            if (r6 != 0) goto L65
            goto L66
        L65:
            return r0
        L66:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: g4.c.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i10;
        int g5 = a1.a.g(this.f3890d, a1.a.g(this.f3889c, a1.a.g(this.e, a1.a.g(this.f3888b, Long.hashCode(this.f3887a) * 31, 31), 31), 31), 31);
        float[] fArr = this.f3891f;
        if (fArr != null) {
            i10 = Arrays.hashCode(fArr);
        } else {
            i10 = 0;
        }
        return this.f3892g.hashCode() + ((g5 + i10) * 31);
    }
}
