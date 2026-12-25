package s1;

import com.github.luben.zstd.BuildConfig;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import k2.v2;
import org.maplibre.android.log.Logger;
import y7.c3;
import y7.t1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class i1 implements r8.a {
    public final /* synthetic */ int P;

    public /* synthetic */ i1(int i10) {
        this.P = i10;
    }

    @Override // r8.a
    public final Object a() {
        switch (this.P) {
            case 0:
                return new u4.j(0L);
            case BuildConfig.VERSION_CODE /* 1 */:
                v2 v2Var = t2.b.f8560a;
                return t2.a.P;
            case Logger.VERBOSE /* 2 */:
                return new v2.e(new LinkedHashMap());
            case Logger.DEBUG /* 3 */:
                v2 v2Var2 = v2.j.f8996a;
                return null;
            case Logger.INFO /* 4 */:
                v2 v2Var3 = x2.e.f9255a;
                return null;
            case 5:
                v2 v2Var4 = x2.g.f9256a;
                return null;
            case 6:
                throw new IllegalStateException("CompositionLocal LocalLifecycleOwner not present");
            case 7:
                return q9.q0.d("com.oxprobabillity.hardtack.atlas.POIKind", y7.s0.values());
            case 8:
                return new y7.f1();
            case j1.d.f4947d /* 9 */:
                return new t1();
            case j1.d.f4948f /* 10 */:
                String[] strArr = {"android.icu.text.Transliterator", "com.ibm.icu.text.Transliterator"};
                for (int i10 = 0; i10 < 2; i10++) {
                    try {
                        Class<?> cls = Class.forName(strArr[i10]);
                        Object invoke = cls.getMethod("getInstance", String.class).invoke(null, "Any-Latin");
                        return new h(10, cls.getMethod("transliterate", String.class), invoke);
                    } catch (LinkageError | ReflectiveOperationException unused) {
                    }
                }
                return null;
            case 11:
                u9.p pVar = new u9.p();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                s8.j.f("unit", timeUnit);
                pVar.f8925r = v9.b.b(30L);
                s8.j.f("unit", timeUnit);
                pVar.f8926s = v9.b.b(30L);
                return new u9.q(pVar);
            case 12:
                return q9.q0.d("com.oxprobabillity.hardtack.atlas.TravelMode", c3.values());
            default:
                k2.c0 c0Var = z1.g.f10580a;
                return null;
        }
    }
}
