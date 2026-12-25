package z;

import android.view.Surface;
import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v implements i0.c {
    public static final v S;
    public final /* synthetic */ int P;
    public final Object Q;
    public final Object R;

    static {
        Float valueOf = Float.valueOf(1.0f);
        Float valueOf2 = Float.valueOf(0.0f);
        S = new v(0, new k5.b(valueOf2, valueOf2), new k5.b(valueOf, valueOf));
    }

    public /* synthetic */ v(int i10, Object obj, Object obj2) {
        this.P = i10;
        this.Q = obj;
        this.R = obj2;
    }

    @Override // i0.c
    public void v(Throwable th) {
        switch (this.P) {
            case BuildConfig.VERSION_CODE /* 1 */:
                if (th instanceof l1) {
                    f2.c.m(null, ((z4.l) this.R).cancel(false));
                    return;
                } else {
                    f2.c.m(null, ((z4.i) this.Q).a(null));
                    return;
                }
            default:
                f2.c.m("Camera surface session should only fail with request cancellation. Instead failed due to:\n" + th, th instanceof l1);
                ((k5.a) this.Q).accept(new i(1, (Surface) this.R));
                return;
        }
    }

    @Override // i0.c
    public void x(Object obj) {
        switch (this.P) {
            case BuildConfig.VERSION_CODE /* 1 */:
                f2.c.m(null, ((z4.i) this.Q).a(null));
                return;
            default:
                ((k5.a) this.Q).accept(new i(0, (Surface) this.R));
                return;
        }
    }
}
