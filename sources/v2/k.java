package v2;

import android.os.Bundle;
import androidx.lifecycle.v;
import b2.s;
import com.oxprobabillity.hardtack.jp;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k implements g, e6.e {
    public final /* synthetic */ i P;
    public v Q;
    public s R;

    public k(i iVar) {
        Bundle bundle;
        this.P = iVar;
        Object e = iVar.e("androidx.savedstate.SavedStateRegistry");
        if (e instanceof Bundle) {
            bundle = (Bundle) e;
        } else {
            bundle = null;
        }
        if (bundle != null && this.R == null) {
            s sVar = new s(new g6.a(this, new jp(4, this)));
            this.R = sVar;
            sVar.w(bundle);
        }
        iVar.f("androidx.savedstate.SavedStateRegistry", new jp(22, this));
    }

    @Override // e6.e
    public final s b() {
        s sVar = this.R;
        if (sVar == null) {
            s sVar2 = new s(new g6.a(this, new jp(4, this)));
            this.R = sVar2;
            sVar2.w(null);
            sVar = sVar2;
        }
        return (s) sVar.R;
    }

    @Override // v2.g
    public final boolean c(Object obj) {
        return this.P.c(obj);
    }

    @Override // v2.g
    public final Map d() {
        return this.P.d();
    }

    @Override // v2.g
    public final Object e(String str) {
        return this.P.e(str);
    }

    @Override // v2.g
    public final f f(String str, r8.a aVar) {
        return this.P.f(str, aVar);
    }

    @Override // androidx.lifecycle.t
    public final v g() {
        v vVar = this.Q;
        if (vVar == null) {
            v vVar2 = new v(this, false);
            this.Q = vVar2;
            return vVar2;
        }
        return vVar;
    }
}
