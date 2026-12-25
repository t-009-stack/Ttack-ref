package x3;

import com.github.luben.zstd.BuildConfig;
import k2.v2;
import org.maplibre.android.log.Logger;
import y3.l2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e extends s8.k implements r8.e {
    public static final e R;
    public static final e S;
    public static final e T;
    public static final e U;
    public final /* synthetic */ int Q;

    static {
        int i10 = 2;
        R = new e(i10, 0);
        S = new e(i10, 1);
        T = new e(i10, 2);
        U = new e(i10, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(int i10, int i11) {
        super(i10);
        this.Q = i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.Q) {
            case 0:
                ((Number) obj2).intValue();
                ((h) obj).getClass();
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((f0) ((h) obj)).e0((v3.n0) obj2);
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                ((f0) ((h) obj)).f0((y2.r) obj2);
                return c8.a0.f1343a;
            default:
                k2.b0 b0Var = (k2.b0) obj2;
                f0 f0Var = (f0) ((h) obj);
                f0Var.f9308r0 = b0Var;
                z0 z0Var = f0Var.v0;
                v2 v2Var = y3.e1.f9699h;
                s2.h hVar = (s2.h) b0Var;
                hVar.getClass();
                f0Var.b0((u4.c) k2.s.y(hVar, v2Var));
                u4.m mVar = (u4.m) k2.s.y(hVar, y3.e1.f9705n);
                if (f0Var.f9306p0 != mVar) {
                    f0Var.f9306p0 = mVar;
                    f0Var.E();
                    f0 u10 = f0Var.u();
                    if (u10 != null) {
                        u10.C();
                    }
                    f0Var.D();
                    for (y2.q qVar = z0Var.f9446f; qVar != null; qVar = qVar.U) {
                        qVar.y0();
                    }
                }
                f0Var.g0((l2) k2.s.y(hVar, y3.e1.f9710s));
                y2.q qVar2 = z0Var.f9446f;
                if ((qVar2.S & 32768) != 0) {
                    while (qVar2 != null) {
                        if ((qVar2.R & 32768) != 0) {
                            k kVar = qVar2;
                            ?? r12 = 0;
                            while (kVar != 0) {
                                if (kVar instanceof i) {
                                    y2.q qVar3 = ((y2.q) ((i) kVar)).P;
                                    if (qVar3.f9666c0) {
                                        d1.c(qVar3);
                                    } else {
                                        qVar3.Y = true;
                                    }
                                } else if ((kVar.R & 32768) != 0 && (kVar instanceof k)) {
                                    y2.q qVar4 = kVar.f9352e0;
                                    int i10 = 0;
                                    kVar = kVar;
                                    r12 = r12;
                                    while (qVar4 != null) {
                                        if ((qVar4.R & 32768) != 0) {
                                            i10++;
                                            r12 = r12;
                                            if (i10 == 1) {
                                                kVar = qVar4;
                                            } else {
                                                if (r12 == 0) {
                                                    r12 = new m2.e(new y2.q[16]);
                                                }
                                                if (kVar != 0) {
                                                    r12.b(kVar);
                                                    kVar = 0;
                                                }
                                                r12.b(qVar4);
                                            }
                                        }
                                        qVar4 = qVar4.U;
                                        kVar = kVar;
                                        r12 = r12;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                kVar = l.e(r12);
                            }
                        }
                        if ((qVar2.S & 32768) != 0) {
                            qVar2 = qVar2.U;
                        }
                    }
                }
                return c8.a0.f1343a;
        }
    }
}
