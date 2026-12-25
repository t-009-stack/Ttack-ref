package f1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j extends j8.i implements r8.e {
    public final /* synthetic */ int T = 0;
    public s8.r U;
    public int V;
    public final /* synthetic */ float W;
    public Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ v1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(float f10, k kVar, m2 m2Var, h8.c cVar) {
        super(2, cVar);
        this.W = f10;
        this.Y = kVar;
        this.Z = m2Var;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((j) m(cVar, xVar)).o(c8.a0.f1343a);
            default:
                return ((j) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new j(this.W, (k) this.Y, (m2) this.Z, cVar);
            default:
                return new j((g1.f) this.X, this.W, (r8.c) this.Y, this.Z, cVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x007d, code lost:
    
        if (r1 == r8) goto L23;
     */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, s8.r] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, s8.r] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, s8.r] */
    /* JADX WARN: Type inference failed for: r4v3, types: [g1.c] */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f1.j.o(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(g1.f fVar, float f10, r8.c cVar, v1 v1Var, h8.c cVar2) {
        super(2, cVar2);
        this.X = fVar;
        this.W = f10;
        this.Y = cVar;
        this.Z = v1Var;
    }
}
