package m;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.Log;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o {

    /* renamed from: b, reason: collision with root package name */
    public static final PorterDuff.Mode f6414b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c, reason: collision with root package name */
    public static o f6415c;

    /* renamed from: a, reason: collision with root package name */
    public o0 f6416a;

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, m.o] */
    public static synchronized void b() {
        synchronized (o.class) {
            if (f6415c == null) {
                ?? obj = new Object();
                f6415c = obj;
                obj.f6416a = o0.b();
                o0 o0Var = f6415c.f6416a;
                s.b1 b1Var = new s.b1();
                synchronized (o0Var) {
                    o0Var.e = b1Var;
                }
            }
        }
    }

    public static void c(Drawable drawable, g1 g1Var, int[] iArr) {
        ColorStateList colorStateList;
        PorterDuff.Mode mode;
        PorterDuff.Mode mode2 = o0.f6417f;
        if (y.a(drawable) && drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        boolean z3 = g1Var.f6357b;
        if (!z3 && !g1Var.f6356a) {
            drawable.clearColorFilter();
            return;
        }
        PorterDuffColorFilter porterDuffColorFilter = null;
        if (z3) {
            colorStateList = (ColorStateList) g1Var.f6358c;
        } else {
            colorStateList = null;
        }
        if (g1Var.f6356a) {
            mode = (PorterDuff.Mode) g1Var.f6359d;
        } else {
            mode = o0.f6417f;
        }
        if (colorStateList != null && mode != null) {
            porterDuffColorFilter = o0.e(colorStateList.getColorForState(iArr, 0), mode);
        }
        drawable.setColorFilter(porterDuffColorFilter);
    }

    public final synchronized Drawable a(Context context, int i10) {
        return this.f6416a.c(context, i10);
    }
}
