package b2;

import com.github.luben.zstd.BuildConfig;
import d2.v1;
import f1.q1;
import k2.w1;
import k2.x1;
import k2.z0;
import org.maplibre.android.log.Logger;
import s1.h1;
import s1.q0;
import y3.m0;
import y7.o1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public int U;
    public Object V;
    public Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(Object obj, Object obj2, Object obj3, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.X = obj;
        this.Y = obj2;
        this.Z = obj3;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                ((e) m(cVar, xVar)).o(c8.a0.f1343a);
                return i8.a.P;
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((e) m(cVar, xVar)).o(c8.a0.f1343a);
            case Logger.VERBOSE /* 2 */:
                return ((e) m(cVar, xVar)).o(c8.a0.f1343a);
            case Logger.DEBUG /* 3 */:
                return ((e) m(cVar, xVar)).o(c8.a0.f1343a);
            case Logger.INFO /* 4 */:
                return ((e) m(cVar, xVar)).o(c8.a0.f1343a);
            case 5:
                return ((e) m(cVar, xVar)).o(c8.a0.f1343a);
            default:
                return ((e) m(cVar, xVar)).o(c8.a0.f1343a);
        }
    }

    /* JADX WARN: Type inference failed for: r4v7, types: [j8.i, r8.f] */
    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                e eVar = new e((m0) this.W, (r8.c) this.X, (f) this.Y, (u) this.Z, cVar);
                eVar.V = obj;
                return eVar;
            case BuildConfig.VERSION_CODE /* 1 */:
                return new e((o1) this.V, (y7.g) this.W, (o1) this.X, (y7.i) this.Y, (String) this.Z, cVar, 1);
            case Logger.VERBOSE /* 2 */:
                return new e((String) this.X, (z0) this.Y, (z0) this.Z, cVar, 2);
            case Logger.DEBUG /* 3 */:
                e eVar2 = new e((r3.y) this.W, (r8.f) this.Y, (r8.c) this.X, (q1) this.Z, cVar);
                eVar2.V = obj;
                return eVar2;
            case Logger.INFO /* 4 */:
                e eVar3 = new e((x1) this.X, (w1) this.Y, (k2.e) this.Z, cVar, 4);
                eVar3.V = obj;
                return eVar3;
            case 5:
                return new e((q0) this.V, (z0) this.W, (n4.w) this.X, (v1) this.Y, (n4.j) this.Z, cVar, 5);
            default:
                return new e((p1.c) this.V, (n4.v) this.W, (q0) this.X, (h1) this.Y, (n4.p) this.Z, cVar, 6);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:165:0x0318, code lost:
    
        if (r15 == r6) goto L162;
     */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0231 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.util.Collection, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v11, types: [j8.i, r8.f] */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 1022
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.e.o(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
        this.Y = obj4;
        this.Z = obj5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public e(r3.y yVar, r8.f fVar, r8.c cVar, q1 q1Var, h8.c cVar2) {
        super(2, cVar2);
        this.T = 3;
        this.W = yVar;
        this.Y = (j8.i) fVar;
        this.X = cVar;
        this.Z = q1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(m0 m0Var, r8.c cVar, f fVar, u uVar, h8.c cVar2) {
        super(2, cVar2);
        this.T = 0;
        this.W = m0Var;
        this.X = cVar;
        this.Y = fVar;
        this.Z = uVar;
    }
}
