package f3;

import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.github.luben.zstd.BuildConfig;
import d9.p1;
import java.util.Iterator;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ d(int i10, Object obj) {
        this.P = i10;
        this.Q = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.P) {
            case 0:
                e eVar = (e) this.Q;
                Context context = view.getContext();
                if (!eVar.f3523c) {
                    context.getApplicationContext().registerComponentCallbacks(eVar.f3524d);
                    eVar.f3523c = true;
                    return;
                }
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
            case Logger.VERBOSE /* 2 */:
            case Logger.DEBUG /* 3 */:
            default:
                return;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean z3;
        Boolean bool;
        switch (this.P) {
            case 0:
                e eVar = (e) this.Q;
                Context context = view.getContext();
                if (eVar.f3523c) {
                    context.getApplicationContext().unregisterComponentCallbacks(eVar.f3524d);
                    eVar.f3523c = false;
                    return;
                }
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                l.f fVar = (l.f) this.Q;
                ViewTreeObserver viewTreeObserver = fVar.f5917m0;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        fVar.f5917m0 = view.getViewTreeObserver();
                    }
                    fVar.f5917m0.removeGlobalOnLayoutListener(fVar.X);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case Logger.VERBOSE /* 2 */:
                l.r rVar = (l.r) this.Q;
                ViewTreeObserver viewTreeObserver2 = rVar.f5979d0;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        rVar.f5979d0 = view.getViewTreeObserver();
                    }
                    rVar.f5979d0.removeGlobalOnLayoutListener(rVar.X);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            case Logger.DEBUG /* 3 */:
                y3.a aVar = (y3.a) this.Q;
                Iterator it = z8.j.I(aVar.getParent(), l5.x.W).iterator();
                while (true) {
                    z3 = false;
                    if (it.hasNext()) {
                        Object obj = (ViewParent) it.next();
                        if (obj instanceof View) {
                            View view2 = (View) obj;
                            s8.j.f("<this>", view2);
                            Object tag = view2.getTag(2131296384);
                            if (tag instanceof Boolean) {
                                bool = (Boolean) tag;
                            } else {
                                bool = null;
                            }
                            if (bool != null) {
                                z3 = bool.booleanValue();
                            }
                            if (z3) {
                                z3 = true;
                            }
                        }
                    }
                }
                if (!z3) {
                    aVar.d();
                    return;
                }
                return;
            default:
                view.removeOnAttachStateChangeListener(this);
                ((p1) this.Q).e(null);
                return;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }

    private final void d(View view) {
    }
}
