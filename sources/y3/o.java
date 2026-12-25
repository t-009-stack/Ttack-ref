package y3;

import android.os.Handler;
import android.os.Looper;
import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o extends s8.k implements r8.c {
    public final /* synthetic */ int Q;
    public final /* synthetic */ t R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(t tVar, int i10) {
        super(1);
        this.Q = i10;
        this.R = tVar;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        Looper looper;
        switch (this.Q) {
            case 0:
                ((d3.p) this.R.getFocusOwner()).h(((d3.f) obj).f2820a, false);
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                r8.a aVar = (r8.a) obj;
                t tVar = this.R;
                tVar.getUncaughtExceptionHandler$ui();
                Handler handler = tVar.getHandler();
                if (handler != null) {
                    looper = handler.getLooper();
                } else {
                    looper = null;
                }
                if (looper == Looper.myLooper()) {
                    aVar.a();
                } else {
                    Handler handler2 = tVar.getHandler();
                    if (handler2 != null) {
                        handler2.post(new a8.l0(5, aVar));
                    }
                }
                return c8.a0.f1343a;
            default:
                t tVar2 = this.R;
                return new m0(tVar2, tVar2.getTextInputService(), (d9.x) obj);
        }
    }
}
