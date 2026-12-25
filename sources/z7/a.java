package z7;

import android.content.IntentFilter;
import com.github.luben.zstd.BuildConfig;
import java.util.UUID;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class a implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ s Q;

    public /* synthetic */ a(s sVar, int i10) {
        this.P = i10;
        this.Q = sVar;
    }

    @Override // r8.a
    public final Object a() {
        int i10 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        s sVar = this.Q;
        switch (i10) {
            case 0:
                if (sVar.f10680i) {
                    sVar.f10680i = false;
                    try {
                        sVar.f10674b.unregisterReceiver(sVar.f10686o);
                    } catch (Exception unused) {
                    }
                    sVar.f10673a.d(a8.p.Q);
                    sVar.f();
                    sVar.f10678g.clear();
                }
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                if (sVar.f10680i) {
                    sVar.d();
                } else {
                    sVar.f10680i = true;
                    sVar.f10683l++;
                    sVar.f10684m = o.P;
                    IntentFilter intentFilter = new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED");
                    intentFilter.addAction("android.location.MODE_CHANGED");
                    try {
                        sVar.f10674b.registerReceiver(sVar.f10686o, intentFilter);
                    } catch (Exception unused2) {
                    }
                    sVar.g(sVar.f10683l, 0);
                }
                return a0Var;
            default:
                UUID uuid = s.f10670w;
                sVar.d();
                return a0Var;
        }
    }
}
