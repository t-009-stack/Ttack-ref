package b1;

import android.graphics.Rect;
import android.view.ScrollCaptureSession;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.b9;
import com.oxprobabillity.hardtack.hl;
import com.oxprobabillity.hardtack.il;
import com.oxprobabillity.hardtack.od;
import com.oxprobabillity.hardtack.pl;
import com.oxprobabillity.hardtack.s3;
import com.oxprobabillity.hardtack.sh;
import com.oxprobabillity.hardtack.t3;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import org.maplibre.android.log.Logger;
import y7.c3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public int U;
    public Object V;
    public Object W;
    public Object X;
    public final /* synthetic */ Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(d dVar, List list, k2.z0 z0Var, k2.z0 z0Var2, h8.c cVar) {
        super(2, cVar);
        this.T = 11;
        this.X = dVar;
        this.V = list;
        this.W = z0Var;
        this.Y = z0Var2;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.T) {
            case 0:
                return ((f) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case BuildConfig.VERSION_CODE /* 1 */:
                ((f) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
                return i8.a.P;
            case Logger.VERBOSE /* 2 */:
                ((f) m((h8.c) obj2, (y3.m0) obj)).o(c8.a0.f1343a);
                return i8.a.P;
            case Logger.DEBUG /* 3 */:
                return ((f) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case Logger.INFO /* 4 */:
                return ((f) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 5:
                return ((f) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 6:
                return ((f) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 7:
                return ((f) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 8:
                return ((f) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case j1.d.f4947d /* 9 */:
                return ((f) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case j1.d.f4948f /* 10 */:
                return ((f) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 11:
                return ((f) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 12:
                return ((f) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 13:
                return ((f) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 14:
                return ((f) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case j1.d.f4950h /* 15 */:
                return ((f) m((h8.c) obj2, (g9.w) obj)).o(c8.a0.f1343a);
            case 16:
                return ((f) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 17:
                return ((f) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 18:
                return ((f) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            case 19:
                return ((f) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
            default:
                return ((f) m((h8.c) obj2, (d9.x) obj)).o(c8.a0.f1343a);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [s8.k, r8.c] */
    /* JADX WARN: Type inference failed for: r9v17, types: [j8.i, r8.e] */
    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new f(this.V, (d) this.X, (k2.z0) this.W, (k2.z0) this.Y, cVar, 0);
            case BuildConfig.VERSION_CODE /* 1 */:
                f fVar = new f((k2.z0) this.W, (j0) this.Y, cVar);
                fVar.V = obj;
                return fVar;
            case Logger.VERBOSE /* 2 */:
                f fVar2 = new f((r8.c) this.X, (b2.f) this.W, (b2.u) this.Y, cVar, 2);
                fVar2.V = obj;
                return fVar2;
            case Logger.DEBUG /* 3 */:
                return new f((String) this.V, (String) this.X, (b8.y0) this.Y, (k2.z0) this.W, cVar);
            case Logger.INFO /* 4 */:
                return new f((List) this.X, (k2.z0) this.W, (k2.z0) this.Y, cVar, 4);
            case 5:
                return new f((y7.v1) this.V, (y7.u) this.X, (od) this.W, (c3) this.Y, cVar, 5);
            case 6:
                return new f((String) this.V, (y7.i) this.X, (String) this.W, (y7.u) this.Y, cVar, 6);
            case 7:
                f fVar3 = new f((sh) this.Y, cVar);
                fVar3.V = obj;
                return fVar3;
            case 8:
                return new f((b9) this.X, (s3) this.W, (t3) this.Y, cVar, 8);
            case j1.d.f4947d /* 9 */:
                return new f((String) this.V, (k2.z0) this.Y, (k2.z0) this.X, cVar);
            case j1.d.f4948f /* 10 */:
                return new f((hl) this.X, (pl) this.W, (il) this.Y, cVar, 10);
            case 11:
                return new f((d) this.X, (List) this.V, (k2.z0) this.W, (k2.z0) this.Y, cVar);
            case 12:
                return new f((d2.s) this.W, (r8.e) this.Y, cVar);
            case 13:
                return new f((d2.d1) this.V, (a9.l) this.X, (a9.l) this.W, (s8.t) this.Y, cVar, 13);
            case 14:
                return new f((e4.d) this.V, (ScrollCaptureSession) this.X, (Rect) this.W, (Consumer) this.Y, cVar, 14);
            case j1.d.f4950h /* 15 */:
                f fVar4 = new f((g9.f) this.X, (g9.d0) this.W, (Float) this.Y, cVar, 15);
                fVar4.V = obj;
                return fVar4;
            case 16:
                return new f((g9.a0) this.V, (g9.f) this.X, (g9.d0) this.W, (Float) this.Y, cVar, 16);
            case 17:
                return new f((l1.w) this.V, (r8.c) this.X, (i2.w) this.W, (x8.d) this.Y, cVar, 17);
            case 18:
                f fVar5 = new f((r8.c) this.X, (AtomicReference) this.W, (r8.e) this.Y, cVar);
                fVar5.V = obj;
                return fVar5;
            case 19:
                return new f((y7.m1) this.V, (y7.g) this.X, (y7.o1) this.W, (r8.e) this.Y, cVar, 19);
            default:
                return new f((y7.v1) this.V, (y7.u) this.X, (y7.u) this.W, (c3) this.Y, cVar, 20);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x01b3, code lost:
    
        if (g9.u.h(r1, r2, r23) == r0) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x044a, code lost:
    
        if (b1.d.c(r0, r2, r1, null, r23, 12) == r6) goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:?, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x041f, code lost:
    
        if (r0.e(r23, r3) == r6) goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x0608, code lost:
    
        if (r1 == r0) goto L305;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:?, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x05e6, code lost:
    
        if (d9.z.g(120, r23) == r0) goto L305;
     */
    /* JADX WARN: Code restructure failed: missing block: B:437:0x081c, code lost:
    
        if (g9.u.h(r5, r6, r23) == r0) goto L399;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:170:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:203:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:431:0x07ed  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0803  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0824  */
    /* JADX WARN: Type inference failed for: r10v7, types: [j8.i, r8.e] */
    /* JADX WARN: Type inference failed for: r2v69, types: [int] */
    /* JADX WARN: Type inference failed for: r2v70, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v80 */
    /* JADX WARN: Type inference failed for: r2v89 */
    /* JADX WARN: Type inference failed for: r2v90 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, s8.r] */
    /* JADX WARN: Type inference failed for: r6v19, types: [s8.k, r8.c] */
    /* JADX WARN: Type inference failed for: r6v4, types: [j8.i, r8.e] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:339:0x06e7 -> B:329:0x06cd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:380:0x0801 -> B:373:0x081f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:382:0x081c -> B:373:0x081f). Please report as a decompilation issue!!! */
    @Override // j8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 2226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.f.o(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(sh shVar, h8.c cVar) {
        super(2, cVar);
        this.T = 7;
        this.Y = shVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public f(d2.s sVar, r8.e eVar, h8.c cVar) {
        super(2, cVar);
        this.T = 12;
        this.W = sVar;
        this.Y = (j8.i) eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(Object obj, Object obj2, Object obj3, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.X = obj;
        this.W = obj2;
        this.Y = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(Object obj, Object obj2, Object obj3, Object obj4, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.V = obj;
        this.X = obj2;
        this.W = obj3;
        this.Y = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String str, String str2, b8.y0 y0Var, k2.z0 z0Var, h8.c cVar) {
        super(2, cVar);
        this.T = 3;
        this.V = str;
        this.X = str2;
        this.Y = y0Var;
        this.W = z0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(String str, k2.z0 z0Var, k2.z0 z0Var2, h8.c cVar) {
        super(2, cVar);
        this.T = 9;
        this.V = str;
        this.Y = z0Var;
        this.X = z0Var2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(k2.z0 z0Var, j0 j0Var, h8.c cVar) {
        super(2, cVar);
        this.T = 1;
        this.W = z0Var;
        this.Y = j0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public f(r8.c cVar, AtomicReference atomicReference, r8.e eVar, h8.c cVar2) {
        super(2, cVar2);
        this.T = 18;
        this.X = (s8.k) cVar;
        this.W = atomicReference;
        this.Y = eVar;
    }
}
