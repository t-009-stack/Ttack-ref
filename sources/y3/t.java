package y3;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Looper;
import android.os.StrictMode;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.ScrollCaptureTarget;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import android.view.translation.TranslationRequestValue;
import android.view.translation.ViewTranslationRequest;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t extends ViewGroup implements x3.m1, x3.u1, r3.g, androidx.lifecycle.e, x3.k1, ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, ViewTreeObserver.OnTouchModeChangeListener, d3.j {
    public static Method A1;
    public static Method B1;
    public static final y0.d0 C1 = new y0.d0();
    public static s.f D1;
    public static Method E1;

    /* renamed from: z1, reason: collision with root package name */
    public static Class f9787z1;
    public final g2.g A0;
    public final k2.j1 B0;
    public final b1.e2 C0;
    public final z2.c D0;
    public boolean E0;
    public final i F0;
    public final h G0;
    public final x3.o1 H0;
    public boolean I0;
    public t0 J0;
    public u4.a K0;
    public boolean L0;
    public final x3.t0 M0;
    public long N0;
    public final int[] O0;
    public long P;
    public final float[] P0;
    public final boolean Q;
    public final float[] Q0;
    public o3.a R;
    public final float[] R0;
    public final x3.h0 S;
    public long S0;
    public s1 T;
    public boolean T0;
    public t1 U;
    public long U0;
    public t2.d V;
    public final k2.j1 V0;
    public final d8.k W;
    public final k2.f0 W0;
    public r8.c X0;
    public final n4.y Y0;
    public final n4.w Z0;

    /* renamed from: a0, reason: collision with root package name */
    public final j f9788a0;

    /* renamed from: a1, reason: collision with root package name */
    public final AtomicReference f9789a1;

    /* renamed from: b0, reason: collision with root package name */
    public final k2.j1 f9790b0;

    /* renamed from: b1, reason: collision with root package name */
    public final f1 f9791b1;

    /* renamed from: c0, reason: collision with root package name */
    public final View f9792c0;

    /* renamed from: c1, reason: collision with root package name */
    public final o1 f9793c1;

    /* renamed from: d0, reason: collision with root package name */
    public final boolean f9794d0;

    /* renamed from: d1, reason: collision with root package name */
    public final k2.j1 f9795d1;

    /* renamed from: e0, reason: collision with root package name */
    public final d3.p f9796e0;

    /* renamed from: e1, reason: collision with root package name */
    public final k2.j1 f9797e1;

    /* renamed from: f0, reason: collision with root package name */
    public h8.h f9798f0;

    /* renamed from: f1, reason: collision with root package name */
    public final m3.b f9799f1;

    /* renamed from: g0, reason: collision with root package name */
    public final b3.b f9800g0;

    /* renamed from: g1, reason: collision with root package name */
    public final n3.c f9801g1;

    /* renamed from: h0, reason: collision with root package name */
    public final r1 f9802h0;

    /* renamed from: h1, reason: collision with root package name */
    public final w3.b f9803h1;

    /* renamed from: i0, reason: collision with root package name */
    public final a1.p1 f9804i0;

    /* renamed from: i1, reason: collision with root package name */
    public final n0 f9805i1;

    /* renamed from: j0, reason: collision with root package name */
    public final s0 f9806j0;

    /* renamed from: j1, reason: collision with root package name */
    public MotionEvent f9807j1;

    /* renamed from: k0, reason: collision with root package name */
    public final v3.o f9808k0;

    /* renamed from: k1, reason: collision with root package name */
    public long f9809k1;

    /* renamed from: l0, reason: collision with root package name */
    public final x3.f0 f9810l0;

    /* renamed from: l1, reason: collision with root package name */
    public final x3.j1 f9811l1;

    /* renamed from: m0, reason: collision with root package name */
    public final y0.w f9812m0;

    /* renamed from: m1, reason: collision with root package name */
    public final y0.d0 f9813m1;

    /* renamed from: n0, reason: collision with root package name */
    public final g4.b f9814n0;

    /* renamed from: n1, reason: collision with root package name */
    public float f9815n1;

    /* renamed from: o0, reason: collision with root package name */
    public final t f9816o0;

    /* renamed from: o1, reason: collision with root package name */
    public float f9817o1;

    /* renamed from: p0, reason: collision with root package name */
    public final f4.t f9818p0;

    /* renamed from: p1, reason: collision with root package name */
    public final androidx.lifecycle.x f9819p1;

    /* renamed from: q0, reason: collision with root package name */
    public final z f9820q0;

    /* renamed from: q1, reason: collision with root package name */
    public final j f9821q1;

    /* renamed from: r0, reason: collision with root package name */
    public a3.h f9822r0;

    /* renamed from: r1, reason: collision with root package name */
    public boolean f9823r1;

    /* renamed from: s0, reason: collision with root package name */
    public final g f9824s0;

    /* renamed from: s1, reason: collision with root package name */
    public final n1 f9825s1;

    /* renamed from: t0, reason: collision with root package name */
    public final f3.e f9826t0;

    /* renamed from: t1, reason: collision with root package name */
    public final p f9827t1;

    /* renamed from: u0, reason: collision with root package name */
    public final z2.j f9828u0;

    /* renamed from: u1, reason: collision with root package name */
    public final x0 f9829u1;
    public final y0.d0 v0;

    /* renamed from: v1, reason: collision with root package name */
    public boolean f9830v1;

    /* renamed from: w0, reason: collision with root package name */
    public y0.d0 f9831w0;

    /* renamed from: w1, reason: collision with root package name */
    public final a1.p1 f9832w1;

    /* renamed from: x0, reason: collision with root package name */
    public boolean f9833x0;

    /* renamed from: x1, reason: collision with root package name */
    public View f9834x1;

    /* renamed from: y0, reason: collision with root package name */
    public boolean f9835y0;

    /* renamed from: y1, reason: collision with root package name */
    public final q f9836y1;

    /* renamed from: z0, reason: collision with root package name */
    public final r3.i f9837z0;

    /* JADX WARN: Type inference failed for: r0v10, types: [y3.g, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.lang.Object, g2.g] */
    /* JADX WARN: Type inference failed for: r0v18, types: [b1.e2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v7, types: [f4.f, y2.q] */
    /* JADX WARN: Type inference failed for: r1v42, types: [y3.o1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v53, types: [w3.b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v54, types: [y3.n0, java.lang.Object] */
    public t(Context context, h8.h hVar) {
        super(context);
        boolean z3;
        u4.m mVar;
        this.P = 9205357640488583168L;
        int i10 = 1;
        this.Q = true;
        this.S = new x3.h0();
        this.V = t2.a.P;
        this.W = new d8.k();
        this.f9788a0 = new j(this, 0);
        u4.e a10 = f2.d.a(context);
        k2.f fVar = k2.f.T;
        this.f9790b0 = new k2.j1(a10, fVar);
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 35) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f9794d0 = z3;
        ?? qVar = new y2.q();
        this.f9796e0 = new d3.p(this, this);
        this.f9798f0 = hVar;
        this.f9800g0 = new b3.b();
        this.f9802h0 = new r1();
        this.f9804i0 = new a1.p1(21);
        this.f9806j0 = new s0(ViewConfiguration.get(context));
        this.f9808k0 = new v3.o();
        int i12 = 3;
        x3.f0 f0Var = new x3.f0(3);
        f0Var.e0(v3.f1.f9022b);
        f0Var.b0(getDensity());
        f0Var.g0(getViewConfiguration());
        f0Var.f0(new r(this).e(((d3.p) getFocusOwner()).e).e(m9getDragAndDropManager().f792c));
        this.f9810l0 = f0Var;
        y0.w wVar = y0.l.f9588a;
        this.f9812m0 = new y0.w();
        getLayoutNodes();
        this.f9814n0 = new g4.b();
        this.f9816o0 = this;
        this.f9818p0 = new f4.t(getRoot(), qVar, getLayoutNodes());
        z zVar = new z(this);
        this.f9820q0 = zVar;
        this.f9822r0 = new a3.h(this, new a8.c1(0, this, f0.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/contentcapture/ContentCaptureSessionWrapper;", 1, 0, 14));
        ?? obj = new Object();
        Object systemService = context.getSystemService("accessibility");
        s8.j.d("null cannot be cast to non-null type android.view.accessibility.AccessibilityManager", systemService);
        this.f9824s0 = obj;
        this.f9826t0 = new f3.e(this);
        this.f9828u0 = new z2.j();
        this.v0 = new y0.d0();
        this.f9837z0 = new r3.i();
        x3.f0 root = getRoot();
        ?? obj2 = new Object();
        obj2.f3802b = root;
        obj2.f3803c = new r3.d(root.v0.f9444c);
        obj2.f3804d = new h3.c(28);
        obj2.e = new x3.q();
        this.A0 = obj2;
        this.B0 = k2.s.x(new Configuration(context.getResources().getConfiguration()));
        z2.j autofillTree = getAutofillTree();
        ?? obj3 = new Object();
        obj3.P = this;
        obj3.Q = autofillTree;
        AutofillManager autofillManager = (AutofillManager) getContext().getSystemService(AutofillManager.class);
        if (autofillManager != null) {
            obj3.R = autofillManager;
            setImportantForAutofill(1);
            AutofillId autofillId = getAutofillId();
            if (autofillId != null) {
                obj3.S = autofillId;
                this.C0 = obj3;
                AutofillManager autofillManager2 = (AutofillManager) context.getSystemService(AutofillManager.class);
                if (autofillManager2 != null) {
                    this.D0 = new z2.c(new z.j0(i12, autofillManager2), getSemanticsOwner(), this, getRectManager(), context.getPackageName());
                    this.F0 = new i(context);
                    this.G0 = new h(getClipboardManager());
                    this.H0 = new x3.o1(new o(this, i10));
                    this.M0 = new x3.t0(getRoot());
                    long j7 = Integer.MAX_VALUE;
                    this.N0 = (j7 & 4294967295L) | (j7 << 32);
                    this.O0 = new int[]{0, 0};
                    this.P0 = f3.d0.a();
                    this.Q0 = f3.d0.a();
                    this.R0 = f3.d0.a();
                    this.S0 = -1L;
                    this.U0 = 9187343241974906880L;
                    this.V0 = k2.s.x(null);
                    this.W0 = k2.s.q(new p(this, 2));
                    n4.y yVar = new n4.y(getView(), this);
                    this.Y0 = yVar;
                    this.Z0 = new n4.w(yVar);
                    this.f9789a1 = new AtomicReference(null);
                    this.f9791b1 = new f1(getTextInputService());
                    this.f9793c1 = new Object();
                    this.f9795d1 = new k2.j1(f2.g.u(context), fVar);
                    int layoutDirection = context.getResources().getConfiguration().getLayoutDirection();
                    int[] iArr = d3.h.f2821a;
                    if (layoutDirection != 0) {
                        if (layoutDirection != 1) {
                            mVar = null;
                        } else {
                            mVar = u4.m.Q;
                        }
                    } else {
                        mVar = u4.m.P;
                    }
                    this.f9797e1 = k2.s.x(mVar == null ? u4.m.P : mVar);
                    this.f9799f1 = new m3.b(this, 0);
                    this.f9801g1 = new n3.c(isInTouchMode() ? 1 : 2);
                    ?? obj4 = new Object();
                    new m2.e(new x3.b[16]);
                    new m2.e(new f2.d[16]);
                    new m2.e(new x3.f0[16]);
                    new m2.e(new f2.d[16]);
                    this.f9803h1 = obj4;
                    ?? obj5 = new Object();
                    new a4.a(new a1.c0(15, obj5));
                    i2[] i2VarArr = i2.P;
                    this.f9805i1 = obj5;
                    this.f9811l1 = new x3.j1(3);
                    this.f9813m1 = new y0.d0();
                    this.f9819p1 = new androidx.lifecycle.x(10, this);
                    this.f9821q1 = new j(this, i10);
                    this.f9825s1 = new n1(context, new o(this, 0));
                    this.f9827t1 = new p(this, i10);
                    this.f9829u1 = new x0();
                    addOnAttachStateChangeListener(this.f9822r0);
                    setWillNotDraw(false);
                    setFocusable(true);
                    e0.f9692a.a(this, 1, false);
                    setFocusableInTouchMode(true);
                    setClipChildren(false);
                    l5.w.b(this, zVar);
                    setOnDragListener(m9getDragAndDropManager());
                    getRoot().b(this);
                    a0.f9671a.a(this);
                    if (z3) {
                        View view = new View(context);
                        view.setLayoutParams(new ViewGroup.LayoutParams(1, 1));
                        view.setTag(2131296373, Boolean.TRUE);
                        this.f9792c0 = view;
                        addView(view, -1);
                    }
                    this.f9832w1 = i11 >= 31 ? new a1.p1(18) : null;
                    this.f9836y1 = new q(this);
                    return;
                }
                throw e2.a.c("Autofill service could not be located.");
            }
            throw e2.a.c("Required value was null.");
        }
        throw new IllegalStateException("Autofill service could not be located.");
    }

    public static final void b(t tVar, int i10, AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        int d10;
        z zVar = tVar.f9820q0;
        if (s8.j.b(str, zVar.f9875t0)) {
            int d11 = zVar.f9873r0.d(i10);
            if (d11 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, d11);
                return;
            }
            return;
        }
        if (s8.j.b(str, zVar.f9876u0) && (d10 = zVar.f9874s0.d(i10)) != -1) {
            accessibilityNodeInfo.getExtras().putInt(str, d10);
        }
    }

    public static void e(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt instanceof t) {
                ((t) childAt).u();
            } else if (childAt instanceof ViewGroup) {
                e((ViewGroup) childAt);
            }
        }
    }

    public static long f(int i10) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode == 1073741824) {
                    long j7 = size;
                    return j7 | (j7 << 32);
                }
                throw new IllegalStateException();
            }
            return (0 << 32) | Integer.MAX_VALUE;
        }
        return (0 << 32) | size;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final l get_viewTreeOwners() {
        return (l) this.V0.getValue();
    }

    public static void j(x3.f0 f0Var) {
        f0Var.D();
        m2.e y5 = f0Var.y();
        Object[] objArr = y5.P;
        int i10 = y5.R;
        for (int i11 = 0; i11 < i10; i11++) {
            j((x3.f0) objArr[i11]);
        }
    }

    public static boolean l(MotionEvent motionEvent) {
        boolean z3;
        if ((Float.floatToRawIntBits(motionEvent.getX()) & Integer.MAX_VALUE) < 2139095040 && (Float.floatToRawIntBits(motionEvent.getY()) & Integer.MAX_VALUE) < 2139095040 && (Float.floatToRawIntBits(motionEvent.getRawX()) & Integer.MAX_VALUE) < 2139095040 && (Float.floatToRawIntBits(motionEvent.getRawY()) & Integer.MAX_VALUE) < 2139095040) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!z3) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i10 = 1; i10 < pointerCount; i10++) {
                if ((Float.floatToRawIntBits(motionEvent.getX(i10)) & Integer.MAX_VALUE) < 2139095040 && (Float.floatToRawIntBits(motionEvent.getY(i10)) & Integer.MAX_VALUE) < 2139095040 && w1.f9851a.a(motionEvent, i10)) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z3) {
                    break;
                }
            }
        }
        return z3;
    }

    private void setDensity(u4.c cVar) {
        this.f9790b0.setValue(cVar);
    }

    private void setFontFamilyResolver(m4.o oVar) {
        this.f9795d1.setValue(oVar);
    }

    private void setLayoutDirection(u4.m mVar) {
        this.f9797e1.setValue(mVar);
    }

    private final void set_viewTreeOwners(l lVar) {
        this.V0.setValue(lVar);
    }

    public final void A(MotionEvent motionEvent) {
        this.S0 = AnimationUtils.currentAnimationTimeMillis();
        x0 x0Var = this.f9829u1;
        float[] fArr = this.Q0;
        x0Var.a(this, fArr);
        f0.l(fArr, this.R0);
        float x10 = motionEvent.getX();
        float y5 = motionEvent.getY();
        long b10 = f3.d0.b((Float.floatToRawIntBits(x10) << 32) | (Float.floatToRawIntBits(y5) & 4294967295L), fArr);
        float rawX = motionEvent.getRawX() - Float.intBitsToFloat((int) (b10 >> 32));
        float rawY = motionEvent.getRawY() - Float.intBitsToFloat((int) (b10 & 4294967295L));
        this.U0 = (Float.floatToRawIntBits(rawX) << 32) | (Float.floatToRawIntBits(rawY) & 4294967295L);
    }

    public final boolean B() {
        if (isFocused()) {
            return true;
        }
        return super.requestFocus(130, null);
    }

    public final void C(x3.f0 f0Var) {
        if (!isLayoutRequested() && isAttachedToWindow()) {
            if (f0Var != null) {
                while (f0Var != null && f0Var.r() == x3.d0.P) {
                    if (!this.L0) {
                        x3.f0 u10 = f0Var.u();
                        if (u10 == null) {
                            break;
                        }
                        long j7 = u10.v0.f9444c.S;
                        if (u4.a.f(j7) && u4.a.e(j7)) {
                            break;
                        }
                    }
                    f0Var = f0Var.u();
                }
                if (f0Var == getRoot()) {
                    requestLayout();
                    return;
                }
            }
            if (getWidth() != 0 && getHeight() != 0) {
                invalidate();
            } else {
                requestLayout();
            }
        }
    }

    public final long D(long j7) {
        z();
        float intBitsToFloat = Float.intBitsToFloat((int) (j7 >> 32)) - Float.intBitsToFloat((int) (this.U0 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j7 & 4294967295L)) - Float.intBitsToFloat((int) (this.U0 & 4294967295L));
        return f3.d0.b((Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32), this.R0);
    }

    public final int E(MotionEvent motionEvent) {
        Object obj;
        if (this.f9830v1) {
            this.f9830v1 = false;
            int metaState = motionEvent.getMetaState();
            this.f9802h0.getClass();
            o2.f9770a.setValue(new r3.c0(metaState));
        }
        r3.i iVar = this.f9837z0;
        l0.a c10 = iVar.c(motionEvent, this);
        int actionMasked = motionEvent.getActionMasked();
        g2.g gVar = this.A0;
        if (c10 != null) {
            List list = (List) c10.Q;
            int size = list.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i10 = size - 1;
                    obj = list.get(size);
                    if (((r3.w) obj).e && (actionMasked == 0 || actionMasked == 5)) {
                        break;
                    }
                    if (i10 < 0) {
                        break;
                    }
                    size = i10;
                }
            }
            obj = null;
            r3.w wVar = (r3.w) obj;
            if (wVar != null) {
                this.P = wVar.f7953d;
            }
            int f10 = gVar.f(c10, this, m(motionEvent));
            c10.R = null;
            if ((actionMasked != 0 && actionMasked != 5) || (f10 & 1) != 0) {
                return f10;
            }
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            iVar.f7898c.delete(pointerId);
            iVar.f7897b.delete(pointerId);
            return f10;
        }
        if (!gVar.f3801a) {
            y0.q qVar = (y0.q) ((h3.c) gVar.f3804d).Q;
            int i11 = qVar.S;
            Object[] objArr = qVar.R;
            for (int i12 = 0; i12 < i11; i12++) {
                objArr[i12] = null;
            }
            qVar.S = 0;
            qVar.P = false;
            ((r3.d) gVar.f3803c).c();
        }
        return 0;
    }

    public final void F(MotionEvent motionEvent, int i10, long j7, boolean z3) {
        int i11;
        int buttonState;
        long downTime;
        int i12;
        int actionMasked = motionEvent.getActionMasked();
        int i13 = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                i13 = motionEvent.getActionIndex();
            }
        } else if (i10 != 9 && i10 != 10) {
            i13 = 0;
        }
        int pointerCount = motionEvent.getPointerCount();
        if (i13 >= 0) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        int i14 = pointerCount - i11;
        if (i14 == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[i14];
        for (int i15 = 0; i15 < i14; i15++) {
            pointerPropertiesArr[i15] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[i14];
        for (int i16 = 0; i16 < i14; i16++) {
            pointerCoordsArr[i16] = new MotionEvent.PointerCoords();
        }
        for (int i17 = 0; i17 < i14; i17++) {
            if (i13 >= 0 && i17 >= i13) {
                i12 = 1;
            } else {
                i12 = 0;
            }
            int i18 = i12 + i17;
            motionEvent.getPointerProperties(i18, pointerPropertiesArr[i17]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i17];
            motionEvent.getPointerCoords(i18, pointerCoords);
            float f10 = pointerCoords.x;
            float f11 = pointerCoords.y;
            long p5 = p((Float.floatToRawIntBits(f11) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32));
            pointerCoords.x = Float.intBitsToFloat((int) (p5 >> 32));
            pointerCoords.y = Float.intBitsToFloat((int) (p5 & 4294967295L));
        }
        if (z3) {
            buttonState = 0;
        } else {
            buttonState = motionEvent.getButtonState();
        }
        if (motionEvent.getDownTime() == motionEvent.getEventTime()) {
            downTime = j7;
        } else {
            downTime = motionEvent.getDownTime();
        }
        MotionEvent obtain = MotionEvent.obtain(downTime, j7, i10, i14, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), buttonState, motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        l0.a c10 = this.f9837z0.c(obtain, this);
        s8.j.c(c10);
        this.A0.f(c10, this, true);
        obtain.recycle();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void G(r8.e r5, j8.c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof y3.s
            if (r0 == 0) goto L13
            r0 = r6
            y3.s r0 = (y3.s) r0
            int r1 = r0.U
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.U = r1
            goto L18
        L13:
            y3.s r0 = new y3.s
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.S
            i8.a r1 = i8.a.P
            int r2 = r0.U
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2b:
            za.b.H(r6)
            goto L49
        L2f:
            za.b.H(r6)
            y3.o r6 = new y3.o
            r2 = 2
            r6.<init>(r4, r2)
            r0.U = r3
            b1.f r2 = new b1.f
            r3 = 0
            java.util.concurrent.atomic.AtomicReference r4 = r4.f9789a1
            r2.<init>(r6, r4, r5, r3)
            java.lang.Object r4 = d9.z.f(r2, r0)
            if (r4 != r1) goto L49
            return
        L49:
            c8.f r4 = new c8.f
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.t.G(r8.e, j8.c):void");
    }

    public final void H(Configuration configuration) {
        int i10;
        Configuration configuration2 = getConfiguration();
        if (!s8.j.b(configuration2, configuration)) {
            setConfiguration(new Configuration(configuration));
            if (configuration2.fontScale != configuration.fontScale || configuration2.densityDpi != configuration.densityDpi) {
                setDensity(f2.d.a(getContext()));
            }
            if ((configuration2.diff(configuration) & (-1342235264)) != 0) {
                this.f9802h0.getClass();
            }
            int i11 = Build.VERSION.SDK_INT;
            int i12 = 0;
            if (i11 >= 31) {
                i10 = configuration2.fontWeightAdjustment;
            } else {
                i10 = 0;
            }
            if (i11 >= 31) {
                i12 = configuration.fontWeightAdjustment;
            }
            if (i10 != i12) {
                setFontFamilyResolver(f2.g.u(getContext()));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I() {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.t.I():void");
    }

    public final void J(float f10) {
        if (this.f9794d0) {
            if (f10 > 0.0f) {
                if (Float.isNaN(this.f9815n1) || f10 > this.f9815n1) {
                    this.f9815n1 = f10;
                    return;
                }
                return;
            }
            if (f10 < 0.0f) {
                if (Float.isNaN(this.f9817o1) || f10 < this.f9817o1) {
                    this.f9817o1 = f10;
                }
            }
        }
    }

    @Override // d3.j
    public final void a(d3.c0 c0Var, d3.c0 c0Var2) {
        boolean z3;
        x3.z0 z0Var;
        x3.z0 z0Var2;
        if (c0Var != null) {
            d3.c0 c0Var3 = c0Var;
            if (!c0Var3.P.f9666c0) {
                u3.a.b("visitAncestors called on an unattached node");
            }
            y2.q qVar = c0Var3.P;
            x3.f0 v10 = x3.l.v(c0Var);
            LinkedHashSet linkedHashSet = null;
            ArrayList arrayList = null;
            while (v10 != null) {
                if ((v10.v0.f9446f.S & 2097152) != 0) {
                    while (qVar != null) {
                        if ((qVar.R & 2097152) != 0) {
                            y2.q qVar2 = qVar;
                            m2.e eVar = null;
                            while (qVar2 != null) {
                                if (qVar2 instanceof o3.c) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(qVar2);
                                } else if ((qVar2.R & 2097152) != 0 && (qVar2 instanceof x3.k)) {
                                    int i10 = 0;
                                    for (y2.q qVar3 = ((x3.k) qVar2).f9352e0; qVar3 != null; qVar3 = qVar3.U) {
                                        if ((qVar3.R & 2097152) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                qVar2 = qVar3;
                                            } else {
                                                if (eVar == null) {
                                                    eVar = new m2.e(new y2.q[16]);
                                                }
                                                if (qVar2 != null) {
                                                    eVar.b(qVar2);
                                                    qVar2 = null;
                                                }
                                                eVar.b(qVar3);
                                            }
                                        }
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                qVar2 = x3.l.e(eVar);
                            }
                        }
                        qVar = qVar.T;
                    }
                }
                v10 = v10.u();
                if (v10 != null && (z0Var2 = v10.v0) != null) {
                    qVar = z0Var2.e;
                } else {
                    qVar = null;
                }
            }
            if (arrayList != null) {
                if (c0Var2 != null) {
                    if (!c0Var2.P.f9666c0) {
                        u3.a.b("visitAncestors called on an unattached node");
                    }
                    y2.q qVar4 = c0Var2.P;
                    x3.f0 v11 = x3.l.v(c0Var2);
                    LinkedHashSet linkedHashSet2 = null;
                    while (v11 != null) {
                        if ((v11.v0.f9446f.S & 2097152) != 0) {
                            while (qVar4 != null) {
                                if ((qVar4.R & 2097152) != 0) {
                                    y2.q qVar5 = qVar4;
                                    m2.e eVar2 = null;
                                    while (qVar5 != null) {
                                        if (qVar5 instanceof o3.c) {
                                            if (linkedHashSet2 == null) {
                                                linkedHashSet2 = new LinkedHashSet();
                                            }
                                            linkedHashSet2.add(qVar5);
                                        } else if ((qVar5.R & 2097152) != 0 && (qVar5 instanceof x3.k)) {
                                            int i11 = 0;
                                            for (y2.q qVar6 = ((x3.k) qVar5).f9352e0; qVar6 != null; qVar6 = qVar6.U) {
                                                if ((qVar6.R & 2097152) != 0) {
                                                    i11++;
                                                    if (i11 == 1) {
                                                        qVar5 = qVar6;
                                                    } else {
                                                        if (eVar2 == null) {
                                                            eVar2 = new m2.e(new y2.q[16]);
                                                        }
                                                        if (qVar5 != null) {
                                                            eVar2.b(qVar5);
                                                            qVar5 = null;
                                                        }
                                                        eVar2.b(qVar6);
                                                    }
                                                }
                                            }
                                            if (i11 == 1) {
                                            }
                                        }
                                        qVar5 = x3.l.e(eVar2);
                                    }
                                }
                                qVar4 = qVar4.T;
                            }
                        }
                        v11 = v11.u();
                        if (v11 != null && (z0Var = v11.v0) != null) {
                            qVar4 = z0Var.e;
                        } else {
                            qVar4 = null;
                        }
                    }
                    linkedHashSet = linkedHashSet2;
                }
                int size = arrayList.size();
                for (int i12 = 0; i12 < size; i12++) {
                    o3.c cVar = (o3.c) arrayList.get(i12);
                    if (linkedHashSet != null) {
                        z3 = linkedHashSet.contains(cVar);
                    } else {
                        z3 = false;
                    }
                    if (!z3) {
                        cVar.F();
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i10, int i11) {
        d3.c0 c0Var = ((d3.p) getFocusOwner()).f2830c;
        if (c0Var.f9666c0) {
            if (!c0Var.P.f9666c0) {
                u3.a.b("visitSubtreeIf called on an unattached node");
            }
            m2.e eVar = new m2.e(new y2.q[16]);
            y2.q qVar = c0Var.P;
            y2.q qVar2 = qVar.U;
            if (qVar2 == null) {
                x3.l.b(eVar, qVar);
            } else {
                eVar.b(qVar2);
            }
            while (true) {
                int i12 = eVar.R;
                if (i12 != 0) {
                    y2.q qVar3 = (y2.q) eVar.k(i12 - 1);
                    if ((qVar3.S & 1024) != 0) {
                        for (y2.q qVar4 = qVar3; qVar4 != null && qVar4.f9666c0; qVar4 = qVar4.U) {
                            if ((qVar4.R & 1024) != 0) {
                                y2.q qVar5 = qVar4;
                                m2.e eVar2 = null;
                                while (qVar5 != null) {
                                    int i13 = 0;
                                    if (qVar5 instanceof d3.c0) {
                                        d3.c0 c0Var2 = (d3.c0) qVar5;
                                        if (c0Var2.f9666c0 && c0Var2.Q0().f2836a) {
                                            super.addFocusables(arrayList, i10, i11);
                                            d3.c0 c0Var3 = ((d3.p) getFocusOwner()).f2830c;
                                            if (c0Var3.f9666c0) {
                                                if (!c0Var3.P.f9666c0) {
                                                    u3.a.b("visitSubtreeIf called on an unattached node");
                                                }
                                                m2.e eVar3 = new m2.e(new y2.q[16]);
                                                y2.q qVar6 = c0Var3.P;
                                                y2.q qVar7 = qVar6.U;
                                                if (qVar7 == null) {
                                                    x3.l.b(eVar3, qVar6);
                                                } else {
                                                    eVar3.b(qVar7);
                                                }
                                                while (true) {
                                                    int i14 = eVar3.R;
                                                    if (i14 == 0) {
                                                        break;
                                                    }
                                                    y2.q qVar8 = (y2.q) eVar3.k(i14 - 1);
                                                    if ((qVar8.S & 1024) != 0) {
                                                        for (y2.q qVar9 = qVar8; qVar9 != null && qVar9.f9666c0; qVar9 = qVar9.U) {
                                                            if ((qVar9.R & 1024) != 0) {
                                                                y2.q qVar10 = qVar9;
                                                                m2.e eVar4 = null;
                                                                while (qVar10 != null) {
                                                                    if (qVar10 instanceof d3.c0) {
                                                                        d3.c0 c0Var4 = (d3.c0) qVar10;
                                                                        if (c0Var4.f9666c0) {
                                                                            d3.t Q0 = c0Var4.Q0();
                                                                            if (c0Var4.f9666c0 && !c0Var4.f2813d0 && Q0.f2836a) {
                                                                                return;
                                                                            }
                                                                        }
                                                                    } else if ((qVar10.R & 1024) != 0 && (qVar10 instanceof x3.k)) {
                                                                        int i15 = 0;
                                                                        for (y2.q qVar11 = ((x3.k) qVar10).f9352e0; qVar11 != null; qVar11 = qVar11.U) {
                                                                            if ((qVar11.R & 1024) != 0) {
                                                                                i15++;
                                                                                if (i15 == 1) {
                                                                                    qVar10 = qVar11;
                                                                                } else {
                                                                                    if (eVar4 == null) {
                                                                                        eVar4 = new m2.e(new y2.q[16]);
                                                                                    }
                                                                                    if (qVar10 != null) {
                                                                                        eVar4.b(qVar10);
                                                                                        qVar10 = null;
                                                                                    }
                                                                                    eVar4.b(qVar11);
                                                                                }
                                                                            }
                                                                        }
                                                                        if (i15 == 1) {
                                                                        }
                                                                    }
                                                                    qVar10 = x3.l.e(eVar4);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    x3.l.b(eVar3, qVar8);
                                                }
                                            }
                                            if (arrayList != null) {
                                                arrayList.remove(this);
                                                return;
                                            }
                                            return;
                                        }
                                    } else if ((qVar5.R & 1024) != 0 && (qVar5 instanceof x3.k)) {
                                        for (y2.q qVar12 = ((x3.k) qVar5).f9352e0; qVar12 != null; qVar12 = qVar12.U) {
                                            if ((qVar12.R & 1024) != 0) {
                                                i13++;
                                                if (i13 == 1) {
                                                    qVar5 = qVar12;
                                                } else {
                                                    if (eVar2 == null) {
                                                        eVar2 = new m2.e(new y2.q[16]);
                                                    }
                                                    if (qVar5 != null) {
                                                        eVar2.b(qVar5);
                                                        qVar5 = null;
                                                    }
                                                    eVar2.b(qVar12);
                                                }
                                            }
                                        }
                                        if (i13 == 1) {
                                        }
                                    }
                                    qVar5 = x3.l.e(eVar2);
                                }
                            }
                        }
                    }
                    x3.l.b(eVar, qVar3);
                } else {
                    return;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        f4.n w10;
        r8.c cVar;
        r8.c cVar2;
        z2.c cVar3 = this.D0;
        if (cVar3 != null) {
            int size = sparseArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                int keyAt = sparseArray.keyAt(i10);
                AutofillValue autofillValue = (AutofillValue) sparseArray.get(keyAt);
                x3.f0 f0Var = (x3.f0) cVar3.Q.f3674c.b(keyAt);
                if (f0Var != null && (w10 = f0Var.w()) != null) {
                    y0.h0 h0Var = w10.P;
                    Object g5 = h0Var.g(f4.m.f3642g);
                    Object obj = null;
                    if (g5 == null) {
                        g5 = null;
                    }
                    f4.a aVar = (f4.a) g5;
                    if (aVar != null && (cVar2 = (r8.c) aVar.f3605b) != null) {
                    }
                    Object g10 = h0Var.g(f4.m.f3643h);
                    if (g10 != null) {
                        obj = g10;
                    }
                    f4.a aVar2 = (f4.a) obj;
                    if (aVar2 != null && (cVar = (r8.c) aVar2.f3605b) != null) {
                    }
                }
            }
        }
        b1.e2 e2Var = this.C0;
        if (e2Var != null) {
            z2.j jVar = (z2.j) e2Var.Q;
            if (!jVar.f10586a.isEmpty()) {
                int size2 = sparseArray.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    int keyAt2 = sparseArray.keyAt(i11);
                    AutofillValue autofillValue2 = (AutofillValue) sparseArray.get(keyAt2);
                    if (autofillValue2.isText()) {
                        autofillValue2.getTextValue().toString();
                        if (jVar.f10586a.get(Integer.valueOf(keyAt2)) != null) {
                            throw new ClassCastException();
                        }
                    } else if (!autofillValue2.isDate()) {
                        if (!autofillValue2.isList()) {
                            if (autofillValue2.isToggle()) {
                                throw new Error("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                            }
                        } else {
                            throw new Error("An operation is not implemented: b/138604541: Add onFill() callback for list");
                        }
                    } else {
                        throw new Error("An operation is not implemented: b/138604541: Add onFill() callback for date");
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i10) {
        return this.f9820q0.h(false, i10, this.P);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i10) {
        return this.f9820q0.h(true, i10, this.P);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (!isAttachedToWindow()) {
            j(getRoot());
        }
        q(true);
        w2.l.j().m();
        this.f9833x0 = true;
        a1.p1 p1Var = this.f9804i0;
        f3.a aVar = (f3.a) p1Var.Q;
        Canvas canvas2 = aVar.f3512a;
        aVar.f3512a = canvas;
        getRoot().i(aVar, null);
        ((f3.a) p1Var.Q).f3512a = canvas2;
        y0.d0 d0Var = this.v0;
        if (d0Var.i()) {
            int i10 = d0Var.f9560b;
            for (int i11 = 0; i11 < i10; i11++) {
                ((l1) ((x3.l1) d0Var.f(i11))).g();
            }
        }
        int i12 = m2.P;
        d0Var.d();
        this.f9833x0 = false;
        y0.d0 d0Var2 = this.f9831w0;
        if (d0Var2 != null) {
            d0Var.c(d0Var2);
            d0Var2.d();
        }
        if (this.f9794d0) {
            v0.a(this, this.f9815n1);
            View view = this.f9792c0;
            if (view != null) {
                v0.a(view, this.f9817o1);
                if (!Float.isNaN(this.f9817o1)) {
                    view.invalidate();
                    drawChild(canvas, view, getDrawingTime());
                }
                this.f9815n1 = Float.NaN;
                this.f9817o1 = Float.NaN;
            } else {
                s8.j.k("frameRateCategoryView");
                throw null;
            }
        }
        getRectManager().a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:641:0x0430, code lost:
    
        if ((r2 / r3) >= 5.0f) goto L246;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r32v0 */
    /* JADX WARN: Type inference failed for: r32v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r32v2 */
    /* JADX WARN: Type inference failed for: r38v0 */
    /* JADX WARN: Type inference failed for: r38v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r38v2 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v40, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r3v94 */
    /* JADX WARN: Type inference failed for: r4v40 */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r4v50, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r4v59 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchGenericMotionEvent(android.view.MotionEvent r43) {
        /*
            Method dump skipped, instructions count: 1951
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.t.dispatchGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x0155, code lost:
    
        if (n(r24) == false) goto L69;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchHoverEvent(android.view.MotionEvent r24) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.t.dispatchHoverEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (isFocused()) {
            int metaState = keyEvent.getMetaState();
            this.f9802h0.getClass();
            o2.f9770a.setValue(new r3.c0(metaState));
            if (!((d3.p) getFocusOwner()).e(keyEvent, d3.k.Q) && !super.dispatchKeyEvent(keyEvent)) {
                return false;
            }
            return true;
        }
        return ((d3.p) getFocusOwner()).e(keyEvent, new c3.b(7, this, keyEvent));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        x3.z0 z0Var;
        if (isFocused()) {
            d3.p pVar = (d3.p) getFocusOwner();
            if (pVar.f2831d.e) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            } else {
                d3.c0 f10 = d3.d.f(pVar.f2830c);
                if (f10 != null) {
                    if (!f10.P.f9666c0) {
                        u3.a.b("visitAncestors called on an unattached node");
                    }
                    y2.q qVar = f10.P;
                    x3.f0 v10 = x3.l.v(f10);
                    while (v10 != null) {
                        if ((v10.v0.f9446f.S & 131072) != 0) {
                            while (qVar != null) {
                                if ((qVar.R & 131072) != 0) {
                                    y2.q qVar2 = qVar;
                                    m2.e eVar = null;
                                    while (qVar2 != null) {
                                        if ((qVar2.R & 131072) != 0 && (qVar2 instanceof x3.k)) {
                                            int i10 = 0;
                                            for (y2.q qVar3 = ((x3.k) qVar2).f9352e0; qVar3 != null; qVar3 = qVar3.U) {
                                                if ((qVar3.R & 131072) != 0) {
                                                    i10++;
                                                    if (i10 == 1) {
                                                        qVar2 = qVar3;
                                                    } else {
                                                        if (eVar == null) {
                                                            eVar = new m2.e(new y2.q[16]);
                                                        }
                                                        if (qVar2 != null) {
                                                            eVar.b(qVar2);
                                                            qVar2 = null;
                                                        }
                                                        eVar.b(qVar3);
                                                    }
                                                }
                                            }
                                            if (i10 == 1) {
                                            }
                                        }
                                        qVar2 = x3.l.e(eVar);
                                    }
                                }
                                qVar = qVar.T;
                            }
                        }
                        v10 = v10.u();
                        if (v10 != null && (z0Var = v10.v0) != null) {
                            qVar = z0Var.e;
                        } else {
                            qVar = null;
                        }
                    }
                }
            }
        }
        if (!super.dispatchKeyEventPreIme(keyEvent)) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z3;
        boolean z10;
        View view;
        Object w0Var;
        d3.c0 g5;
        if (this.f9823r1) {
            j jVar = this.f9821q1;
            removeCallbacks(jVar);
            MotionEvent motionEvent2 = this.f9807j1;
            s8.j.c(motionEvent2);
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.f9823r1 = false;
            } else {
                jVar.run();
            }
        }
        if (!l(motionEvent) && isAttachedToWindow() && (motionEvent.getActionMasked() != 2 || n(motionEvent))) {
            int i10 = i(motionEvent);
            if ((i10 & 2) != 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            if (motionEvent.getActionMasked() != 0 && motionEvent.getActionMasked() != 5) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (!motionEvent.isFromSource(8194) && !motionEvent.isFromSource(1048584)) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z3 && z10) {
                Object parent = getParent();
                if (parent instanceof View) {
                    view = (View) parent;
                } else {
                    view = null;
                }
                if (view == null || (w0Var = view.getTag(2131296323)) == null) {
                    w0Var = new w0(1);
                }
                if (w0Var.equals(new w0(1)) && (g5 = ((d3.p) getFocusOwner()).g()) != null) {
                    x3.c1 u10 = x3.l.u(g5);
                    if (!v3.x.h(u10).K(u10, true).a((Float.floatToRawIntBits(motionEvent.getX()) << 32) | (Float.floatToRawIntBits(motionEvent.getY()) & 4294967295L))) {
                        d3.l.a(getFocusOwner());
                    }
                }
            }
            if ((i10 & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    public final View findViewByAccessibilityIdTraversal(int i10) {
        try {
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(this, Integer.valueOf(i10));
            if (invoke instanceof View) {
                return (View) invoke;
            }
        } catch (NoSuchMethodException unused) {
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i10) {
        int i11;
        if (view != null && !this.M0.f9402c) {
            View rootView = getRootView();
            s8.j.d("null cannot be cast to non-null type android.view.ViewGroup", rootView);
            View findNextFocus = FocusFinder.getInstance().findNextFocus((ViewGroup) rootView, view, i10);
            e3.c cVar = null;
            if (findNextFocus == null || !f0.a(this, findNextFocus)) {
                findNextFocus = null;
            }
            if (view == this) {
                d3.c0 f10 = d3.d.f(((d3.p) getFocusOwner()).f2830c);
                if (f10 != null) {
                    cVar = d3.d.i(f10);
                }
                if (cVar == null) {
                    cVar = d3.h.a(view, this);
                }
            } else {
                cVar = d3.h.a(view, this);
            }
            d3.f d10 = d3.h.d(i10);
            if (d10 != null) {
                i11 = d10.f2820a;
            } else {
                i11 = 6;
            }
            a9.l lVar = new a9.l();
            if (((d3.p) getFocusOwner()).f(i11, cVar, new q3.j(lVar, 2)) == null) {
                return view;
            }
            Object obj = lVar.Q;
            if (obj == null) {
                if (findNextFocus == null) {
                    return super.focusSearch(view, i10);
                }
            } else if (findNextFocus == null || i11 == 1 || i11 == 2 || d3.d.o(d3.d.i((d3.c0) obj), d3.h.a(findNextFocus, this), cVar, i11)) {
                return this;
            }
            return findNextFocus;
        }
        return super.focusSearch(view, i10);
    }

    public final t0 getAndroidViewsHandler$ui() {
        if (this.J0 == null) {
            t0 t0Var = new t0(getContext());
            this.J0 = t0Var;
            addView(t0Var, -1);
            requestLayout();
        }
        t0 t0Var2 = this.J0;
        s8.j.c(t0Var2);
        return t0Var2;
    }

    public z2.g getAutofill() {
        return this.C0;
    }

    public z2.i getAutofillManager() {
        return this.D0;
    }

    public z2.j getAutofillTree() {
        return this.f9828u0;
    }

    public final Configuration getConfiguration() {
        return (Configuration) this.B0.getValue();
    }

    public final a3.h getContentCaptureManager$ui() {
        return this.f9822r0;
    }

    public h8.h getCoroutineContext() {
        return this.f9798f0;
    }

    public u4.c getDensity() {
        return (u4.c) this.f9790b0.getValue();
    }

    public e3.c getEmbeddedViewFocusRect() {
        if (isFocused()) {
            d3.c0 f10 = d3.d.f(((d3.p) getFocusOwner()).f2830c);
            if (f10 == null) {
                return null;
            }
            return d3.d.i(f10);
        }
        View findFocus = findFocus();
        if (findFocus == null) {
            return null;
        }
        return d3.h.a(findFocus, this);
    }

    public d3.l getFocusOwner() {
        return this.f9796e0;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect rect) {
        e3.c embeddedViewFocusRect = getEmbeddedViewFocusRect();
        if (embeddedViewFocusRect != null) {
            rect.left = Math.round(embeddedViewFocusRect.f3042a);
            rect.top = Math.round(embeddedViewFocusRect.f3043b);
            rect.right = Math.round(embeddedViewFocusRect.f3044c);
            rect.bottom = Math.round(embeddedViewFocusRect.f3045d);
            return;
        }
        if (!s8.j.b(((d3.p) getFocusOwner()).f(6, null, n.R), Boolean.TRUE)) {
            rect.set(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        } else {
            super.getFocusedRect(rect);
        }
    }

    public m4.o getFontFamilyResolver() {
        return (m4.o) this.f9795d1.getValue();
    }

    public m4.m getFontLoader() {
        return this.f9793c1;
    }

    public final s1 getFrameEndScheduler$ui() {
        return this.T;
    }

    public f3.w getGraphicsContext() {
        return this.f9826t0;
    }

    public m3.a getHapticFeedBack() {
        return this.f9799f1;
    }

    public boolean getHasPendingMeasureOrLayout() {
        if (!this.M0.f9401b.d() && this.W.isEmpty()) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public int getImportantForAutofill() {
        return 1;
    }

    public n3.b getInputModeManager() {
        return this.f9801g1;
    }

    public final v3.o getInsetsListener() {
        return this.f9808k0;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui() {
        return this.S0;
    }

    @Override // android.view.View, android.view.ViewParent
    public u4.m getLayoutDirection() {
        return (u4.m) this.f9797e1.getValue();
    }

    public long getMeasureIteration() {
        x3.t0 t0Var = this.M0;
        if (!t0Var.f9402c) {
            u3.a.a("measureIteration should be only used during the measure/layout pass");
        }
        return t0Var.f9405g;
    }

    public w3.b getModifierLocalManager() {
        return this.f9803h1;
    }

    public v3.b1 getPlacementScope() {
        int i10 = v3.e1.f9017b;
        return new v3.k0(1, this);
    }

    public r3.s getPointerIconService() {
        return this.f9836y1;
    }

    /* renamed from: getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui, reason: not valid java name */
    public final o3.a m4getPrimaryDirectionalMotionAxisOverridedqNNBbU$ui() {
        return this.R;
    }

    public g4.b getRectManager() {
        return this.f9814n0;
    }

    public t2.d getRetainedValuesStore() {
        return this.V;
    }

    public x3.f0 getRoot() {
        return this.f9810l0;
    }

    public x3.u1 getRootForTest() {
        return this.f9816o0;
    }

    public final boolean getScrollCaptureInProgress$ui() {
        a1.p1 p1Var;
        if (Build.VERSION.SDK_INT >= 31 && (p1Var = this.f9832w1) != null) {
            return ((Boolean) ((k2.j1) p1Var.Q).getValue()).booleanValue();
        }
        return false;
    }

    public f4.t getSemanticsOwner() {
        return this.f9818p0;
    }

    public x3.h0 getSharedDrawScope() {
        return this.S;
    }

    public boolean getShowLayoutBounds() {
        if (Build.VERSION.SDK_INT >= 30) {
            return u0.f9842a.a(this);
        }
        return this.I0;
    }

    public x3.o1 getSnapshotObserver() {
        return this.H0;
    }

    public e2 getSoftwareKeyboardController() {
        return this.f9791b1;
    }

    public n4.w getTextInputService() {
        return this.Z0;
    }

    public h2 getTextToolbar() {
        return this.f9805i1;
    }

    public final x3.t1 getUncaughtExceptionHandler$ui() {
        return null;
    }

    public l2 getViewConfiguration() {
        return this.f9806j0;
    }

    public final l getViewTreeOwners() {
        return (l) this.W0.getValue();
    }

    public n2 getWindowInfo() {
        return this.f9802h0;
    }

    public final z2.c get_autofillManager$ui() {
        return this.D0;
    }

    public final void h(x3.f0 f0Var, boolean z3) {
        this.M0.f(f0Var, z3);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00cc A[Catch: all -> 0x002b, TryCatch #2 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00c4, B:27:0x00cc, B:28:0x00cf, B:30:0x00d3, B:32:0x00d9, B:34:0x00dd, B:35:0x00e3, B:38:0x00eb, B:41:0x00f3, B:42:0x00ff, B:44:0x0105, B:46:0x010b, B:48:0x0111, B:49:0x0117, B:51:0x011b, B:52:0x011f, B:57:0x0132, B:59:0x0136, B:60:0x013d, B:66:0x014e, B:67:0x0158, B:69:0x0160, B:70:0x0163, B:76:0x016a), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00dd A[Catch: all -> 0x002b, TryCatch #2 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00c4, B:27:0x00cc, B:28:0x00cf, B:30:0x00d3, B:32:0x00d9, B:34:0x00dd, B:35:0x00e3, B:38:0x00eb, B:41:0x00f3, B:42:0x00ff, B:44:0x0105, B:46:0x010b, B:48:0x0111, B:49:0x0117, B:51:0x011b, B:52:0x011f, B:57:0x0132, B:59:0x0136, B:60:0x013d, B:66:0x014e, B:67:0x0158, B:69:0x0160, B:70:0x0163, B:76:0x016a), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0111 A[Catch: all -> 0x002b, TryCatch #2 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00c4, B:27:0x00cc, B:28:0x00cf, B:30:0x00d3, B:32:0x00d9, B:34:0x00dd, B:35:0x00e3, B:38:0x00eb, B:41:0x00f3, B:42:0x00ff, B:44:0x0105, B:46:0x010b, B:48:0x0111, B:49:0x0117, B:51:0x011b, B:52:0x011f, B:57:0x0132, B:59:0x0136, B:60:0x013d, B:66:0x014e, B:67:0x0158, B:69:0x0160, B:70:0x0163, B:76:0x016a), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011b A[Catch: all -> 0x002b, TryCatch #2 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00c4, B:27:0x00cc, B:28:0x00cf, B:30:0x00d3, B:32:0x00d9, B:34:0x00dd, B:35:0x00e3, B:38:0x00eb, B:41:0x00f3, B:42:0x00ff, B:44:0x0105, B:46:0x010b, B:48:0x0111, B:49:0x0117, B:51:0x011b, B:52:0x011f, B:57:0x0132, B:59:0x0136, B:60:0x013d, B:66:0x014e, B:67:0x0158, B:69:0x0160, B:70:0x0163, B:76:0x016a), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0136 A[Catch: all -> 0x002b, TryCatch #2 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00c4, B:27:0x00cc, B:28:0x00cf, B:30:0x00d3, B:32:0x00d9, B:34:0x00dd, B:35:0x00e3, B:38:0x00eb, B:41:0x00f3, B:42:0x00ff, B:44:0x0105, B:46:0x010b, B:48:0x0111, B:49:0x0117, B:51:0x011b, B:52:0x011f, B:57:0x0132, B:59:0x0136, B:60:0x013d, B:66:0x014e, B:67:0x0158, B:69:0x0160, B:70:0x0163, B:76:0x016a), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x014e A[Catch: all -> 0x002b, TryCatch #2 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00c4, B:27:0x00cc, B:28:0x00cf, B:30:0x00d3, B:32:0x00d9, B:34:0x00dd, B:35:0x00e3, B:38:0x00eb, B:41:0x00f3, B:42:0x00ff, B:44:0x0105, B:46:0x010b, B:48:0x0111, B:49:0x0117, B:51:0x011b, B:52:0x011f, B:57:0x0132, B:59:0x0136, B:60:0x013d, B:66:0x014e, B:67:0x0158, B:69:0x0160, B:70:0x0163, B:76:0x016a), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0160 A[Catch: all -> 0x002b, TryCatch #2 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00c4, B:27:0x00cc, B:28:0x00cf, B:30:0x00d3, B:32:0x00d9, B:34:0x00dd, B:35:0x00e3, B:38:0x00eb, B:41:0x00f3, B:42:0x00ff, B:44:0x0105, B:46:0x010b, B:48:0x0111, B:49:0x0117, B:51:0x011b, B:52:0x011f, B:57:0x0132, B:59:0x0136, B:60:0x013d, B:66:0x014e, B:67:0x0158, B:69:0x0160, B:70:0x0163, B:76:0x016a), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0163 A[Catch: all -> 0x002b, TryCatch #2 {all -> 0x002b, blocks: (B:5:0x0018, B:7:0x0021, B:25:0x00c4, B:27:0x00cc, B:28:0x00cf, B:30:0x00d3, B:32:0x00d9, B:34:0x00dd, B:35:0x00e3, B:38:0x00eb, B:41:0x00f3, B:42:0x00ff, B:44:0x0105, B:46:0x010b, B:48:0x0111, B:49:0x0117, B:51:0x011b, B:52:0x011f, B:57:0x0132, B:59:0x0136, B:60:0x013d, B:66:0x014e, B:67:0x0158, B:69:0x0160, B:70:0x0163, B:76:0x016a), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x004e A[Catch: all -> 0x0076, TryCatch #0 {all -> 0x0076, blocks: (B:90:0x0034, B:92:0x003e, B:97:0x004e, B:100:0x007d, B:102:0x0081, B:104:0x0090, B:106:0x0096, B:13:0x00a1, B:21:0x00b4, B:23:0x00ba, B:107:0x0056, B:113:0x0062, B:116:0x006a), top: B:89:0x0034 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int i(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.t.i(android.view.MotionEvent):int");
    }

    public final void k(x3.f0 f0Var) {
        this.M0.p(f0Var, false);
        m2.e y5 = f0Var.y();
        Object[] objArr = y5.P;
        int i10 = y5.R;
        for (int i11 = 0; i11 < i10; i11++) {
            k((x3.f0) objArr[i11]);
        }
    }

    public final boolean m(MotionEvent motionEvent) {
        float x10 = motionEvent.getX();
        float y5 = motionEvent.getY();
        if (0.0f <= x10 && x10 <= getWidth() && 0.0f <= y5 && y5 <= getHeight()) {
            return true;
        }
        return false;
    }

    public final boolean n(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        if (motionEvent.getPointerCount() != 1 || (motionEvent2 = this.f9807j1) == null || motionEvent2.getPointerCount() != motionEvent.getPointerCount() || motionEvent.getRawX() != motionEvent2.getRawX() || motionEvent.getRawY() != motionEvent2.getRawY()) {
            return true;
        }
        return false;
    }

    public final void o(float[] fArr) {
        z();
        f3.d0.e(fArr, this.Q0);
        float intBitsToFloat = Float.intBitsToFloat((int) (this.U0 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (this.U0 & 4294967295L));
        float[] fArr2 = this.P0;
        f3.d0.d(fArr2);
        f3.d0.f(fArr2, intBitsToFloat, intBitsToFloat2);
        float f10 = f0.f(fArr2, 0, fArr, 0);
        float f11 = f0.f(fArr2, 0, fArr, 1);
        float f12 = f0.f(fArr2, 0, fArr, 2);
        float f13 = f0.f(fArr2, 0, fArr, 3);
        float f14 = f0.f(fArr2, 1, fArr, 0);
        float f15 = f0.f(fArr2, 1, fArr, 1);
        float f16 = f0.f(fArr2, 1, fArr, 2);
        float f17 = f0.f(fArr2, 1, fArr, 3);
        float f18 = f0.f(fArr2, 2, fArr, 0);
        float f19 = f0.f(fArr2, 2, fArr, 1);
        float f20 = f0.f(fArr2, 2, fArr, 2);
        float f21 = f0.f(fArr2, 2, fArr, 3);
        float f22 = f0.f(fArr2, 3, fArr, 0);
        float f23 = f0.f(fArr2, 3, fArr, 1);
        float f24 = f0.f(fArr2, 3, fArr, 2);
        float f25 = f0.f(fArr2, 3, fArr, 3);
        fArr[0] = f10;
        fArr[1] = f11;
        fArr[2] = f12;
        fArr[3] = f13;
        fArr[4] = f14;
        fArr[5] = f15;
        fArr[6] = f16;
        fArr[7] = f17;
        fArr[8] = f18;
        fArr[9] = f19;
        fArr[10] = f20;
        fArr[11] = f21;
        fArr[12] = f22;
        fArr[13] = f23;
        fArr[14] = f24;
        fArr[15] = f25;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        t2.d dVar;
        androidx.lifecycle.v g5;
        String str;
        Object obj;
        String c10;
        Method method;
        super.onAttachedToWindow();
        if (Build.VERSION.SDK_INT < 30) {
            setShowLayoutBounds(f0.j());
        }
        this.f9808k0.onViewAttachedToWindow(this);
        int i10 = 1;
        androidx.lifecycle.v vVar = null;
        if (D1 == null) {
            s.f fVar = new s.f(i10);
            D1 = fVar;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            try {
                if (f9787z1 == null) {
                    f9787z1 = Class.forName("android.os.SystemProperties");
                }
                if (B1 == null) {
                    StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
                    Class cls = f9787z1;
                    if (cls != null) {
                        method = cls.getDeclaredMethod("addChangeCallback", Runnable.class);
                    } else {
                        method = null;
                    }
                    B1 = method;
                }
                Method method2 = B1;
                if (method2 != null) {
                    method2.invoke(null, fVar);
                }
            } catch (Throwable unused) {
            }
            StrictMode.setVmPolicy(vmPolicy);
        }
        y0.d0 d0Var = C1;
        synchronized (d0Var) {
            d0Var.a(this);
        }
        this.f9802h0.f9784a.setValue(Boolean.valueOf(hasWindowFocus()));
        r1 r1Var = this.f9802h0;
        int i11 = 0;
        new p(this, i11);
        r1Var.getClass();
        k(getRoot());
        j(getRoot());
        getSnapshotObserver().f9372a.d();
        b1.e2 e2Var = this.C0;
        if (e2Var != null) {
            z2.h hVar = z2.h.f10585a;
            hVar.getClass();
            ((AutofillManager) e2Var.R).registerCallback(hVar);
        }
        androidx.lifecycle.t d10 = androidx.lifecycle.m0.d(this);
        e6.e e = d8.h0.e(this);
        androidx.lifecycle.w0 e10 = androidx.lifecycle.m0.e(this);
        s1 s1Var = this.T;
        if (d10 != null && e10 != null && s1Var != null) {
            androidx.lifecycle.v0 e11 = ((b.l) e10).e();
            a4.a aVar = new a4.a(8);
            z5.a aVar2 = z5.a.f10614b;
            s8.j.f("extras", aVar2);
            b1.e2 e2Var2 = new b1.e2(e11, aVar, aVar2);
            s8.e a10 = s8.u.a(u1.class);
            Map map = s8.e.f8506b;
            Class cls2 = a10.f8507a;
            s8.j.f("jClass", cls2);
            if (cls2.isAnonymousClass() || cls2.isLocalClass()) {
                str = null;
            } else if (cls2.isArray()) {
                Class<?> componentType = cls2.getComponentType();
                if (componentType.isPrimitive() && (c10 = s8.w.c(componentType.getName())) != null) {
                    str = c10.concat("Array");
                } else {
                    str = null;
                }
                if (str == null) {
                    str = "kotlin.Array";
                }
            } else {
                String c11 = s8.w.c(cls2.getName());
                if (c11 == null) {
                    str = cls2.getCanonicalName();
                } else {
                    str = c11;
                }
            }
            if (str != null) {
                u1 u1Var = (u1) e2Var2.m(a10, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(str));
                Object parent = getParent();
                s8.j.d("null cannot be cast to non-null type android.view.View", parent);
                int id = ((View) parent).getId();
                y0.w wVar = u1Var.f9843b;
                Object b10 = wVar.b(id);
                if (b10 == null) {
                    b10 = new y0.d0(1);
                    wVar.i(id, b10);
                }
                y0.d0 d0Var2 = (y0.d0) b10;
                Object[] objArr = d0Var2.f9559a;
                int i12 = d0Var2.f9560b;
                while (true) {
                    if (i11 < i12) {
                        obj = objArr[i11];
                        if (!((t1) obj).f9840c) {
                            break;
                        } else {
                            i11++;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                t1 t1Var = (t1) obj;
                if (t1Var == null) {
                    t1Var = new t1();
                    d0Var2.a(t1Var);
                }
                t1Var.f9840c = true;
                this.U = t1Var;
                dVar = t1Var.f9839b;
            } else {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
        } else {
            dVar = null;
        }
        if (dVar == null) {
            dVar = t2.a.P;
        }
        this.V = dVar;
        l viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners == null || (d10 != null && e != null && (d10 != viewTreeOwners.f9752a || e != viewTreeOwners.f9753b || e10 != viewTreeOwners.f9754c))) {
            if (d10 != null) {
                if (e != null) {
                    if (viewTreeOwners != null && (g5 = viewTreeOwners.f9752a.g()) != null) {
                        g5.f(this);
                    }
                    d10.g().a(this);
                    l lVar = new l(d10, e, e10);
                    set_viewTreeOwners(lVar);
                    r8.c cVar = this.X0;
                    if (cVar != null) {
                        cVar.g(lVar);
                    }
                    this.X0 = null;
                } else {
                    throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
                }
            } else {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
        }
        n3.c cVar2 = this.f9801g1;
        if (!isInTouchMode()) {
            i10 = 2;
        }
        cVar2.f6817a.setValue(new n3.a(i10));
        l viewTreeOwners2 = getViewTreeOwners();
        if (viewTreeOwners2 != null) {
            vVar = viewTreeOwners2.f9752a.g();
        }
        if (vVar != null) {
            vVar.a(this);
            vVar.a(this.f9822r0);
            getViewTreeObserver().addOnGlobalLayoutListener(this);
            getViewTreeObserver().addOnScrollChangedListener(this);
            getViewTreeObserver().addOnTouchModeChangeListener(this);
            if (Build.VERSION.SDK_INT >= 31) {
                c0.f9680a.b(this);
            }
            z2.c cVar3 = this.D0;
            if (cVar3 != null) {
                ((d3.p) getFocusOwner()).f2833g.a(cVar3);
                getSemanticsOwner().f3675d.a(cVar3);
            }
            ((d3.p) getFocusOwner()).f2833g.a(this);
            return;
        }
        throw e2.a.c("No lifecycle owner exists");
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        Object obj;
        y2.t tVar = (y2.t) this.f9789a1.get();
        Object obj2 = null;
        if (tVar != null) {
            obj = tVar.f9668b;
        } else {
            obj = null;
        }
        m0 m0Var = (m0) obj;
        if (m0Var == null) {
            return this.Y0.f6879d;
        }
        y2.t tVar2 = (y2.t) m0Var.S.get();
        if (tVar2 != null) {
            obj2 = tVar2.f9668b;
        }
        if (((p1) obj2) != null && (!r1.e)) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        H(configuration);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0056  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.inputmethod.InputConnection onCreateInputConnection(android.view.inputmethod.EditorInfo r14) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y3.t.onCreateInputConnection(android.view.inputmethod.EditorInfo):android.view.inputmethod.InputConnection");
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        f4.r rVar;
        String a10;
        TranslationRequestValue forText;
        ViewTranslationRequest build;
        a3.h hVar = this.f9822r0;
        hVar.getClass();
        for (long j7 : jArr) {
            f4.s sVar = (f4.s) hVar.c().b((int) j7);
            if (sVar != null && (rVar = sVar.f3670a) != null) {
                a3.c.s();
                ViewTranslationRequest.Builder n9 = a3.c.n(hVar.P.getAutofillId(), rVar.f3669g);
                Object g5 = rVar.f3667d.P.g(f4.v.B);
                if (g5 == null) {
                    g5 = null;
                }
                List list = (List) g5;
                if (list != null && (a10 = w4.a.a(list, "\n", null, 62)) != null) {
                    forText = TranslationRequestValue.forText(new i4.g(a10));
                    n9.setValue("android:text", forText);
                    build = n9.build();
                    consumer.accept(build);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        androidx.lifecycle.v vVar;
        super.onDetachedFromWindow();
        this.f9808k0.onViewDetachedFromWindow(this);
        if (this.f9794d0) {
            View view = this.f9792c0;
            if (view != null) {
                removeView(view);
            } else {
                s8.j.k("frameRateCategoryView");
                throw null;
            }
        }
        y0.d0 d0Var = C1;
        synchronized (d0Var) {
            d0Var.j(this);
        }
        w2.u uVar = getSnapshotObserver().f9372a;
        b.y yVar = uVar.f9187h;
        if (yVar != null) {
            yVar.d();
        }
        uVar.a();
        this.f9802h0.getClass();
        l viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            vVar = viewTreeOwners.f9752a.g();
        } else {
            vVar = null;
        }
        if (vVar != null) {
            vVar.f(this.f9822r0);
            vVar.f(this);
            b1.e2 e2Var = this.C0;
            if (e2Var != null) {
                z2.h hVar = z2.h.f10585a;
                hVar.getClass();
                ((AutofillManager) e2Var.R).unregisterCallback(hVar);
            }
            getViewTreeObserver().removeOnGlobalLayoutListener(this);
            getViewTreeObserver().removeOnScrollChangedListener(this);
            getViewTreeObserver().removeOnTouchModeChangeListener(this);
            t1 t1Var = this.U;
            if (t1Var != null) {
                t1Var.f9840c = false;
            }
            this.U = null;
            if (Build.VERSION.SDK_INT >= 31) {
                c0.f9680a.a(this);
            }
            z2.c cVar = this.D0;
            if (cVar != null) {
                getSemanticsOwner().f3675d.j(cVar);
                ((d3.p) getFocusOwner()).f2833g.j(cVar);
            }
            g4.b rectManager = getRectManager();
            a8.l0 l0Var = rectManager.f3883g;
            if (l0Var != null) {
                y2.b.f9648a.removeCallbacks(l0Var);
                rectManager.f3883g = null;
            }
            ((d3.p) getFocusOwner()).f2833g.j(this);
            return;
        }
        throw e2.a.c("No lifecycle owner exists");
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z3, int i10, Rect rect) {
        super.onFocusChanged(z3, i10, rect);
        if (!z3 && !hasFocus()) {
            d3.p pVar = (d3.p) getFocusOwner();
            d3.d.d(pVar.f2830c, true);
            if (pVar.g() != null) {
                d3.c0 g5 = pVar.g();
                pVar.j(null);
                if (g5 != null) {
                    g5.P0(d3.a0.P, d3.a0.R);
                }
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.S0 = 0L;
        I();
        int i10 = Build.VERSION.SDK_INT;
        if (32 <= i10 && i10 < 34) {
            H(getResources().getConfiguration());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i10, int i11, int i12, int i13) {
        this.S0 = 0L;
        this.M0.j(this.f9827t1);
        this.K0 = null;
        I();
        if (this.J0 != null) {
            getAndroidViewsHandler$ui().layout(0, 0, i12 - i10, i13 - i11);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        x3.t0 t0Var = this.M0;
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                k(getRoot());
            }
            long f10 = f(i10);
            long f11 = f(i11);
            long v10 = f2.e.v((int) (f10 >>> 32), (int) (f10 & 4294967295L), (int) (f11 >>> 32), (int) (4294967295L & f11));
            u4.a aVar = this.K0;
            if (aVar == null) {
                this.K0 = new u4.a(v10);
                this.L0 = false;
            } else if (!u4.a.b(aVar.f8670a, v10)) {
                this.L0 = true;
            }
            t0Var.q(v10);
            t0Var.l();
            setMeasuredDimension(getRoot().f9312w0.f9347p.P, getRoot().f9312w0.f9347p.Q);
            if (this.J0 != null) {
                getAndroidViewsHandler$ui().measure(View.MeasureSpec.makeMeasureSpec(getRoot().f9312w0.f9347p.P, 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().f9312w0.f9347p.Q, 1073741824));
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i10) {
        if (viewStructure != null) {
            z2.c cVar = this.D0;
            if (cVar != null) {
                x3.f0 f0Var = cVar.Q.f3672a;
                AutofillId autofillId = cVar.V;
                String str = cVar.T;
                g4.b bVar = cVar.S;
                f2.f.I(viewStructure, f0Var, autofillId, str, bVar);
                Object[] objArr = y0.m0.f9591a;
                y0.d0 d0Var = new y0.d0(2);
                d0Var.a(f0Var);
                d0Var.a(viewStructure);
                while (d0Var.i()) {
                    Object k10 = d0Var.k(d0Var.f9560b - 1);
                    s8.j.d("null cannot be cast to non-null type android.view.ViewStructure", k10);
                    ViewStructure viewStructure2 = (ViewStructure) k10;
                    Object k11 = d0Var.k(d0Var.f9560b - 1);
                    s8.j.d("null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsInfo", k11);
                    m2.b bVar2 = (m2.b) ((x3.f0) k11).n();
                    int i11 = ((m2.e) bVar2.Q).R;
                    for (int i12 = 0; i12 < i11; i12++) {
                        x3.f0 f0Var2 = (x3.f0) bVar2.get(i12);
                        if (!f0Var2.G0 && f0Var2.H() && f0Var2.I()) {
                            f4.n w10 = f0Var2.w();
                            if (w10 != null) {
                                y0.h0 h0Var = w10.P;
                                if (h0Var.b(f4.m.f3642g) || h0Var.b(f4.m.f3643h) || h0Var.b(f4.v.f3692q) || h0Var.b(f4.v.f3693r)) {
                                    ViewStructure newChild = viewStructure2.newChild(viewStructure2.addChildCount(1));
                                    f2.f.I(newChild, f0Var2, autofillId, str, bVar);
                                    d0Var.a(f0Var2);
                                    d0Var.a(newChild);
                                }
                            }
                            d0Var.a(f0Var2);
                            d0Var.a(viewStructure2);
                        }
                    }
                }
            }
            b1.e2 e2Var = this.C0;
            if (e2Var != null) {
                z2.j jVar = (z2.j) e2Var.Q;
                LinkedHashMap linkedHashMap = jVar.f10586a;
                LinkedHashMap linkedHashMap2 = jVar.f10586a;
                if (!linkedHashMap.isEmpty()) {
                    int addChildCount = viewStructure.addChildCount(linkedHashMap2.size());
                    Iterator it = linkedHashMap2.entrySet().iterator();
                    if (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        int intValue = ((Number) entry.getKey()).intValue();
                        if (entry.getValue() == null) {
                            ViewStructure newChild2 = viewStructure.newChild(addChildCount);
                            newChild2.setAutofillId((AutofillId) e2Var.S, intValue);
                            newChild2.setId(intValue, ((t) e2Var.P).getContext().getPackageName(), null, null);
                            newChild2.setAutofillType(1);
                            throw null;
                        }
                        throw new ClassCastException();
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i10) {
        r3.r rVar;
        int toolType = motionEvent.getToolType(i10);
        if (!motionEvent.isFromSource(8194) && motionEvent.isFromSource(16386) && ((toolType == 2 || toolType == 4) && (rVar = ((q) getPointerIconService()).f9778a) != null)) {
            Context context = getContext();
            if (rVar instanceof r3.a) {
                return PointerIcon.getSystemIcon(context, ((r3.a) rVar).f7870b);
            }
            return PointerIcon.getSystemIcon(context, 1000);
        }
        return super.onResolvePointerIcon(motionEvent, i10);
    }

    @Override // androidx.lifecycle.e
    public final void onResume(androidx.lifecycle.t tVar) {
        k2.g gVar;
        if (Build.VERSION.SDK_INT < 30) {
            setShowLayoutBounds(f0.j());
        }
        t1 t1Var = this.U;
        if (t1Var != null) {
            s1 s1Var = this.T;
            s8.j.c(s1Var);
            s.r0 r0Var = t1Var.f9838a;
            t2.c cVar = (t2.c) r0Var.Q;
            if (cVar.P && !cVar.R) {
                try {
                    gVar = ((y2) s1Var).f9855a.s(new a1.c0(16, t1Var));
                } catch (CancellationException unused) {
                    t2.c cVar2 = (t2.c) r0Var.Q;
                    if (!cVar2.Q) {
                        if (cVar2.R) {
                            u2.a.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                        }
                        cVar2.a();
                        cVar2.R = true;
                    }
                    gVar = null;
                }
                k2.g gVar2 = t1Var.f9841d;
                if (gVar2 != null) {
                    gVar2.cancel();
                }
                t1Var.f9841d = gVar;
            }
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i10) {
        u4.m mVar;
        if (this.Q) {
            int[] iArr = d3.h.f2821a;
            if (i10 != 0) {
                if (i10 != 1) {
                    mVar = null;
                } else {
                    mVar = u4.m.Q;
                }
            } else {
                mVar = u4.m.P;
            }
            if (mVar == null) {
                mVar = u4.m.P;
            }
            setLayoutDirection(mVar);
        }
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [e4.h, s8.a] */
    @Override // android.view.View
    public final void onScrollCaptureSearch(Rect rect, Point point, Consumer consumer) {
        a1.p1 p1Var;
        Object obj;
        if (Build.VERSION.SDK_INT >= 31 && (p1Var = this.f9832w1) != null) {
            f4.t semanticsOwner = getSemanticsOwner();
            h8.h coroutineContext = getCoroutineContext();
            m2.e eVar = new m2.e(new e4.i[16]);
            z.c.S(semanticsOwner.a(), 0, new s8.a(1, 8, m2.e.class, eVar, "add", "add(Ljava/lang/Object;)Z"));
            d8.l.o0(eVar.P, new b8.c0(4, new r8.c[]{e4.b.S, e4.b.T}), 0, eVar.R);
            int i10 = eVar.R;
            if (i10 == 0) {
                obj = null;
            } else {
                obj = eVar.P[i10 - 1];
            }
            e4.i iVar = (e4.i) obj;
            if (iVar != null) {
                u4.k kVar = iVar.f3064c;
                e4.d dVar = new e4.d(iVar.f3062a, kVar, d9.z.a(coroutineContext), p1Var, this);
                x3.c1 c1Var = iVar.f3065d;
                e3.c K = v3.x.h(c1Var).K(c1Var, true);
                long c10 = kVar.c();
                ScrollCaptureTarget i11 = a3.c.i(this, f3.y.v(f2.a.H(K)), new Point((int) (c10 >> 32), (int) (c10 & 4294967295L)), dVar);
                i11.setScrollBounds(f3.y.v(kVar));
                consumer.accept(i11);
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        I();
    }

    @Override // androidx.lifecycle.e
    public final void onStop(androidx.lifecycle.t tVar) {
        t1 t1Var = this.U;
        if (t1Var != null) {
            t2.c cVar = (t2.c) t1Var.f9838a.Q;
            if (cVar.P && !cVar.R) {
                k2.g gVar = t1Var.f9841d;
                if (gVar != null) {
                    gVar.cancel();
                }
                t1Var.f9841d = null;
                return;
            }
            if (!cVar.Q) {
                if (!cVar.R) {
                    u2.a.a("ManagedValuesStore tried to leave composition twice. Is the store installed in multiple places?");
                }
                if (!cVar.S.i()) {
                    u2.a.a("Attempted to start retaining exited values with pending exited values");
                }
                cVar.R = false;
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
    public final void onTouchModeChanged(boolean z3) {
        int i10;
        if (z3) {
            i10 = 1;
        } else {
            i10 = 2;
        }
        this.f9801g1.f6817a.setValue(new n3.a(i10));
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        a3.h hVar = this.f9822r0;
        hVar.getClass();
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        if (s8.j.b(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            a.a.d(hVar, longSparseArray);
        } else {
            hVar.P.post(new a3.d(0, hVar, longSparseArray));
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z3) {
        boolean j7;
        this.f9802h0.f9784a.setValue(Boolean.valueOf(z3));
        this.f9830v1 = true;
        super.onWindowFocusChanged(z3);
        if (z3 && Build.VERSION.SDK_INT < 30 && getShowLayoutBounds() != (j7 = f0.j())) {
            setShowLayoutBounds(j7);
            j(getRoot());
        }
    }

    public final long p(long j7) {
        z();
        long b10 = f3.d0.b(j7, this.Q0);
        float intBitsToFloat = Float.intBitsToFloat((int) (this.U0 >> 32)) + Float.intBitsToFloat((int) (b10 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (this.U0 & 4294967295L)) + Float.intBitsToFloat((int) (b10 & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
    }

    public final void q(boolean z3) {
        p pVar;
        x3.t0 t0Var = this.M0;
        if (!t0Var.f9401b.d() && ((m2.e) t0Var.e.f9349a).R == 0) {
            return;
        }
        Trace.beginSection("AndroidOwner:measureAndLayout");
        if (z3) {
            try {
                pVar = this.f9827t1;
            } finally {
                Trace.endSection();
            }
        } else {
            pVar = null;
        }
        if (t0Var.j(pVar)) {
            requestLayout();
        }
        t0Var.a(false);
        if (this.f9835y0) {
            getViewTreeObserver().dispatchOnGlobalLayout();
            this.f9835y0 = false;
        }
    }

    public final void r(x3.f0 f0Var, long j7) {
        x3.t0 t0Var = this.M0;
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            t0Var.k(f0Var, j7);
            if (!t0Var.f9401b.d()) {
                t0Var.a(false);
                if (this.f9835y0) {
                    getViewTreeObserver().dispatchOnGlobalLayout();
                    this.f9835y0 = false;
                }
            }
            getRectManager().a();
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i10, Rect rect) {
        int i11;
        e3.c cVar;
        if (!isFocused()) {
            d3.f d10 = d3.h.d(i10);
            if (d10 != null) {
                i11 = d10.f2820a;
            } else {
                i11 = 7;
            }
            d3.l focusOwner = getFocusOwner();
            if (rect != null) {
                cVar = f3.y.z(rect);
            } else {
                cVar = null;
            }
            Boolean f10 = ((d3.p) focusOwner).f(i11, cVar, new d3.o(i11, 3));
            Boolean bool = Boolean.TRUE;
            if (!s8.j.b(f10, bool)) {
                if (!s8.j.b(((d3.p) getFocusOwner()).f(i11, null, new d3.o(i11, 4)), bool)) {
                    if (hasFocus()) {
                        if (i11 == 1 || i11 == 2) {
                            return ((d3.p) getFocusOwner()).i(i11);
                        }
                        return false;
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean s(int i10) {
        View view;
        if (i10 != 7 && i10 != 8) {
            Integer c10 = d3.h.c(i10);
            if (c10 != null) {
                int intValue = c10.intValue();
                d3.c0 g5 = ((d3.p) getFocusOwner()).g();
                if (g5 != null) {
                    Integer c11 = d3.h.c(i10);
                    if (c11 != null) {
                        int intValue2 = c11.intValue();
                        x4.w wVar = x3.l.v(g5).f9295e0;
                        if (wVar != null) {
                            view = wVar.getInteropView();
                        } else {
                            view = null;
                        }
                        View findFocus = findFocus();
                        FocusFinder focusFinder = FocusFinder.getInstance();
                        View rootView = getRootView();
                        s8.j.d("null cannot be cast to non-null type android.view.ViewGroup", rootView);
                        View findNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, findFocus, intValue2);
                        if (findNextFocus == null || view == null || !f0.a(view, findNextFocus)) {
                            findNextFocus = null;
                        }
                        if (findNextFocus != null) {
                            return d3.h.b(findNextFocus, Integer.valueOf(intValue), null);
                        }
                        return false;
                    }
                    throw e2.a.c("Invalid focus direction");
                }
                throw new IllegalStateException("findNextViewInEmbeddedView called when owner does not have anything focused.");
            }
            throw e2.a.c("Invalid focus direction");
        }
        return false;
    }

    public void setAccessibilityEventBatchIntervalMillis(long j7) {
        this.f9820q0.W = j7;
    }

    public final void setConfiguration(Configuration configuration) {
        this.B0.setValue(configuration);
    }

    public final void setContentCaptureManager$ui(a3.h hVar) {
        this.f9822r0 = hVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public void setCoroutineContext(h8.h hVar) {
        this.f9798f0 = hVar;
        y2.q qVar = getRoot().v0.f9446f;
        if (qVar instanceof r3.l0) {
            ((r3.l0) qVar).Q0();
        }
        if (!qVar.P.f9666c0) {
            u3.a.b("visitSubtreeIf called on an unattached node");
        }
        m2.e eVar = new m2.e(new y2.q[16]);
        y2.q qVar2 = qVar.P;
        y2.q qVar3 = qVar2.U;
        if (qVar3 == null) {
            x3.l.b(eVar, qVar2);
        } else {
            eVar.b(qVar3);
        }
        while (true) {
            int i10 = eVar.R;
            if (i10 != 0) {
                y2.q qVar4 = (y2.q) eVar.k(i10 - 1);
                if ((qVar4.S & 16) != 0) {
                    for (y2.q qVar5 = qVar4; qVar5 != null && qVar5.f9666c0; qVar5 = qVar5.U) {
                        if ((qVar5.R & 16) != 0) {
                            x3.k kVar = qVar5;
                            ?? r4 = 0;
                            while (kVar != 0) {
                                if (kVar instanceof x3.r1) {
                                    x3.r1 r1Var = (x3.r1) kVar;
                                    if (r1Var instanceof r3.l0) {
                                        ((r3.l0) r1Var).Q0();
                                    }
                                } else if ((kVar.R & 16) != 0 && (kVar instanceof x3.k)) {
                                    y2.q qVar6 = kVar.f9352e0;
                                    int i11 = 0;
                                    kVar = kVar;
                                    r4 = r4;
                                    while (qVar6 != null) {
                                        if ((qVar6.R & 16) != 0) {
                                            i11++;
                                            r4 = r4;
                                            if (i11 == 1) {
                                                kVar = qVar6;
                                            } else {
                                                if (r4 == 0) {
                                                    r4 = new m2.e(new y2.q[16]);
                                                }
                                                if (kVar != 0) {
                                                    r4.b(kVar);
                                                    kVar = 0;
                                                }
                                                r4.b(qVar6);
                                            }
                                        }
                                        qVar6 = qVar6.U;
                                        kVar = kVar;
                                        r4 = r4;
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                kVar = x3.l.e(r4);
                            }
                        }
                    }
                }
                x3.l.b(eVar, qVar4);
            } else {
                return;
            }
        }
    }

    public final void setFrameEndScheduler$ui(s1 s1Var) {
        this.T = s1Var;
    }

    public final void setLastMatrixRecalculationAnimationTime$ui(long j7) {
        this.S0 = j7;
    }

    public final void setOnViewTreeOwnersAvailable(r8.c cVar) {
        l viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            cVar.g(viewTreeOwners);
        }
        if (!isAttachedToWindow()) {
            this.X0 = cVar;
        }
    }

    /* renamed from: setPrimaryDirectionalMotionAxisOverride-r2epLt8$ui, reason: not valid java name */
    public final void m5setPrimaryDirectionalMotionAxisOverrider2epLt8$ui(o3.a aVar) {
        this.R = aVar;
    }

    public void setShowLayoutBounds(boolean z3) {
        this.I0 = z3;
    }

    public void setUncaughtExceptionHandler(x3.t1 t1Var) {
        this.M0.getClass();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final void t(x3.l1 l1Var, boolean z3) {
        y0.d0 d0Var = this.v0;
        if (!z3) {
            if (!this.f9833x0) {
                d0Var.j(l1Var);
                y0.d0 d0Var2 = this.f9831w0;
                if (d0Var2 != null) {
                    d0Var2.j(l1Var);
                    return;
                }
                return;
            }
            return;
        }
        if (!this.f9833x0) {
            d0Var.a(l1Var);
            return;
        }
        y0.d0 d0Var3 = this.f9831w0;
        if (d0Var3 == null) {
            d0Var3 = new y0.d0();
            this.f9831w0 = d0Var3;
        }
        d0Var3.a(l1Var);
    }

    public final void u() {
        if (this.E0) {
            w2.u uVar = getSnapshotObserver().f9372a;
            synchronized (uVar.f9186g) {
                try {
                    m2.e eVar = uVar.f9185f;
                    int i10 = eVar.R;
                    int i11 = 0;
                    for (int i12 = 0; i12 < i10; i12++) {
                        w2.t tVar = (w2.t) eVar.P[i12];
                        tVar.d();
                        if (!tVar.f9173f.j()) {
                            i11++;
                        } else if (i11 > 0) {
                            Object[] objArr = eVar.P;
                            objArr[i12 - i11] = objArr[i12];
                        }
                    }
                    int i13 = i10 - i11;
                    d8.l.b0(eVar.P, i13, i10);
                    eVar.R = i13;
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.E0 = false;
        }
        t0 t0Var = this.J0;
        if (t0Var != null) {
            e(t0Var);
        }
        z2.c cVar = this.D0;
        if (cVar != null) {
            y0.x xVar = cVar.W;
            if (xVar.f9618d == 0 && cVar.X) {
                ((AutofillManager) cVar.P.Q).commit();
                cVar.X = false;
            }
            if (xVar.f9618d != 0) {
                cVar.X = true;
            }
        }
        while (this.f9813m1.i() && this.f9813m1.f(0) != null) {
            int i14 = this.f9813m1.f9560b;
            for (int i15 = 0; i15 < i14; i15++) {
                r8.a aVar = (r8.a) this.f9813m1.f(i15);
                y0.d0 d0Var = this.f9813m1;
                if (i15 >= 0 && i15 < d0Var.f9560b) {
                    Object[] objArr2 = d0Var.f9559a;
                    Object obj = objArr2[i15];
                    objArr2[i15] = null;
                    if (aVar != null) {
                        aVar.a();
                    }
                } else {
                    d0Var.n(i15);
                    throw null;
                }
            }
            this.f9813m1.l(0, i14);
        }
    }

    public final void v(x3.f0 f0Var) {
        z zVar = this.f9820q0;
        zVar.f9869n0 = true;
        if (zVar.q()) {
            zVar.r(f0Var);
        }
        a3.h hVar = this.f9822r0;
        hVar.V = true;
        if (hVar.d()) {
            hVar.W.r(c8.a0.f1343a);
        }
    }

    public final void w(x3.f0 f0Var, boolean z3, boolean z10, boolean z11) {
        x3.f0 u10;
        x3.f0 u11;
        x3.t0 t0Var = this.M0;
        if (z3) {
            v2.h hVar = t0Var.f9401b;
            x3.f0 f0Var2 = f0Var.X;
            x3.j0 j0Var = f0Var.f9312w0;
            if (f0Var2 == null) {
                u3.a.b("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
            }
            int ordinal = j0Var.f9336d.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal != 2 && ordinal != 3) {
                        if (ordinal == 4) {
                            if (!j0Var.e || z10) {
                                j0Var.e = true;
                                j0Var.f9347p.f9422j0 = true;
                                if (!f0Var.G0) {
                                    if ((!s8.j.b(f0Var.J(), Boolean.TRUE) && !x3.t0.h(f0Var)) || ((u10 = f0Var.u()) != null && u10.f9312w0.e)) {
                                        if ((f0Var.I() || x3.t0.i(f0Var)) && ((u11 = f0Var.u()) == null || !u11.q())) {
                                            hVar.a(f0Var, x3.t.R);
                                        }
                                    } else {
                                        hVar.a(f0Var, x3.t.P);
                                    }
                                    if (!t0Var.f9403d && z11) {
                                        C(f0Var);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        throw new RuntimeException();
                    }
                } else {
                    return;
                }
            }
            t0Var.f9406h.b(new x3.s0(f0Var, true, z10));
            return;
        }
        if (t0Var.p(f0Var, z10) && z11) {
            C(f0Var);
        }
    }

    public final void x(x3.f0 f0Var, boolean z3, boolean z10) {
        boolean z11;
        x3.j0 j0Var = f0Var.f9312w0;
        x3.t0 t0Var = this.M0;
        if (z3) {
            v2.h hVar = t0Var.f9401b;
            int ordinal = j0Var.f9336d.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        if (ordinal != 3) {
                            if (ordinal != 4) {
                                throw new RuntimeException();
                            }
                        } else {
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
            if ((!j0Var.e && !j0Var.f9337f) || z10) {
                j0Var.f9337f = true;
                j0Var.f9338g = true;
                x3.v0 v0Var = j0Var.f9347p;
                v0Var.f9423k0 = true;
                v0Var.f9424l0 = true;
                if (!f0Var.G0) {
                    x3.f0 u10 = f0Var.u();
                    if (s8.j.b(f0Var.J(), Boolean.TRUE) && ((u10 == null || !u10.f9312w0.e) && (u10 == null || !u10.f9312w0.f9337f))) {
                        hVar.a(f0Var, x3.t.Q);
                    } else if (f0Var.I() && ((u10 == null || !u10.p()) && (u10 == null || !u10.q()))) {
                        hVar.a(f0Var, x3.t.S);
                    }
                    if (!t0Var.f9403d) {
                        C(null);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        t0Var.getClass();
        int ordinal2 = j0Var.f9336d.ordinal();
        if (ordinal2 != 0 && ordinal2 != 1 && ordinal2 != 2 && ordinal2 != 3) {
            if (ordinal2 == 4) {
                x3.f0 u11 = f0Var.u();
                if (u11 != null && !u11.I()) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (!z10) {
                    if (!f0Var.q()) {
                        if (f0Var.p() && f0Var.I() == z11 && f0Var.I() == j0Var.f9347p.f9421i0) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                x3.v0 v0Var2 = j0Var.f9347p;
                v0Var2.f9423k0 = true;
                v0Var2.f9424l0 = true;
                if (!f0Var.G0 && v0Var2.f9421i0 && z11) {
                    if ((u11 == null || !u11.p()) && (u11 == null || !u11.q())) {
                        t0Var.f9401b.a(f0Var, x3.t.S);
                    }
                    if (!t0Var.f9403d) {
                        C(null);
                        return;
                    }
                    return;
                }
                return;
            }
            throw new RuntimeException();
        }
    }

    public final void y() {
        z zVar = this.f9820q0;
        zVar.f9869n0 = true;
        if (zVar.q() && !zVar.f9879y0) {
            zVar.f9879y0 = true;
            zVar.Y.post(zVar.A0);
        }
        a3.h hVar = this.f9822r0;
        hVar.V = true;
        if (hVar.d() && !hVar.f116c0) {
            hVar.f116c0 = true;
            hVar.X.post(hVar.f117d0);
        }
    }

    public final void z() {
        if (!this.T0) {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            if (currentAnimationTimeMillis != this.S0) {
                this.S0 = currentAnimationTimeMillis;
                x0 x0Var = this.f9829u1;
                float[] fArr = this.Q0;
                x0Var.a(this, fArr);
                f0.l(fArr, this.R0);
                ViewParent parent = getParent();
                View view = this;
                while (parent instanceof ViewGroup) {
                    view = (View) parent;
                    parent = ((ViewGroup) view).getParent();
                }
                int[] iArr = this.O0;
                view.getLocationOnScreen(iArr);
                float f10 = iArr[0];
                float f11 = iArr[1];
                view.getLocationInWindow(iArr);
                float f12 = iArr[0];
                float f13 = f11 - iArr[1];
                this.U0 = (Float.floatToRawIntBits(f10 - f12) << 32) | (Float.floatToRawIntBits(f13) & 4294967295L);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10) {
        s8.j.c(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addViewInLayout(view, i10, layoutParams, true);
    }

    public g getAccessibilityManager() {
        return this.f9824s0;
    }

    /* renamed from: getClipboard, reason: merged with bridge method [inline-methods] */
    public h m7getClipboard() {
        return this.G0;
    }

    public i getClipboardManager() {
        return this.F0;
    }

    /* renamed from: getDragAndDropManager, reason: merged with bridge method [inline-methods] */
    public b3.b m9getDragAndDropManager() {
        return this.f9800g0;
    }

    public y0.w getLayoutNodes() {
        return this.f9812m0;
    }

    public t getOutOfFrameExecutor() {
        if (isAttachedToWindow()) {
            return this;
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, int i11) {
        ViewGroup.LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
        generateDefaultLayoutParams.width = i10;
        generateDefaultLayoutParams.height = i11;
        addViewInLayout(view, -1, generateDefaultLayoutParams, true);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i10, layoutParams, true);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, -1, layoutParams, true);
    }

    @c8.c
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui$annotations() {
    }

    /* renamed from: getPrimaryDirectionalMotionAxisOverride-dqNNBbU$ui$annotations, reason: not valid java name */
    public static /* synthetic */ void m3getPrimaryDirectionalMotionAxisOverridedqNNBbU$ui$annotations() {
    }

    public static /* synthetic */ void getRoot$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    @c8.c
    public static /* synthetic */ void getTextInputService$annotations() {
    }

    public View getView() {
        return this;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    public final void setUncaughtExceptionHandler$ui(x3.t1 t1Var) {
    }
}
