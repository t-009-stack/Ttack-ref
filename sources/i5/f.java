package i5;

import b2.s;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import y0.q0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f implements k5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4832a;

    /* renamed from: b, reason: collision with root package name */
    public Object f4833b;

    public /* synthetic */ f() {
        this.f4832a = 2;
    }

    @Override // k5.a
    public final void accept(Object obj) {
        switch (this.f4832a) {
            case 0:
                g gVar = (g) obj;
                if (gVar == null) {
                    gVar = new g(-3);
                }
                ((s) this.f4833b).v(gVar);
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                g gVar2 = (g) obj;
                synchronized (h.f4838c) {
                    try {
                        q0 q0Var = h.f4839d;
                        ArrayList arrayList = (ArrayList) q0Var.get((String) this.f4833b);
                        if (arrayList != null) {
                            q0Var.remove((String) this.f4833b);
                            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                                ((k5.a) arrayList.get(i10)).accept(gVar2);
                            }
                            return;
                        }
                        return;
                    } finally {
                    }
                }
            default:
                s8.j.d("Listener is not set.", (k5.a) this.f4833b);
                ((k5.a) this.f4833b).accept(obj);
                return;
        }
    }

    public /* synthetic */ f(int i10, Object obj) {
        this.f4832a = i10;
        this.f4833b = obj;
    }
}
