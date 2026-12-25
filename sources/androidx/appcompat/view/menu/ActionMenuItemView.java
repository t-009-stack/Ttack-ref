package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import l.a;
import l.b;
import l.h;
import l.i;
import l.p;
import m.j;
import m.u;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class ActionMenuItemView extends u implements p, View.OnClickListener, j {
    public l.j S;
    public CharSequence T;
    public Drawable U;
    public h V;
    public a W;

    /* renamed from: a0, reason: collision with root package name */
    public b f301a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f302b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f303c0;

    /* renamed from: d0, reason: collision with root package name */
    public final int f304d0;

    /* renamed from: e0, reason: collision with root package name */
    public int f305e0;

    /* renamed from: f0, reason: collision with root package name */
    public final int f306f0;

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Resources resources = context.getResources();
        this.f302b0 = d();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.a.f4533c, 0, 0);
        this.f304d0 = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.recycle();
        this.f306f0 = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f305e0 = -1;
        setSaveEnabled(false);
    }

    @Override // m.j
    public final boolean a() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // l.p
    public final void b(l.j jVar) {
        int i10;
        this.S = jVar;
        setIcon(jVar.getIcon());
        setTitle(jVar.getTitleCondensed());
        setId(jVar.f5941a);
        if (jVar.isVisible()) {
            i10 = 0;
        } else {
            i10 = 8;
        }
        setVisibility(i10);
        setEnabled(jVar.isEnabled());
        if (jVar.hasSubMenu() && this.W == null) {
            this.W = new a(this);
        }
    }

    @Override // m.j
    public final boolean c() {
        if (!TextUtils.isEmpty(getText()) && this.S.getIcon() == null) {
            return true;
        }
        return false;
    }

    public final boolean d() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i10 = configuration.screenWidthDp;
        int i11 = configuration.screenHeightDp;
        if (i10 < 480) {
            if ((i10 < 640 || i11 < 480) && configuration.orientation != 2) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void e() {
        CharSequence charSequence;
        CharSequence charSequence2;
        boolean z3 = true;
        boolean z10 = !TextUtils.isEmpty(this.T);
        if (this.U != null && ((this.S.f5964y & 4) != 4 || (!this.f302b0 && !this.f303c0))) {
            z3 = false;
        }
        boolean z11 = z10 & z3;
        CharSequence charSequence3 = null;
        if (z11) {
            charSequence = this.T;
        } else {
            charSequence = null;
        }
        setText(charSequence);
        CharSequence charSequence4 = this.S.f5956q;
        if (TextUtils.isEmpty(charSequence4)) {
            if (z11) {
                charSequence2 = null;
            } else {
                charSequence2 = this.S.e;
            }
            setContentDescription(charSequence2);
        } else {
            setContentDescription(charSequence4);
        }
        CharSequence charSequence5 = this.S.f5957r;
        if (TextUtils.isEmpty(charSequence5)) {
            if (!z11) {
                charSequence3 = this.S.e;
            }
            setTooltipText(charSequence3);
            return;
        }
        setTooltipText(charSequence5);
    }

    @Override // l.p
    public l.j getItemData() {
        return this.S;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        h hVar = this.V;
        if (hVar != null) {
            hVar.a(this.S);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f302b0 = d();
        e();
    }

    @Override // m.u, android.widget.TextView, android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        boolean isEmpty = TextUtils.isEmpty(getText());
        if (!isEmpty && (i13 = this.f305e0) >= 0) {
            super.setPadding(i13, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int measuredWidth = getMeasuredWidth();
        int i14 = this.f304d0;
        if (mode == Integer.MIN_VALUE) {
            i12 = Math.min(size, i14);
        } else {
            i12 = i14;
        }
        if (mode != 1073741824 && i14 > 0 && measuredWidth < i12) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), i11);
        }
        if (isEmpty && this.U != null) {
            super.setPadding((getMeasuredWidth() - this.U.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a aVar;
        if (this.S.hasSubMenu() && (aVar = this.W) != null && aVar.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setExpandedFormat(boolean z3) {
        if (this.f303c0 != z3) {
            this.f303c0 = z3;
            l.j jVar = this.S;
            if (jVar != null) {
                i iVar = jVar.f5953n;
                iVar.f5930k = true;
                iVar.o(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.U = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i10 = this.f306f0;
            if (intrinsicWidth > i10) {
                intrinsicHeight = (int) (intrinsicHeight * (i10 / intrinsicWidth));
                intrinsicWidth = i10;
            }
            if (intrinsicHeight > i10) {
                intrinsicWidth = (int) (intrinsicWidth * (i10 / intrinsicHeight));
            } else {
                i10 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i10);
        }
        setCompoundDrawables(drawable, null, null, null);
        e();
    }

    public void setItemInvoker(h hVar) {
        this.V = hVar;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i10, int i11, int i12, int i13) {
        this.f305e0 = i10;
        super.setPadding(i10, i11, i12, i13);
    }

    public void setPopupCallback(b bVar) {
        this.f301a0 = bVar;
    }

    public void setTitle(CharSequence charSequence) {
        this.T = charSequence;
        e();
    }

    public void setCheckable(boolean z3) {
    }

    public void setChecked(boolean z3) {
    }
}
