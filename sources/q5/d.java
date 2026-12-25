package q5;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import androidx.lifecycle.x;
import m.a0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d implements View.OnTouchListener {

    /* renamed from: g0, reason: collision with root package name */
    public static final int f7690g0 = ViewConfiguration.getTapTimeout();
    public final a P;
    public final AccelerateInterpolator Q;
    public final a0 R;
    public x S;
    public final float[] T;
    public final float[] U;
    public final int V;
    public final int W;
    public final float[] X;
    public final float[] Y;
    public final float[] Z;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f7691a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f7692b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f7693c0;

    /* renamed from: d0, reason: collision with root package name */
    public boolean f7694d0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f7695e0;

    /* renamed from: f0, reason: collision with root package name */
    public final a0 f7696f0;

    /* JADX WARN: Type inference failed for: r0v0, types: [q5.a, java.lang.Object] */
    public d(a0 a0Var) {
        ?? obj = new Object();
        obj.e = Long.MIN_VALUE;
        obj.f7687g = -1L;
        obj.f7686f = 0L;
        this.P = obj;
        this.Q = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.T = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.U = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.X = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.Y = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.Z = fArr5;
        this.R = a0Var;
        float f10 = Resources.getSystem().getDisplayMetrics().density;
        float f11 = ((int) ((1575.0f * f10) + 0.5f)) / 1000.0f;
        fArr5[0] = f11;
        fArr5[1] = f11;
        float f12 = ((int) ((f10 * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f12;
        fArr4[1] = f12;
        this.V = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.W = f7690g0;
        obj.f7682a = 500;
        obj.f7683b = 500;
        this.f7696f0 = a0Var;
    }

    public static float b(float f10, float f11, float f12) {
        if (f10 > f12) {
            return f12;
        }
        if (f10 < f11) {
            return f11;
        }
        return f10;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x003b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float a(float r4, float r5, float r6, int r7) {
        /*
            r3 = this;
            float[] r0 = r3.T
            r0 = r0[r7]
            float[] r1 = r3.U
            r1 = r1[r7]
            float r0 = r0 * r5
            r2 = 0
            float r0 = b(r0, r2, r1)
            float r1 = r3.c(r4, r0)
            float r5 = r5 - r4
            float r4 = r3.c(r5, r0)
            float r4 = r4 - r1
            int r5 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            android.view.animation.AccelerateInterpolator r0 = r3.Q
            if (r5 >= 0) goto L25
            float r4 = -r4
            float r4 = r0.getInterpolation(r4)
            float r4 = -r4
            goto L2d
        L25:
            int r5 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r5 <= 0) goto L36
            float r4 = r0.getInterpolation(r4)
        L2d:
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0 = 1065353216(0x3f800000, float:1.0)
            float r4 = b(r4, r5, r0)
            goto L37
        L36:
            r4 = r2
        L37:
            int r5 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r5 != 0) goto L3c
            return r2
        L3c:
            float[] r0 = r3.X
            r0 = r0[r7]
            float[] r1 = r3.Y
            r1 = r1[r7]
            float[] r3 = r3.Z
            r3 = r3[r7]
            float r0 = r0 * r6
            if (r5 <= 0) goto L51
            float r4 = r4 * r0
            float r3 = b(r4, r1, r3)
            return r3
        L51:
            float r4 = -r4
            float r4 = r4 * r0
            float r3 = b(r4, r1, r3)
            float r3 = -r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: q5.d.a(float, float, float, int):float");
    }

    public final float c(float f10, float f11) {
        if (f11 != 0.0f) {
            int i10 = this.V;
            if (i10 != 0 && i10 != 1) {
                if (i10 == 2 && f10 < 0.0f) {
                    return f10 / (-f11);
                }
            } else if (f10 < f11) {
                if (f10 >= 0.0f) {
                    return 1.0f - (f10 / f11);
                }
                if (this.f7694d0 && i10 == 1) {
                    return 1.0f;
                }
            }
        }
        return 0.0f;
    }

    public final void d() {
        int i10 = 0;
        if (this.f7692b0) {
            this.f7694d0 = false;
            return;
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        a aVar = this.P;
        int i11 = (int) (currentAnimationTimeMillis - aVar.e);
        int i12 = aVar.f7683b;
        if (i11 > i12) {
            i10 = i12;
        } else if (i11 >= 0) {
            i10 = i11;
        }
        aVar.f7689i = i10;
        aVar.f7688h = aVar.a(currentAnimationTimeMillis);
        aVar.f7687g = currentAnimationTimeMillis;
    }

    public final boolean e() {
        a0 a0Var;
        int count;
        a aVar = this.P;
        float f10 = aVar.f7685d;
        int abs = (int) (f10 / Math.abs(f10));
        Math.abs(aVar.f7684c);
        if (abs != 0 && (count = (a0Var = this.f7696f0).getCount()) != 0) {
            int childCount = a0Var.getChildCount();
            int firstVisiblePosition = a0Var.getFirstVisiblePosition();
            int i10 = firstVisiblePosition + childCount;
            if (abs <= 0 ? !(abs >= 0 || (firstVisiblePosition <= 0 && a0Var.getChildAt(0).getTop() >= 0)) : !(i10 >= count && a0Var.getChildAt(childCount - 1).getBottom() <= a0Var.getHeight())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0014, code lost:
    
        if (r0 != 3) goto L30;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
        /*
            r7 = this;
            boolean r0 = r7.f7695e0
            r1 = 0
            if (r0 != 0) goto L7
            goto L7e
        L7:
            int r0 = r9.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1b
            if (r0 == r2) goto L17
            r3 = 2
            if (r0 == r3) goto L1f
            r8 = 3
            if (r0 == r8) goto L17
            goto L7e
        L17:
            r7.d()
            return r1
        L1b:
            r7.f7693c0 = r2
            r7.f7691a0 = r1
        L1f:
            float r0 = r9.getX()
            int r3 = r8.getWidth()
            float r3 = (float) r3
            m.a0 r4 = r7.R
            int r5 = r4.getWidth()
            float r5 = (float) r5
            float r0 = r7.a(r0, r3, r5, r1)
            float r9 = r9.getY()
            int r8 = r8.getHeight()
            float r8 = (float) r8
            int r3 = r4.getHeight()
            float r3 = (float) r3
            float r8 = r7.a(r9, r8, r3, r2)
            q5.a r9 = r7.P
            r9.f7684c = r0
            r9.f7685d = r8
            boolean r8 = r7.f7694d0
            if (r8 != 0) goto L7e
            boolean r8 = r7.e()
            if (r8 == 0) goto L7e
            androidx.lifecycle.x r8 = r7.S
            if (r8 != 0) goto L62
            androidx.lifecycle.x r8 = new androidx.lifecycle.x
            r9 = 8
            r8.<init>(r9, r7)
            r7.S = r8
        L62:
            r7.f7694d0 = r2
            r7.f7692b0 = r2
            boolean r8 = r7.f7691a0
            if (r8 != 0) goto L77
            int r8 = r7.W
            if (r8 <= 0) goto L77
            androidx.lifecycle.x r9 = r7.S
            long r5 = (long) r8
            java.util.WeakHashMap r8 = l5.w.f6235a
            r4.postOnAnimationDelayed(r9, r5)
            goto L7c
        L77:
            androidx.lifecycle.x r8 = r7.S
            r8.run()
        L7c:
            r7.f7691a0 = r2
        L7e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: q5.d.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
