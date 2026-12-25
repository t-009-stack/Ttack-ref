package h2;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class m5 {

    /* renamed from: a, reason: collision with root package name */
    public static final k2.v2 f4298a = new k2.r1(new f.c(16));

    public static final f3.o0 a(j2.r rVar, k2.r rVar2) {
        l5 l5Var = (l5) rVar2.k(f4298a);
        switch (rVar.ordinal()) {
            case 0:
                return l5Var.f4293h;
            case BuildConfig.VERSION_CODE /* 1 */:
                return l5Var.e;
            case Logger.VERBOSE /* 2 */:
                return l5Var.f4292g;
            case Logger.DEBUG /* 3 */:
                return b(l5Var.e);
            case Logger.INFO /* 4 */:
                return l5Var.f4287a;
            case 5:
                return b(l5Var.f4287a);
            case 6:
                return r1.e.f7867a;
            case 7:
                return l5Var.f4290d;
            case 8:
                r1.d dVar = l5Var.f4290d;
                r1.b bVar = k5.f4242i;
                return r1.d.b(dVar, bVar, null, null, bVar, 6);
            case j1.d.f4947d /* 9 */:
                return l5Var.f4291f;
            case j1.d.f4948f /* 10 */:
                r1.d dVar2 = l5Var.f4290d;
                r1.b bVar2 = k5.f4242i;
                return r1.d.b(dVar2, null, bVar2, bVar2, null, 9);
            case 11:
                return b(l5Var.f4290d);
            case 12:
                return l5Var.f4289c;
            case 13:
                return f3.y.f3602b;
            case 14:
                return l5Var.f4288b;
            default:
                throw new RuntimeException();
        }
    }

    public static r1.d b(r1.d dVar) {
        r1.b bVar = k5.f4242i;
        return r1.d.b(dVar, null, null, bVar, bVar, 3);
    }
}
