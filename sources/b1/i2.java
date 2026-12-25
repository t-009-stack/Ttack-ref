package b1;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.uo;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class i2 implements c2 {
    public int[] P;
    public int Q;
    public final Object R;
    public final Object S;
    public Object T;
    public Object U;
    public Object V;
    public Object W;
    public Object X;
    public Object Y;
    public Object Z;

    /* renamed from: a0, reason: collision with root package name */
    public Object f619a0;

    /* renamed from: b0, reason: collision with root package name */
    public Object f620b0;

    public i2() {
        this.R = new AtomicBoolean(false);
        this.S = new HashMap();
        this.U = EGL14.EGL_NO_DISPLAY;
        this.V = EGL14.EGL_NO_CONTEXT;
        this.P = p0.i.f7526a;
        this.X = EGL14.EGL_NO_SURFACE;
        this.Z = Collections.EMPTY_MAP;
        this.f619a0 = null;
        this.f620b0 = p0.f.P;
        this.Q = -1;
    }

    public void a(z.w wVar, uo uoVar) {
        int i10;
        int i11;
        int i12;
        int i13;
        EGLDisplay eglGetDisplay = EGL14.eglGetDisplay(0);
        this.U = eglGetDisplay;
        if (!Objects.equals(eglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            int i14 = 2;
            int[] iArr = new int[2];
            if (EGL14.eglInitialize((EGLDisplay) this.U, iArr, 0, iArr, 1)) {
                if (uoVar != null) {
                    String str = iArr[0] + "." + iArr[1];
                    if (str != null) {
                        uoVar.f2283b = str;
                    } else {
                        throw new NullPointerException("Null eglVersion");
                    }
                }
                if (wVar.a()) {
                    i10 = 10;
                } else {
                    i10 = 8;
                }
                if (wVar.a()) {
                    i11 = 2;
                } else {
                    i11 = 8;
                }
                if (wVar.a()) {
                    i12 = 64;
                } else {
                    i12 = 4;
                }
                int i15 = i12;
                if (wVar.a()) {
                    i13 = -1;
                } else {
                    i13 = 1;
                }
                EGLConfig[] eGLConfigArr = new EGLConfig[1];
                if (EGL14.eglChooseConfig((EGLDisplay) this.U, new int[]{12324, i10, 12323, i10, 12322, i10, 12321, i11, 12325, 0, 12326, 0, 12352, i15, 12610, i13, 12339, 5, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
                    EGLConfig eGLConfig = eGLConfigArr[0];
                    if (wVar.a()) {
                        i14 = 3;
                    }
                    EGLContext eglCreateContext = EGL14.eglCreateContext((EGLDisplay) this.U, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, i14, 12344}, 0);
                    p0.i.a("eglCreateContext");
                    this.W = eGLConfig;
                    this.V = eglCreateContext;
                    int[] iArr2 = new int[1];
                    EGL14.eglQueryContext((EGLDisplay) this.U, eglCreateContext, 12440, iArr2, 0);
                    Log.d("OpenGlRenderer", "EGLContext created, client version " + iArr2[0]);
                    return;
                }
                throw new IllegalStateException("Unable to find a suitable EGLConfig");
            }
            this.U = EGL14.EGL_NO_DISPLAY;
            throw new IllegalStateException("Unable to initialize EGL14");
        }
        throw new IllegalStateException("Unable to get EGL14 display");
    }

    public p0.c b(Surface surface) {
        try {
            EGLDisplay eGLDisplay = (EGLDisplay) this.U;
            EGLConfig eGLConfig = (EGLConfig) this.W;
            Objects.requireNonNull(eGLConfig);
            EGLSurface i10 = p0.i.i(eGLDisplay, eGLConfig, surface, this.P);
            EGLDisplay eGLDisplay2 = (EGLDisplay) this.U;
            int[] iArr = new int[1];
            EGL14.eglQuerySurface(eGLDisplay2, i10, 12375, iArr, 0);
            int i11 = iArr[0];
            int[] iArr2 = new int[1];
            EGL14.eglQuerySurface(eGLDisplay2, i10, 12374, iArr2, 0);
            Size size = new Size(i11, iArr2[0]);
            return new p0.c(i10, size.getWidth(), size.getHeight());
        } catch (IllegalArgumentException | IllegalStateException e) {
            f2.c.U("OpenGlRenderer", "Failed to create EGL surface: " + e.getMessage(), e);
            return null;
        }
    }

    public void e() {
        EGLDisplay eGLDisplay = (EGLDisplay) this.U;
        EGLConfig eGLConfig = (EGLConfig) this.W;
        Objects.requireNonNull(eGLConfig);
        int[] iArr = p0.i.f7526a;
        EGLSurface eglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, new int[]{12375, 1, 12374, 1, 12344}, 0);
        p0.i.a("eglCreatePbufferSurface");
        if (eglCreatePbufferSurface != null) {
            this.X = eglCreatePbufferSurface;
            return;
        }
        throw new IllegalStateException("surface was null");
    }

    public int f(int i10) {
        int i11;
        y0.v vVar = (y0.v) this.R;
        int i12 = vVar.f9613b;
        vVar.getClass();
        if (i12 > 0 && i12 <= vVar.f9613b) {
            int i13 = i12 - 1;
            int i14 = 0;
            while (true) {
                if (i14 <= i13) {
                    i11 = (i14 + i13) >>> 1;
                    int i15 = vVar.f9612a[i11];
                    if (i15 < i10) {
                        i14 = i11 + 1;
                    } else {
                        if (i15 <= i10) {
                            break;
                        }
                        i13 = i11 - 1;
                    }
                } else {
                    i11 = -(i14 + 1);
                    break;
                }
            }
            if (i11 < -1) {
                return -(i11 + 2);
            }
            return i11;
        }
        z0.a.d(BuildConfig.FLAVOR);
        throw null;
    }

    public float g(int i10, int i11, boolean z3) {
        y yVar;
        float f10;
        y0.v vVar = (y0.v) this.R;
        if (i10 >= vVar.f9613b - 1) {
            f10 = i11;
        } else {
            int c10 = vVar.c(i10);
            int c11 = vVar.c(i10 + 1);
            if (i11 == c10) {
                f10 = c10;
            } else {
                int i12 = c11 - c10;
                h2 h2Var = (h2) ((y0.w) this.S).b(c10);
                if (h2Var == null || (yVar = h2Var.f618b) == null) {
                    yVar = (y) this.T;
                }
                float f11 = i12;
                float a10 = yVar.a((i11 - c10) / f11);
                if (z3) {
                    return a10;
                }
                return ((f11 * a10) + c10) / ((float) 1000);
            }
        }
        return f10 / ((float) 1000);
    }

    public k5.b h(z.w wVar) {
        p0.i.d((AtomicBoolean) this.R, false);
        try {
            a(wVar, null);
            e();
            k((EGLSurface) this.X);
            String glGetString = GLES20.glGetString(7939);
            String eglQueryString = EGL14.eglQueryString((EGLDisplay) this.U, 12373);
            if (glGetString == null) {
                glGetString = BuildConfig.FLAVOR;
            }
            if (eglQueryString == null) {
                eglQueryString = BuildConfig.FLAVOR;
            }
            return new k5.b(glGetString, eglQueryString);
        } catch (IllegalStateException e) {
            f2.c.U("OpenGlRenderer", "Failed to get GL or EGL extensions: " + e.getMessage(), e);
            return new k5.b(BuildConfig.FLAVOR, BuildConfig.FLAVOR);
        } finally {
            o();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.oxprobabillity.hardtack.uo, java.lang.Object] */
    public p0.a i(z.w wVar) {
        Map map = Collections.EMPTY_MAP;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.R;
        p0.i.d(atomicBoolean, false);
        ?? obj = new Object();
        obj.f2282a = "0.0";
        obj.f2283b = "0.0";
        String str = BuildConfig.FLAVOR;
        obj.f2284c = BuildConfig.FLAVOR;
        obj.f2285d = BuildConfig.FLAVOR;
        try {
            if (wVar.a()) {
                k5.b h6 = h(wVar);
                String str2 = (String) h6.f5874a;
                String str3 = (String) h6.f5875b;
                if (!str2.contains("GL_EXT_YUV_target")) {
                    f2.c.T("OpenGlRenderer", "Device does not support GL_EXT_YUV_target. Fallback to SDR.");
                    wVar = z.w.f10565d;
                }
                this.P = p0.i.f(str3, wVar);
                obj.f2284c = str2;
                obj.f2285d = str3;
            }
            a(wVar, obj);
            e();
            k((EGLSurface) this.X);
            String j7 = p0.i.j();
            if (j7 != null) {
                obj.f2282a = j7;
                this.Z = p0.i.g(wVar);
                int h10 = p0.i.h();
                this.Q = h10;
                t(h10);
                this.T = Thread.currentThread();
                atomicBoolean.set(true);
                if (obj.f2282a == null) {
                    str = " glVersion";
                }
                if (obj.f2283b == null) {
                    str = str.concat(" eglVersion");
                }
                if (str.isEmpty()) {
                    return new p0.a(obj.f2282a, obj.f2283b, obj.f2284c, obj.f2285d);
                }
                throw new IllegalStateException("Missing required properties:".concat(str));
            }
            throw new NullPointerException("Null glVersion");
        } catch (IllegalArgumentException | IllegalStateException e) {
            o();
            throw e;
        }
    }

    public void j(s sVar, s sVar2, s sVar3) {
        boolean z3;
        float[] fArr;
        y0.w wVar = (y0.w) this.S;
        y0.v vVar = (y0.v) this.R;
        if (((a1.p1) this.f620b0) != b2.f566c) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (((s) this.X) == null) {
            this.X = sVar.c();
            this.Y = sVar3.c();
            int i10 = vVar.f9613b;
            float[] fArr2 = new float[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                fArr2[i11] = vVar.c(i11) / ((float) 1000);
            }
            this.U = fArr2;
            int i12 = vVar.f9613b;
            int[] iArr = new int[i12];
            for (int i13 = 0; i13 < i12; i13++) {
                iArr[i13] = 0;
            }
            this.P = iArr;
        }
        if (z3) {
            if (((a1.p1) this.f620b0) != b2.f566c && s8.j.b((s) this.Z, sVar) && s8.j.b((s) this.f619a0, sVar2)) {
                return;
            }
            this.Z = sVar;
            this.f619a0 = sVar2;
            int b10 = sVar.b() + (sVar.b() % 2);
            this.V = new float[b10];
            this.W = new float[b10];
            int i14 = vVar.f9613b;
            float[][] fArr3 = new float[i14];
            for (int i15 = 0; i15 < i14; i15++) {
                int c10 = vVar.c(i15);
                h2 h2Var = (h2) wVar.b(c10);
                if (c10 == 0 && h2Var == null) {
                    fArr = new float[b10];
                    for (int i16 = 0; i16 < b10; i16++) {
                        fArr[i16] = sVar.a(i16);
                    }
                } else if (c10 == this.Q && h2Var == null) {
                    fArr = new float[b10];
                    for (int i17 = 0; i17 < b10; i17++) {
                        fArr[i17] = sVar2.a(i17);
                    }
                } else {
                    s8.j.c(h2Var);
                    s sVar4 = h2Var.f617a;
                    float[] fArr4 = new float[b10];
                    for (int i18 = 0; i18 < b10; i18++) {
                        fArr4[i18] = sVar4.a(i18);
                    }
                    fArr = fArr4;
                }
                fArr3[i15] = fArr;
            }
            this.f620b0 = new a1.p1(this.P, (float[]) this.U, fArr3);
        }
    }

    public void k(EGLSurface eGLSurface) {
        ((EGLDisplay) this.U).getClass();
        ((EGLContext) this.V).getClass();
        if (EGL14.eglMakeCurrent((EGLDisplay) this.U, eGLSurface, eGLSurface, (EGLContext) this.V)) {
        } else {
            throw new IllegalStateException("eglMakeCurrent failed");
        }
    }

    @Override // b1.c2
    public int l() {
        return 0;
    }

    public void m(Surface surface) {
        p0.i.d((AtomicBoolean) this.R, true);
        p0.i.c((Thread) this.T);
        HashMap hashMap = (HashMap) this.S;
        if (!hashMap.containsKey(surface)) {
            hashMap.put(surface, p0.i.f7534j);
        }
    }

    public void o() {
        HashMap hashMap = (HashMap) this.S;
        Iterator it = ((Map) this.Z).values().iterator();
        while (it.hasNext()) {
            GLES20.glDeleteProgram(((p0.g) it.next()).f7520a);
        }
        this.Z = Collections.EMPTY_MAP;
        this.f619a0 = null;
        if (!Objects.equals((EGLDisplay) this.U, EGL14.EGL_NO_DISPLAY)) {
            EGLDisplay eGLDisplay = (EGLDisplay) this.U;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            for (p0.c cVar : hashMap.values()) {
                if (!Objects.equals(cVar.f7516a, EGL14.EGL_NO_SURFACE) && !EGL14.eglDestroySurface((EGLDisplay) this.U, cVar.f7516a)) {
                    try {
                        p0.i.a("eglDestroySurface");
                    } catch (IllegalStateException e) {
                        f2.c.v("GLUtils", e.toString(), e);
                    }
                }
            }
            hashMap.clear();
            if (!Objects.equals((EGLSurface) this.X, EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface((EGLDisplay) this.U, (EGLSurface) this.X);
                this.X = EGL14.EGL_NO_SURFACE;
            }
            if (!Objects.equals((EGLContext) this.V, EGL14.EGL_NO_CONTEXT)) {
                EGL14.eglDestroyContext((EGLDisplay) this.U, (EGLContext) this.V);
                this.V = EGL14.EGL_NO_CONTEXT;
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate((EGLDisplay) this.U);
            this.U = EGL14.EGL_NO_DISPLAY;
        }
        this.W = null;
        this.Q = -1;
        this.f620b0 = p0.f.P;
        this.Y = null;
        this.T = null;
    }

    public void p(Surface surface, boolean z3) {
        p0.c cVar;
        HashMap hashMap = (HashMap) this.S;
        if (((Surface) this.Y) == surface) {
            this.Y = null;
            k((EGLSurface) this.X);
        }
        if (z3) {
            cVar = (p0.c) hashMap.remove(surface);
        } else {
            cVar = (p0.c) hashMap.put(surface, p0.i.f7534j);
        }
        if (cVar != null && cVar != p0.i.f7534j) {
            try {
                EGL14.eglDestroySurface((EGLDisplay) this.U, cVar.f7516a);
            } catch (RuntimeException e) {
                f2.c.U("OpenGlRenderer", "Failed to destroy EGL surface: " + e.getMessage(), e);
            }
        }
    }

    @Override // b1.a2
    public s q(long j7, s sVar, s sVar2, s sVar3) {
        s sVar4;
        s sVar5;
        t[][] tVarArr;
        s sVar6 = sVar;
        s sVar7 = sVar2;
        y0.v vVar = (y0.v) this.R;
        int[] iArr = b2.f564a;
        int i10 = 0;
        long j9 = (j7 / 1000000) - 0;
        int i11 = this.Q;
        long j10 = i11;
        if (j9 < 0) {
            j9 = 0;
        }
        if (j9 <= j10) {
            j10 = j9;
        }
        int i12 = (int) j10;
        y0.w wVar = (y0.w) this.S;
        h2 h2Var = (h2) wVar.b(i12);
        if (h2Var != null) {
            return h2Var.f617a;
        }
        if (i12 >= i11) {
            return sVar7;
        }
        if (i12 <= 0) {
            return sVar6;
        }
        j(sVar6, sVar7, sVar3);
        s sVar8 = (s) this.X;
        s8.j.c(sVar8);
        if (((a1.p1) this.f620b0) != b2.f566c) {
            float g5 = g(f(i12), i12, false);
            float[] fArr = (float[]) this.V;
            t[][] tVarArr2 = (t[][]) ((a1.p1) this.f620b0).Q;
            int length = tVarArr2.length - 1;
            float f10 = tVarArr2[0][0].f675a;
            float f11 = tVarArr2[length][0].f676b;
            int length2 = fArr.length;
            if (g5 >= f10 && g5 <= f11) {
                int length3 = tVarArr2.length;
                int i13 = 0;
                boolean z3 = false;
                while (i13 < length3) {
                    int i14 = i10;
                    int i15 = i14;
                    while (i14 < length2 - 1) {
                        t tVar = tVarArr2[i13][i15];
                        if (g5 <= tVar.f676b) {
                            if (tVar.f689p) {
                                float f12 = tVar.f675a;
                                float f13 = tVar.f684k;
                                float f14 = tVar.f677c;
                                fArr[i14] = a1.a.a(tVar.e, f14, (g5 - f12) * f13, f14);
                                float f15 = tVar.f678d;
                                fArr[i14 + 1] = a1.a.a(tVar.f679f, f15, (g5 - f12) * f13, f15);
                            } else {
                                tVar.c(g5);
                                fArr[i14] = (tVar.f687n * tVar.f681h) + tVar.f690q;
                                fArr[i14 + 1] = (tVar.f688o * tVar.f682i) + tVar.f691r;
                            }
                            z3 = true;
                        }
                        i14 += 2;
                        i15++;
                    }
                    if (z3) {
                        break;
                    }
                    i13++;
                    i10 = 0;
                }
            } else {
                if (g5 > f11) {
                    f10 = f11;
                } else {
                    length = 0;
                }
                float f16 = g5 - f10;
                int i16 = 0;
                int i17 = 0;
                while (i16 < length2 - 1) {
                    t tVar2 = tVarArr2[length][i17];
                    boolean z10 = tVar2.f689p;
                    float f17 = tVar2.f691r;
                    float f18 = tVar2.f690q;
                    if (z10) {
                        float f19 = tVar2.f675a;
                        float f20 = tVar2.f684k;
                        float f21 = tVar2.f677c;
                        tVarArr = tVarArr2;
                        fArr[i16] = (f18 * f16) + a1.a.a(tVar2.e, f21, (f10 - f19) * f20, f21);
                        float f22 = (f10 - f19) * f20;
                        float f23 = tVar2.f678d;
                        fArr[i16 + 1] = (f17 * f16) + a1.a.a(tVar2.f679f, f23, f22, f23);
                    } else {
                        tVarArr = tVarArr2;
                        tVar2.c(f10);
                        fArr[i16] = (tVar2.a() * f16) + (tVar2.f687n * tVar2.f681h) + f18;
                        fArr[i16 + 1] = (tVar2.b() * f16) + (tVar2.f688o * tVar2.f682i) + f17;
                    }
                    i16 += 2;
                    i17++;
                    tVarArr2 = tVarArr;
                }
            }
            int length4 = fArr.length;
            for (int i18 = 0; i18 < length4; i18++) {
                sVar8.e(fArr[i18], i18);
            }
        } else {
            int f24 = f(i12);
            float g10 = g(f24, i12, true);
            h2 h2Var2 = (h2) wVar.b(vVar.c(f24));
            if (h2Var2 != null && (sVar5 = h2Var2.f617a) != null) {
                sVar6 = sVar5;
            }
            h2 h2Var3 = (h2) wVar.b(vVar.c(f24 + 1));
            if (h2Var3 != null && (sVar4 = h2Var3.f617a) != null) {
                sVar7 = sVar4;
            }
            int b10 = sVar8.b();
            for (int i19 = 0; i19 < b10; i19++) {
                sVar8.e((sVar7.a(i19) * g10) + ((1 - g10) * sVar6.a(i19)), i19);
            }
        }
        return sVar8;
    }

    @Override // b1.a2
    public s r(long j7, s sVar, s sVar2, s sVar3) {
        long j9;
        int[] iArr = b2.f564a;
        int i10 = 0;
        long j10 = (j7 / 1000000) - 0;
        long j11 = this.Q;
        if (j10 < 0) {
            j10 = 0;
        }
        if (j10 > j11) {
            j9 = j11;
        } else {
            j9 = j10;
        }
        if (j9 < 0) {
            return sVar3;
        }
        j(sVar, sVar2, sVar3);
        s sVar4 = (s) this.Y;
        s8.j.c(sVar4);
        if (((a1.p1) this.f620b0) != b2.f566c) {
            int i11 = (int) j9;
            float g5 = g(f(i11), i11, false);
            float[] fArr = (float[]) this.W;
            t[][] tVarArr = (t[][]) ((a1.p1) this.f620b0).Q;
            float f10 = tVarArr[0][0].f675a;
            float f11 = tVarArr[tVarArr.length - 1][0].f676b;
            if (g5 < f10) {
                g5 = f10;
            }
            if (g5 <= f11) {
                f11 = g5;
            }
            int length = fArr.length;
            boolean z3 = false;
            for (t[] tVarArr2 : tVarArr) {
                int i12 = 0;
                int i13 = 0;
                while (i12 < length - 1) {
                    t tVar = tVarArr2[i13];
                    if (f11 <= tVar.f676b) {
                        if (tVar.f689p) {
                            fArr[i12] = tVar.f690q;
                            fArr[i12 + 1] = tVar.f691r;
                        } else {
                            tVar.c(f11);
                            fArr[i12] = tVar.a();
                            fArr[i12 + 1] = tVar.b();
                        }
                        z3 = true;
                    }
                    i12 += 2;
                    i13++;
                }
                if (z3) {
                    break;
                }
            }
            int length2 = fArr.length;
            while (i10 < length2) {
                sVar4.e(fArr[i10], i10);
                i10++;
            }
        } else {
            s q8 = q((j9 - 1) * 1000000, sVar, sVar2, sVar3);
            s q10 = q(j9 * 1000000, sVar, sVar2, sVar3);
            int b10 = q8.b();
            while (i10 < b10) {
                sVar4.e((q8.a(i10) - q10.a(i10)) * 1000.0f, i10);
                i10++;
            }
        }
        return sVar4;
    }

    public void s(long j7, float[] fArr, Surface surface) {
        p0.i.d((AtomicBoolean) this.R, true);
        p0.i.c((Thread) this.T);
        HashMap hashMap = (HashMap) this.S;
        f2.c.m("The surface is not registered.", hashMap.containsKey(surface));
        p0.c cVar = (p0.c) hashMap.get(surface);
        Objects.requireNonNull(cVar);
        if (cVar == p0.i.f7534j) {
            cVar = b(surface);
            if (cVar != null) {
                hashMap.put(surface, cVar);
            } else {
                return;
            }
        }
        int i10 = cVar.f7518c;
        int i11 = cVar.f7517b;
        EGLSurface eGLSurface = cVar.f7516a;
        if (surface != ((Surface) this.Y)) {
            k(eGLSurface);
            this.Y = surface;
            GLES20.glViewport(0, 0, i11, i10);
            GLES20.glScissor(0, 0, i11, i10);
        }
        p0.g gVar = (p0.g) this.f619a0;
        gVar.getClass();
        if (gVar instanceof p0.h) {
            GLES20.glUniformMatrix4fv(((p0.h) gVar).f7524f, 1, false, fArr, 0);
            p0.i.b("glUniformMatrix4fv");
        }
        GLES20.glDrawArrays(5, 0, 4);
        p0.i.b("glDrawArrays");
        EGLExt.eglPresentationTimeANDROID((EGLDisplay) this.U, eGLSurface, j7);
        if (!EGL14.eglSwapBuffers((EGLDisplay) this.U, eGLSurface)) {
            f2.c.T("OpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
            p(surface, false);
        }
    }

    public void t(int i10) {
        p0.g gVar = (p0.g) ((Map) this.Z).get((p0.f) this.f620b0);
        if (gVar != null) {
            if (((p0.g) this.f619a0) != gVar) {
                this.f619a0 = gVar;
                gVar.b();
                Log.d("OpenGlRenderer", "Using program for input format " + ((p0.f) this.f620b0) + ": " + ((p0.g) this.f619a0));
            }
            GLES20.glActiveTexture(33984);
            p0.i.b("glActiveTexture");
            GLES20.glBindTexture(36197, i10);
            p0.i.b("glBindTexture");
            return;
        }
        throw new IllegalStateException("Unable to configure program for input format: " + ((p0.f) this.f620b0));
    }

    @Override // b1.c2
    public int w() {
        return this.Q;
    }

    public i2(y0.v vVar, y0.w wVar, int i10, y yVar) {
        this.R = vVar;
        this.S = wVar;
        this.Q = i10;
        this.T = yVar;
        this.P = b2.f564a;
        float[] fArr = b2.f565b;
        this.U = fArr;
        this.V = fArr;
        this.W = fArr;
        this.f620b0 = b2.f566c;
    }
}
