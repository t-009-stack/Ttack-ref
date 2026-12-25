package m;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public int f6397a;

    /* renamed from: b, reason: collision with root package name */
    public Object f6398b;

    /* renamed from: c, reason: collision with root package name */
    public Object f6399c;

    /* renamed from: d, reason: collision with root package name */
    public Object f6400d;
    public Object e;

    /* renamed from: f, reason: collision with root package name */
    public Object f6401f;

    public n(View view) {
        o oVar;
        this.f6397a = -1;
        this.f6398b = view;
        PorterDuff.Mode mode = o.f6414b;
        synchronized (o.class) {
            try {
                if (o.f6415c == null) {
                    o.b();
                }
                oVar = o.f6415c;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f6399c = oVar;
    }

    public void a() {
        View view = (View) this.f6398b;
        Drawable background = view.getBackground();
        if (background != null) {
            if (((g1) this.f6400d) != null) {
                if (((g1) this.f6401f) == null) {
                    this.f6401f = new Object();
                }
                g1 g1Var = (g1) this.f6401f;
                g1Var.f6358c = null;
                g1Var.f6357b = false;
                g1Var.f6359d = null;
                g1Var.f6356a = false;
                WeakHashMap weakHashMap = l5.w.f6235a;
                ColorStateList b10 = l5.r.b(view);
                if (b10 != null) {
                    g1Var.f6357b = true;
                    g1Var.f6358c = b10;
                }
                PorterDuff.Mode c10 = l5.r.c(view);
                if (c10 != null) {
                    g1Var.f6356a = true;
                    g1Var.f6359d = c10;
                }
                if (g1Var.f6357b || g1Var.f6356a) {
                    o.c(background, g1Var, view.getDrawableState());
                    return;
                }
            }
            g1 g1Var2 = (g1) this.e;
            if (g1Var2 != null) {
                o.c(background, g1Var2, view.getDrawableState());
                return;
            }
            g1 g1Var3 = (g1) this.f6400d;
            if (g1Var3 != null) {
                o.c(background, g1Var3, view.getDrawableState());
            }
        }
    }

    public boolean b() {
        if (this.f6397a < ((List) this.f6400d).size() || !((ArrayList) this.f6401f).isEmpty()) {
            return true;
        }
        return false;
    }

    public void c(AttributeSet attributeSet, int i10) {
        ColorStateList f10;
        View view = (View) this.f6398b;
        a8.u0 D = a8.u0.D(view.getContext(), attributeSet, i.a.f4549t, i10);
        TypedArray typedArray = (TypedArray) D.Q;
        try {
            if (typedArray.hasValue(0)) {
                this.f6397a = typedArray.getResourceId(0, -1);
                o oVar = (o) this.f6399c;
                Context context = view.getContext();
                int i11 = this.f6397a;
                synchronized (oVar) {
                    f10 = oVar.f6416a.f(context, i11);
                }
                if (f10 != null) {
                    e(f10);
                }
            }
            if (typedArray.hasValue(1)) {
                ColorStateList o10 = D.o(1);
                WeakHashMap weakHashMap = l5.w.f6235a;
                l5.r.d(view, o10);
            }
            if (typedArray.hasValue(2)) {
                PorterDuff.Mode b10 = y.b(typedArray.getInt(2, -1), null);
                WeakHashMap weakHashMap2 = l5.w.f6235a;
                l5.r.e(view, b10);
            }
        } finally {
            D.I();
        }
    }

    public void d(int i10) {
        ColorStateList colorStateList;
        this.f6397a = i10;
        o oVar = (o) this.f6399c;
        if (oVar != null) {
            Context context = ((View) this.f6398b).getContext();
            synchronized (oVar) {
                colorStateList = oVar.f6416a.f(context, i10);
            }
        } else {
            colorStateList = null;
        }
        e(colorStateList);
        a();
    }

    public void e(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (((g1) this.f6400d) == null) {
                this.f6400d = new Object();
            }
            g1 g1Var = (g1) this.f6400d;
            g1Var.f6358c = colorStateList;
            g1Var.f6357b = true;
        } else {
            this.f6400d = null;
        }
        a();
    }

    public void f(ColorStateList colorStateList) {
        if (((g1) this.e) == null) {
            this.e = new Object();
        }
        g1 g1Var = (g1) this.e;
        g1Var.f6358c = colorStateList;
        g1Var.f6357b = true;
        a();
    }

    public void g(PorterDuff.Mode mode) {
        if (((g1) this.e) == null) {
            this.e = new Object();
        }
        g1 g1Var = (g1) this.e;
        g1Var.f6359d = mode;
        g1Var.f6356a = true;
        a();
    }

    public n() {
        this.f6398b = new v3.m[32];
        this.f6399c = new float[32];
        this.f6400d = new byte[32];
        y0.i0 i0Var = y0.p0.f9598a;
        this.e = new y0.i0();
        this.f6401f = new y0.i0();
    }
}
