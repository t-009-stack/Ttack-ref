package k2;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j extends j8.h implements r8.e {
    public int R;
    public int S;
    public int T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ k W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, h8.c cVar) {
        super(2, cVar);
        this.W = kVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        return ((j) m((h8.c) obj2, (z8.i) obj)).o(c8.a0.f1343a);
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        j jVar = new j(this.W, cVar);
        jVar.V = obj;
        return jVar;
    }

    @Override // j8.a
    public final Object o(Object obj) {
        z8.i iVar;
        int i10;
        int i11;
        int i12;
        String str;
        int i13;
        int i14;
        String str2;
        k kVar = this.W;
        y0.d0 d0Var = kVar.P;
        y0.v vVar = kVar.R;
        i8.a aVar = i8.a.P;
        int i15 = this.U;
        if (i15 != 0) {
            if (i15 == 1) {
                i10 = this.T;
                i11 = this.S;
                i12 = this.R;
                iVar = (z8.i) this.V;
                za.b.H(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            za.b.H(obj);
            iVar = (z8.i) this.V;
            i10 = 0;
            i11 = 0;
            i12 = 0;
        }
        if (i12 < Math.min(kVar.S + 10, vVar.f9613b)) {
            int i16 = i12 + 1;
            int c10 = vVar.c(i12);
            switch (c10) {
                case 0:
                    str = "up";
                    break;
                case BuildConfig.VERSION_CODE /* 1 */:
                    Object f10 = d0Var.f(i11);
                    i11++;
                    str = "down " + f10;
                    break;
                case Logger.VERBOSE /* 2 */:
                    str = "remove " + vVar.c(i16) + ' ' + vVar.c(i12 + 2);
                    i16 = i12 + 3;
                    break;
                case Logger.DEBUG /* 3 */:
                    str = "move " + vVar.c(i16) + ' ' + vVar.c(i12 + 2) + ' ' + vVar.c(i12 + 3);
                    i16 = i12 + 4;
                    break;
                case Logger.INFO /* 4 */:
                    str = "clear";
                    break;
                case 5:
                    i13 = i12 + 2;
                    int c11 = vVar.c(i16);
                    i14 = i11 + 1;
                    str2 = "insertBottomUp " + c11 + ' ' + d0Var.f(i11);
                    int i17 = i13;
                    str = str2;
                    i16 = i17;
                    i11 = i14;
                    break;
                case 6:
                    i13 = i12 + 2;
                    int c12 = vVar.c(i16);
                    i14 = i11 + 1;
                    str2 = "insertTopDown " + c12 + ' ' + d0Var.f(i11);
                    int i172 = i13;
                    str = str2;
                    i16 = i172;
                    i11 = i14;
                    break;
                case 7:
                    Object f11 = d0Var.f(i11);
                    s8.j.d("null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>", f11);
                    s8.w.b(2, f11);
                    i11 += 2;
                    str = "apply " + ((r8.e) f11);
                    break;
                case 8:
                    str = "reuse " + kVar.Q.f(i10);
                    i10++;
                    break;
                case j1.d.f4947d /* 9 */:
                    str = "recompose pending";
                    break;
                default:
                    str = s.y.c(c10, "unknown op: ");
                    break;
            }
            this.V = iVar;
            this.R = i16;
            this.S = i11;
            this.T = i10;
            this.U = 1;
            iVar.b(this, i12 + ": " + str);
            return aVar;
        }
        return c8.a0.f1343a;
    }
}
