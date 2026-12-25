package d2;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class j0 implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ s1.w0 Q;

    public /* synthetic */ j0(s1.w0 w0Var, int i10) {
        this.P = i10;
        this.Q = w0Var;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        switch (this.P) {
            case 0:
                r3.u uVar = (r3.u) obj;
                this.Q.e(r3.t.h(uVar, false));
                uVar.a();
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                r3.u uVar2 = (r3.u) obj;
                this.Q.e(r3.t.h(uVar2, false));
                uVar2.a();
                break;
            default:
                this.Q.d(((e3.b) obj).f3041a, z.f2804d);
                break;
        }
        return c8.a0.f1343a;
    }
}
