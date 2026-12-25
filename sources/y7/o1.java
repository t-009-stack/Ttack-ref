package y7;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o1 {

    /* renamed from: a, reason: collision with root package name */
    public final r f10122a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10123b;

    /* renamed from: c, reason: collision with root package name */
    public final String f10124c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f10125d;
    public final v0 e;

    /* renamed from: f, reason: collision with root package name */
    public final List f10126f;

    /* renamed from: g, reason: collision with root package name */
    public final long f10127g;

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0063, code lost:
    
        if (r16 > r18) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x006e, code lost:
    
        if (r5 > r15) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0079, code lost:
    
        if (r15 > r5) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0082, code lost:
    
        if (r5[r13] > r5[r14]) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public o1(y7.r r22, int r23, java.lang.String r24, y7.v0 r25, boolean r26) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y7.o1.<init>(y7.r, int, java.lang.String, y7.v0, boolean):void");
    }

    public final o1 a(int i10) {
        if (i10 >= this.f10123b) {
            return this;
        }
        v0 v0Var = new v0();
        v0 v0Var2 = this.e;
        int i11 = v0Var2.f10233f;
        for (int i12 = 0; i12 < i11; i12++) {
            byte b10 = v0Var2.e[i12];
            if (b10 <= i10) {
                v0Var.a(v0Var2.f10230b[i12], v0Var2.f10231c[i12], v0Var2.f10232d[i12], b10, v0Var2.f10229a[i12]);
            }
        }
        return new o1(this.f10122a, i10, this.f10124c, v0Var, this.f10125d);
    }
}
