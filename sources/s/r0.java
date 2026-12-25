package s;

import android.graphics.Rect;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.media.Image;
import android.os.Build;
import android.util.Rational;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionOnClosedNotCalledQuirk;
import androidx.camera.camera2.internal.compat.quirk.ExtraSupportedSurfaceCombinationsQuirk;
import androidx.camera.camera2.internal.compat.quirk.SmallDisplaySizeQuirk;
import com.github.luben.zstd.BuildConfig;
import f0.z1;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeSet;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import x3.w1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class r0 implements i0.c, o1, t6.p, z.d1, z1, t2.d, z.w0 {
    public final /* synthetic */ int P;
    public Object Q;

    public /* synthetic */ r0(int i10, Object obj) {
        this.P = i10;
        this.Q = obj;
    }

    public static r0 G(t.b bVar) {
        CameraCharacteristics.Key key;
        boolean z3;
        int i10 = Build.VERSION.SDK_INT;
        r0 r0Var = null;
        if (i10 >= 33) {
            key = CameraCharacteristics.REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES;
            DynamicRangeProfiles e = u.b.e(bVar.a(key));
            if (e != null) {
                if (i10 >= 33) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                f2.c.m("DynamicRangeProfiles can only be converted to DynamicRangesCompat on API 33 or higher.", z3);
                r0Var = new r0(14, new u.d(e));
            }
        }
        if (r0Var == null) {
            return u.e.f8621a;
        }
        return r0Var;
    }

    @Override // t6.p
    public Object A() {
        switch (this.P) {
            case 12:
                Class cls = (Class) this.Q;
                try {
                    return t6.u.f8608a.a(cls);
                } catch (Exception e) {
                    throw new RuntimeException(a1.a.l("Unable to create instance of ", cls, ". Registering an InstanceCreator or a TypeAdapter for this type, or adding a no-args constructor may fix this problem."), e);
                }
            default:
                Constructor constructor = (Constructor) this.Q;
                try {
                    return constructor.newInstance(null);
                } catch (IllegalAccessException e10) {
                    f2.f fVar = w6.c.f9196a;
                    throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e10);
                } catch (InstantiationException e11) {
                    throw new RuntimeException("Failed to invoke constructor '" + w6.c.b(constructor) + "' with no args", e11);
                } catch (InvocationTargetException e12) {
                    throw new RuntimeException("Failed to invoke constructor '" + w6.c.b(constructor) + "' with no args", e12.getCause());
                }
        }
    }

    public void C(x3.f0 f0Var) {
        if (!f0Var.H()) {
            u3.a.b("DepthSortedSet.add called on an unattached node");
        }
        ((w1) this.Q).add(f0Var);
    }

    public float D(w7.c cVar, w7.c cVar2) {
        int i10 = (int) cVar.f156a;
        int i11 = (int) cVar.f157b;
        int i12 = (int) cVar2.f156a;
        int i13 = (int) cVar2.f157b;
        float J = J(i10, i11, i12, i13);
        float J2 = J((int) cVar2.f156a, i13, (int) cVar.f156a, i11);
        if (Float.isNaN(J)) {
            return J2 / 7.0f;
        }
        if (Float.isNaN(J2)) {
            return J / 7.0f;
        }
        return (J + J2) / 14.0f;
    }

    public long E(long j7) {
        r0.h hVar = (r0.h) this.Q;
        hVar.getClass();
        if (u4.q.b(j7) <= 0.0f || u4.q.c(j7) <= 0.0f) {
            u3.a.b("maximumVelocity should be a positive value. You specified=" + ((Object) u4.q.g(j7)));
        }
        return f2.d.g(((s3.d) hVar.Q).b(u4.q.b(j7)), ((s3.d) hVar.R).b(u4.q.c(j7)));
    }

    public w7.a F(float f10, int i10, int i11, float f11) {
        int i12;
        w7.a b10;
        w7.a b11;
        int i13 = (int) (f11 * f10);
        int max = Math.max(0, i10 - i13);
        e7.b bVar = (e7.b) this.Q;
        int min = Math.min(bVar.P - 1, i10 + i13) - max;
        float f12 = 3.0f * f10;
        if (min >= f12) {
            int max2 = Math.max(0, i11 - i13);
            int min2 = Math.min(bVar.Q - 1, i11 + i13) - max2;
            if (min2 >= f12) {
                e7.b bVar2 = (e7.b) this.Q;
                w7.b bVar3 = new w7.b(bVar2, max, max2, min, min2, f10);
                int i14 = bVar3.e;
                int i15 = bVar3.f9200c;
                int i16 = i14 + i15;
                int i17 = bVar3.f9202f;
                int i18 = (i17 / 2) + bVar3.f9201d;
                int[] iArr = new int[3];
                for (int i19 = 0; i19 < i17; i19++) {
                    if ((i19 & 1) == 0) {
                        i12 = (i19 + 1) / 2;
                    } else {
                        i12 = -((i19 + 1) / 2);
                    }
                    int i20 = i12 + i18;
                    iArr[0] = 0;
                    iArr[1] = 0;
                    iArr[2] = 0;
                    int i21 = i15;
                    while (i21 < i16 && !bVar2.b(i21, i20)) {
                        i21++;
                    }
                    int i22 = 0;
                    while (i21 < i16) {
                        if (bVar2.b(i21, i20)) {
                            if (i22 == 1) {
                                iArr[1] = iArr[1] + 1;
                            } else if (i22 == 2) {
                                if (bVar3.a(iArr) && (b11 = bVar3.b(i20, i21, iArr)) != null) {
                                    return b11;
                                }
                                iArr[0] = iArr[2];
                                iArr[1] = 1;
                                iArr[2] = 0;
                                i22 = 1;
                            } else {
                                i22++;
                                iArr[i22] = iArr[i22] + 1;
                            }
                        } else {
                            if (i22 == 1) {
                                i22++;
                            }
                            iArr[i22] = iArr[i22] + 1;
                        }
                        i21++;
                    }
                    if (bVar3.a(iArr) && (b10 = bVar3.b(i20, i16, iArr)) != null) {
                        return b10;
                    }
                }
                ArrayList arrayList = bVar3.f9199b;
                if (!arrayList.isEmpty()) {
                    return (w7.a) arrayList.get(0);
                }
                throw a7.j.a();
            }
            throw a7.j.a();
        }
        throw a7.j.a();
    }

    public boolean H(x3.f0 f0Var) {
        if (!f0Var.H()) {
            u3.a.b("DepthSortedSet.remove called on an unattached node");
        }
        return ((w1) this.Q).remove(f0Var);
    }

    public float I(int i10, int i11, int i12, int i13) {
        boolean z3;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        r0 r0Var;
        int i23;
        int i24 = 1;
        if (Math.abs(i13 - i11) > Math.abs(i12 - i10)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            i15 = i10;
            i14 = i11;
            i17 = i12;
            i16 = i13;
        } else {
            i14 = i10;
            i15 = i11;
            i16 = i12;
            i17 = i13;
        }
        int abs = Math.abs(i16 - i14);
        int abs2 = Math.abs(i17 - i15);
        int i25 = 2;
        int i26 = (-abs) / 2;
        int i27 = -1;
        if (i14 < i16) {
            i18 = 1;
        } else {
            i18 = -1;
        }
        if (i15 < i17) {
            i27 = 1;
        }
        int i28 = i16 + i18;
        int i29 = i14;
        int i30 = i15;
        int i31 = 0;
        while (true) {
            if (i29 != i28) {
                if (z3) {
                    i20 = i30;
                } else {
                    i20 = i29;
                }
                if (z3) {
                    i21 = i29;
                } else {
                    i21 = i30;
                }
                boolean z10 = z3;
                if (i31 == i24) {
                    i22 = i24;
                    i23 = abs;
                    r0Var = this;
                } else {
                    i22 = 0;
                    r0Var = this;
                    i23 = abs;
                }
                if (i22 == ((e7.b) r0Var.Q).b(i20, i21)) {
                    if (i31 == 2) {
                        return f2.c.t(i29, i30, i14, i15);
                    }
                    i31++;
                }
                i26 += abs2;
                if (i26 > 0) {
                    if (i30 == i17) {
                        i19 = 2;
                        break;
                    }
                    i30 += i27;
                    i26 -= i23;
                }
                i29 += i18;
                abs = i23;
                z3 = z10;
                i24 = 1;
                i25 = 2;
            } else {
                i19 = i25;
                break;
            }
        }
        if (i31 == i19) {
            return f2.c.t(i28, i17, i14, i15);
        }
        return Float.NaN;
    }

    public float J(int i10, int i11, int i12, int i13) {
        float f10;
        float f11;
        e7.b bVar = (e7.b) this.Q;
        float I = I(i10, i11, i12, i13);
        int i14 = i10 - (i12 - i10);
        int i15 = 0;
        if (i14 < 0) {
            f10 = i10 / (i10 - i14);
            i14 = 0;
        } else {
            int i16 = bVar.P;
            if (i14 >= i16) {
                float f12 = ((i16 - 1) - i10) / (i14 - i10);
                int i17 = i16 - 1;
                f10 = f12;
                i14 = i17;
            } else {
                f10 = 1.0f;
            }
        }
        float f13 = i11;
        int i18 = (int) (f13 - ((i13 - i11) * f10));
        if (i18 < 0) {
            f11 = f13 / (i11 - i18);
        } else {
            int i19 = bVar.Q;
            if (i18 >= i19) {
                f11 = ((i19 - 1) - i11) / (i18 - i11);
                i15 = i19 - 1;
            } else {
                i15 = i18;
                f11 = 1.0f;
            }
        }
        return (I(i10, i11, (int) (((i14 - i10) * f11) + i10), i15) + I) - 1.0f;
    }

    @Override // s.o1
    public float getMaxZoom() {
        Float f10 = (Float) ((t.b) this.Q).a(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
        if (f10 == null || f10.floatValue() < 1.0f) {
            return 1.0f;
        }
        return f10.floatValue();
    }

    @Override // s.o1
    public float getMinZoom() {
        return 1.0f;
    }

    @Override // z.w0
    public int p() {
        return ((Image.Plane) this.Q).getRowStride();
    }

    @Override // z.w0
    public int q() {
        return ((Image.Plane) this.Q).getPixelStride();
    }

    @Override // f0.z1
    public f0.t0 r() {
        return (f0.t0) this.Q;
    }

    @Override // z.w0
    public ByteBuffer t() {
        return ((Image.Plane) this.Q).getBuffer();
    }

    public String toString() {
        switch (this.P) {
            case 23:
                return ((w1) this.Q).toString();
            default:
                return super.toString();
        }
    }

    @Override // i0.c
    public void v(Throwable th) {
        switch (this.P) {
            case 0:
                synchronized (((t0) this.Q).f8237a) {
                    try {
                        ((t0) this.Q).f8240d.q();
                        int h6 = y.h(((t0) this.Q).f8245j);
                        if ((h6 == 4 || h6 == 5 || h6 == 6) && !(th instanceof CancellationException)) {
                            f2.c.U("CaptureSession", "Opening session with fail ".concat(y.j(((t0) this.Q).f8245j)), th);
                            ((t0) this.Q).e();
                        }
                    } finally {
                    }
                }
                return;
            default:
                k1 k1Var = (k1) this.Q;
                synchronized (k1Var.f8158a) {
                    try {
                        List list = k1Var.f8166j;
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                ((f0.w0) it.next()).b();
                            }
                            k1Var.f8166j = null;
                        }
                    } finally {
                    }
                }
                k1Var.f8176t.o();
                b1 b1Var = k1Var.f8159b;
                b1Var.h(k1Var);
                synchronized (b1Var.f8084c) {
                    ((LinkedHashSet) b1Var.f8086f).remove(k1Var);
                }
                return;
        }
    }

    @Override // i0.c
    public /* bridge */ /* synthetic */ void x(Object obj) {
        switch (this.P) {
            case 0:
                return;
            default:
                return;
        }
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [u0.v, u0.k] */
    @Override // z.d1
    public void y(z.n1 n1Var) {
        u0.r rVar;
        if (!f2.a.E()) {
            ((u0.j) this.Q).getContext().getMainExecutor().execute(new a3.d(29, this, n1Var));
            return;
        }
        f2.c.q("PreviewView", "Surface requested by Preview.");
        f0.c0 c0Var = n1Var.f10504d;
        ((u0.j) this.Q).f8645a0 = c0Var.o();
        u0.l lVar = ((u0.j) this.Q).W;
        Rect p5 = c0Var.o().p();
        lVar.getClass();
        new Rational(p5.width(), p5.height());
        synchronized (lVar) {
            lVar.f8654b = p5;
        }
        n1Var.b(((u0.j) this.Q).getContext().getMainExecutor(), new f0.x0(this, c0Var, n1Var));
        u0.j jVar = (u0.j) this.Q;
        u0.k kVar = jVar.Q;
        u0.g gVar = jVar.P;
        if (!(kVar instanceof u0.r) || u0.j.b(n1Var, gVar)) {
            u0.j jVar2 = (u0.j) this.Q;
            if (u0.j.b(n1Var, jVar2.P)) {
                u0.j jVar3 = (u0.j) this.Q;
                ?? kVar2 = new u0.k(jVar3, jVar3.S);
                kVar2.f8663i = false;
                kVar2.f8665k = new AtomicReference();
                rVar = kVar2;
            } else {
                u0.j jVar4 = (u0.j) this.Q;
                rVar = new u0.r(jVar4, jVar4.S);
            }
            jVar2.Q = rVar;
        }
        f0.a0 o10 = c0Var.o();
        u0.j jVar5 = (u0.j) this.Q;
        u0.c cVar = new u0.c(o10, jVar5.U, jVar5.Q);
        ((u0.j) this.Q).V.set(cVar);
        c0Var.c().c(((u0.j) this.Q).getContext().getMainExecutor(), cVar);
        ((u0.j) this.Q).Q.e(n1Var, new f0.x0(this, cVar, c0Var));
        u0.j jVar6 = (u0.j) this.Q;
        if (jVar6.indexOfChild(jVar6.R) == -1) {
            u0.j jVar7 = (u0.j) this.Q;
            jVar7.addView(jVar7.R);
        }
    }

    public r0(h0.k kVar) {
        this.P = 3;
        this.Q = new AtomicInteger(0);
    }

    public r0(com.oxprobabillity.hardtack.i1 i1Var) {
        this.P = 20;
        this.Q = (CaptureSessionOnClosedNotCalledQuirk) i1Var.j(CaptureSessionOnClosedNotCalledQuirk.class);
    }

    public r0(CameraCaptureSession cameraCaptureSession) {
        this.P = 8;
        this.Q = new l0.a(cameraCaptureSession, (f2.g) null);
    }

    public r0(int i10) {
        this.P = i10;
        switch (i10) {
            case 6:
                this.Q = s7.a.e;
                return;
            case 7:
                this.Q = new ConcurrentHashMap(16);
                return;
            case 16:
                s8.j.f("timeUnit", TimeUnit.MINUTES);
                this.Q = new a8.o0(x9.c.f9529h);
                return;
            case 18:
                this.Q = (SmallDisplaySizeQuirk) v.a.f8981a.j(SmallDisplaySizeQuirk.class);
                return;
            case 19:
                this.Q = (ExtraSupportedSurfaceCombinationsQuirk) v.a.f8981a.j(ExtraSupportedSurfaceCombinationsQuirk.class);
                return;
            case 23:
                this.Q = new TreeSet(x3.l.f9353a);
                return;
            case 25:
                return;
            case 27:
                t2.c cVar = new t2.c();
                this.Q = cVar;
                if (cVar.Q) {
                    return;
                }
                if (cVar.R) {
                    u2.a.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                }
                cVar.a();
                cVar.R = true;
                return;
            case 28:
                this.Q = new LinkedHashSet();
                return;
            default:
                this.Q = new r0.h();
                return;
        }
    }

    @Override // s.o1
    public void B() {
    }

    @Override // s.o1
    public void g(TotalCaptureResult totalCaptureResult) {
    }

    @Override // s.o1
    public void m(r.a aVar) {
    }

    public r0(CameraDevice cameraDevice) {
        this.P = 10;
        cameraDevice.getClass();
        this.Q = new p7.f(cameraDevice, (f2.h) null);
    }

    public r0(long[] jArr) {
        y0.z zVar;
        this.P = 21;
        if (jArr != null) {
            long[] copyOf = Arrays.copyOf(jArr, jArr.length);
            zVar = new y0.z(copyOf.length);
            int i10 = zVar.f9625b;
            if (i10 >= 0) {
                if (copyOf.length != 0) {
                    int length = copyOf.length + i10;
                    long[] jArr2 = zVar.f9624a;
                    if (jArr2.length < length) {
                        long[] copyOf2 = Arrays.copyOf(jArr2, Math.max(length, (jArr2.length * 3) / 2));
                        s8.j.e("copyOf(...)", copyOf2);
                        zVar.f9624a = copyOf2;
                    }
                    long[] jArr3 = zVar.f9624a;
                    int i11 = zVar.f9625b;
                    if (i10 != i11) {
                        d8.l.U(jArr3, jArr3, copyOf.length + i10, i10, i11);
                    }
                    d8.l.U(copyOf, jArr3, i10, 0, copyOf.length);
                    zVar.f9625b += copyOf.length;
                }
            } else {
                z0.a.d(BuildConfig.FLAVOR);
                throw null;
            }
        } else {
            zVar = new y0.z(16);
        }
        this.Q = zVar;
    }

    public r0(v9.a aVar) {
        this.P = 24;
        this.Q = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), aVar);
    }
}
