package d2;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o1 extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public int U;
    public final /* synthetic */ v1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o1(v1 v1Var, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.V = v1Var;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.T) {
            case 0:
                long j7 = ((e3.b) obj).f3041a;
                return new o1(this.V, (h8.c) obj2, 0).o(c8.a0.f1343a);
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((o1) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            default:
                return ((o1) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new o1(this.V, cVar, 0);
            case BuildConfig.VERSION_CODE /* 1 */:
                return new o1(this.V, cVar, 1);
            default:
                return new o1(this.V, cVar, 2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:191:0x0048, code lost:
    
        if (r8 == r1) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x040a, code lost:
    
        if (r6.s(r45) == r1) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x02cf, code lost:
    
        if (r0 == r1) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object, i1.a] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r46) {
        /*
            Method dump skipped, instructions count: 1080
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d2.o1.o(java.lang.Object):java.lang.Object");
    }
}
