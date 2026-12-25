package u0;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.util.Size;
import android.view.Display;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import f0.x0;
import z.n1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    public Size f8649a;

    /* renamed from: b, reason: collision with root package name */
    public final FrameLayout f8650b;

    /* renamed from: c, reason: collision with root package name */
    public final d f8651c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f8652d = false;

    public k(FrameLayout frameLayout, d dVar) {
        this.f8650b = frameLayout;
        this.f8651c = dVar;
    }

    public abstract View a();

    public abstract Bitmap b();

    public abstract void c();

    public abstract void d();

    public abstract void e(n1 n1Var, x0 x0Var);

    public final void f() {
        boolean z3;
        int i10;
        View a10 = a();
        if (a10 != null && this.f8652d) {
            FrameLayout frameLayout = this.f8650b;
            Size size = new Size(frameLayout.getWidth(), frameLayout.getHeight());
            int layoutDirection = frameLayout.getLayoutDirection();
            d dVar = this.f8651c;
            dVar.getClass();
            if (size.getHeight() != 0 && size.getWidth() != 0) {
                if (dVar.f()) {
                    if (a10 instanceof TextureView) {
                        ((TextureView) a10).setTransform(dVar.d());
                    } else {
                        Display display = a10.getDisplay();
                        boolean z10 = false;
                        if (dVar.f8641g && display != null && display.getRotation() != dVar.e) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        boolean z11 = dVar.f8641g;
                        if (!z11) {
                            if (!z11) {
                                i10 = dVar.f8638c;
                            } else {
                                i10 = -f2.f.J(dVar.e);
                            }
                            if (i10 != 0) {
                                z10 = true;
                            }
                        }
                        if (z3 || z10) {
                            f2.c.u("PreviewTransform", "Custom rotation not supported with SurfaceView/PERFORMANCE mode.");
                        }
                    }
                    RectF e = dVar.e(size, layoutDirection);
                    a10.setPivotX(0.0f);
                    a10.setPivotY(0.0f);
                    a10.setScaleX(e.width() / dVar.f8636a.getWidth());
                    a10.setScaleY(e.height() / dVar.f8636a.getHeight());
                    a10.setTranslationX(e.left - a10.getLeft());
                    a10.setTranslationY(e.top - a10.getTop());
                    return;
                }
                return;
            }
            f2.c.T("PreviewTransform", "Transform not applied due to PreviewView size: " + size);
        }
    }

    public abstract q6.a g();
}
