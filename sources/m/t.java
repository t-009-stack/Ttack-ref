package m;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.widget.TextView;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f6435a;

    /* renamed from: b, reason: collision with root package name */
    public g1 f6436b;

    /* renamed from: c, reason: collision with root package name */
    public g1 f6437c;

    /* renamed from: d, reason: collision with root package name */
    public g1 f6438d;
    public g1 e;

    /* renamed from: f, reason: collision with root package name */
    public g1 f6439f;

    /* renamed from: g, reason: collision with root package name */
    public g1 f6440g;

    /* renamed from: h, reason: collision with root package name */
    public g1 f6441h;

    /* renamed from: i, reason: collision with root package name */
    public final v f6442i;

    /* renamed from: j, reason: collision with root package name */
    public int f6443j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f6444k = -1;

    /* renamed from: l, reason: collision with root package name */
    public Typeface f6445l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6446m;

    public t(TextView textView) {
        this.f6435a = textView;
        this.f6442i = new v(textView);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [m.g1, java.lang.Object] */
    public static g1 c(Context context, o oVar, int i10) {
        ColorStateList f10;
        synchronized (oVar) {
            f10 = oVar.f6416a.f(context, i10);
        }
        if (f10 != null) {
            ?? obj = new Object();
            obj.f6357b = true;
            obj.f6358c = f10;
            return obj;
        }
        return null;
    }

    public final void a(Drawable drawable, g1 g1Var) {
        if (drawable != null && g1Var != null) {
            o.c(drawable, g1Var, this.f6435a.getDrawableState());
        }
    }

    public final void b() {
        g1 g1Var = this.f6436b;
        TextView textView = this.f6435a;
        if (g1Var != null || this.f6437c != null || this.f6438d != null || this.e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.f6436b);
            a(compoundDrawables[1], this.f6437c);
            a(compoundDrawables[2], this.f6438d);
            a(compoundDrawables[3], this.e);
        }
        if (this.f6439f == null && this.f6440g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f6439f);
        a(compoundDrawablesRelative[2], this.f6440g);
    }

    /* JADX WARN: Code restructure failed: missing block: B:184:0x03f4, code lost:
    
        if (r2 != null) goto L244;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(android.util.AttributeSet r27, int r28) {
        /*
            Method dump skipped, instructions count: 1161
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m.t.d(android.util.AttributeSet, int):void");
    }

    public final void e(Context context, int i10) {
        String string;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i10, i.a.f4547r);
        a8.u0 u0Var = new a8.u0(context, obtainStyledAttributes);
        boolean hasValue = obtainStyledAttributes.hasValue(14);
        TextView textView = this.f6435a;
        if (hasValue) {
            textView.setAllCaps(obtainStyledAttributes.getBoolean(14, false));
        }
        if (obtainStyledAttributes.hasValue(0) && obtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        f(context, u0Var);
        if (obtainStyledAttributes.hasValue(13) && (string = obtainStyledAttributes.getString(13)) != null) {
            textView.setFontVariationSettings(string);
        }
        u0Var.I();
        Typeface typeface = this.f6445l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.f6443j);
        }
    }

    public final void f(Context context, a8.u0 u0Var) {
        String string;
        boolean z3;
        boolean z10;
        int i10 = this.f6443j;
        TypedArray typedArray = (TypedArray) u0Var.Q;
        this.f6443j = typedArray.getInt(2, i10);
        int i11 = typedArray.getInt(11, -1);
        this.f6444k = i11;
        if (i11 != -1) {
            this.f6443j &= 2;
        }
        int i12 = 10;
        boolean z11 = false;
        if (!typedArray.hasValue(10) && !typedArray.hasValue(12)) {
            if (typedArray.hasValue(1)) {
                this.f6446m = false;
                int i13 = typedArray.getInt(1, 1);
                if (i13 != 1) {
                    if (i13 != 2) {
                        if (i13 == 3) {
                            this.f6445l = Typeface.MONOSPACE;
                            return;
                        }
                        return;
                    }
                    this.f6445l = Typeface.SERIF;
                    return;
                }
                this.f6445l = Typeface.SANS_SERIF;
                return;
            }
            return;
        }
        this.f6445l = null;
        if (typedArray.hasValue(12)) {
            i12 = 12;
        }
        int i14 = this.f6444k;
        int i15 = this.f6443j;
        if (!context.isRestricted()) {
            try {
                Typeface r4 = u0Var.r(i12, this.f6443j, new s(this, i14, i15));
                if (r4 != null) {
                    if (this.f6444k != -1) {
                        Typeface create = Typeface.create(r4, 0);
                        int i16 = this.f6444k;
                        if ((this.f6443j & 2) != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        this.f6445l = Typeface.create(create, i16, z10);
                    } else {
                        this.f6445l = r4;
                    }
                }
                if (this.f6445l == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.f6446m = z3;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f6445l == null && (string = typedArray.getString(i12)) != null) {
            if (this.f6444k != -1) {
                Typeface create2 = Typeface.create(string, 0);
                int i17 = this.f6444k;
                if ((this.f6443j & 2) != 0) {
                    z11 = true;
                }
                this.f6445l = Typeface.create(create2, i17, z11);
                return;
            }
            this.f6445l = Typeface.create(string, this.f6443j);
        }
    }
}
