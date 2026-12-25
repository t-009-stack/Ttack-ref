package c2;

import i4.l0;
import x3.c1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o {

    /* renamed from: c, reason: collision with root package name */
    public static final o f1255c = new o(null, null);

    /* renamed from: a, reason: collision with root package name */
    public final v3.u f1256a;

    /* renamed from: b, reason: collision with root package name */
    public final l0 f1257b;

    public o(l0 l0Var, v3.u uVar) {
        this.f1256a = uVar;
        this.f1257b = l0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [v3.u] */
    public static o a(o oVar, c1 c1Var, l0 l0Var, int i10) {
        c1 c1Var2 = c1Var;
        if ((i10 & 1) != 0) {
            c1Var2 = oVar.f1256a;
        }
        if ((i10 & 2) != 0) {
            l0Var = oVar.f1257b;
        }
        return new o(l0Var, c1Var2);
    }
}
