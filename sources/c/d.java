package c;

import a9.n;
import android.content.IntentFilter;
import android.view.View;
import c8.a0;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.eo;
import com.oxprobabillity.hardtack.id;
import com.oxprobabillity.hardtack.ld;
import com.oxprobabillity.hardtack.sn;
import d8.o;
import f4.m;
import f4.x;
import h2.d6;
import h2.m6;
import java.util.List;
import k2.i0;
import k2.z0;
import org.maplibre.android.location.u;
import org.maplibre.android.log.Logger;
import org.maplibre.android.maps.f0;
import org.maplibre.android.maps.renderer.MapRenderer;
import org.maplibre.android.maps.v;
import org.maplibre.android.storage.FileSource;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class d implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;

    public /* synthetic */ d(Object obj, boolean z3, int i10) {
        this.P = i10;
        this.R = obj;
        this.Q = z3;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        int i10 = this.P;
        int i11 = 1;
        a0 a0Var = a0.f1343a;
        Object obj2 = this.R;
        boolean z3 = this.Q;
        switch (i10) {
            case 0:
                h hVar = (h) obj2;
                hVar.a(z3);
                return new f((x5.d) obj, hVar);
            case BuildConfig.VERSION_CODE /* 1 */:
                View view = (View) obj2;
                s8.j.f("$this$DisposableEffect", (i0) obj);
                view.setKeepScreenOn(z3);
                return new b(2, view);
            case Logger.VERBOSE /* 2 */:
                String str = (String) obj;
                s8.j.f("it", str);
                ((z0) obj2).setValue(str);
                if (z3) {
                    eo eoVar = eo.f1601a;
                    eo.g();
                }
                return a0Var;
            case Logger.DEBUG /* 3 */:
                a9.j jVar = (a9.j) obj;
                s8.j.f("m", jVar);
                String str2 = (String) o.k0((List) obj2, Integer.parseInt((String) ((a9.h) jVar.a()).get(1)));
                if (str2 == null) {
                    return jVar.c();
                }
                if (z3) {
                    for (int i12 = 0; i12 < str2.length(); i12++) {
                        char charAt = str2.charAt(i12);
                        if (('!' <= charAt && charAt < 128 && !Character.isDigit(charAt)) || n.W("−±", charAt)) {
                            return e2.a.t("\u2068", str2, "\u2069");
                        }
                    }
                    return str2;
                }
                return str2;
            case Logger.INFO /* 4 */:
                id idVar = (id) obj2;
                s8.j.f("$this$DisposableEffect", (i0) obj);
                if (z3) {
                    f0 f0Var = idVar.f1780h;
                    if (!f0Var.f7371j0) {
                        org.maplibre.android.net.b a10 = org.maplibre.android.net.b.a(f0Var.getContext());
                        if (a10.f7495c == 0) {
                            a10.f7494b.registerReceiver(a10, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                        }
                        a10.f7495c++;
                        FileSource.b(f0Var.getContext()).activate();
                        f0Var.f7371j0 = true;
                    }
                    v vVar = f0Var.T;
                    if (vVar != null) {
                        u uVar = vVar.f7464j;
                        uVar.f7217o = true;
                        uVar.c();
                    }
                    MapRenderer mapRenderer = f0Var.f7362a0;
                    if (mapRenderer != null) {
                        mapRenderer.onStart();
                    }
                    MapRenderer mapRenderer2 = idVar.f1780h.f7362a0;
                    if (mapRenderer2 != null) {
                        mapRenderer2.onResume();
                    }
                }
                return new ld(z3, idVar);
            case 5:
                f4.a0 a0Var2 = (f4.a0) obj;
                s8.j.f("$this$semantics", a0Var2);
                x.g(a0Var2, z3);
                x.c(a0Var2, n.v0((String) obj2, '.'));
                return a0Var;
            case 6:
                f4.a0 a0Var3 = (f4.a0) obj;
                s8.j.f("$this$semantics", a0Var3);
                x.c(a0Var3, ((sn) obj2).b());
                x.g(a0Var3, z3);
                return a0Var;
            default:
                m6 m6Var = (m6) obj2;
                f4.a0 a0Var4 = (f4.a0) obj;
                if (!z3) {
                    y8.d[] dVarArr = x.f3704a;
                    a0Var4.a(f4.v.f3684i, a0Var);
                }
                x.i(a0Var4, String.valueOf(u8.b.I(m6Var.R.h() * 100) / 100.0f));
                a0Var4.a(m.f3644i, new f4.a(null, new d6(m6Var, i11)));
                return a0Var;
        }
    }

    public /* synthetic */ d(boolean z3, Object obj, int i10) {
        this.P = i10;
        this.Q = z3;
        this.R = obj;
    }
}
