package p0;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.Log;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import z.w;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f7526a = {12344};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f7527b = {12445, 13632, 12344};

    /* renamed from: c, reason: collision with root package name */
    public static final String f7528c;

    /* renamed from: d, reason: collision with root package name */
    public static final String f7529d;
    public static final d e;

    /* renamed from: f, reason: collision with root package name */
    public static final d f7530f;

    /* renamed from: g, reason: collision with root package name */
    public static final d f7531g;

    /* renamed from: h, reason: collision with root package name */
    public static final FloatBuffer f7532h;

    /* renamed from: i, reason: collision with root package name */
    public static final FloatBuffer f7533i;

    /* renamed from: j, reason: collision with root package name */
    public static final c f7534j;

    static {
        Locale locale = Locale.US;
        f7528c = "uniform mat4 uTexMatrix;\nuniform mat4 uTransMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n    gl_Position = uTransMatrix * aPosition;\n    vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n";
        f7529d = "#version 300 es\nin vec4 aPosition;\nin vec4 aTextureCoord;\nuniform mat4 uTexMatrix;\nuniform mat4 uTransMatrix;\nout vec2 vTextureCoord;\nvoid main() {\n  gl_Position = uTransMatrix * aPosition;\n  vTextureCoord = (uTexMatrix * aTextureCoord).xy;\n}\n";
        e = new d(0);
        f7530f = new d(1);
        f7531g = new d(2);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
        allocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
        asFloatBuffer.put(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f});
        asFloatBuffer.position(0);
        f7532h = asFloatBuffer;
        ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(32);
        allocateDirect2.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer2 = allocateDirect2.asFloatBuffer();
        asFloatBuffer2.put(new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f});
        asFloatBuffer2.position(0);
        f7533i = asFloatBuffer2;
        f7534j = new c(EGL14.EGL_NO_SURFACE, 0, 0);
    }

    public static void a(String str) {
        int eglGetError = EGL14.eglGetError();
        if (eglGetError == 12288) {
            return;
        }
        throw new IllegalStateException(str + ": EGL error: 0x" + Integer.toHexString(eglGetError));
    }

    public static void b(String str) {
        int glGetError = GLES20.glGetError();
        if (glGetError == 0) {
            return;
        }
        throw new IllegalStateException(str + ": GL error 0x" + Integer.toHexString(glGetError));
    }

    public static void c(Thread thread) {
        boolean z3;
        if (thread == Thread.currentThread()) {
            z3 = true;
        } else {
            z3 = false;
        }
        f2.c.m("Method call must be called on the GL thread.", z3);
    }

    public static void d(AtomicBoolean atomicBoolean, boolean z3) {
        boolean z10;
        String str;
        if (z3 == atomicBoolean.get()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z3) {
            str = "OpenGlRenderer is not initialized";
        } else {
            str = "OpenGlRenderer is already initialized";
        }
        f2.c.m(str, z10);
    }

    public static void e(int i10, String str) {
        if (i10 >= 0) {
        } else {
            throw new IllegalStateException(e2.a.t("Unable to locate '", str, "' in program"));
        }
    }

    public static int[] f(String str, w wVar) {
        int i10 = wVar.f10570a;
        int[] iArr = f7526a;
        if (i10 == 3) {
            if (str.contains("EGL_EXT_gl_colorspace_bt2020_hlg")) {
                return f7527b;
            }
            f2.c.T("GLUtils", "Dynamic range uses HLG encoding, but device does not support EGL_EXT_gl_colorspace_bt2020_hlg.Fallback to default colorspace.");
        }
        return iArr;
    }

    public static HashMap g(w wVar) {
        Object hVar;
        f fVar;
        boolean z3;
        Map map = Collections.EMPTY_MAP;
        HashMap hashMap = new HashMap();
        for (f fVar2 : f.values()) {
            d dVar = (d) map.get(fVar2);
            if (dVar != null) {
                hVar = new h(wVar, dVar);
            } else if (fVar2 != f.R && fVar2 != (fVar = f.Q)) {
                if (fVar2 == f.P) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                f2.c.m("Unhandled input format: " + fVar2, z3);
                if (wVar.a()) {
                    hVar = new g("uniform mat4 uTransMatrix;\nattribute vec4 aPosition;\nvoid main() {\n    gl_Position = uTransMatrix * aPosition;\n}\n", "precision mediump float;\nuniform float uAlphaScale;\nvoid main() {\n    gl_FragColor = vec4(0.0, 0.0, 0.0, uAlphaScale);\n}\n");
                } else {
                    d dVar2 = (d) map.get(fVar);
                    if (dVar2 != null) {
                        hVar = new h(wVar, dVar2);
                    } else {
                        hVar = new h(wVar, fVar);
                    }
                }
            } else {
                hVar = new h(wVar, fVar2);
            }
            Log.d("GLUtils", "Shader program for input format " + fVar2 + " created: " + hVar);
            hashMap.put(fVar2, hVar);
        }
        return hashMap;
    }

    public static int h() {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        b("glGenTextures");
        int i10 = iArr[0];
        GLES20.glBindTexture(36197, i10);
        b("glBindTexture " + i10);
        GLES20.glTexParameteri(36197, 10241, 9729);
        GLES20.glTexParameteri(36197, 10240, 9729);
        GLES20.glTexParameteri(36197, 10242, 33071);
        GLES20.glTexParameteri(36197, 10243, 33071);
        b("glTexParameter");
        return i10;
    }

    public static EGLSurface i(EGLDisplay eGLDisplay, EGLConfig eGLConfig, Surface surface, int[] iArr) {
        EGLSurface eglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, eGLConfig, surface, iArr, 0);
        a("eglCreateWindowSurface");
        if (eglCreateWindowSurface != null) {
            return eglCreateWindowSurface;
        }
        throw new IllegalStateException("surface was null");
    }

    public static String j() {
        Matcher matcher = Pattern.compile("OpenGL ES ([0-9]+)\\.([0-9]+).*").matcher(GLES20.glGetString(7938));
        if (matcher.find()) {
            String group = matcher.group(1);
            group.getClass();
            String group2 = matcher.group(2);
            group2.getClass();
            return e2.a.j(group, ".", group2);
        }
        return "0.0";
    }

    public static int k(int i10, String str) {
        int glCreateShader = GLES20.glCreateShader(i10);
        b("glCreateShader type=" + i10);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = new int[1];
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        if (iArr[0] != 0) {
            return glCreateShader;
        }
        f2.c.T("GLUtils", "Could not compile shader: " + str);
        String glGetShaderInfoLog = GLES20.glGetShaderInfoLog(glCreateShader);
        GLES20.glDeleteShader(glCreateShader);
        throw new IllegalStateException("Could not compile shader type " + i10 + ":" + glGetShaderInfoLog);
    }
}
