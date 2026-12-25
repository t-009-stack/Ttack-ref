package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class td extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public int U;
    public final /* synthetic */ boolean V;
    public Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public td(h1.k kVar, h1.m mVar, boolean z3, d1.f fVar, h8.c cVar) {
        super(2, cVar);
        this.T = 2;
        this.W = kVar;
        this.X = mVar;
        this.V = z3;
        this.Y = fVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((td) m(cVar, xVar)).o(c8.a0.f1343a);
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((td) m(cVar, xVar)).o(c8.a0.f1343a);
            case Logger.VERBOSE /* 2 */:
                return ((td) m(cVar, xVar)).o(c8.a0.f1343a);
            default:
                return ((td) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new td((d9.b1) this.W, (y7.g) this.X, (y7.o1) this.Y, this.V, cVar, 0);
            case BuildConfig.VERSION_CODE /* 1 */:
                return new td((t3) this.W, (String) this.X, (String) this.Y, this.V, cVar, 1);
            case Logger.VERBOSE /* 2 */:
                return new td((h1.k) this.W, (h1.m) this.X, this.V, (d1.f) this.Y, cVar);
            default:
                return new td((k2.z0) this.X, this.V, (h1.k) this.Y, cVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x008d, code lost:
    
        if (r3.a(r9, r16) == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0080, code lost:
    
        if (d9.z.g(r10, r16) == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x012c, code lost:
    
        if (r2.v(r16) == r1) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:?, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0121, code lost:
    
        if (d9.z.z(r7, r10, r16) == r1) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x010f, code lost:
    
        if (r7.o(r16) == r1) goto L75;
     */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.td.o(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ td(Object obj, Object obj2, Object obj3, boolean z3, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.W = obj;
        this.X = obj2;
        this.Y = obj3;
        this.V = z3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public td(k2.z0 z0Var, boolean z3, h1.k kVar, h8.c cVar) {
        super(2, cVar);
        this.T = 3;
        this.X = z0Var;
        this.V = z3;
        this.Y = kVar;
    }
}
