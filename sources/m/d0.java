package m;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class d0 extends ViewGroup.MarginLayoutParams {

    /* renamed from: a, reason: collision with root package name */
    public final float f6323a;

    /* renamed from: b, reason: collision with root package name */
    public int f6324b;

    public d0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f6324b = -1;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.a.f4539j);
        this.f6323a = obtainStyledAttributes.getFloat(3, 0.0f);
        this.f6324b = obtainStyledAttributes.getInt(0, -1);
        obtainStyledAttributes.recycle();
    }

    public d0(int i10) {
        super(i10, -2);
        this.f6324b = -1;
        this.f6323a = 0.0f;
    }

    public d0(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f6324b = -1;
    }
}
