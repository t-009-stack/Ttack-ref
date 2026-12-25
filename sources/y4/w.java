package y4;

import a1.c0;
import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import androidx.lifecycle.m0;
import d8.h0;
import h2.t3;
import java.util.UUID;
import k2.f0;
import k2.j1;
import k2.t1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w extends y3.a {

    /* renamed from: a0 */
    public r8.a f9903a0;

    /* renamed from: b0 */
    public z f9904b0;

    /* renamed from: c0 */
    public String f9905c0;

    /* renamed from: d0 */
    public final View f9906d0;

    /* renamed from: e0 */
    public final boolean f9907e0;

    /* renamed from: f0 */
    public final x f9908f0;

    /* renamed from: g0 */
    public final WindowManager f9909g0;

    /* renamed from: h0 */
    public final WindowManager.LayoutParams f9910h0;

    /* renamed from: i0 */
    public y f9911i0;

    /* renamed from: j0 */
    public u4.m f9912j0;

    /* renamed from: k0 */
    public final j1 f9913k0;

    /* renamed from: l0 */
    public final j1 f9914l0;

    /* renamed from: m0 */
    public u4.k f9915m0;

    /* renamed from: n0 */
    public final f0 f9916n0;

    /* renamed from: o0 */
    public final Rect f9917o0;

    /* renamed from: p0 */
    public final w2.u f9918p0;

    /* renamed from: q0 */
    public b6.l f9919q0;

    /* renamed from: r0 */
    public final j1 f9920r0;

    /* renamed from: s0 */
    public boolean f9921s0;

    /* renamed from: t0 */
    public final int[] f9922t0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v0, types: [y4.x, java.lang.Object] */
    public w(r8.a aVar, z zVar, String str, View view, u4.c cVar, y yVar, UUID uuid, boolean z3) {
        super(view.getContext());
        ?? obj = new Object();
        this.f9903a0 = aVar;
        this.f9904b0 = zVar;
        this.f9905c0 = str;
        this.f9906d0 = view;
        this.f9907e0 = z3;
        this.f9908f0 = obj;
        Object systemService = view.getContext().getSystemService("window");
        s8.j.d("null cannot be cast to non-null type android.view.WindowManager", systemService);
        this.f9909g0 = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.gravity = 8388659;
        z zVar2 = this.f9904b0;
        boolean b10 = l.b(view);
        boolean z10 = zVar2.f9924b;
        int i10 = zVar2.f9923a;
        if (z10 && b10) {
            i10 |= 8192;
        } else if (z10 && !b10) {
            i10 &= -8193;
        }
        layoutParams.flags = i10;
        layoutParams.type = 1002;
        layoutParams.token = view.getApplicationWindowToken();
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.setTitle(view.getContext().getResources().getString(2131623976));
        this.f9910h0 = layoutParams;
        this.f9911i0 = yVar;
        this.f9912j0 = u4.m.P;
        this.f9913k0 = k2.s.x(null);
        this.f9914l0 = k2.s.x(null);
        this.f9916n0 = k2.s.q(new c0(17, this));
        this.f9917o0 = new Rect();
        this.f9918p0 = new w2.u(new i(this, 2));
        setId(R.id.content);
        m0.g(this, m0.d(view));
        setTag(2131296492, m0.e(view));
        setTag(2131296491, h0.e(view));
        setTag(2131296340, "Popup:" + uuid);
        setClipChildren(false);
        setElevation(cVar.z((float) 8));
        setOutlineProvider(new t3(3));
        this.f9920r0 = k2.s.x(r.f9891a);
        this.f9922t0 = new int[2];
    }

    private final r8.e getContent() {
        return (r8.e) this.f9920r0.getValue();
    }

    public final v3.u getParentLayoutCoordinates() {
        return (v3.u) this.f9914l0.getValue();
    }

    private final u4.k getVisibleDisplayBounds() {
        this.f9908f0.getClass();
        View view = this.f9906d0;
        Rect rect = this.f9917o0;
        view.getWindowVisibleDisplayFrame(rect);
        return new u4.k(rect.left, rect.top, rect.right, rect.bottom);
    }

    private final void setContent(r8.e eVar) {
        this.f9920r0.setValue(eVar);
    }

    private final void setParentLayoutCoordinates(v3.u uVar) {
        this.f9914l0.setValue(uVar);
    }

    @Override // y3.a
    public final void a(int i10, k2.r rVar) {
        int i11;
        boolean z3;
        rVar.d0(-857613600);
        if (rVar.i(this)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i12 = i11 | i10;
        if ((i12 & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i12 & 1, z3)) {
            getContent().e(rVar, 0);
        } else {
            rVar.W();
        }
        t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new a1.i(this, i10, 7);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f9904b0.f9925c) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (keyEvent.getKeyCode() == 4 || keyEvent.getKeyCode() == 111) {
            KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
            if (keyDispatcherState == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                keyDispatcherState.startTracking(keyEvent, this);
                return true;
            }
            if (keyEvent.getAction() == 1 && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                r8.a aVar = this.f9903a0;
                if (aVar != null) {
                    aVar.a();
                }
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // y3.a
    public final void f(boolean z3, int i10, int i11, int i12, int i13) {
        super.f(z3, i10, i11, i12, i13);
        this.f9904b0.getClass();
        View childAt = getChildAt(0);
        if (childAt == null) {
            return;
        }
        int measuredWidth = childAt.getMeasuredWidth();
        WindowManager.LayoutParams layoutParams = this.f9910h0;
        layoutParams.width = measuredWidth;
        layoutParams.height = childAt.getMeasuredHeight();
        this.f9908f0.getClass();
        this.f9909g0.updateViewLayout(this, layoutParams);
    }

    @Override // y3.a
    public final void g(int i10, int i11) {
        this.f9904b0.getClass();
        u4.k visibleDisplayBounds = getVisibleDisplayBounds();
        super.g(View.MeasureSpec.makeMeasureSpec(visibleDisplayBounds.d(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(visibleDisplayBounds.b(), Integer.MIN_VALUE));
    }

    public final boolean getCanCalculatePosition() {
        return ((Boolean) this.f9916n0.getValue()).booleanValue();
    }

    public final WindowManager.LayoutParams getParams$ui() {
        return this.f9910h0;
    }

    public final u4.m getParentLayoutDirection() {
        return this.f9912j0;
    }

    /* renamed from: getPopupContentSize-bOM6tXw */
    public final u4.l m12getPopupContentSizebOM6tXw() {
        return (u4.l) this.f9913k0.getValue();
    }

    public final y getPositionProvider() {
        return this.f9911i0;
    }

    @Override // y3.a
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.f9921s0;
    }

    public final String getTestTag() {
        return this.f9905c0;
    }

    public /* bridge */ /* synthetic */ View getViewRoot() {
        return null;
    }

    public final void k(k2.w wVar, r8.e eVar) {
        setParentCompositionContext(wVar);
        setContent(eVar);
        this.f9921s0 = true;
    }

    public final void l(r8.a aVar, z zVar, String str, u4.m mVar) {
        int i10;
        this.f9903a0 = aVar;
        this.f9905c0 = str;
        if (!s8.j.b(this.f9904b0, zVar)) {
            zVar.getClass();
            this.f9904b0 = zVar;
            boolean b10 = l.b(this.f9906d0);
            boolean z3 = zVar.f9924b;
            int i11 = zVar.f9923a;
            if (z3 && b10) {
                i11 |= 8192;
            } else if (z3 && !b10) {
                i11 &= -8193;
            }
            WindowManager.LayoutParams layoutParams = this.f9910h0;
            layoutParams.flags = i11;
            this.f9908f0.getClass();
            this.f9909g0.updateViewLayout(this, layoutParams);
        }
        int ordinal = mVar.ordinal();
        if (ordinal != 0) {
            i10 = 1;
            if (ordinal != 1) {
                throw new RuntimeException();
            }
        } else {
            i10 = 0;
        }
        super.setLayoutDirection(i10);
    }

    public final void m() {
        long h6;
        v3.u parentLayoutCoordinates = getParentLayoutCoordinates();
        if (parentLayoutCoordinates != null) {
            if (!parentLayoutCoordinates.F()) {
                parentLayoutCoordinates = null;
            }
            if (parentLayoutCoordinates != null) {
                long M = parentLayoutCoordinates.M();
                if (this.f9907e0) {
                    h6 = parentLayoutCoordinates.a(0L);
                } else {
                    h6 = parentLayoutCoordinates.h(0L);
                }
                u4.k a10 = f2.a.a((Math.round(Float.intBitsToFloat((int) (h6 >> 32))) << 32) | (4294967295L & Math.round(Float.intBitsToFloat((int) (h6 & 4294967295L)))), M);
                if (!a10.equals(this.f9915m0)) {
                    this.f9915m0 = a10;
                    o();
                }
            }
        }
    }

    public final void n(v3.u uVar) {
        setParentLayoutCoordinates(uVar);
        m();
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, s8.t] */
    public final void o() {
        u4.l m12getPopupContentSizebOM6tXw;
        u4.k kVar = this.f9915m0;
        if (kVar != null && (m12getPopupContentSizebOM6tXw = m12getPopupContentSizebOM6tXw()) != null) {
            long j7 = m12getPopupContentSizebOM6tXw.f8678a;
            u4.k visibleDisplayBounds = getVisibleDisplayBounds();
            long b10 = (visibleDisplayBounds.b() & 4294967295L) | (visibleDisplayBounds.d() << 32);
            ?? obj = new Object();
            obj.P = 0L;
            this.f9918p0.c(this, c.W, new v(obj, this, kVar, b10, j7));
            long j9 = obj.P;
            WindowManager.LayoutParams layoutParams = this.f9910h0;
            layoutParams.x = (int) (j9 >> 32);
            layoutParams.y = (int) (j9 & 4294967295L);
            boolean z3 = this.f9904b0.e;
            x xVar = this.f9908f0;
            if (z3) {
                xVar.getClass();
                setSystemGestureExclusionRects(z.c.L(new Rect(0, 0, (int) (b10 >> 32), (int) (b10 & 4294967295L))));
            }
            xVar.getClass();
            this.f9909g0.updateViewLayout(this, layoutParams);
        }
    }

    @Override // y3.a, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f9918p0.d();
        if (this.f9904b0.f9925c && Build.VERSION.SDK_INT >= 33) {
            if (this.f9919q0 == null) {
                this.f9919q0 = new b6.l(1, this.f9903a0);
            }
            h5.a.e(this, this.f9919q0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        w2.u uVar = this.f9918p0;
        b.y yVar = uVar.f9187h;
        if (yVar != null) {
            yVar.d();
        }
        uVar.a();
        if (Build.VERSION.SDK_INT >= 33) {
            h5.a.f(this, this.f9919q0);
        }
        this.f9919q0 = null;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f9904b0.f9926d) {
            return super.onTouchEvent(motionEvent);
        }
        if (motionEvent != null && motionEvent.getAction() == 0 && (motionEvent.getX() < 0.0f || motionEvent.getX() >= getWidth() || motionEvent.getY() < 0.0f || motionEvent.getY() >= getHeight())) {
            r8.a aVar = this.f9903a0;
            if (aVar != null) {
                aVar.a();
                return true;
            }
        } else if (motionEvent != null && motionEvent.getAction() == 4) {
            r8.a aVar2 = this.f9903a0;
            if (aVar2 != null) {
                aVar2.a();
            }
        } else {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public final void setParentLayoutDirection(u4.m mVar) {
        this.f9912j0 = mVar;
    }

    /* renamed from: setPopupContentSize-fhxjrPA */
    public final void m13setPopupContentSizefhxjrPA(u4.l lVar) {
        this.f9913k0.setValue(lVar);
    }

    public final void setPositionProvider(y yVar) {
        this.f9911i0 = yVar;
    }

    public final void setTestTag(String str) {
        this.f9905c0 = str;
    }

    public static /* synthetic */ void getParams$ui$annotations() {
    }

    public y3.a getSubCompositionView() {
        return this;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i10) {
    }
}
