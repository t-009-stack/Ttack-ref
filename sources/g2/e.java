package g2;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.AnimationUtils;
import com.oxprobabillity.hardtack.jp;
import f3.s;
import f3.y;
import h1.m;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e extends View {
    public static final int[] U = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] V = new int[0];
    public h P;
    public Boolean Q;
    public Long R;
    public a3.a S;
    public jp T;

    private final void setRippleState(boolean z3) {
        long j7;
        int[] iArr;
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        Runnable runnable = this.S;
        if (runnable != null) {
            removeCallbacks(runnable);
            runnable.run();
        }
        Long l10 = this.R;
        if (l10 != null) {
            j7 = l10.longValue();
        } else {
            j7 = 0;
        }
        long j9 = currentAnimationTimeMillis - j7;
        if (!z3 && j9 < 5) {
            a3.a aVar = new a3.a(13, this);
            this.S = aVar;
            postDelayed(aVar, 50L);
        } else {
            if (z3) {
                iArr = U;
            } else {
                iArr = V;
            }
            h hVar = this.P;
            if (hVar != null) {
                hVar.setState(iArr);
            }
        }
        this.R = Long.valueOf(currentAnimationTimeMillis);
    }

    public static final void setRippleState$lambda$1(e eVar) {
        h hVar = eVar.P;
        if (hVar != null) {
            hVar.setState(V);
        }
        eVar.S = null;
    }

    public final void b(m mVar, boolean z3, long j7, int i10, long j9, jp jpVar) {
        if (this.P == null || !Boolean.valueOf(z3).equals(this.Q)) {
            h hVar = new h(z3);
            setBackground(hVar);
            this.P = hVar;
            this.Q = Boolean.valueOf(z3);
        }
        h hVar2 = this.P;
        j.c(hVar2);
        this.T = jpVar;
        e(j7, i10, j9);
        if (z3) {
            hVar2.setHotspot(Float.intBitsToFloat((int) (mVar.f4042a >> 32)), Float.intBitsToFloat((int) (mVar.f4042a & 4294967295L)));
        } else {
            hVar2.setHotspot(hVar2.getBounds().centerX(), hVar2.getBounds().centerY());
        }
        setRippleState(true);
    }

    public final void c() {
        this.T = null;
        a3.a aVar = this.S;
        if (aVar != null) {
            removeCallbacks(aVar);
            a3.a aVar2 = this.S;
            j.c(aVar2);
            aVar2.run();
        } else {
            h hVar = this.P;
            if (hVar != null) {
                hVar.setState(V);
            }
        }
        h hVar2 = this.P;
        if (hVar2 == null) {
            return;
        }
        hVar2.setVisible(false, false);
        unscheduleDrawable(hVar2);
    }

    public final void d() {
        setRippleState(false);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (!isAttachedToWindow()) {
            c();
        } else {
            super.draw(canvas);
        }
    }

    public final void e(long j7, int i10, long j9) {
        boolean c10;
        h hVar = this.P;
        if (hVar == null) {
            return;
        }
        Integer num = hVar.R;
        if (num == null || num.intValue() != i10) {
            hVar.R = Integer.valueOf(i10);
            hVar.setRadius(i10);
        }
        long b10 = s.b(0.1f, j9);
        s sVar = hVar.Q;
        if (sVar == null) {
            c10 = false;
        } else {
            c10 = s.c(sVar.f3588a, b10);
        }
        if (!c10) {
            hVar.Q = new s(b10);
            hVar.setColor(ColorStateList.valueOf(y.x(b10)));
        }
        Rect rect = new Rect(0, 0, u8.b.I(Float.intBitsToFloat((int) (j7 >> 32))), u8.b.I(Float.intBitsToFloat((int) (j7 & 4294967295L))));
        setLeft(rect.left);
        setTop(rect.top);
        setRight(rect.right);
        setBottom(rect.bottom);
        hVar.setBounds(rect);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        jp jpVar = this.T;
        if (jpVar != null) {
            jpVar.a();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.View
    public final void refreshDrawableState() {
    }

    @Override // android.view.View
    public final void onLayout(boolean z3, int i10, int i11, int i12, int i13) {
    }
}
