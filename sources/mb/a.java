package mb;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import h3.c;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import l5.w;
import l5.y;
import l5.z;
import org.maplibre.android.maps.d;
import org.maplibre.android.maps.f0;
import org.maplibre.android.maps.h0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a extends ImageView implements Runnable {
    public float P;
    public boolean Q;
    public z R;
    public h0 S;
    public boolean T;

    public final boolean a() {
        if (this.Q) {
            if (Math.abs(this.P) >= 359.0d || Math.abs(this.P) <= 1.0d) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void b() {
        View view;
        z zVar = this.R;
        if (zVar != null && (view = (View) zVar.f6241a.get()) != null) {
            view.animate().cancel();
        }
        this.R = null;
    }

    public final void c(double d10) {
        this.P = (float) d10;
        if (isEnabled()) {
            if (a()) {
                if (getVisibility() != 4 && this.R == null) {
                    postDelayed(this, 500L);
                    return;
                }
                return;
            }
            b();
            setAlpha(1.0f);
            setVisibility(0);
            if (this.T) {
                ((d) this.S.f7374b).a();
            }
            setRotation(this.P);
        }
    }

    public Drawable getCompassImage() {
        return getDrawable();
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (a()) {
            h0 h0Var = this.S;
            a aVar = ((f0) h0Var.f7373a).f7364c0;
            if (aVar != null) {
                aVar.T = false;
            }
            ((d) h0Var.f7374b).b();
            b();
            setLayerType(2, null);
            if (w.f6235a == null) {
                w.f6235a = new WeakHashMap();
            }
            z zVar = (z) w.f6235a.get(this);
            if (zVar == null) {
                zVar = new z(this);
                w.f6235a.put(this, zVar);
            }
            WeakReference weakReference = zVar.f6241a;
            View view = (View) weakReference.get();
            if (view != null) {
                view.animate().alpha(0.0f);
            }
            View view2 = (View) weakReference.get();
            if (view2 != null) {
                view2.animate().setDuration(500L);
            }
            this.R = zVar;
            c cVar = new c(22, this);
            View view3 = (View) weakReference.get();
            if (view3 != null) {
                view3.animate().setListener(new y(cVar, view3, 0));
            }
        }
    }

    public void setCompassImage(Drawable drawable) {
        setImageDrawable(drawable);
    }

    @Override // android.view.View
    public void setEnabled(boolean z3) {
        super.setEnabled(z3);
        if (z3 && !a()) {
            b();
            setAlpha(1.0f);
            setVisibility(0);
            c(this.P);
            return;
        }
        b();
        setAlpha(0.0f);
        setVisibility(4);
    }
}
