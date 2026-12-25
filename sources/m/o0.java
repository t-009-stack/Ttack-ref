package m;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o0 {

    /* renamed from: g, reason: collision with root package name */
    public static o0 f6418g;

    /* renamed from: a, reason: collision with root package name */
    public WeakHashMap f6420a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakHashMap f6421b = new WeakHashMap(0);

    /* renamed from: c, reason: collision with root package name */
    public TypedValue f6422c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f6423d;
    public s.b1 e;

    /* renamed from: f, reason: collision with root package name */
    public static final PorterDuff.Mode f6417f = PorterDuff.Mode.SRC_IN;

    /* renamed from: h, reason: collision with root package name */
    public static final n0 f6419h = new y0.s(6);

    public static synchronized o0 b() {
        o0 o0Var;
        synchronized (o0.class) {
            try {
                if (f6418g == null) {
                    f6418g = new o0();
                }
                o0Var = f6418g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return o0Var;
    }

    public static synchronized PorterDuffColorFilter e(int i10, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        synchronized (o0.class) {
            n0 n0Var = f6419h;
            n0Var.getClass();
            int i11 = (31 + i10) * 31;
            porterDuffColorFilter = (PorterDuffColorFilter) n0Var.a(Integer.valueOf(mode.hashCode() + i11));
            if (porterDuffColorFilter == null) {
                porterDuffColorFilter = new PorterDuffColorFilter(i10, mode);
            }
        }
        return porterDuffColorFilter;
    }

    public final Drawable a(Context context, int i10) {
        Drawable drawable;
        if (this.f6422c == null) {
            this.f6422c = new TypedValue();
        }
        TypedValue typedValue = this.f6422c;
        context.getResources().getValue(i10, typedValue, true);
        long j7 = (typedValue.assetCookie << 32) | typedValue.data;
        synchronized (this) {
            y0.q qVar = (y0.q) this.f6421b.get(context);
            drawable = null;
            if (qVar != null) {
                WeakReference weakReference = (WeakReference) qVar.a(j7);
                if (weakReference != null) {
                    Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                    if (constantState != null) {
                        drawable = constantState.newDrawable(context.getResources());
                    } else {
                        int b10 = z0.a.b(qVar.Q, qVar.S, j7);
                        if (b10 >= 0) {
                            Object[] objArr = qVar.R;
                            Object obj = objArr[b10];
                            Object obj2 = y0.r.f9599a;
                            if (obj != obj2) {
                                objArr[b10] = obj2;
                                qVar.P = true;
                            }
                        }
                    }
                }
            }
        }
        if (drawable != null) {
            return drawable;
        }
        LayerDrawable layerDrawable = null;
        if (this.e != null && i10 == 2131165200) {
            layerDrawable = new LayerDrawable(new Drawable[]{c(context, 2131165199), c(context, 2131165201)});
        }
        if (layerDrawable != null) {
            layerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
            synchronized (this) {
                try {
                    Drawable.ConstantState constantState2 = layerDrawable.getConstantState();
                    if (constantState2 != null) {
                        y0.q qVar2 = (y0.q) this.f6421b.get(context);
                        if (qVar2 == null) {
                            qVar2 = new y0.q((Object) null);
                            this.f6421b.put(context, qVar2);
                        }
                        qVar2.c(j7, new WeakReference(constantState2));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return layerDrawable;
        }
        return layerDrawable;
    }

    public final synchronized Drawable c(Context context, int i10) {
        return d(context, i10);
    }

    public final synchronized Drawable d(Context context, int i10) {
        Drawable a10;
        try {
            if (!this.f6423d) {
                this.f6423d = true;
                Drawable c10 = c(context, 2131165269);
                if (c10 == null || (!(c10 instanceof l6.a) && !"android.graphics.drawable.VectorDrawable".equals(c10.getClass().getName()))) {
                    this.f6423d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            a10 = a(context, i10);
            if (a10 == null) {
                a10 = context.getDrawable(i10);
            }
            if (a10 != null) {
                a10 = g(context, i10, a10);
            }
            if (a10 != null) {
                int i11 = y.f6456a;
            }
        } catch (Throwable th) {
            throw th;
        }
        return a10;
    }

    public final synchronized ColorStateList f(Context context, int i10) {
        ColorStateList colorStateList;
        y0.r0 r0Var;
        WeakHashMap weakHashMap = this.f6420a;
        ColorStateList colorStateList2 = null;
        if (weakHashMap != null && (r0Var = (y0.r0) weakHashMap.get(context)) != null) {
            colorStateList = (ColorStateList) r0Var.d(i10);
        } else {
            colorStateList = null;
        }
        if (colorStateList == null) {
            s.b1 b1Var = this.e;
            if (b1Var != null) {
                colorStateList2 = b1Var.k(context, i10);
            }
            if (colorStateList2 != null) {
                if (this.f6420a == null) {
                    this.f6420a = new WeakHashMap();
                }
                y0.r0 r0Var2 = (y0.r0) this.f6420a.get(context);
                if (r0Var2 == null) {
                    r0Var2 = new y0.r0(0);
                    this.f6420a.put(context, r0Var2);
                }
                r0Var2.a(i10, colorStateList2);
            }
            colorStateList = colorStateList2;
        }
        return colorStateList;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.drawable.Drawable g(android.content.Context r8, int r9, android.graphics.drawable.Drawable r10) {
        /*
            Method dump skipped, instructions count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m.o0.g(android.content.Context, int, android.graphics.drawable.Drawable):android.graphics.drawable.Drawable");
    }
}
