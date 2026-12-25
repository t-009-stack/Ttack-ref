package m;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class m extends AutoCompleteTextView {
    public static final int[] R = {R.attr.popupBackground};
    public final n P;
    public final t Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130903087);
        f1.a(context);
        a8.u0 D = a8.u0.D(getContext(), attributeSet, R, 2130903087);
        if (((TypedArray) D.Q).hasValue(0)) {
            setDropDownBackgroundDrawable(D.q(0));
        }
        D.I();
        n nVar = new n(this);
        this.P = nVar;
        nVar.c(attributeSet, 2130903087);
        t tVar = new t(this);
        this.Q = tVar;
        tVar.d(attributeSet, 2130903087);
        tVar.b();
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        n nVar = this.P;
        if (nVar != null) {
            nVar.a();
        }
        t tVar = this.Q;
        if (tVar != null) {
            tVar.b();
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

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (onCreateInputConnection != null && editorInfo.hintText == null) {
            for (ViewParent parent = getParent(); parent instanceof View; parent = parent.getParent()) {
            }
        }
        return onCreateInputConnection;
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

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i10) {
        setDropDownBackgroundDrawable(j.a.a(getContext(), i10));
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

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        t tVar = this.Q;
        if (tVar != null) {
            tVar.e(context, i10);
        }
    }
}
