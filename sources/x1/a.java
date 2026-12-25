package x1;

import a8.l0;
import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.View;
import c8.a0;
import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class a implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ f Q;

    public /* synthetic */ a(f fVar, int i10) {
        this.P = i10;
        this.Q = fVar;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        Looper looper;
        switch (this.P) {
            case 0:
                r8.a aVar = (r8.a) obj;
                View view = this.Q.f9237a;
                Handler handler = view.getHandler();
                if (handler != null) {
                    looper = handler.getLooper();
                } else {
                    looper = null;
                }
                if (looper == Looper.myLooper()) {
                    aVar.a();
                } else {
                    Handler handler2 = view.getHandler();
                    if (handler2 != null) {
                        handler2.post(new l0(1, aVar));
                    }
                }
                return a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                ActionMode actionMode = this.Q.f9243h;
                if (actionMode != null) {
                    actionMode.invalidate();
                }
                return a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                ActionMode actionMode2 = this.Q.f9243h;
                if (actionMode2 != null) {
                    actionMode2.invalidateContentRect();
                }
                return a0.f1343a;
            default:
                f fVar = this.Q;
                fVar.e.d();
                return new c.b(13, fVar);
        }
    }
}
