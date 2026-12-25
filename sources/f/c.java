package f;

import a9.n;
import c8.a0;
import com.github.luben.zstd.BuildConfig;
import d8.l;
import f1.h0;
import f3.q0;
import f3.y;
import h2.f5;
import h2.g3;
import h2.i;
import h2.i3;
import h2.k8;
import h2.l0;
import h2.l4;
import h2.l5;
import h2.t2;
import j2.f0;
import java.util.UUID;
import k2.s;
import k2.u;
import k2.v2;
import n4.v;
import org.maplibre.android.log.Logger;
import r9.c0;
import r9.z;
import s1.r;
import u4.j;
import v3.k;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class c implements r8.a {
    public final /* synthetic */ int P;

    public /* synthetic */ c(int i10) {
        this.P = i10;
    }

    @Override // r8.a
    public final Object a() {
        switch (this.P) {
            case 0:
                v8.c cVar = v8.d.P;
                return Integer.valueOf(v8.d.Q.f().nextInt(2147418112) + 65536);
            case BuildConfig.VERSION_CODE /* 1 */:
                float f10 = h0.f3364a;
                return a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                float f11 = h0.f3364a;
                return Boolean.TRUE;
            case Logger.DEBUG /* 3 */:
                throw new IllegalStateException("CompositionLocal LocalSavedStateRegistryOwner not present");
            case Logger.INFO /* 4 */:
                float f12 = i.f4169a;
                return t2.f4377a;
            case 5:
                return l0.d();
            case 6:
                v2 v2Var = l0.f4279a;
                return Boolean.TRUE;
            case 7:
                return s.x(new v(0L, 7, (String) null));
            case 8:
                return s.x(Boolean.FALSE);
            case j1.d.f4947d /* 9 */:
                return Float.valueOf(0.0f);
            case j1.d.f4948f /* 10 */:
                k kVar = g3.f4146a;
                return Boolean.TRUE;
            case 11:
                return new u4.f(48);
            case 12:
                v2 v2Var2 = i3.f4185a;
                return Boolean.FALSE;
            case 13:
                return l4.f4281a;
            case 14:
                return UUID.randomUUID();
            case j1.d.f4950h /* 15 */:
                return new f5();
            case 16:
                return new l5();
            case 17:
                return new u4.f(0);
            case 18:
                return f0.f5282a;
            case 19:
                return new k8();
            case 20:
                u.b("Unexpected call to default provider");
                throw new RuntimeException();
            case 21:
                o9.i iVar = o9.i.f7133k;
                o9.e[] eVarArr = new o9.e[0];
                if (!n.h0("kotlin.Unit")) {
                    if (!iVar.equals(o9.i.f7130h)) {
                        o9.a aVar = new o9.a("kotlin.Unit");
                        return new o9.f("kotlin.Unit", iVar, aVar.f7104b.size(), l.p0(eVarArr), aVar);
                    }
                    throw new IllegalArgumentException("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
                }
                throw new IllegalArgumentException("Blank serial names are prohibited");
            case 22:
                return c0.f8014b;
            case 23:
                return r9.v.f8038b;
            case 24:
                return r9.s.f8036b;
            case 25:
                return z.f8043b;
            case 26:
                return r9.g.f8019b;
            case 27:
                return new q0(y.c(1308617531));
            case 28:
                v2 v2Var3 = r.f8419a;
                return null;
            default:
                return new j(0L);
        }
    }
}
