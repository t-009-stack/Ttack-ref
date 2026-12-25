package androidx.appcompat.view.menu;

import a8.u0;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import i.a;
import java.util.WeakHashMap;
import l.i;
import l.j;
import l.p;
import l5.w;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class ListMenuItemView extends LinearLayout implements p, AbsListView.SelectionBoundsAdjuster {
    public j P;
    public ImageView Q;
    public RadioButton R;
    public TextView S;
    public CheckBox T;
    public TextView U;
    public ImageView V;
    public ImageView W;

    /* renamed from: a0, reason: collision with root package name */
    public LinearLayout f307a0;

    /* renamed from: b0, reason: collision with root package name */
    public final Drawable f308b0;

    /* renamed from: c0, reason: collision with root package name */
    public final int f309c0;

    /* renamed from: d0, reason: collision with root package name */
    public final Context f310d0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f311e0;

    /* renamed from: f0, reason: collision with root package name */
    public final Drawable f312f0;

    /* renamed from: g0, reason: collision with root package name */
    public final boolean f313g0;

    /* renamed from: h0, reason: collision with root package name */
    public LayoutInflater f314h0;

    /* renamed from: i0, reason: collision with root package name */
    public boolean f315i0;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        u0 D = u0.D(getContext(), attributeSet, a.f4543n, 2130903216);
        this.f308b0 = D.q(5);
        TypedArray typedArray = (TypedArray) D.Q;
        this.f309c0 = typedArray.getResourceId(1, -1);
        this.f311e0 = typedArray.getBoolean(7, false);
        this.f310d0 = context;
        this.f312f0 = D.q(8);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, 2130903162, 0);
        this.f313g0 = obtainStyledAttributes.hasValue(0);
        D.I();
        obtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.f314h0 == null) {
            this.f314h0 = LayoutInflater.from(getContext());
        }
        return this.f314h0;
    }

    private void setSubMenuArrowVisible(boolean z3) {
        int i10;
        ImageView imageView = this.V;
        if (imageView != null) {
            if (z3) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            imageView.setVisibility(i10);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.W;
        if (imageView != null && imageView.getVisibility() == 0) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.W.getLayoutParams();
            rect.top = this.W.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0055, code lost:
    
        if (r0 == false) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011b  */
    @Override // l.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(l.j r11) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.ListMenuItemView.b(l.j):void");
    }

    @Override // l.p
    public j getItemData() {
        return this.P;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        WeakHashMap weakHashMap = w.f6235a;
        setBackground(this.f308b0);
        TextView textView = (TextView) findViewById(2131296469);
        this.S = textView;
        int i10 = this.f309c0;
        if (i10 != -1) {
            textView.setTextAppearance(this.f310d0, i10);
        }
        this.U = (TextView) findViewById(2131296434);
        ImageView imageView = (ImageView) findViewById(2131296445);
        this.V = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f312f0);
        }
        this.W = (ImageView) findViewById(2131296370);
        this.f307a0 = (LinearLayout) findViewById(2131296342);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        if (this.Q != null && this.f311e0) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.Q.getLayoutParams();
            int i12 = layoutParams.height;
            if (i12 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i12;
            }
        }
        super.onMeasure(i10, i11);
    }

    public void setCheckable(boolean z3) {
        CompoundButton compoundButton;
        View view;
        if (z3 || this.R != null || this.T != null) {
            if ((this.P.f5963x & 4) != 0) {
                if (this.R == null) {
                    RadioButton radioButton = (RadioButton) getInflater().inflate(2131492881, (ViewGroup) this, false);
                    this.R = radioButton;
                    LinearLayout linearLayout = this.f307a0;
                    if (linearLayout != null) {
                        linearLayout.addView(radioButton, -1);
                    } else {
                        addView(radioButton, -1);
                    }
                }
                compoundButton = this.R;
                view = this.T;
            } else {
                if (this.T == null) {
                    CheckBox checkBox = (CheckBox) getInflater().inflate(2131492878, (ViewGroup) this, false);
                    this.T = checkBox;
                    LinearLayout linearLayout2 = this.f307a0;
                    if (linearLayout2 != null) {
                        linearLayout2.addView(checkBox, -1);
                    } else {
                        addView(checkBox, -1);
                    }
                }
                compoundButton = this.T;
                view = this.R;
            }
            if (z3) {
                compoundButton.setChecked(this.P.isChecked());
                if (compoundButton.getVisibility() != 0) {
                    compoundButton.setVisibility(0);
                }
                if (view != null && view.getVisibility() != 8) {
                    view.setVisibility(8);
                    return;
                }
                return;
            }
            CheckBox checkBox2 = this.T;
            if (checkBox2 != null) {
                checkBox2.setVisibility(8);
            }
            RadioButton radioButton2 = this.R;
            if (radioButton2 != null) {
                radioButton2.setVisibility(8);
            }
        }
    }

    public void setChecked(boolean z3) {
        CompoundButton compoundButton;
        if ((this.P.f5963x & 4) != 0) {
            if (this.R == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(2131492881, (ViewGroup) this, false);
                this.R = radioButton;
                LinearLayout linearLayout = this.f307a0;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.R;
        } else {
            if (this.T == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(2131492878, (ViewGroup) this, false);
                this.T = checkBox;
                LinearLayout linearLayout2 = this.f307a0;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.T;
        }
        compoundButton.setChecked(z3);
    }

    public void setForceShowIcon(boolean z3) {
        this.f315i0 = z3;
        this.f311e0 = z3;
    }

    public void setGroupDividerEnabled(boolean z3) {
        int i10;
        ImageView imageView = this.W;
        if (imageView != null) {
            if (!this.f313g0 && z3) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            imageView.setVisibility(i10);
        }
    }

    public void setIcon(Drawable drawable) {
        i iVar = this.P.f5953n;
        boolean z3 = this.f315i0;
        if (z3 || this.f311e0) {
            ImageView imageView = this.Q;
            if (imageView != null || drawable != null || this.f311e0) {
                if (imageView == null) {
                    ImageView imageView2 = (ImageView) getInflater().inflate(2131492879, (ViewGroup) this, false);
                    this.Q = imageView2;
                    LinearLayout linearLayout = this.f307a0;
                    if (linearLayout != null) {
                        linearLayout.addView(imageView2, 0);
                    } else {
                        addView(imageView2, 0);
                    }
                }
                if (drawable == null && !this.f311e0) {
                    this.Q.setVisibility(8);
                    return;
                }
                ImageView imageView3 = this.Q;
                if (!z3) {
                    drawable = null;
                }
                imageView3.setImageDrawable(drawable);
                if (this.Q.getVisibility() != 0) {
                    this.Q.setVisibility(0);
                }
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence != null) {
            this.S.setText(charSequence);
            if (this.S.getVisibility() != 0) {
                this.S.setVisibility(0);
                return;
            }
            return;
        }
        if (this.S.getVisibility() != 8) {
            this.S.setVisibility(8);
        }
    }
}
