package f1;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p0 extends j8.i implements r8.f {
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p0(int i10, h8.c cVar, int i11) {
        super(i10, cVar);
        this.T = i11;
    }

    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        switch (this.T) {
            case 0:
                long j7 = ((e3.b) obj2).f3041a;
                p0 p0Var = new p0(3, (h8.c) obj3, 0);
                c8.a0 a0Var = c8.a0.f1343a;
                p0Var.o(a0Var);
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((Number) obj2).floatValue();
                p0 p0Var2 = new p0(3, (h8.c) obj3, 1);
                c8.a0 a0Var2 = c8.a0.f1343a;
                p0Var2.o(a0Var2);
                return a0Var2;
            default:
                long j9 = ((e3.b) obj2).f3041a;
                p0 p0Var3 = new p0(3, (h8.c) obj3, 2);
                c8.a0 a0Var3 = c8.a0.f1343a;
                p0Var3.o(a0Var3);
                return a0Var3;
        }
    }

    @Override // j8.a
    public final Object o(Object obj) {
        int i10 = this.T;
        c8.a0 a0Var = c8.a0.f1343a;
        switch (i10) {
            case 0:
                i8.a aVar = i8.a.P;
                za.b.H(obj);
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                i8.a aVar2 = i8.a.P;
                za.b.H(obj);
                return a0Var;
            default:
                i8.a aVar3 = i8.a.P;
                za.b.H(obj);
                return a0Var;
        }
    }
}
