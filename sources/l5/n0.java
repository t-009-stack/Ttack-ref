package l5;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class n0 extends u0 {

    /* renamed from: i, reason: collision with root package name */
    public static boolean f6210i = false;

    /* renamed from: j, reason: collision with root package name */
    public static Method f6211j;

    /* renamed from: k, reason: collision with root package name */
    public static Class f6212k;

    /* renamed from: l, reason: collision with root package name */
    public static Field f6213l;

    /* renamed from: m, reason: collision with root package name */
    public static Field f6214m;

    /* renamed from: c, reason: collision with root package name */
    public final WindowInsets f6215c;

    /* renamed from: d, reason: collision with root package name */
    public e5.b[] f6216d;
    public e5.b e;

    /* renamed from: f, reason: collision with root package name */
    public y0 f6217f;

    /* renamed from: g, reason: collision with root package name */
    public e5.b f6218g;

    /* renamed from: h, reason: collision with root package name */
    public int f6219h;

    public n0(y0 y0Var, WindowInsets windowInsets) {
        super(y0Var);
        this.e = null;
        this.f6215c = windowInsets;
    }

    @SuppressLint({"PrivateApi"})
    private static void A() {
        try {
            f6211j = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f6212k = cls;
            f6213l = cls.getDeclaredField("mVisibleInsets");
            f6214m = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f6213l.setAccessible(true);
            f6214m.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        }
        f6210i = true;
    }

    public static boolean B(int i10, int i11) {
        if ((i10 & 6) == (i11 & 6)) {
            return true;
        }
        return false;
    }

    @SuppressLint({"WrongConstant"})
    private e5.b v(int i10, boolean z3) {
        e5.b bVar = e5.b.e;
        for (int i11 = 1; i11 <= 512; i11 <<= 1) {
            if ((i10 & i11) != 0) {
                bVar = e5.b.a(bVar, w(i11, z3));
            }
        }
        return bVar;
    }

    private e5.b x() {
        y0 y0Var = this.f6217f;
        if (y0Var != null) {
            return y0Var.f6240a.j();
        }
        return e5.b.e;
    }

    private e5.b y(View view) {
        if (Build.VERSION.SDK_INT < 30) {
            if (!f6210i) {
                A();
            }
            Method method = f6211j;
            if (method != null && f6212k != null && f6213l != null) {
                try {
                    Object invoke = method.invoke(view, null);
                    if (invoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f6213l.get(f6214m.get(invoke));
                    if (rect != null) {
                        return e5.b.c(rect.left, rect.top, rect.right, rect.bottom);
                    }
                } catch (ReflectiveOperationException e) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
                }
            }
            return null;
        }
        throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
    }

    @Override // l5.u0
    public void d(View view) {
        e5.b y5 = y(view);
        if (y5 == null) {
            y5 = e5.b.e;
        }
        s(y5);
    }

    @Override // l5.u0
    public void e(y0 y0Var) {
        y0Var.f6240a.t(this.f6217f);
        e5.b bVar = this.f6218g;
        u0 u0Var = y0Var.f6240a;
        u0Var.s(bVar);
        u0Var.u(this.f6219h);
    }

    @Override // l5.u0
    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        if (!Objects.equals(this.f6218g, n0Var.f6218g) || !B(this.f6219h, n0Var.f6219h)) {
            return false;
        }
        return true;
    }

    @Override // l5.u0
    public e5.b g(int i10) {
        return v(i10, false);
    }

    @Override // l5.u0
    public e5.b h(int i10) {
        return v(i10, true);
    }

    @Override // l5.u0
    public final e5.b l() {
        if (this.e == null) {
            WindowInsets windowInsets = this.f6215c;
            this.e = e5.b.c(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.e;
    }

    @Override // l5.u0
    public y0 n(int i10, int i11, int i12, int i13) {
        m0 i0Var;
        y0 c10 = y0.c(null, this.f6215c);
        int i14 = Build.VERSION.SDK_INT;
        if (i14 >= 34) {
            i0Var = new l0(c10);
        } else if (i14 >= 31) {
            i0Var = new k0(c10);
        } else if (i14 >= 30) {
            i0Var = new j0(c10);
        } else {
            i0Var = new i0(c10);
        }
        i0Var.g(y0.a(l(), i10, i11, i12, i13));
        i0Var.e(y0.a(j(), i10, i11, i12, i13));
        return i0Var.b();
    }

    @Override // l5.u0
    public boolean p() {
        return this.f6215c.isRound();
    }

    @Override // l5.u0
    @SuppressLint({"WrongConstant"})
    public boolean q(int i10) {
        for (int i11 = 1; i11 <= 512; i11 <<= 1) {
            if ((i10 & i11) != 0 && !z(i11)) {
                return false;
            }
        }
        return true;
    }

    @Override // l5.u0
    public void r(e5.b[] bVarArr) {
        this.f6216d = bVarArr;
    }

    @Override // l5.u0
    public void s(e5.b bVar) {
        this.f6218g = bVar;
    }

    @Override // l5.u0
    public void t(y0 y0Var) {
        this.f6217f = y0Var;
    }

    @Override // l5.u0
    public void u(int i10) {
        this.f6219h = i10;
    }

    public e5.b w(int i10, boolean z3) {
        int i11;
        d f10;
        e5.b bVar = e5.b.e;
        if (i10 != 1) {
            e5.b bVar2 = null;
            if (i10 != 2) {
                if (i10 != 8) {
                    if (i10 != 16) {
                        if (i10 != 32) {
                            if (i10 != 64) {
                                if (i10 != 128) {
                                    return bVar;
                                }
                                y0 y0Var = this.f6217f;
                                if (y0Var != null) {
                                    f10 = y0Var.f6240a.f();
                                } else {
                                    f10 = f();
                                }
                                if (f10 != null) {
                                    DisplayCutout displayCutout = f10.f6191a;
                                    return e5.b.c(displayCutout.getSafeInsetLeft(), displayCutout.getSafeInsetTop(), displayCutout.getSafeInsetRight(), displayCutout.getSafeInsetBottom());
                                }
                                return bVar;
                            }
                            return m();
                        }
                        return i();
                    }
                    return k();
                }
                e5.b[] bVarArr = this.f6216d;
                if (bVarArr != null) {
                    bVar2 = bVarArr[f2.f.A(8)];
                }
                if (bVar2 != null) {
                    return bVar2;
                }
                e5.b l10 = l();
                e5.b x10 = x();
                int i12 = l10.f3070d;
                if (i12 > x10.f3070d) {
                    return e5.b.c(0, 0, 0, i12);
                }
                e5.b bVar3 = this.f6218g;
                if (bVar3 != null && !bVar3.equals(bVar) && (i11 = this.f6218g.f3070d) > x10.f3070d) {
                    return e5.b.c(0, 0, 0, i11);
                }
                return bVar;
            }
            if (z3) {
                e5.b x11 = x();
                e5.b j7 = j();
                return e5.b.c(Math.max(x11.f3067a, j7.f3067a), 0, Math.max(x11.f3069c, j7.f3069c), Math.max(x11.f3070d, j7.f3070d));
            }
            if ((this.f6219h & 2) != 0) {
                return bVar;
            }
            e5.b l11 = l();
            y0 y0Var2 = this.f6217f;
            if (y0Var2 != null) {
                bVar2 = y0Var2.f6240a.j();
            }
            int i13 = l11.f3070d;
            if (bVar2 != null) {
                i13 = Math.min(i13, bVar2.f3070d);
            }
            return e5.b.c(l11.f3067a, 0, l11.f3069c, i13);
        }
        if (z3) {
            return e5.b.c(0, Math.max(x().f3068b, l().f3068b), 0, 0);
        }
        if ((this.f6219h & 4) != 0) {
            return bVar;
        }
        return e5.b.c(0, l().f3068b, 0, 0);
    }

    public boolean z(int i10) {
        if (i10 != 1 && i10 != 2) {
            if (i10 == 4) {
                return false;
            }
            if (i10 != 8 && i10 != 128) {
                return true;
            }
        }
        return !w(i10, false).equals(e5.b.e);
    }

    public n0(y0 y0Var, n0 n0Var) {
        this(y0Var, new WindowInsets(n0Var.f6215c));
    }
}
