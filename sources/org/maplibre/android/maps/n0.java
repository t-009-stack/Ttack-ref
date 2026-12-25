package org.maplibre.android.maps;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n0 {
    public double C;

    /* renamed from: a, reason: collision with root package name */
    public final e f7424a;

    /* renamed from: b, reason: collision with root package name */
    public final f0 f7425b;

    /* renamed from: c, reason: collision with root package name */
    public final h0 f7426c;

    /* renamed from: d, reason: collision with root package name */
    public mb.a f7427d;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f7428f;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f7430h;

    /* renamed from: j, reason: collision with root package name */
    public final float f7432j;

    /* renamed from: y, reason: collision with root package name */
    public PointF f7447y;
    public final int[] e = new int[4];

    /* renamed from: g, reason: collision with root package name */
    public final int[] f7429g = new int[4];

    /* renamed from: i, reason: collision with root package name */
    public final int[] f7431i = new int[4];

    /* renamed from: k, reason: collision with root package name */
    public boolean f7433k = true;

    /* renamed from: l, reason: collision with root package name */
    public boolean f7434l = true;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7435m = true;

    /* renamed from: n, reason: collision with root package name */
    public boolean f7436n = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f7437o = true;

    /* renamed from: p, reason: collision with root package name */
    public boolean f7438p = true;

    /* renamed from: q, reason: collision with root package name */
    public boolean f7439q = true;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f7440r = true;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f7441s = true;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f7442t = true;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f7443u = true;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f7444v = true;

    /* renamed from: w, reason: collision with root package name */
    public final float f7445w = 1.0f;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f7446x = true;

    /* renamed from: z, reason: collision with root package name */
    public boolean f7448z = false;
    public boolean A = false;
    public boolean B = false;

    public n0(h0 h0Var, e eVar, float f10, f0 f0Var) {
        this.f7426c = h0Var;
        this.f7424a = eVar;
        this.f7432j = f10;
        this.f7425b = f0Var;
    }

    public static void e(int i10, int i11, int i12, int i13, View view, int[] iArr) {
        iArr[0] = i10;
        iArr[1] = i11;
        iArr[2] = i12;
        iArr[3] = i13;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.setMargins(i10, i11, i12, i13);
        layoutParams.setMarginStart(i10);
        layoutParams.setMarginEnd(i12);
        view.setLayoutParams(layoutParams);
    }

    public final void a(Context context, w wVar) {
        int color;
        int i10;
        this.A = true;
        f0 f0Var = this.f7425b;
        f0Var.getClass();
        ImageView imageView = new ImageView(f0Var.getContext());
        f0Var.addView(imageView);
        imageView.setTag("attrView");
        imageView.getLayoutParams().width = -2;
        imageView.getLayoutParams().height = -2;
        imageView.setAdjustViewBounds(true);
        imageView.setClickable(true);
        imageView.setFocusable(true);
        imageView.setContentDescription(f0Var.getResources().getString(2131624048));
        imageView.setImageDrawable(f2.b.i(f0Var.getContext(), 2131165288, null));
        y yVar = new y(f0Var.getContext(), f0Var.T);
        f0Var.V = yVar;
        imageView.setOnClickListener(yVar);
        this.f7428f = imageView;
        boolean z3 = wVar.f7467a0;
        if (z3 && !this.A) {
            f0 f0Var2 = this.f7425b;
            a(f0Var2.getContext(), f0Var2.W);
        }
        ImageView imageView2 = this.f7428f;
        if (imageView2 != null) {
            if (z3) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            imageView2.setVisibility(i10);
        }
        int i11 = wVar.f7468b0;
        ImageView imageView3 = this.f7428f;
        if (imageView3 != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView3.getLayoutParams();
            layoutParams.gravity = i11;
            imageView3.setLayoutParams(layoutParams);
        }
        int[] iArr = wVar.f7469c0;
        int[] iArr2 = this.f7429g;
        if (iArr != null) {
            int i12 = iArr[0];
            int i13 = iArr[1];
            int i14 = iArr[2];
            int i15 = iArr[3];
            ImageView imageView4 = this.f7428f;
            if (imageView4 != null) {
                e(i12, i13, i14, i15, imageView4, iArr2);
            }
        } else {
            Resources resources = context.getResources();
            int dimension = (int) resources.getDimension(2131099750);
            int dimension2 = (int) resources.getDimension(2131099762);
            ImageView imageView5 = this.f7428f;
            if (imageView5 != null) {
                e(dimension2, dimension, dimension, dimension, imageView5, iArr2);
            }
        }
        int i16 = wVar.Z;
        if (i16 == -1) {
            try {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(context.getResources().getIdentifier("colorPrimary", "attrs", context.getPackageName()), typedValue, true);
                color = typedValue.data;
            } catch (Exception unused) {
                color = context.getResources().getColor(2131034165, context.getTheme());
            }
            i16 = color;
        }
        if (this.f7428f != null) {
            if (Color.alpha(i16) == 0) {
                ImageView imageView6 = this.f7428f;
                int color2 = imageView6.getContext().getColor(2131034165);
                imageView6.setImageTintList(new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[0]}, new int[]{color2, color2}));
                return;
            }
            this.f7428f.setImageTintList(new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[0]}, new int[]{i16, i16}));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.widget.ImageView, android.view.View, mb.a] */
    public final void b(w wVar, Resources resources) {
        this.f7448z = true;
        f0 f0Var = this.f7425b;
        f0Var.getClass();
        Context context = f0Var.getContext();
        ?? imageView = new ImageView(context);
        imageView.P = 0.0f;
        imageView.Q = true;
        imageView.T = false;
        imageView.setEnabled(false);
        int i10 = (int) (context.getResources().getDisplayMetrics().density * 48.0f);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(i10, i10));
        f0Var.f7364c0 = imageView;
        f0Var.addView(imageView);
        f0Var.f7364c0.setTag("compassView");
        f0Var.f7364c0.getLayoutParams().width = -2;
        f0Var.f7364c0.getLayoutParams().height = -2;
        f0Var.f7364c0.setContentDescription(f0Var.getResources().getString(2131624049));
        mb.a aVar = f0Var.f7364c0;
        d dVar = f0Var.f7368g0;
        aVar.S = new h0(f0Var, dVar);
        aVar.setOnClickListener(new y(f0Var, dVar));
        this.f7427d = f0Var.f7364c0;
        d(wVar.R);
        int i11 = wVar.T;
        mb.a aVar2 = this.f7427d;
        if (aVar2 != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) aVar2.getLayoutParams();
            layoutParams.gravity = i11;
            aVar2.setLayoutParams(layoutParams);
        }
        int[] iArr = wVar.U;
        int[] iArr2 = this.e;
        if (iArr != null) {
            int i12 = iArr[0];
            int i13 = iArr[1];
            int i14 = iArr[2];
            int i15 = iArr[3];
            mb.a aVar3 = this.f7427d;
            if (aVar3 != null) {
                e(i12, i13, i14, i15, aVar3, iArr2);
            }
        } else {
            int dimension = (int) resources.getDimension(2131099750);
            mb.a aVar4 = this.f7427d;
            if (aVar4 != null) {
                e(dimension, dimension, dimension, dimension, aVar4, iArr2);
            }
        }
        boolean z3 = wVar.S;
        mb.a aVar5 = this.f7427d;
        if (aVar5 != null) {
            aVar5.Q = z3;
        }
        if (wVar.V == null) {
            Object obj = d5.i.f2881a;
            wVar.V = resources.getDrawable(2131165287, null);
        }
        Drawable drawable = wVar.V;
        mb.a aVar6 = this.f7427d;
        if (aVar6 != null) {
            aVar6.setCompassImage(drawable);
        }
    }

    public final void c(w wVar, Resources resources) {
        int i10;
        this.B = true;
        f0 f0Var = this.f7425b;
        f0Var.getClass();
        ImageView imageView = new ImageView(f0Var.getContext());
        f0Var.addView(imageView);
        imageView.setTag("logoView");
        imageView.getLayoutParams().width = -2;
        imageView.getLayoutParams().height = -2;
        imageView.setImageDrawable(f2.b.i(f0Var.getContext(), 2131165292, null));
        this.f7430h = imageView;
        boolean z3 = wVar.W;
        if (z3 && !this.B) {
            f0 f0Var2 = this.f7425b;
            c(f0Var2.W, f0Var2.getContext().getResources());
        }
        ImageView imageView2 = this.f7430h;
        if (imageView2 != null) {
            if (z3) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            imageView2.setVisibility(i10);
        }
        int i11 = wVar.X;
        ImageView imageView3 = this.f7430h;
        if (imageView3 != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView3.getLayoutParams();
            layoutParams.gravity = i11;
            imageView3.setLayoutParams(layoutParams);
        }
        int[] iArr = wVar.Y;
        int[] iArr2 = this.f7431i;
        if (iArr != null) {
            int i12 = iArr[0];
            int i13 = iArr[1];
            int i14 = iArr[2];
            int i15 = iArr[3];
            ImageView imageView4 = this.f7430h;
            if (imageView4 != null) {
                e(i12, i13, i14, i15, imageView4, iArr2);
                return;
            }
            return;
        }
        int dimension = (int) resources.getDimension(2131099750);
        ImageView imageView5 = this.f7430h;
        if (imageView5 != null) {
            e(dimension, dimension, dimension, dimension, imageView5, iArr2);
        }
    }

    public final void d(boolean z3) {
        if (z3 && !this.f7448z) {
            f0 f0Var = this.f7425b;
            b(f0Var.W, f0Var.getContext().getResources());
        }
        mb.a aVar = this.f7427d;
        if (aVar != null) {
            aVar.setEnabled(z3);
            this.f7427d.c(this.C);
        }
    }
}
