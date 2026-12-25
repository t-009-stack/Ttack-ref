package r3;

import android.view.MotionEvent;
import com.github.luben.zstd.BuildConfig;
import java.util.HashMap;
import org.maplibre.android.log.Logger;
import x3.m1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b0 extends s8.k implements r8.c {
    public final /* synthetic */ int Q;
    public final /* synthetic */ x4.w R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b0(x4.w wVar, int i10) {
        super(1);
        this.Q = i10;
        this.R = wVar;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        boolean dispatchTouchEvent;
        y3.t tVar;
        switch (this.Q) {
            case 0:
                MotionEvent motionEvent = (MotionEvent) obj;
                int actionMasked = motionEvent.getActionMasked();
                x4.w wVar = this.R;
                switch (actionMasked) {
                    case 0:
                    case BuildConfig.VERSION_CODE /* 1 */:
                    case Logger.VERBOSE /* 2 */:
                    case Logger.DEBUG /* 3 */:
                    case Logger.INFO /* 4 */:
                    case 5:
                    case 6:
                        dispatchTouchEvent = wVar.dispatchTouchEvent(motionEvent);
                        break;
                    default:
                        dispatchTouchEvent = wVar.dispatchGenericMotionEvent(motionEvent);
                        break;
                }
                return Boolean.valueOf(dispatchTouchEvent);
            case BuildConfig.VERSION_CODE /* 1 */:
                m1 m1Var = (m1) obj;
                if (m1Var instanceof y3.t) {
                    tVar = (y3.t) m1Var;
                } else {
                    tVar = null;
                }
                x4.w wVar2 = this.R;
                if (tVar != null) {
                    tVar.getAndroidViewsHandler$ui().removeViewInLayout(wVar2);
                    HashMap<x3.f0, x4.h> layoutNodeToHolder = tVar.getAndroidViewsHandler$ui().getLayoutNodeToHolder();
                    s8.w.a(layoutNodeToHolder).remove(tVar.getAndroidViewsHandler$ui().getHolderToLayoutNode().remove(wVar2));
                    wVar2.setImportantForAccessibility(0);
                }
                wVar2.removeAllViewsInLayout();
                return c8.a0.f1343a;
            default:
                this.R.f9461i0 = (r8.c) obj;
                return c8.a0.f1343a;
        }
    }
}
