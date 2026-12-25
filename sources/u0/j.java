package u0;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import android.util.Rational;
import android.util.Size;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.camera.view.internal.compat.quirk.SurfaceViewNotCroppedByParentQuirk;
import androidx.camera.view.internal.compat.quirk.SurfaceViewStretchedQuirk;
import androidx.lifecycle.b0;
import androidx.lifecycle.z;
import f0.a0;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import l5.w;
import s.r0;
import z.b1;
import z.d1;
import z.n1;
import z.p0;
import z.q1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j extends FrameLayout {
    public g P;
    public k Q;
    public final o R;
    public final d S;
    public boolean T;
    public final b0 U;
    public final AtomicReference V;
    public final l W;

    /* renamed from: a0, reason: collision with root package name */
    public a0 f8645a0;

    /* renamed from: b0, reason: collision with root package name */
    public final f f8646b0;

    /* renamed from: c0, reason: collision with root package name */
    public final e f8647c0;

    /* renamed from: d0, reason: collision with root package name */
    public final r0 f8648d0;

    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.lifecycle.b0, androidx.lifecycle.z] */
    /* JADX WARN: Type inference failed for: r0v6, types: [u0.e] */
    /* JADX WARN: Type inference failed for: r7v0, types: [u0.d, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v10, types: [android.view.View, u0.o] */
    public j(Context context) {
        super(context, null, 0, 0);
        this.P = g.PERFORMANCE;
        ?? obj = new Object();
        obj.f8642h = h.FILL_CENTER;
        this.S = obj;
        this.T = true;
        this.U = new z(i.P);
        this.V = new AtomicReference();
        this.W = new l(obj);
        this.f8646b0 = new f(this);
        this.f8647c0 = new View.OnLayoutChangeListener() { // from class: u0.e
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                if (i12 - i10 == i16 - i14 && i13 - i11 == i17 - i15) {
                    return;
                }
                j jVar = j.this;
                jVar.a();
                f2.a.e();
                jVar.getViewPort();
            }
        };
        this.f8648d0 = new r0(15, this);
        f2.a.e();
        Resources.Theme theme = context.getTheme();
        int[] iArr = m.f8655a;
        TypedArray obtainStyledAttributes = theme.obtainStyledAttributes(null, iArr, 0, 0);
        WeakHashMap weakHashMap = w.f6235a;
        l5.u.b(this, context, iArr, null, obtainStyledAttributes, 0, 0);
        try {
            int integer = obtainStyledAttributes.getInteger(1, obj.f8642h.P);
            for (h hVar : h.values()) {
                if (hVar.P == integer) {
                    setScaleType(hVar);
                    int integer2 = obtainStyledAttributes.getInteger(0, 0);
                    for (g gVar : g.values()) {
                        if (gVar.P == integer2) {
                            setImplementationMode(gVar);
                            obtainStyledAttributes.recycle();
                            new t6.e(context, new b1.z(19));
                            if (getBackground() == null) {
                                setBackgroundColor(getContext().getColor(R.color.black));
                            }
                            ?? view = new View(context, null, 0, 0);
                            view.setBackgroundColor(-1);
                            view.setAlpha(0.0f);
                            view.setElevation(Float.MAX_VALUE);
                            this.R = view;
                            view.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
                            return;
                        }
                    }
                    throw new IllegalArgumentException("Unknown implementation mode id " + integer2);
                }
            }
            throw new IllegalArgumentException("Unknown scale type id " + integer);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static boolean b(n1 n1Var, g gVar) {
        boolean z3;
        boolean equals = n1Var.f10504d.o().h().equals("androidx.camera.camera2.legacy");
        if (w0.a.f9122a.j(SurfaceViewStretchedQuirk.class) == null && w0.a.f9122a.j(SurfaceViewNotCroppedByParentQuirk.class) == null) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!equals && !z3) {
            int ordinal = gVar.ordinal();
            if (ordinal == 0) {
                return false;
            }
            if (ordinal != 1) {
                throw new IllegalArgumentException("Invalid implementation mode: " + gVar);
            }
        }
        return true;
    }

    private DisplayManager getDisplayManager() {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        return (DisplayManager) context.getSystemService("display");
    }

    private p0 getScreenFlashInternal() {
        return this.R.getScreenFlash();
    }

    private int getViewPortScaleType() {
        int ordinal = getScaleType().ordinal();
        if (ordinal != 0) {
            int i10 = 1;
            if (ordinal != 1) {
                i10 = 2;
                if (ordinal != 2) {
                    i10 = 3;
                    if (ordinal != 3 && ordinal != 4 && ordinal != 5) {
                        throw new IllegalStateException("Unexpected scale type: " + getScaleType());
                    }
                }
            }
            return i10;
        }
        return 0;
    }

    private void setScreenFlashUiInfo(p0 p0Var) {
        f2.c.q("PreviewView", "setScreenFlashUiInfo: mCameraController is null!");
    }

    public final void a() {
        Rect rect;
        Display defaultDisplay;
        a0 a0Var;
        f2.a.e();
        if (this.Q != null) {
            if (this.T && (defaultDisplay = getDefaultDisplay()) != null && (a0Var = this.f8645a0) != null) {
                d dVar = this.S;
                int k10 = a0Var.k(defaultDisplay.getRotation());
                int rotation = defaultDisplay.getRotation();
                if (dVar.f8641g) {
                    dVar.f8638c = k10;
                    dVar.e = rotation;
                }
            }
            this.Q.f();
        }
        l lVar = this.W;
        Size size = new Size(getWidth(), getHeight());
        int layoutDirection = getLayoutDirection();
        lVar.getClass();
        f2.a.e();
        synchronized (lVar) {
            try {
                if (size.getWidth() != 0 && size.getHeight() != 0 && (rect = lVar.f8654b) != null) {
                    lVar.f8653a.a(size, layoutDirection, rect);
                }
            } finally {
            }
        }
    }

    public Bitmap getBitmap() {
        f2.a.e();
        k kVar = this.Q;
        if (kVar != null) {
            FrameLayout frameLayout = kVar.f8650b;
            Bitmap b10 = kVar.b();
            if (b10 == null) {
                return null;
            }
            d dVar = kVar.f8651c;
            Size size = new Size(frameLayout.getWidth(), frameLayout.getHeight());
            int layoutDirection = frameLayout.getLayoutDirection();
            if (!dVar.f()) {
                return b10;
            }
            Matrix d10 = dVar.d();
            RectF e = dVar.e(size, layoutDirection);
            Bitmap createBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), b10.getConfig());
            Canvas canvas = new Canvas(createBitmap);
            Matrix matrix = new Matrix();
            matrix.postConcat(d10);
            matrix.postScale(e.width() / dVar.f8636a.getWidth(), e.height() / dVar.f8636a.getHeight());
            matrix.postTranslate(e.left, e.top);
            canvas.drawBitmap(b10, matrix, new Paint(7));
            return createBitmap;
        }
        return null;
    }

    public a getController() {
        f2.a.e();
        return null;
    }

    public Display getDefaultDisplay() {
        if (getDisplay() == null) {
            return null;
        }
        Display display = getDisplayManager().getDisplay(0);
        if (display != null) {
            return display;
        }
        return getDisplay();
    }

    public g getImplementationMode() {
        f2.a.e();
        return this.P;
    }

    public b1 getMeteringPointFactory() {
        f2.a.e();
        return this.W;
    }

    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object, x0.a] */
    public x0.a getOutputTransform() {
        Matrix matrix;
        d dVar = this.S;
        f2.a.e();
        try {
            matrix = dVar.c(new Size(getWidth(), getHeight()), getLayoutDirection());
        } catch (IllegalStateException unused) {
            matrix = null;
        }
        Rect rect = dVar.f8637b;
        if (matrix != null && rect != null) {
            RectF rectF = g0.f.f3776a;
            RectF rectF2 = new RectF(rect);
            Matrix matrix2 = new Matrix();
            matrix2.setRectToRect(g0.f.f3776a, rectF2, Matrix.ScaleToFit.FILL);
            matrix.preConcat(matrix2);
            if (this.Q instanceof v) {
                matrix.postConcat(getMatrix());
            } else if (!getMatrix().isIdentity()) {
                f2.c.T("PreviewView", "PreviewView needs to be in COMPATIBLE mode for the transform to work correctly.");
            }
            new Size(rect.width(), rect.height());
            return new Object();
        }
        f2.c.q("PreviewView", "Transform info is not ready");
        return null;
    }

    public z getPreviewStreamState() {
        return this.U;
    }

    public h getScaleType() {
        f2.a.e();
        return this.S.f8642h;
    }

    public p0 getScreenFlash() {
        return getScreenFlashInternal();
    }

    public Matrix getSensorToViewTransform() {
        f2.a.e();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        Size size = new Size(getWidth(), getHeight());
        int layoutDirection = getLayoutDirection();
        d dVar = this.S;
        if (!dVar.f()) {
            return null;
        }
        Matrix matrix = new Matrix(dVar.f8639d);
        matrix.postConcat(dVar.c(size, layoutDirection));
        return matrix;
    }

    public d1 getSurfaceProvider() {
        f2.a.e();
        return this.f8648d0;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, z.q1] */
    public q1 getViewPort() {
        f2.a.e();
        Display defaultDisplay = getDefaultDisplay();
        if (defaultDisplay == null) {
            return null;
        }
        defaultDisplay.getRotation();
        f2.a.e();
        if (getWidth() == 0 || getHeight() == 0) {
            return null;
        }
        new Rational(getWidth(), getHeight());
        getViewPortScaleType();
        getLayoutDirection();
        return new Object();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        DisplayManager displayManager;
        super.onAttachedToWindow();
        if (!isInEditMode() && (displayManager = getDisplayManager()) != null) {
            displayManager.registerDisplayListener(this.f8646b0, new Handler(Looper.getMainLooper()));
        }
        addOnLayoutChangeListener(this.f8647c0);
        k kVar = this.Q;
        if (kVar != null) {
            kVar.c();
        }
        f2.a.e();
        getViewPort();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        DisplayManager displayManager;
        super.onDetachedFromWindow();
        removeOnLayoutChangeListener(this.f8647c0);
        k kVar = this.Q;
        if (kVar != null) {
            kVar.d();
        }
        if (!isInEditMode() && (displayManager = getDisplayManager()) != null) {
            displayManager.unregisterDisplayListener(this.f8646b0);
        }
    }

    public void setController(a aVar) {
        f2.a.e();
        f2.a.e();
        getViewPort();
        setScreenFlashUiInfo(getScreenFlashInternal());
    }

    public void setImplementationMode(g gVar) {
        f2.a.e();
        this.P = gVar;
    }

    public void setScaleType(h hVar) {
        f2.a.e();
        this.S.f8642h = hVar;
        a();
        f2.a.e();
        getViewPort();
    }

    public void setScreenFlashOverlayColor(int i10) {
        this.R.setBackgroundColor(i10);
    }

    public void setScreenFlashWindow(Window window) {
        f2.a.e();
        this.R.setScreenFlashWindow(window);
        setScreenFlashUiInfo(getScreenFlashInternal());
    }
}
