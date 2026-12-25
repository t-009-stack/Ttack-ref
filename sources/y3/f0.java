package y3;

import android.R;
import android.content.res.Resources;
import android.os.Binder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewParent;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class f0 implements k2 {

    /* renamed from: a, reason: collision with root package name */
    public static final Class[] f9715a = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};

    public static final boolean a(View view, View view2) {
        if (!view2.equals(view)) {
            for (ViewParent parent = view2.getParent(); parent != null; parent = parent.getParent()) {
                if (parent == view) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static final boolean b(f4.r rVar) {
        f4.n k10 = rVar.k();
        return !k10.P.c(f4.v.f3684i);
    }

    public static final boolean c(f4.r rVar, Resources resources) {
        boolean z3;
        Object g5 = rVar.f3667d.P.g(f4.v.f3677a);
        String str = null;
        if (g5 == null) {
            g5 = null;
        }
        List list = (List) g5;
        if (list != null) {
            str = (String) d8.o.j0(list);
        }
        if (str == null && i(rVar) == null && h(rVar, resources) == null && !g(rVar)) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!f4.u.e(rVar) && (rVar.f3667d.R || (rVar.o() && z3))) {
            return true;
        }
        return false;
    }

    public static final void d(f4.r rVar, m5.d dVar) {
        f4.n nVar = rVar.f3667d;
        y0.h0 h0Var = nVar.P;
        Object g5 = nVar.P.g(f4.v.f3700y);
        if (g5 == null) {
            g5 = null;
        }
        f4.j jVar = (f4.j) g5;
        if (b(rVar)) {
            if (jVar == null || jVar.f3621a != 8) {
                Object g10 = h0Var.g(f4.m.f3660y);
                if (g10 == null) {
                    g10 = null;
                }
                f4.a aVar = (f4.a) g10;
                if (aVar != null) {
                    dVar.a(new m5.c(null, R.id.accessibilityActionPageUp, aVar.f3604a, null));
                }
                Object g11 = h0Var.g(f4.m.A);
                if (g11 == null) {
                    g11 = null;
                }
                f4.a aVar2 = (f4.a) g11;
                if (aVar2 != null) {
                    dVar.a(new m5.c(null, R.id.accessibilityActionPageDown, aVar2.f3604a, null));
                }
                Object g12 = h0Var.g(f4.m.f3661z);
                if (g12 == null) {
                    g12 = null;
                }
                f4.a aVar3 = (f4.a) g12;
                if (aVar3 != null) {
                    dVar.a(new m5.c(null, R.id.accessibilityActionPageLeft, aVar3.f3604a, null));
                }
                Object g13 = h0Var.g(f4.m.B);
                if (g13 == null) {
                    g13 = null;
                }
                f4.a aVar4 = (f4.a) g13;
                if (aVar4 != null) {
                    dVar.a(new m5.c(null, R.id.accessibilityActionPageRight, aVar4.f3604a, null));
                }
            }
        }
    }

    public static final boolean e(Object obj) {
        if (obj instanceof w2.n) {
            w2.n nVar = (w2.n) obj;
            if (nVar.e() == k2.f.S || nVar.e() == k2.f.V || nVar.e() == k2.f.T) {
                Object value = nVar.getValue();
                if (value != null) {
                    return e(value);
                }
                return true;
            }
        } else {
            if ((obj instanceof c8.e) && (obj instanceof Serializable)) {
                return false;
            }
            for (int i10 = 0; i10 < 7; i10++) {
                if (f9715a[i10].isInstance(obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final float f(float[] fArr, int i10, float[] fArr2, int i11) {
        int i12 = i10 * 4;
        return (fArr[i12 + 3] * fArr2[12 + i11]) + (fArr[i12 + 2] * fArr2[8 + i11]) + (fArr[i12 + 1] * fArr2[4 + i11]) + (fArr[i12] * fArr2[i11]);
    }

    public static final boolean g(f4.r rVar) {
        boolean z3;
        Object g5 = rVar.f3667d.P.g(f4.v.J);
        Object obj = null;
        if (g5 == null) {
            g5 = null;
        }
        h4.a aVar = (h4.a) g5;
        y0.h0 h0Var = rVar.f3667d.P;
        Object g10 = h0Var.g(f4.v.f3700y);
        if (g10 == null) {
            g10 = null;
        }
        f4.j jVar = (f4.j) g10;
        if (aVar != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        Object g11 = h0Var.g(f4.v.I);
        if (g11 != null) {
            obj = g11;
        }
        if (((Boolean) obj) != null && (jVar == null || jVar.f3621a != 4)) {
            return true;
        }
        return z3;
    }

    public static final String h(f4.r rVar, Resources resources) {
        float f10;
        int l10;
        f4.n nVar = rVar.f3667d;
        f4.n nVar2 = rVar.f3667d;
        Object g5 = nVar.P.g(f4.v.f3678b);
        String str = null;
        if (g5 == null) {
            g5 = null;
        }
        y0.h0 h0Var = nVar2.P;
        Object g10 = h0Var.g(f4.v.J);
        if (g10 == null) {
            g10 = null;
        }
        h4.a aVar = (h4.a) g10;
        Object g11 = h0Var.g(f4.v.f3700y);
        if (g11 == null) {
            g11 = null;
        }
        f4.j jVar = (f4.j) g11;
        if (aVar != null) {
            int ordinal = aVar.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal == 2) {
                        if (g5 == null) {
                            g5 = resources.getString(2131623979);
                        }
                    } else {
                        throw new RuntimeException();
                    }
                } else if (jVar != null && jVar.f3621a == 2 && g5 == null) {
                    g5 = resources.getString(2131624061);
                }
            } else if (jVar != null && jVar.f3621a == 2 && g5 == null) {
                g5 = resources.getString(2131624062);
            }
        }
        Object g12 = h0Var.g(f4.v.I);
        if (g12 == null) {
            g12 = null;
        }
        Boolean bool = (Boolean) g12;
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            if ((jVar == null || jVar.f3621a != 4) && g5 == null) {
                if (booleanValue) {
                    g5 = resources.getString(2131624058);
                } else {
                    g5 = resources.getString(2131624054);
                }
            }
        }
        Object g13 = h0Var.g(f4.v.f3679c);
        if (g13 == null) {
            g13 = null;
        }
        f4.i iVar = (f4.i) g13;
        if (iVar != null) {
            if (iVar != f4.i.f3617d) {
                if (g5 == null) {
                    x8.a aVar2 = iVar.f3619b;
                    float f11 = aVar2.f9519b;
                    float f12 = aVar2.f9518a;
                    if (f11 - f12 == 0.0f) {
                        f10 = 0.0f;
                    } else {
                        f10 = (iVar.f3618a - f12) / (f11 - f12);
                    }
                    if (f10 < 0.0f) {
                        f10 = 0.0f;
                    }
                    if (f10 > 1.0f) {
                        f10 = 1.0f;
                    }
                    if (f10 == 0.0f) {
                        l10 = 0;
                    } else if (f10 == 1.0f) {
                        l10 = 100;
                    } else {
                        l10 = f2.e.l(Math.round(f10 * 100), 1, 99);
                    }
                    g5 = resources.getString(2131624066, Integer.valueOf(l10));
                }
            } else if (g5 == null) {
                g5 = resources.getString(2131623978);
            }
        }
        f4.z zVar = f4.v.F;
        if (h0Var.c(zVar)) {
            y0.h0 h0Var2 = new f4.r(rVar.f3664a, true, rVar.f3666c, nVar2).k().P;
            Object g14 = h0Var2.g(f4.v.f3677a);
            if (g14 == null) {
                g14 = null;
            }
            Collection collection = (Collection) g14;
            if (collection == null || collection.isEmpty()) {
                Object g15 = h0Var2.g(f4.v.B);
                if (g15 == null) {
                    g15 = null;
                }
                Collection collection2 = (Collection) g15;
                if (collection2 == null || collection2.isEmpty()) {
                    Object g16 = h0Var2.g(zVar);
                    if (g16 == null) {
                        g16 = null;
                    }
                    CharSequence charSequence = (CharSequence) g16;
                    if (charSequence == null || charSequence.length() == 0) {
                        str = resources.getString(2131624060);
                    }
                }
            }
            g5 = str;
        }
        return (String) g5;
    }

    public static final i4.g i(f4.r rVar) {
        i4.g gVar;
        f4.n nVar = rVar.f3667d;
        f4.z zVar = f4.v.f3677a;
        i4.g gVar2 = (i4.g) f4.u.d(nVar, f4.v.F);
        List list = (List) f4.u.d(rVar.f3667d, f4.v.B);
        if (list != null) {
            gVar = (i4.g) d8.o.j0(list);
        } else {
            gVar = null;
        }
        if (gVar2 == null) {
            return gVar;
        }
        return gVar2;
    }

    public static boolean j() {
        Object obj;
        Method method;
        try {
            if (t.f9787z1 == null) {
                t.f9787z1 = Class.forName("android.os.SystemProperties");
            }
            Boolean bool = null;
            if (t.A1 == null) {
                Class cls = t.f9787z1;
                if (cls != null) {
                    method = cls.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE);
                } else {
                    method = null;
                }
                t.A1 = method;
            }
            Method method2 = t.A1;
            if (method2 != null) {
                obj = method2.invoke(null, "debug.layout", Boolean.FALSE);
            } else {
                obj = null;
            }
            if (obj instanceof Boolean) {
                bool = (Boolean) obj;
            }
            return s8.j.b(bool, Boolean.TRUE);
        } catch (Exception unused) {
            return false;
        }
    }

    public static final i4.l0 k(f4.n nVar) {
        r8.c cVar;
        ArrayList arrayList = new ArrayList();
        Object g5 = nVar.P.g(f4.m.f3637a);
        if (g5 == null) {
            g5 = null;
        }
        f4.a aVar = (f4.a) g5;
        if (aVar == null || (cVar = (r8.c) aVar.f3605b) == null || !((Boolean) cVar.g(arrayList)).booleanValue()) {
            return null;
        }
        return (i4.l0) arrayList.get(0);
    }

    public static final boolean l(float[] fArr, float[] fArr2) {
        boolean z3;
        if (fArr.length < 16 || fArr2.length < 16) {
            return false;
        }
        float f10 = fArr[0];
        float f11 = fArr[1];
        float f12 = fArr[2];
        float f13 = fArr[3];
        float f14 = fArr[4];
        float f15 = fArr[5];
        float f16 = fArr[6];
        float f17 = fArr[7];
        float f18 = fArr[8];
        float f19 = fArr[9];
        float f20 = fArr[10];
        float f21 = fArr[11];
        float f22 = fArr[12];
        float f23 = fArr[13];
        float f24 = fArr[14];
        float f25 = fArr[15];
        float f26 = (f10 * f15) - (f11 * f14);
        float f27 = (f10 * f16) - (f12 * f14);
        float f28 = (f10 * f17) - (f13 * f14);
        float f29 = (f11 * f16) - (f12 * f15);
        float f30 = (f11 * f17) - (f13 * f15);
        float f31 = (f12 * f17) - (f13 * f16);
        float f32 = (f18 * f23) - (f19 * f22);
        float f33 = (f18 * f24) - (f20 * f22);
        float f34 = (f18 * f25) - (f21 * f22);
        float f35 = (f19 * f24) - (f20 * f23);
        float f36 = (f19 * f25) - (f21 * f23);
        float f37 = (f20 * f25) - (f21 * f24);
        float f38 = (f31 * f32) + (((f29 * f34) + ((f28 * f35) + ((f26 * f37) - (f27 * f36)))) - (f30 * f33));
        if (f38 != 0.0f) {
            float f39 = 1.0f / f38;
            fArr2[0] = ((f17 * f35) + ((f15 * f37) - (f16 * f36))) * f39;
            fArr2[1] = (((f12 * f36) + ((-f11) * f37)) - (f13 * f35)) * f39;
            fArr2[2] = ((f25 * f29) + ((f23 * f31) - (f24 * f30))) * f39;
            fArr2[3] = (((f20 * f30) + ((-f19) * f31)) - (f21 * f29)) * f39;
            float f40 = -f14;
            fArr2[4] = (((f16 * f34) + (f40 * f37)) - (f17 * f33)) * f39;
            fArr2[5] = ((f13 * f33) + ((f37 * f10) - (f12 * f34))) * f39;
            float f41 = -f22;
            fArr2[6] = (((f24 * f28) + (f41 * f31)) - (f25 * f27)) * f39;
            fArr2[7] = ((f21 * f27) + ((f31 * f18) - (f20 * f28))) * f39;
            fArr2[8] = ((f17 * f32) + ((f14 * f36) - (f15 * f34))) * f39;
            fArr2[9] = (((f34 * f11) + ((-f10) * f36)) - (f13 * f32)) * f39;
            fArr2[10] = ((f25 * f26) + ((f22 * f30) - (f23 * f28))) * f39;
            fArr2[11] = (((f28 * f19) + ((-f18) * f30)) - (f21 * f26)) * f39;
            fArr2[12] = (((f15 * f33) + (f40 * f35)) - (f16 * f32)) * f39;
            fArr2[13] = ((f12 * f32) + ((f10 * f35) - (f11 * f33))) * f39;
            fArr2[14] = (((f23 * f27) + (f41 * f29)) - (f24 * f26)) * f39;
            fArr2[15] = ((f20 * f26) + ((f18 * f29) - (f19 * f27))) * f39;
        }
        if (f38 == 0.0f) {
            z3 = true;
        } else {
            z3 = false;
        }
        return !z3;
    }

    public static final boolean m(float f10, float f11, f3.i iVar) {
        e3.c cVar = new e3.c(f10 - 0.005f, f11 - 0.005f, f10 + 0.005f, f11 + 0.005f);
        f3.i a10 = f3.l.a();
        f3.i.b(a10, cVar);
        f3.i a11 = f3.l.a();
        a11.h(iVar, a10, 1);
        boolean isEmpty = a11.f3537a.isEmpty();
        a11.i();
        a10.i();
        return !isEmpty;
    }

    public static final boolean n(float f10, float f11, float f12, float f13, long j7) {
        float f14 = f10 - f12;
        float f15 = f11 - f13;
        float intBitsToFloat = Float.intBitsToFloat((int) (j7 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j7 & 4294967295L));
        if (((f15 * f15) / (intBitsToFloat2 * intBitsToFloat2)) + ((f14 * f14) / (intBitsToFloat * intBitsToFloat)) <= 1.0f) {
            return true;
        }
        return false;
    }

    public static final x4.h o(t0 t0Var, int i10) {
        Object obj;
        Iterator<T> it = t0Var.getLayoutNodeToHolder().entrySet().iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (((x3.f0) ((Map.Entry) obj).getKey()).Q == i10) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        Map.Entry entry = (Map.Entry) obj;
        if (entry == null) {
            return null;
        }
        return (x4.h) entry.getValue();
    }

    public static final String p(Object obj) {
        String simpleName;
        if (obj.getClass().isAnonymousClass()) {
            simpleName = obj.getClass().getName();
        } else {
            simpleName = obj.getClass().getSimpleName();
        }
        return simpleName + '@' + String.format("%07x", Arrays.copyOf(new Object[]{Integer.valueOf(System.identityHashCode(obj))}, 1));
    }

    public static final y2.r q(y2.r rVar, String str) {
        return rVar.e(new f2(str));
    }

    public static final String r(int i10) {
        if (i10 == 0) {
            return "android.widget.Button";
        }
        if (i10 == 1) {
            return "android.widget.CheckBox";
        }
        if (i10 == 3) {
            return "android.widget.RadioButton";
        }
        if (i10 == 5) {
            return "android.widget.ImageView";
        }
        if (i10 == 6) {
            return "android.widget.Spinner";
        }
        if (i10 == 7) {
            return "android.widget.NumberPicker";
        }
        return null;
    }
}
