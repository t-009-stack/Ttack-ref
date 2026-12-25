package m;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.widget.ImageView;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class q extends ImageView {
    public final n P;
    public final l0.a Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Context context, int i10) {
        super(context, null, i10);
        f1.a(context);
        n nVar = new n(this);
        this.P = nVar;
        nVar.c(null, i10);
        l0.a aVar = new l0.a(this);
        this.Q = aVar;
        aVar.B(i10);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        n nVar = this.P;
        if (nVar != null) {
            nVar.a();
        }
        l0.a aVar = this.Q;
        if (aVar != null) {
            aVar.q();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        g1 g1Var;
        n nVar = this.P;
        if (nVar == null || (g1Var = (g1) nVar.e) == null) {
            return null;
        }
        return (ColorStateList) g1Var.f6358c;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        g1 g1Var;
        n nVar = this.P;
        if (nVar == null || (g1Var = (g1) nVar.e) == null) {
            return null;
        }
        return (PorterDuff.Mode) g1Var.f6359d;
    }

    public ColorStateList getSupportImageTintList() {
        g1 g1Var;
        l0.a aVar = this.Q;
        if (aVar == null || (g1Var = (g1) aVar.R) == null) {
            return null;
        }
        return (ColorStateList) g1Var.f6358c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        g1 g1Var;
        l0.a aVar = this.Q;
        if (aVar == null || (g1Var = (g1) aVar.R) == null) {
            return null;
        }
        return (PorterDuff.Mode) g1Var.f6359d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        if (!(((ImageView) this.Q.Q).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering()) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        n nVar = this.P;
        if (nVar != null) {
            nVar.f6397a = -1;
            nVar.e(null);
            nVar.a();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        n nVar = this.P;
        if (nVar != null) {
            nVar.d(i10);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        l0.a aVar = this.Q;
        if (aVar != null) {
            aVar.q();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        l0.a aVar = this.Q;
        if (aVar != null) {
            aVar.q();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i10) {
        l0.a aVar = this.Q;
        if (aVar != null) {
            ImageView imageView = (ImageView) aVar.Q;
            if (i10 != 0) {
                Drawable a10 = j.a.a(imageView.getContext(), i10);
                if (a10 != null) {
                    int i11 = y.f6456a;
                }
                imageView.setImageDrawable(a10);
            } else {
                imageView.setImageDrawable(null);
            }
            aVar.q();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        l0.a aVar = this.Q;
        if (aVar != null) {
            aVar.q();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        n nVar = this.P;
        if (nVar != null) {
            nVar.f(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        n nVar = this.P;
        if (nVar != null) {
            nVar.g(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        l0.a aVar = this.Q;
        if (aVar != null) {
            if (((g1) aVar.R) == null) {
                aVar.R = new Object();
            }
            g1 g1Var = (g1) aVar.R;
            g1Var.f6358c = colorStateList;
            g1Var.f6357b = true;
            aVar.q();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        l0.a aVar = this.Q;
        if (aVar != null) {
            if (((g1) aVar.R) == null) {
                aVar.R = new Object();
            }
            g1 g1Var = (g1) aVar.R;
            g1Var.f6359d = mode;
            g1Var.f6356a = true;
            aVar.q();
        }
    }
}
