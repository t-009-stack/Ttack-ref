package g2;

import android.util.Log;
import android.view.ViewParent;
import androidx.core.widget.NestedScrollView;
import ba.c0;
import d2.s1;
import java.io.IOException;
import r3.u;
import u9.s;
import x3.f0;
import x3.q;
import y3.t;
import y9.i;
import y9.k;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public boolean f3801a;

    /* renamed from: b, reason: collision with root package name */
    public Object f3802b;

    /* renamed from: c, reason: collision with root package name */
    public Object f3803c;

    /* renamed from: d, reason: collision with root package name */
    public Object f3804d;
    public Object e;

    public IOException a(boolean z3, boolean z10, IOException iOException) {
        i iVar = (i) this.f3802b;
        if (iOException != null) {
            h(iOException);
        }
        return iVar.i(this, z10, z3, iOException);
    }

    public boolean b(float f10, float f11) {
        ViewParent e;
        if (this.f3801a && (e = e(0)) != null) {
            try {
                return e.onNestedPreFling((NestedScrollView) this.f3804d, f10, f11);
            } catch (AbstractMethodError e10) {
                Log.e("ViewParentCompat", "ViewParent " + e + " does not implement interface method onNestedPreFling", e10);
            }
        }
        return false;
    }

    public boolean c(int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        ViewParent e;
        int i13;
        int i14;
        NestedScrollView nestedScrollView = (NestedScrollView) this.f3804d;
        if (!this.f3801a || (e = e(i12)) == null) {
            return false;
        }
        if (i10 == 0 && i11 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        if (iArr2 != null) {
            nestedScrollView.getLocationInWindow(iArr2);
            i13 = iArr2[0];
            i14 = iArr2[1];
        } else {
            i13 = 0;
            i14 = 0;
        }
        if (iArr == null) {
            if (((int[]) this.e) == null) {
                this.e = new int[2];
            }
            iArr = (int[]) this.e;
        }
        iArr[0] = 0;
        iArr[1] = 0;
        if (e instanceof l5.e) {
            ((l5.e) e).d(i10, i11, iArr, i12);
        } else if (i12 == 0) {
            try {
                e.onNestedPreScroll(nestedScrollView, i10, i11, iArr);
            } catch (AbstractMethodError e10) {
                Log.e("ViewParentCompat", "ViewParent " + e + " does not implement interface method onNestedPreScroll", e10);
            }
        }
        if (iArr2 != null) {
            nestedScrollView.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i13;
            iArr2[1] = iArr2[1] - i14;
        }
        if (iArr[0] == 0 && iArr[1] == 0) {
            return false;
        }
        return true;
    }

    public boolean d(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        ViewParent e;
        int i15;
        int i16;
        int[] iArr3;
        NestedScrollView nestedScrollView = (NestedScrollView) this.f3804d;
        if (this.f3801a && (e = e(i14)) != null) {
            if (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) {
                if (iArr != null) {
                    iArr[0] = 0;
                    iArr[1] = 0;
                    return false;
                }
            } else {
                if (iArr != null) {
                    nestedScrollView.getLocationInWindow(iArr);
                    i15 = iArr[0];
                    i16 = iArr[1];
                } else {
                    i15 = 0;
                    i16 = 0;
                }
                if (iArr2 == null) {
                    if (((int[]) this.e) == null) {
                        this.e = new int[2];
                    }
                    int[] iArr4 = (int[]) this.e;
                    iArr4[0] = 0;
                    iArr4[1] = 0;
                    iArr3 = iArr4;
                } else {
                    iArr3 = iArr2;
                }
                if (e instanceof l5.f) {
                    ((l5.f) e).c(nestedScrollView, i10, i11, i12, i13, i14, iArr3);
                } else {
                    iArr3[0] = iArr3[0] + i12;
                    iArr3[1] = iArr3[1] + i13;
                    if (e instanceof l5.e) {
                        ((l5.e) e).e(nestedScrollView, i10, i11, i12, i13, i14);
                    } else if (i14 == 0) {
                        try {
                            e.onNestedScroll(nestedScrollView, i10, i11, i12, i13);
                        } catch (AbstractMethodError e10) {
                            Log.e("ViewParentCompat", "ViewParent " + e + " does not implement interface method onNestedScroll", e10);
                        }
                    }
                }
                if (iArr != null) {
                    nestedScrollView.getLocationInWindow(iArr);
                    iArr[0] = iArr[0] - i15;
                    iArr[1] = iArr[1] - i16;
                }
                return true;
            }
        }
        return false;
    }

    public ViewParent e(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                return null;
            }
            return (ViewParent) this.f3803c;
        }
        return (ViewParent) this.f3802b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int f(l0.a aVar, t tVar, boolean z3) {
        Object[] objArr;
        int i10;
        int i11;
        r3.d dVar = (r3.d) this.f3803c;
        q qVar = (q) this.e;
        if (this.f3801a) {
            return 0;
        }
        try {
            this.f3801a = true;
            s1 r4 = ((h3.c) this.f3804d).r(aVar, tVar);
            y0.q qVar2 = (y0.q) r4.R;
            int e = qVar2.e();
            for (int i12 = 0; i12 < e; i12++) {
                u uVar = (u) qVar2.f(i12);
                if (!uVar.f7936d && !uVar.f7939h) {
                }
                objArr = false;
                break;
            }
            objArr = true;
            int e10 = qVar2.e();
            for (int i13 = 0; i13 < e10; i13++) {
                u uVar2 = (u) qVar2.f(i13);
                if (objArr != false || r3.t.b(uVar2)) {
                    ((f0) this.f3802b).z(uVar2.f7935c, (q) this.e, uVar2.f7940i, true);
                    if (!qVar.P.h()) {
                        dVar.a(uVar2.f7933a, qVar, r3.t.b(uVar2));
                        qVar.clear();
                    }
                }
            }
            boolean b10 = dVar.b(r4, z3);
            if (!r4.Q) {
                int e11 = qVar2.e();
                for (int i14 = 0; i14 < e11; i14++) {
                    u uVar3 = (u) qVar2.f(i14);
                    if (!e3.b.c(r3.t.h(uVar3, true), 0L) && uVar3.b()) {
                        i10 = 1;
                        break;
                    }
                }
            }
            i10 = 0;
            int e12 = qVar2.e();
            int i15 = 0;
            while (true) {
                if (i15 < e12) {
                    if (((u) qVar2.f(i15)).b()) {
                        i11 = 1;
                        break;
                    }
                    i15++;
                } else {
                    i11 = 0;
                    break;
                }
            }
            int i16 = (b10 ? 1 : 0) | (i10 << 1) | (i11 << 2);
            this.f3801a = false;
            return i16;
        } catch (Throwable th) {
            this.f3801a = false;
            throw th;
        }
    }

    public s g(boolean z3) {
        try {
            s g5 = ((z9.d) this.f3804d).g(z3);
            if (g5 != null) {
                g5.f8955m = this;
                return g5;
            }
            return g5;
        } catch (IOException e) {
            h(e);
            throw e;
        }
    }

    public void h(IOException iOException) {
        boolean z3;
        this.f3801a = true;
        ((y9.e) this.f3803c).c(iOException);
        k h6 = ((z9.d) this.f3804d).h();
        i iVar = (i) this.f3802b;
        synchronized (h6) {
            try {
                if (iOException instanceof c0) {
                    if (((c0) iOException).P == 8) {
                        int i10 = h6.f10351n + 1;
                        h6.f10351n = i10;
                        if (i10 > 1) {
                            h6.f10347j = true;
                            h6.f10349l++;
                        }
                    } else if (((c0) iOException).P != 9 || !iVar.f10336b0) {
                        h6.f10347j = true;
                        h6.f10349l++;
                    }
                } else {
                    if (h6.f10344g != null) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3 || (iOException instanceof ba.a)) {
                        h6.f10347j = true;
                        if (h6.f10350m == 0) {
                            k.d(iVar.P, h6.f10340b, iOException);
                            h6.f10349l++;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
