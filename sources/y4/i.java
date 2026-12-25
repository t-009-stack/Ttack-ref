package y4;

import a8.l0;
import android.os.Handler;
import android.os.Looper;
import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i extends s8.k implements r8.c {
    public final /* synthetic */ int Q;
    public final /* synthetic */ w R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(w wVar, int i10) {
        super(1);
        this.Q = i10;
        this.R = wVar;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        Looper looper;
        switch (this.Q) {
            case 0:
                v3.u l10 = ((v3.u) obj).l();
                s8.j.c(l10);
                this.R.n(l10);
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                u4.l lVar = new u4.l(((u4.l) obj).f8678a);
                w wVar = this.R;
                wVar.m13setPopupContentSizefhxjrPA(lVar);
                wVar.o();
                return c8.a0.f1343a;
            default:
                r8.a aVar = (r8.a) obj;
                w wVar2 = this.R;
                Handler handler = wVar2.getHandler();
                if (handler != null) {
                    looper = handler.getLooper();
                } else {
                    looper = null;
                }
                if (looper == Looper.myLooper()) {
                    aVar.a();
                } else {
                    Handler handler2 = wVar2.getHandler();
                    if (handler2 != null) {
                        handler2.post(new l0(6, aVar));
                    }
                }
                return c8.a0.f1343a;
        }
    }
}
