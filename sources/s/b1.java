package s;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import com.oxprobabillity.hardtack.q3;
import f0.b2;
import f0.c2;
import f0.e2;
import f0.g2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import y7.d3;
import y7.e3;
import y7.n2;
import y7.v1;
import y7.z1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8082a;

    /* renamed from: b, reason: collision with root package name */
    public Object f8083b;

    /* renamed from: c, reason: collision with root package name */
    public Object f8084c;

    /* renamed from: d, reason: collision with root package name */
    public Object f8085d;
    public Object e;

    /* renamed from: f, reason: collision with root package name */
    public Object f8086f;

    /* renamed from: g, reason: collision with root package name */
    public Object f8087g;

    public b1(v1 v1Var, d3 d3Var, List list, n2 n2Var, n2 n2Var2, y7.u uVar) {
        this.f8082a = 7;
        s8.j.f("profile", d3Var);
        this.f8083b = v1Var;
        this.f8084c = d3Var;
        this.f8085d = list;
        this.e = n2Var;
        this.f8086f = n2Var2;
        this.f8087g = uVar;
    }

    public static boolean a(int i10, int[] iArr) {
        for (int i11 : iArr) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList b(Context context, int i10) {
        int b10 = m.e1.b(context, 2130903125);
        int a10 = m.e1.a(context, 2130903123);
        int[] iArr = m.e1.f6347b;
        int[] iArr2 = m.e1.f6349d;
        int b11 = e5.a.b(b10, i10);
        return new ColorStateList(new int[][]{iArr, iArr2, m.e1.f6348c, m.e1.f6350f}, new int[]{a10, b11, e5.a.b(b10, i10), i10});
    }

    public static y7.e0 e(y7.c0 c0Var, ArrayList arrayList) {
        Object jVar;
        e3 e3Var;
        String o10;
        String str;
        String o11;
        e3 e3Var2;
        String str2;
        String str3;
        e3 e3Var3;
        e3 e3Var4;
        String str4;
        String str5;
        e3 e3Var5;
        String str6;
        String str7;
        String str8;
        String str9;
        String o12;
        y7.d0 d0Var = (y7.d0) arrayList.get(c0Var.f9969c);
        boolean z3 = true;
        String t3 = t(d0Var, true);
        String a10 = d0Var.a();
        y7.b0 b0Var = c0Var.f9970d;
        if (b0Var instanceof y7.w) {
            double d10 = ((y7.w) b0Var).f10243a;
            if (d10 >= 0.0d) {
                z3 = false;
            }
            if (z3) {
                e3Var4 = e3.Q;
            } else {
                e3Var4 = e3.R;
            }
            double abs = Math.abs(d10);
            if (abs > 165.0d) {
                return new y7.e0(y7.j.o("Make a U-turn", new String[0]), e3.U, a10, c0Var.f9967a);
            }
            if (d0Var.f9981b == 15) {
                if (z3) {
                    o12 = y7.j.o("Turn left and take the steps", new String[0]);
                } else {
                    o12 = y7.j.o("Turn right and take the steps", new String[0]);
                }
                return new y7.e0(o12, e3Var4, a10, c0Var.f9967a);
            }
            e3 e3Var6 = e3Var4;
            if (abs > 130.0d) {
                if (z3) {
                    str8 = "Turn sharp left";
                    str9 = "Turn sharp left {0}";
                } else {
                    str8 = "Turn sharp right";
                    str9 = "Turn sharp right {0}";
                }
                return new y7.e0(f(t3, str8, str9), e3Var6, a10, c0Var.f9967a);
            }
            if (abs >= 50.0d) {
                if (z3) {
                    str6 = "Turn left";
                    str7 = "Turn left {0}";
                } else {
                    str6 = "Turn right";
                    str7 = "Turn right {0}";
                }
                return new y7.e0(f(t3, str6, str7), e3Var6, a10, c0Var.f9967a);
            }
            if (z3) {
                str4 = "Bear left";
                str5 = "Bear left {0}";
            } else {
                str4 = "Bear right";
                str5 = "Bear right {0}";
            }
            String f10 = f(t3, str4, str5);
            if (z3) {
                e3Var5 = e3.S;
            } else {
                e3Var5 = e3.T;
            }
            return new y7.e0(f10, e3Var5, a10, c0Var.f9967a);
        }
        if (b0Var instanceof y7.x) {
            boolean z10 = ((y7.x) b0Var).f10252a;
            if (z10) {
                str2 = "Keep left";
                str3 = "Keep left {0}";
            } else {
                str2 = "Keep right";
                str3 = "Keep right {0}";
            }
            String f11 = f(t3, str2, str3);
            if (z10) {
                e3Var3 = e3.S;
            } else {
                e3Var3 = e3.T;
            }
            return new y7.e0(f11, e3Var3, a10, c0Var.f9967a);
        }
        if (b0Var instanceof y7.z) {
            y7.d0 p5 = p(c0Var, arrayList);
            if (p5 != null) {
                str = p5.a();
            } else {
                str = null;
            }
            String str10 = str;
            if (str10 != null) {
                o11 = y7.j.o("Take the ramp onto {0}", str10);
            } else {
                o11 = y7.j.o("Take the ramp", new String[0]);
            }
            String str11 = o11;
            if (((y7.z) b0Var).f10286a < -5.0d) {
                e3Var2 = e3.S;
            } else {
                e3Var2 = e3.T;
            }
            return new y7.e0(str11, e3Var2, str10, c0Var.f9967a);
        }
        if (b0Var.equals(y7.y.f10266a)) {
            if (t3 != null) {
                o10 = y7.j.o("Continue {0}", t3);
            } else {
                o10 = y7.j.o("Continue straight", new String[0]);
            }
            return new y7.e0(o10, e3.P, a10, c0Var.f9967a);
        }
        if (b0Var.equals(y7.y.f10267b)) {
            return new y7.e0(y7.j.o("Take the steps", new String[0]), e3.V, a10, c0Var.f9967a);
        }
        if (b0Var instanceof y7.a0) {
            List list = y7.h0.f10023b;
            y7.a0 a0Var = (y7.a0) b0Var;
            int i10 = a0Var.f9930a;
            int i11 = i10 - 1;
            if (i11 >= 0 && i11 < list.size()) {
                jVar = list.get(i11);
            } else {
                String h6 = e2.a.h(i10, "At the roundabout, take the ", "th exit");
                jVar = new c8.j(h6, e2.a.i(h6, " {0}"));
            }
            c8.j jVar2 = (c8.j) jVar;
            String f12 = f(t3, (String) jVar2.P, (String) jVar2.Q);
            if (a0Var.f9931b) {
                e3Var = e3.W;
            } else {
                e3Var = e3.X;
            }
            return new y7.e0(f12, e3Var, a10, c0Var.f9967a);
        }
        throw new RuntimeException();
    }

    public static final String f(String str, String str2, String str3) {
        if (str != null) {
            return y7.j.o(str3, str);
        }
        return y7.j.o(str2, new String[0]);
    }

    public static void l(int i10, String str) {
        String str2;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(" failed: ");
        switch (i10) {
            case 12288:
                str2 = "EGL_SUCCESS";
                break;
            case 12289:
                str2 = "EGL_NOT_INITIALIZED";
                break;
            case 12290:
                str2 = "EGL_BAD_ACCESS";
                break;
            case 12291:
                str2 = "EGL_BAD_ALLOC";
                break;
            case 12292:
                str2 = "EGL_BAD_ATTRIBUTE";
                break;
            case 12293:
                str2 = "EGL_BAD_CONFIG";
                break;
            case 12294:
                str2 = "EGL_BAD_CONTEXT";
                break;
            case 12295:
                str2 = "EGL_BAD_CURRENT_SURFACE";
                break;
            case 12296:
                str2 = "EGL_BAD_DISPLAY";
                break;
            case 12297:
                str2 = "EGL_BAD_MATCH";
                break;
            case 12298:
                str2 = "EGL_BAD_NATIVE_PIXMAP";
                break;
            case 12299:
                str2 = "EGL_BAD_NATIVE_WINDOW";
                break;
            case 12300:
                str2 = "EGL_BAD_PARAMETER";
                break;
            case 12301:
                str2 = "EGL_BAD_SURFACE";
                break;
            case 12302:
                str2 = "EGL_CONTEXT_LOST";
                break;
            default:
                str2 = "0x" + Integer.toHexString(i10);
                break;
        }
        sb2.append(str2);
        Log.w("MapLibreSurfaceView", sb2.toString());
    }

    public static final y7.u o(z1 z1Var, double d10, double d11) {
        double d12 = 4096;
        double d13 = 16384;
        double d14 = 180;
        return new y7.u((Math.atan(Math.sinh((1 - ((2 * ((d11 / d12) + z1Var.f10288b)) / d13)) * 3.141592653589793d)) * d14) / 3.141592653589793d, ((((d10 / d12) + z1Var.f10287a) / d13) * 360) - d14);
    }

    public static y7.d0 p(y7.c0 c0Var, List list) {
        int size = list.size();
        for (int i10 = c0Var.f9969c; i10 < size; i10++) {
            y7.d0 d0Var = (y7.d0) list.get(i10);
            if (!d0Var.b() || d0Var.a() != null) {
                if (d0Var.e - c0Var.f9967a < 2500.0d) {
                    return d0Var;
                }
                return null;
            }
        }
        return null;
    }

    public static void r(Drawable drawable, int i10, PorterDuff.Mode mode) {
        PorterDuffColorFilter e;
        if (m.y.a(drawable)) {
            drawable = drawable.mutate();
        }
        if (mode == null) {
            mode = m.o.f6414b;
        }
        PorterDuff.Mode mode2 = m.o.f6414b;
        synchronized (m.o.class) {
            e = m.o0.e(i10, mode);
        }
        drawable.setColorFilter(e);
    }

    public static String t(y7.d0 d0Var, boolean z3) {
        String a10 = d0Var.a();
        if (a10 != null) {
            if (z3) {
                return y7.j.o("onto {0}", a10);
            }
            return y7.j.o("on {0}", a10);
        }
        int i10 = d0Var.f9981b;
        if (i10 != 0) {
            if (i10 != 8) {
                switch (i10) {
                    case j1.d.f4948f /* 10 */:
                        if (z3) {
                            return y7.j.o("onto the track", new String[0]);
                        }
                        return y7.j.o("on the track", new String[0]);
                    case 11:
                        if (z3) {
                            return y7.j.o("onto the cycle path", new String[0]);
                        }
                        return y7.j.o("on the cycle path", new String[0]);
                    case 12:
                    case 16:
                        if (z3) {
                            return y7.j.o("onto the square", new String[0]);
                        }
                        return y7.j.o("on the square", new String[0]);
                    case 13:
                        if (z3) {
                            return y7.j.o("onto the path", new String[0]);
                        }
                        return y7.j.o("on the path", new String[0]);
                    case 14:
                        if (z3) {
                            return y7.j.o("onto the footpath", new String[0]);
                        }
                        return y7.j.o("on the footpath", new String[0]);
                    case j1.d.f4950h /* 15 */:
                        if (z3) {
                            return y7.j.o("onto the steps", new String[0]);
                        }
                        return y7.j.o("on the steps", new String[0]);
                    default:
                        return null;
                }
            }
            if (z3) {
                return y7.j.o("onto the service road", new String[0]);
            }
            return y7.j.o("on the service road", new String[0]);
        }
        if (d0Var.b()) {
            return null;
        }
        if (z3) {
            return y7.j.o("onto the motorway", new String[0]);
        }
        return y7.j.o("on the motorway", new String[0]);
    }

    public static double u(double d10, double d11) {
        double d12 = d11 - d10;
        double d13 = 360;
        double d14 = d12 % d13;
        if (d14 > 180.0d) {
            return d14 - d13;
        }
        if (d14 < -180.0d) {
            return d14 + d13;
        }
        return d14;
    }

    public g2 c() {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        Size size = (Size) this.e;
        surfaceTexture.setDefaultBufferSize(size.getWidth(), size.getHeight());
        Surface surface = new Surface(surfaceTexture);
        b2 d10 = b2.d((a1) this.f8085d, size);
        d10.f3126b.P = 1;
        f0.h1 h1Var = new f0.h1(surface);
        this.f8083b = h1Var;
        q6.a d11 = i0.i.d(h1Var.e);
        l0.a aVar = new l0.a(17, surface, surfaceTexture);
        d11.a(new i0.h(0, d11, aVar), f2.g.w());
        d10.b((f0.h1) this.f8083b, z.w.f10565d, -1);
        c2 c2Var = (c2) this.f8087g;
        if (c2Var != null) {
            c2Var.b();
        }
        c2 c2Var2 = new c2(new e2(1, this));
        this.f8087g = c2Var2;
        d10.f3129f = c2Var2;
        return d10.c();
    }

    public boolean d() {
        if (((EGL10) this.f8084c) == null) {
            Log.e("MapLibreSurfaceView", "egl not initialized");
            return false;
        }
        if (((EGLDisplay) this.f8085d) == null) {
            Log.e("MapLibreSurfaceView", "eglDisplay not initialized");
            return false;
        }
        if (((EGLConfig) this.f8086f) == null) {
            Log.e("MapLibreSurfaceView", "mEglConfig not initialized");
            return false;
        }
        g();
        kb.b bVar = (kb.b) ((WeakReference) this.f8083b).get();
        if (bVar != null) {
            this.e = bVar.f5899a0.createWindowSurface((EGL10) this.f8084c, (EGLDisplay) this.f8085d, (EGLConfig) this.f8086f, bVar.getHolder());
        } else {
            this.e = null;
        }
        EGLSurface eGLSurface = (EGLSurface) this.e;
        if (eGLSurface != null && eGLSurface != EGL10.EGL_NO_SURFACE) {
            if (!((EGL10) this.f8084c).eglMakeCurrent((EGLDisplay) this.f8085d, eGLSurface, eGLSurface, (EGLContext) this.f8087g)) {
                l(((EGL10) this.f8084c).eglGetError(), "eglMakeCurrent");
                return false;
            }
            return true;
        }
        if (((EGL10) this.f8084c).eglGetError() == 12299) {
            Log.e("MapLibreSurfaceView", "createWindowSurface returned EGL_BAD_NATIVE_WINDOW.");
        }
        return false;
    }

    public void g() {
        EGLSurface eGLSurface;
        EGLSurface eGLSurface2 = (EGLSurface) this.e;
        if (eGLSurface2 != null && eGLSurface2 != (eGLSurface = EGL10.EGL_NO_SURFACE)) {
            ((EGL10) this.f8084c).eglMakeCurrent((EGLDisplay) this.f8085d, eGLSurface, eGLSurface, (EGLContext) this.f8087g);
            kb.b bVar = (kb.b) ((WeakReference) this.f8083b).get();
            if (bVar != null) {
                bVar.f5899a0.destroySurface((EGL10) this.f8084c, (EGLDisplay) this.f8085d, (EGLSurface) this.e);
            }
            this.e = null;
        }
    }

    public void h(k1 k1Var) {
        ArrayList j7 = j();
        int size = j7.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = j7.get(i10);
            i10++;
            k1 k1Var2 = (k1) obj;
            if (k1Var2 != k1Var) {
                synchronized (k1Var2.f8158a) {
                    try {
                        List list = k1Var2.f8166j;
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                ((f0.w0) it.next()).b();
                            }
                            k1Var2.f8166j = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                k1Var2.f8176t.o();
            } else {
                return;
            }
        }
    }

    public ArrayList i() {
        ArrayList arrayList;
        synchronized (this.f8084c) {
            arrayList = new ArrayList((LinkedHashSet) this.f8085d);
        }
        return arrayList;
    }

    public ArrayList j() {
        ArrayList arrayList;
        ArrayList arrayList2;
        synchronized (this.f8084c) {
            arrayList = new ArrayList();
            arrayList.addAll(i());
            synchronized (this.f8084c) {
                arrayList2 = new ArrayList((LinkedHashSet) this.f8086f);
            }
            arrayList.addAll(arrayList2);
        }
        return arrayList;
    }

    public ColorStateList k(Context context, int i10) {
        if (i10 == 2131165204) {
            Object obj = j.a.f4892a;
            return context.getColorStateList(2131034132);
        }
        if (i10 == 2131165254) {
            Object obj2 = j.a.f4892a;
            return context.getColorStateList(2131034135);
        }
        if (i10 == 2131165253) {
            int[][] iArr = new int[3];
            int[] iArr2 = new int[3];
            ColorStateList c10 = m.e1.c(context, 2130903130);
            if (c10 != null && c10.isStateful()) {
                int[] iArr3 = m.e1.f6347b;
                iArr[0] = iArr3;
                iArr2[0] = c10.getColorForState(iArr3, 0);
                iArr[1] = m.e1.e;
                iArr2[1] = m.e1.b(context, 2130903124);
                iArr[2] = m.e1.f6350f;
                iArr2[2] = c10.getDefaultColor();
            } else {
                iArr[0] = m.e1.f6347b;
                iArr2[0] = m.e1.a(context, 2130903130);
                iArr[1] = m.e1.e;
                iArr2[1] = m.e1.b(context, 2130903124);
                iArr[2] = m.e1.f6350f;
                iArr2[2] = m.e1.b(context, 2130903130);
            }
            return new ColorStateList(iArr, iArr2);
        }
        if (i10 == 2131165192) {
            return b(context, m.e1.b(context, 2130903123));
        }
        if (i10 == 2131165186) {
            return b(context, 0);
        }
        if (i10 == 2131165191) {
            return b(context, m.e1.b(context, 2130903121));
        }
        if (i10 != 2131165251 && i10 != 2131165252) {
            if (a(i10, (int[]) this.f8084c)) {
                return m.e1.c(context, 2130903126);
            }
            if (a(i10, (int[]) this.f8086f)) {
                Object obj3 = j.a.f4892a;
                return context.getColorStateList(2131034131);
            }
            if (a(i10, (int[]) this.f8087g)) {
                Object obj4 = j.a.f4892a;
                return context.getColorStateList(2131034130);
            }
            if (i10 == 2131165248) {
                Object obj5 = j.a.f4892a;
                return context.getColorStateList(2131034133);
            }
            return null;
        }
        Object obj6 = j.a.f4892a;
        return context.getColorStateList(2131034134);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object m(java.util.ArrayList r12, j8.c r13) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s.b1.m(java.util.ArrayList, j8.c):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, cc.a] */
    public cc.a n() {
        LinkedHashMap P;
        ?? obj = new Object();
        obj.e = new LinkedHashMap();
        obj.f1400a = (u9.m) this.f8083b;
        obj.f1401b = (String) this.f8084c;
        obj.f1403d = (d2.h) this.e;
        Map map = (Map) this.f8086f;
        if (map.isEmpty()) {
            P = new LinkedHashMap();
        } else {
            P = d8.c0.P(map);
        }
        obj.e = P;
        obj.f1402c = ((u9.k) this.f8085d).c();
        return obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:127:0x0836, code lost:
    
        r27 = ((y7.d0) r10.get(r2)).a();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x07d5  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x03e0 A[LOOP:0: B:11:0x03de->B:12:0x03e0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0852  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x07b4  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x087f A[EDGE_INSN: B:259:0x087f->B:260:0x087f BREAK  A[LOOP:1: B:22:0x0426->B:135:0x0426], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:262:0x089b  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x094f  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0961  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0999  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x09ac  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0a4c  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0a68 A[LOOP:14: B:342:0x0a66->B:343:0x0a68, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0adb  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0ae6  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x0b06  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0b30 A[LOOP:15: B:362:0x0b2e->B:363:0x0b30, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0b4e  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0ceb  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0d72  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0b66  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0b1e  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x0a53  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x099e  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x077f A[ADDED_TO_REGION] */
    /* JADX WARN: Type inference failed for: r14v23, types: [java.lang.Object, java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r1v3, types: [x3.j1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r9v50, types: [java.util.Collection, java.lang.Object, java.lang.Iterable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object q(j8.c r62) {
        /*
            Method dump skipped, instructions count: 3489
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: s.b1.q(j8.c):java.lang.Object");
    }

    public void s() {
        EGLDisplay eglGetDisplay;
        try {
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            this.f8084c = egl10;
            eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            this.f8085d = eglGetDisplay;
        } catch (Exception e) {
            Log.e("MapLibreSurfaceView", "createContext failed: ", e);
        }
        if (eglGetDisplay == EGL10.EGL_NO_DISPLAY) {
            Log.e("MapLibreSurfaceView", "eglGetDisplay failed");
            return;
        }
        if (!((EGL10) this.f8084c).eglInitialize(eglGetDisplay, new int[2])) {
            Log.e("MapLibreSurfaceView", "eglInitialize failed");
            return;
        }
        kb.b bVar = (kb.b) ((WeakReference) this.f8083b).get();
        if (bVar == null) {
            this.f8086f = null;
            this.f8087g = null;
        } else {
            EGLConfig chooseConfig = bVar.V.chooseConfig((EGL10) this.f8084c, (EGLDisplay) this.f8085d);
            this.f8086f = chooseConfig;
            if (chooseConfig == null) {
                Log.e("MapLibreSurfaceView", "failed to select an EGL configuration");
                return;
            }
            this.f8087g = bVar.W.createContext((EGL10) this.f8084c, (EGLDisplay) this.f8085d, chooseConfig);
        }
        EGLContext eGLContext = (EGLContext) this.f8087g;
        if (eGLContext == null || eGLContext == EGL10.EGL_NO_CONTEXT) {
            this.f8087g = null;
            Log.e("MapLibreSurfaceView", "createContext failed");
            return;
        }
        this.e = null;
    }

    public String toString() {
        switch (this.f8082a) {
            case 6:
                Map map = (Map) this.f8086f;
                StringBuilder sb2 = new StringBuilder("Request{method=");
                sb2.append((String) this.f8084c);
                sb2.append(", url=");
                sb2.append((u9.m) this.f8083b);
                u9.k kVar = (u9.k) this.f8085d;
                if (kVar.size() != 0) {
                    sb2.append(", headers=[");
                    int i10 = 0;
                    for (Object obj : kVar) {
                        int i11 = i10 + 1;
                        if (i10 >= 0) {
                            c8.j jVar = (c8.j) obj;
                            String str = (String) jVar.P;
                            String str2 = (String) jVar.Q;
                            if (i10 > 0) {
                                sb2.append(", ");
                            }
                            sb2.append(str);
                            sb2.append(':');
                            sb2.append(str2);
                            i10 = i11;
                        } else {
                            z.c.P();
                            throw null;
                        }
                    }
                    sb2.append(']');
                }
                if (!map.isEmpty()) {
                    sb2.append(", tags=");
                    sb2.append(map);
                }
                sb2.append('}');
                String sb3 = sb2.toString();
                s8.j.e("StringBuilder().apply(builderAction).toString()", sb3);
                return sb3;
            default:
                return super.toString();
        }
    }

    public b1(u9.m mVar, String str, u9.k kVar, d2.h hVar, Map map) {
        this.f8082a = 6;
        s8.j.f("url", mVar);
        s8.j.f("method", str);
        this.f8083b = mVar;
        this.f8084c = str;
        this.f8085d = kVar;
        this.e = hVar;
        this.f8086f = map;
    }

    public b1(h0.k kVar) {
        this.f8082a = 4;
        this.f8084c = new Object();
        this.f8085d = new LinkedHashSet();
        this.e = new LinkedHashSet();
        this.f8086f = new LinkedHashSet();
        this.f8087g = new m0(this);
        this.f8083b = kVar;
    }

    public b1() {
        this.f8082a = 3;
        this.f8083b = new int[]{2131165267, 2131165265, 2131165184};
        this.f8084c = new int[]{2131165208, 2131165249, 2131165215, 2131165210, 2131165211, 2131165214, 2131165213};
        this.f8085d = new int[]{2131165264, 2131165266, 2131165201, 2131165257, 2131165258, 2131165260, 2131165262, 2131165259, 2131165261, 2131165263};
        this.e = new int[]{2131165239, 2131165199, 2131165238};
        this.f8086f = new int[]{2131165255, 2131165268};
        this.f8087g = new int[]{2131165187, 2131165193, 2131165188, 2131165194};
    }

    public b1(t.b bVar, u0 u0Var, o oVar) {
        Size size;
        this.f8082a = 0;
        w.d dVar = new w.d();
        Size size2 = null;
        this.f8087g = null;
        this.f8085d = new a1();
        this.f8086f = oVar;
        Size[] s10 = bVar.c().s(34);
        if (s10 == null) {
            f2.c.u("MeteringRepeating", "Can not get output size list.");
            size = new Size(0, 0);
        } else {
            if (dVar.f9121a != null && "Huawei".equalsIgnoreCase(Build.BRAND) && "mha-l29".equalsIgnoreCase(Build.MODEL)) {
                ArrayList arrayList = new ArrayList();
                for (Size size3 : s10) {
                    if (w.d.f9120c.compare(size3, w.d.f9119b) >= 0) {
                        arrayList.add(size3);
                    }
                }
                s10 = (Size[]) arrayList.toArray(new Size[0]);
            }
            List asList = Arrays.asList(s10);
            Collections.sort(asList, new q3(7));
            Size e = u0Var.e();
            long min = Math.min(e.getWidth() * e.getHeight(), 307200L);
            int length = s10.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                }
                Size size4 = s10[i10];
                long width = size4.getWidth() * size4.getHeight();
                if (width == min) {
                    size = size4;
                    break;
                } else if (width <= min) {
                    i10++;
                    size2 = size4;
                } else if (size2 != null) {
                    size = size2;
                }
            }
            size = (Size) asList.get(0);
        }
        this.e = size;
        f2.c.q("MeteringRepeating", "MeteringSession SurfaceTexture size: " + size);
        this.f8084c = c();
    }

    public b1(WeakReference weakReference) {
        this.f8082a = 2;
        this.f8083b = weakReference;
    }

    public b1(Handler handler, com.oxprobabillity.hardtack.i1 i1Var, com.oxprobabillity.hardtack.i1 i1Var2, h0.e eVar, h0.k kVar, b1 b1Var) {
        this.f8082a = 5;
        this.f8083b = kVar;
        this.f8084c = eVar;
        this.f8085d = handler;
        this.e = b1Var;
        this.f8086f = i1Var;
        this.f8087g = i1Var2;
    }

    public b1(x9.c cVar) {
        this.f8082a = 1;
        s8.j.f("taskRunner", cVar);
        this.f8083b = cVar;
        this.f8087g = ba.h.f1099a;
    }
}
