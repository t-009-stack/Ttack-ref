package d2;

import android.hardware.camera2.CameraCharacteristics;
import android.media.Image;
import android.media.ImageReader;
import android.text.TextUtils;
import android.view.Surface;
import com.github.luben.zstd.BuildConfig;
import d2.s1;
import java.io.InputStream;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLong;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s1 implements m, f0.g1 {
    public final /* synthetic */ int P;
    public boolean Q;
    public Object R;
    public final Object S;

    public s1(y0.q qVar, l0.a aVar) {
        this.P = 1;
        this.R = qVar;
        this.S = aVar;
    }

    public static final c8.j l(s1 s1Var, u9.t tVar, int i10, String str, AtomicLong atomicLong) {
        String str2;
        int i11 = tVar.S;
        if (i11 != 412 && i11 != 416) {
            if (i11 != 200) {
                if (i11 == 206) {
                    String c10 = u9.t.c("Content-Range", tVar);
                    if (c10 != null) {
                        str2 = a9.n.u0(c10, '/', c10);
                    } else {
                        str2 = "?";
                    }
                    String c11 = u9.t.c("ETag", tVar);
                    if (c11 == null) {
                        c11 = BuildConfig.FLAVOR;
                    }
                    String j7 = e2.a.j(a9.n.m0(c11, "W/"), "|", str2);
                    if (str != null && !str.equals(j7)) {
                        throw new y7.d();
                    }
                    byte[] bArr = new byte[i10];
                    u9.u uVar = tVar.V;
                    if (uVar != null) {
                        InputStream H = uVar.g().H();
                        int i12 = 0;
                        while (i12 < i10) {
                            int read = H.read(bArr, i12, Math.min(i10 - i12, 65536));
                            if (read >= 0) {
                                i12 += read;
                                if (atomicLong != null) {
                                    atomicLong.set(i12);
                                }
                            } else {
                                throw new y7.c("short read", null);
                            }
                        }
                        if (H.read() < 0) {
                            return new c8.j(bArr, j7);
                        }
                        throw new y7.c("long read", null);
                    }
                    throw new y7.c("no response", null);
                }
                throw new y7.b(i11);
            }
            throw new y7.a("no range support", 0);
        }
        throw new y7.d();
    }

    public static boolean n(z.w wVar, z.w wVar2) {
        boolean b10 = wVar2.b();
        int i10 = wVar2.f10570a;
        f2.c.m("Fully specified range is not actually fully specified.", b10);
        int i11 = wVar.f10570a;
        if (i11 != 2 || i10 != 1) {
            if (i11 == 2 || i11 == 0 || i11 == i10) {
                int i12 = wVar.f10571b;
                if (i12 == 0 || i12 == wVar2.f10571b) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static boolean o(z.w wVar, z.w wVar2, HashSet hashSet) {
        if (!hashSet.contains(wVar2)) {
            f2.c.q("DynamicRangeResolver", "Candidate Dynamic range is not within constraints.\nDynamic range to resolve:\n  " + wVar + "\nCandidate dynamic range:\n  " + wVar2);
            return false;
        }
        return n(wVar, wVar2);
    }

    public static String p(Class cls) {
        int modifiers = cls.getModifiers();
        if (Modifier.isInterface(modifiers)) {
            return "Interfaces can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: ".concat(cls.getName());
        }
        if (Modifier.isAbstract(modifiers)) {
            return "Abstract classes can't be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Class name: ".concat(cls.getName());
        }
        return null;
    }

    public static z.w s(z.w wVar, LinkedHashSet linkedHashSet, HashSet hashSet) {
        if (wVar.f10570a != 1) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                z.w wVar2 = (z.w) it.next();
                f2.c.j("Fully specified DynamicRange cannot be null.", wVar2);
                int i10 = wVar2.f10570a;
                f2.c.m("Fully specified DynamicRange must have fully defined encoding.", wVar2.b());
                if (i10 != 1 && o(wVar, wVar2, hashSet)) {
                    return wVar2;
                }
            }
            return null;
        }
        return null;
    }

    public static void v(HashSet hashSet, z.w wVar, s.r0 r0Var) {
        f2.c.m("Cannot update already-empty constraints.", !hashSet.isEmpty());
        Set b10 = ((u.c) r0Var.Q).b(wVar);
        if (!b10.isEmpty()) {
            HashSet hashSet2 = new HashSet(hashSet);
            hashSet.retainAll(b10);
            if (hashSet.isEmpty()) {
                throw new IllegalArgumentException("Constraints of dynamic range cannot be combined with existing constraints.\nDynamic range:\n  " + wVar + "\nConstraints:\n  " + TextUtils.join("\n  ", b10) + "\nExisting constraints:\n  " + TextUtils.join("\n  ", hashSet2));
            }
        }
    }

    @Override // f0.g1
    public z.x0 A() {
        Image image;
        synchronized (this.S) {
            try {
                image = ((ImageReader) this.R).acquireNextImage();
            } catch (RuntimeException e) {
                if ("ImageReaderContext is not initialized".equals(e.getMessage())) {
                    image = null;
                } else {
                    throw e;
                }
            }
            if (image == null) {
                return null;
            }
            return new z.a(image);
        }
    }

    @Override // f0.g1
    public int a() {
        int height;
        synchronized (this.S) {
            height = ((ImageReader) this.R).getHeight();
        }
        return height;
    }

    @Override // f0.g1
    public int b() {
        int width;
        synchronized (this.S) {
            width = ((ImageReader) this.R).getWidth();
        }
        return width;
    }

    @Override // d2.m
    public boolean c(long j7, y yVar, int i10) {
        s1.q0 q0Var;
        v1 v1Var = (v1) this.S;
        if (v1Var.k() && v1Var.n().f6871a.Q.length() != 0 && (q0Var = v1Var.f2766d) != null && q0Var.d() != null) {
            d3.v vVar = v1Var.f2772k;
            if (vVar != null) {
                d3.v.a(vVar);
            }
            v1Var.f2775n = j7;
            v1Var.f2780s = -1;
            v1Var.h(true);
            long w10 = w(v1Var.n(), v1Var.f2775n, true, yVar);
            if (i10 >= 2) {
                this.Q = true;
                this.R = new i4.o0(w10);
            }
            return true;
        }
        return false;
    }

    @Override // f0.g1
    public void close() {
        synchronized (this.S) {
            ((ImageReader) this.R).close();
        }
    }

    @Override // d2.m
    public void d() {
        if (this.Q) {
            v1.b((v1) this.S, (i4.o0) this.R);
        }
    }

    @Override // d2.m
    public boolean e(long j7) {
        s1.q0 q0Var;
        v1 v1Var = (v1) this.S;
        if (v1Var.k() && v1Var.n().f6871a.Q.length() != 0 && (q0Var = v1Var.f2766d) != null && q0Var.d() != null) {
            w(v1Var.n(), j7, false, z.f2804d);
            return true;
        }
        return false;
    }

    @Override // d2.m
    public boolean f(long j7, y yVar) {
        s1.q0 q0Var;
        v1 v1Var = (v1) this.S;
        if (v1Var.k() && v1Var.n().f6871a.Q.length() != 0 && (q0Var = v1Var.f2766d) != null && q0Var.d() != null) {
            w(v1Var.n(), j7, false, yVar);
            return true;
        }
        return false;
    }

    @Override // f0.g1
    public z.x0 g() {
        Image image;
        synchronized (this.S) {
            try {
                image = ((ImageReader) this.R).acquireLatestImage();
            } catch (RuntimeException e) {
                if ("ImageReaderContext is not initialized".equals(e.getMessage())) {
                    image = null;
                } else {
                    throw e;
                }
            }
            if (image == null) {
                return null;
            }
            return new z.a(image);
        }
    }

    @Override // f0.g1
    public Surface getSurface() {
        Surface surface;
        synchronized (this.S) {
            surface = ((ImageReader) this.R).getSurface();
        }
        return surface;
    }

    @Override // f0.g1
    public int h() {
        int imageFormat;
        synchronized (this.S) {
            imageFormat = ((ImageReader) this.R).getImageFormat();
        }
        return imageFormat;
    }

    @Override // f0.g1
    public void i(final f0.f1 f1Var, final Executor executor) {
        synchronized (this.S) {
            this.Q = false;
            ((ImageReader) this.R).setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: z.b
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    s1 s1Var = s1.this;
                    Executor executor2 = executor;
                    f0.f1 f1Var2 = f1Var;
                    synchronized (s1Var.S) {
                        try {
                            if (!s1Var.Q) {
                                executor2.execute(new u0.s(1, s1Var, f1Var2));
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }, g0.d.q());
        }
    }

    @Override // d2.m
    public boolean j(long j7) {
        v1 v1Var = (v1) this.S;
        s1.q0 q0Var = v1Var.f2766d;
        if (q0Var != null && q0Var.d() != null && v1Var.k()) {
            v1Var.f2780s = -1;
            d3.v vVar = v1Var.f2772k;
            if (vVar != null) {
                d3.v.a(vVar);
            }
            w(v1Var.n(), j7, false, z.f2804d);
            return true;
        }
        return false;
    }

    @Override // f0.g1
    public void k() {
        synchronized (this.S) {
            this.Q = true;
            ((ImageReader) this.R).setOnImageAvailableListener(null, null);
        }
    }

    public boolean m(long j7) {
        Object obj;
        List list = (List) ((l0.a) this.S).Q;
        int size = list.size();
        int i10 = 0;
        while (true) {
            if (i10 < size) {
                obj = list.get(i10);
                if (r3.t.e(((r3.w) obj).f7950a, j7)) {
                    break;
                }
                i10++;
            } else {
                obj = null;
                break;
            }
        }
        r3.w wVar = (r3.w) obj;
        if (wVar == null) {
            return false;
        }
        return wVar.f7956h;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Type inference failed for: r0v14, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r0v3, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x011c -> B:11:0x0040). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.io.Serializable q(long r20, long r22, java.lang.String r24, java.util.concurrent.atomic.AtomicLong r25, j8.c r26) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d2.s1.q(long, long, java.lang.String, java.util.concurrent.atomic.AtomicLong, j8.c):java.io.Serializable");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00e0 -> B:11:0x0039). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.io.Serializable r(long r17, j8.c r19) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d2.s1.r(long, j8.c):java.io.Serializable");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0083 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public t6.p t(y6.a r10) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d2.s1.t(y6.a):t6.p");
    }

    public String toString() {
        switch (this.P) {
            case Logger.DEBUG /* 3 */:
                return ((HashMap) this.R).toString();
            default:
                return super.toString();
        }
    }

    public Object u(long j7, long j9, String str, AtomicLong atomicLong, j8.c cVar) {
        u9.m mVar;
        if (this.Q) {
            k9.e eVar = d9.j0.f2961a;
            return d9.z.z(k9.d.R, new y7.a1(this, j7, j9, str, null), cVar);
        }
        if (atomicLong != null) {
            atomicLong.set(0L);
        }
        cc.a aVar = new cc.a(10);
        String str2 = (String) this.R;
        String str3 = null;
        try {
            u9.l lVar = new u9.l();
            lVar.c(null, str2);
            mVar = lVar.a();
        } catch (IllegalArgumentException unused) {
            mVar = null;
        }
        if (mVar != null) {
            aVar.f1400a = mVar;
            aVar.v("Range", "bytes=" + j7 + "-" + (j9 - 1));
            aVar.v("User-Agent", "Hardtack/1.0 (offline maps)");
            aVar.v("Accept-Encoding", "identity");
            aVar.v("Cache-Control", "no-cache");
            if (str != null) {
                str3 = a9.n.v0(str, '|');
            }
            if (str3 != null && str3.length() > 0 && z.c.f(str3.charAt(0), '\"', false)) {
                aVar.v("If-Match", str3);
            }
            y9.i iVar = new y9.i((u9.q) this.S, aVar.k());
            d9.k kVar = new d9.k(1, f2.f.B(cVar));
            kVar.s();
            kVar.v(new y7.b1(iVar));
            iVar.e(new y7.c1(kVar, this, j9, j7, str, atomicLong));
            Object r4 = kVar.r();
            i8.a aVar2 = i8.a.P;
            return r4;
        }
        throw new y7.a("address", 0);
    }

    public long w(n4.v vVar, long j7, boolean z3, y yVar) {
        s1.f0 f0Var;
        v1 v1Var = (v1) this.S;
        long c10 = v1.c(v1Var, vVar, j7, z3, false, yVar, false);
        if (!i4.o0.a(c10, (i4.o0) this.R)) {
            this.Q = false;
        }
        if (i4.o0.c(c10)) {
            f0Var = s1.f0.R;
        } else {
            f0Var = s1.f0.Q;
        }
        v1Var.q(f0Var);
        return c10;
    }

    @Override // f0.g1
    public int x() {
        int maxImages;
        synchronized (this.S) {
            maxImages = ((ImageReader) this.R).getMaxImages();
        }
        return maxImages;
    }

    public s1(ImageReader imageReader) {
        this.P = 5;
        this.S = new Object();
        this.Q = true;
        this.R = imageReader;
    }

    public s1(HashMap hashMap, boolean z3, ArrayList arrayList) {
        this.P = 3;
        this.R = hashMap;
        this.Q = z3;
        this.S = arrayList;
    }

    public s1(t.b bVar) {
        this.P = 2;
        this.R = bVar;
        this.S = s.r0.G(bVar);
        int[] iArr = (int[]) bVar.a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
        boolean z3 = false;
        if (iArr != null) {
            int length = iArr.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                }
                if (iArr[i10] == 18) {
                    z3 = true;
                    break;
                }
                i10++;
            }
        }
        this.Q = z3;
    }

    public s1(String str, u9.q qVar) {
        this.P = 4;
        this.R = str;
        this.S = qVar;
        this.Q = a9.u.R(str, "file:", false);
    }

    public s1(v1 v1Var) {
        this.P = 0;
        this.S = v1Var;
        this.Q = true;
    }
}
