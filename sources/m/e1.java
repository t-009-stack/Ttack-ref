package m;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.TypedValue;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class e1 {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f6346a = new ThreadLocal();

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f6347b = {-16842910};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f6348c = {R.attr.state_focused};

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f6349d = {R.attr.state_pressed};
    public static final int[] e = {R.attr.state_checked};

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f6350f = new int[0];

    /* renamed from: g, reason: collision with root package name */
    public static final int[] f6351g = new int[1];

    public static int a(Context context, int i10) {
        ColorStateList c10 = c(context, i10);
        if (c10 != null && c10.isStateful()) {
            return c10.getColorForState(f6347b, c10.getDefaultColor());
        }
        ThreadLocal threadLocal = f6346a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValue, true);
        float f10 = typedValue.getFloat();
        int b10 = b(context, i10);
        int round = Math.round(Color.alpha(b10) * f10);
        int i11 = e5.a.f3066a;
        if (round >= 0 && round <= 255) {
            return (b10 & 16777215) | (round << 24);
        }
        throw new IllegalArgumentException("alpha must be between 0 and 255.");
    }

    public static int b(Context context, int i10) {
        int[] iArr = f6351g;
        iArr[0] = i10;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            return obtainStyledAttributes.getColor(0, 0);
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static ColorStateList c(Context context, int i10) {
        ColorStateList colorStateList;
        int resourceId;
        int[] iArr = f6351g;
        iArr[0] = i10;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        try {
            if (obtainStyledAttributes.hasValue(0) && (resourceId = obtainStyledAttributes.getResourceId(0, 0)) != 0) {
                Object obj = j.a.f4892a;
                colorStateList = context.getColorStateList(resourceId);
                if (colorStateList != null) {
                    return colorStateList;
                }
            }
            colorStateList = obtainStyledAttributes.getColorStateList(0);
            return colorStateList;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }
}
