package h2;

import android.R;
import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.oxprobabillity.hardtack.jp;
import java.util.UUID;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w3 extends b.n {
    public r8.a T;
    public j4 U;
    public long V;
    public final View W;
    public final s3 X;

    public w3(r8.a aVar, j4 j4Var, long j7, View view, u4.m mVar, u4.c cVar, UUID uuid, b1.d dVar, d9.x xVar) {
        super(new ContextThemeWrapper(view.getContext(), 2131689635));
        f2.g z0Var;
        this.T = aVar;
        this.U = j4Var;
        this.V = j7;
        this.W = view;
        float f10 = 8;
        Window window = getWindow();
        if (window != null) {
            window.requestFeature(1);
            window.setBackgroundDrawableResource(R.color.transparent);
            f2.e.O(window, false);
            s3 s3Var = new s3(getContext());
            s3Var.setTag(2131296340, "Dialog:" + uuid);
            s3Var.setClipChildren(false);
            s3Var.setElevation(cVar.z(f10));
            s3Var.setOutlineProvider(new t3(0));
            this.X = s3Var;
            setContentView(s3Var);
            androidx.lifecycle.m0.g(s3Var, androidx.lifecycle.m0.d(view));
            s3Var.setTag(2131296492, androidx.lifecycle.m0.e(view));
            s3Var.setTag(2131296491, d8.h0.e(view));
            f(this.T, this.U, this.V, mVar);
            h3.c cVar2 = new h3.c(window.getDecorView());
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 35) {
                z0Var = new l5.a1(window, cVar2);
            } else if (i10 >= 30) {
                z0Var = new l5.a1(window, cVar2);
            } else {
                z0Var = new l5.z0(window, cVar2);
            }
            this.U.getClass();
            z0Var.S(g5.h(this.V));
            this.U.getClass();
            z0Var.R(g5.h(this.V));
            a().a(this, new v3(this.U.f4196b, xVar, dVar, new jp(8, this)));
            return;
        }
        throw new IllegalStateException("Dialog has no window");
    }

    public final void f(r8.a aVar, j4 j4Var, long j7, u4.m mVar) {
        WindowManager.LayoutParams layoutParams;
        boolean z3;
        int i10;
        int i11;
        this.T = aVar;
        this.U = j4Var;
        this.V = j7;
        y4.a0 a0Var = j4Var.f4195a;
        ViewGroup.LayoutParams layoutParams2 = this.W.getRootView().getLayoutParams();
        if (layoutParams2 instanceof WindowManager.LayoutParams) {
            layoutParams = (WindowManager.LayoutParams) layoutParams2;
        } else {
            layoutParams = null;
        }
        int i12 = 1;
        if (layoutParams != null && (layoutParams.flags & 8192) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        int ordinal = a0Var.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal == 2) {
                    z3 = false;
                } else {
                    throw new RuntimeException();
                }
            } else {
                z3 = true;
            }
        }
        Window window = getWindow();
        s8.j.c(window);
        if (z3) {
            i10 = 8192;
        } else {
            i10 = -8193;
        }
        window.setFlags(i10, 8192);
        int ordinal2 = mVar.ordinal();
        if (ordinal2 != 0) {
            if (ordinal2 != 1) {
                throw new RuntimeException();
            }
        } else {
            i12 = 0;
        }
        this.X.setLayoutDirection(i12);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setLayout(-1, -1);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            if (Build.VERSION.SDK_INT >= 30) {
                i11 = 48;
            } else {
                i11 = 16;
            }
            window3.setSoftInputMode(i11);
        }
    }

    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean onTouchEvent = super.onTouchEvent(motionEvent);
        if (onTouchEvent) {
            this.T.a();
        }
        return onTouchEvent;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }
}
