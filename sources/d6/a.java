package d6;

import a1.p1;
import android.content.res.AssetManager;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.util.Log;
import android.view.ViewConfiguration;
import b.y;
import b2.s;
import com.oxprobabillity.hardtack.jp;
import com.oxprobabillity.hardtack.l0;
import d8.o;
import d8.p;
import d8.t;
import d8.v;
import d8.x;
import f0.c1;
import f0.d1;
import f0.r1;
import f0.s1;
import f0.u2;
import f1.g2;
import f1.i1;
import f1.o2;
import f1.q2;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import r3.l;
import r3.u;
import s.h0;
import z.e1;
import z.f0;
import z.q;
import z.r0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a implements s1 {
    public boolean P;
    public final Object Q;
    public final Object R;
    public final Object S;
    public Object T;
    public Object U;
    public Object V;
    public Object W;

    public a(q2 q2Var, p1 p1Var, g2 g2Var, u4.c cVar) {
        this.Q = q2Var;
        this.R = p1Var;
        this.S = g2Var;
        this.T = cVar;
        this.U = f9.j.a(Integer.MAX_VALUE, 6, null);
        this.W = new s(15);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0131 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0132 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0032  */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, s8.r] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(d6.a r16, f1.q2 r17, f1.i1 r18, float r19, float r20, j8.c r21) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d6.a.b(d6.a, f1.q2, f1.i1, float, float, j8.c):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(d6.a r14, a9.l r15, s8.r r16, f1.q2 r17, a9.l r18, long r19, j8.c r21) {
        /*
            r0 = r19
            r2 = r21
            boolean r3 = r2 instanceof f1.l1
            if (r3 == 0) goto L17
            r3 = r2
            f1.l1 r3 = (f1.l1) r3
            int r4 = r3.Y
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L17
            int r4 = r4 - r5
            r3.Y = r4
            goto L1c
        L17:
            f1.l1 r3 = new f1.l1
            r3.<init>(r2)
        L1c:
            java.lang.Object r2 = r3.X
            i8.a r4 = i8.a.P
            int r5 = r3.Y
            r6 = 1
            if (r5 == 0) goto L40
            if (r5 != r6) goto L38
            a9.l r14 = r3.W
            f1.q2 r0 = r3.V
            s8.r r1 = r3.U
            a9.l r4 = r3.T
            d6.a r3 = r3.S
            za.b.H(r2)
            r9 = r14
            r8 = r0
            r14 = r3
            goto L6f
        L38:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L40:
            za.b.H(r2)
            r7 = 0
            int r2 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r2 >= 0) goto L4c
            java.lang.Boolean r14 = java.lang.Boolean.FALSE
            return r14
        L4c:
            com.oxprobabillity.hardtack.xa r2 = new com.oxprobabillity.hardtack.xa
            r5 = 0
            r7 = 14
            r2.<init>(r14, r5, r7)
            r3.S = r14
            r3.T = r15
            r7 = r16
            r3.U = r7
            r8 = r17
            r3.V = r8
            r9 = r18
            r3.W = r9
            r3.Y = r6
            java.lang.Object r2 = d9.z.A(r0, r2, r3)
            if (r2 != r4) goto L6d
            return r4
        L6d:
            r4 = r15
            r1 = r7
        L6f:
            f1.i1 r2 = (f1.i1) r2
            if (r2 == 0) goto Laa
            java.lang.Object r0 = r4.Q
            f1.i1 r0 = (f1.i1) r0
            boolean r0 = r0.f3379c
            long r10 = r2.f3377a
            long r12 = r2.f3378b
            f1.i1 r3 = new f1.i1
            r20 = r0
            r15 = r3
            r16 = r10
            r18 = r12
            r15.<init>(r16, r18, r20)
            r0 = r15
            r4.Q = r0
            long r3 = r8.e(r10)
            float r0 = r8.i(r3)
            r1.P = r0
            r0 = 30
            r3 = 0
            b1.n r0 = b1.e.b(r3, r3, r0)
            r9.Q = r0
            r14.m(r2)
            float r14 = r1.P
            boolean r14 = f1.h1.a(r14)
            r14 = r14 ^ r6
            goto Lab
        Laa:
            r14 = 0
        Lab:
            java.lang.Boolean r14 = java.lang.Boolean.valueOf(r14)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: d6.a.d(d6.a, a9.l, s8.r, f1.q2, a9.l, long, j8.c):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static i1 l(f9.c cVar) {
        i1 i1Var = null;
        z8.i x10 = f2.b.x(new a8.d((Object) new jp(5, cVar), (h8.c) (0 == true ? 1 : 0), 4));
        while (x10.hasNext()) {
            i1 i1Var2 = (i1) x10.next();
            if (i1Var != null) {
                i1Var2 = i1Var.a(i1Var2);
            }
            i1Var = i1Var2;
        }
        return i1Var;
    }

    @Override // f0.s1
    public void a(r1 r1Var) {
        f0.a aVar;
        Iterator it = ((CopyOnWriteArrayList) this.S).iterator();
        while (true) {
            if (it.hasNext()) {
                aVar = (f0.a) it.next();
                if (aVar.f3123b.equals(r1Var)) {
                    break;
                }
            } else {
                aVar = null;
                break;
            }
        }
        if (aVar != null) {
            ((CopyOnWriteArrayList) this.S).remove(aVar);
        }
        synchronized (this.R) {
            try {
                if (this.P && ((CopyOnWriteArrayList) this.S).isEmpty()) {
                    Log.i("CameraPresenceSrc", "Last observer removed. Stopping monitoring.");
                    this.P = false;
                    k();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // f0.s1
    public void c(Executor executor, r1 r1Var) {
        List unmodifiableList;
        Throwable th;
        executor.getClass();
        ((CopyOnWriteArrayList) this.S).add(new f0.a(executor, r1Var));
        synchronized (this.R) {
            try {
                if (!this.P && !((CopyOnWriteArrayList) this.S).isEmpty()) {
                    Log.i("CameraPresenceSrc", "First observer added. Starting monitoring.");
                    this.P = true;
                    j();
                }
                unmodifiableList = Collections.unmodifiableList((List) this.T);
                th = (Throwable) this.U;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        executor.execute(new l0(th, new f0.a(executor, r1Var), unmodifiableList, 2));
    }

    public float e(o2 o2Var, float f10) {
        q2 q2Var = (q2) this.Q;
        long h6 = q2Var.h(q2Var.d(f10));
        q2 q2Var2 = o2Var.f3426a;
        return q2Var.g(q2Var.e(q2Var2.c(q2Var2.f3443k, h6, 1)));
    }

    public q6.a f() {
        return f2.a.o(new y(10, this));
    }

    /* JADX WARN: Type inference failed for: r13v1, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List, java.util.Collection, java.lang.Object] */
    public boolean g(l lVar) {
        long j7;
        ViewConfiguration viewConfiguration = (ViewConfiguration) ((p1) this.R).Q;
        float f10 = -viewConfiguration.getScaledVerticalScrollFactor();
        float f11 = -viewConfiguration.getScaledHorizontalScrollFactor();
        ?? r22 = lVar.f7911a;
        e3.b bVar = new e3.b(0L);
        int size = r22.size();
        boolean z3 = false;
        int i10 = 0;
        while (true) {
            j7 = bVar.f3041a;
            if (i10 >= size) {
                break;
            }
            bVar = new e3.b(e3.b.f(j7, ((u) r22.get(i10)).f7941j));
            i10++;
        }
        float intBitsToFloat = Float.intBitsToFloat((int) (j7 >> 32)) * f11;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j7 & 4294967295L)) * f10;
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L);
        q2 q2Var = (q2) this.Q;
        float i11 = q2Var.i(q2Var.e(floatToRawIntBits));
        if (i11 != 0.0f) {
            if (i11 > 0.0f) {
                z3 = q2Var.f3434a.c();
            } else {
                z3 = q2Var.f3434a.a();
            }
        }
        if (z3) {
            return !(((f9.c) this.U).r(new i1(floatToRawIntBits, ((u) o.h0(lVar.f7911a)).f7934b, false)) instanceof f9.i);
        }
        return this.P;
    }

    public FileInputStream h(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message != null && message.contains("compressed")) {
                ((d) this.R).s();
                return null;
            }
            return null;
        }
    }

    public void i(int i10, Serializable serializable) {
        ((Executor) this.Q).execute(new b.j(this, i10, serializable, 2));
    }

    public void j() {
        if (((h0) this.W) != null) {
            Log.w("Camera2PresenceSrc", "Monitoring already started. Unregistering existing callback.");
            k();
        }
        Log.i("Camera2PresenceSrc", "Starting system availability monitoring.");
        h0 h0Var = new h0(this);
        this.W = h0Var;
        t.d dVar = (t.d) this.V;
        ((CameraManager) dVar.f8546a.f7591a).registerAvailabilityCallback((Executor) this.Q, h0Var);
        f2.a.o(new i0.e(f(), 1));
    }

    public void k() {
        Log.i("Camera2PresenceSrc", "Stopping system availability monitoring.");
        h0 h0Var = (h0) this.W;
        if (h0Var != null) {
            try {
                ((CameraManager) ((t.d) this.V).f8546a.f7591a).unregisterAvailabilityCallback(h0Var);
            } catch (Exception e) {
                Log.w("Camera2PresenceSrc", "Failed to unregister system availability callback.", e);
            } finally {
                this.W = null;
            }
        }
    }

    public void m(i1 i1Var) {
        s sVar = (s) this.W;
        long j7 = i1Var.f3378b;
        long j9 = i1Var.f3377a;
        ((s3.d) sVar.Q).a(Float.intBitsToFloat((int) (j9 >> 32)), j7);
        ((s3.d) sVar.R).a(Float.intBitsToFloat((int) (j9 & 4294967295L)), j7);
    }

    public void n(ArrayList arrayList, q qVar) {
        boolean z3;
        boolean z10;
        boolean z11;
        List unmodifiableList;
        Throwable th;
        synchronized (this.R) {
            z3 = true;
            try {
                if (qVar != null) {
                    if (((Throwable) this.U) != null && ((List) this.T).isEmpty()) {
                        z11 = false;
                        this.U = qVar;
                        this.T = Collections.EMPTY_LIST;
                    }
                    z11 = true;
                    this.U = qVar;
                    this.T = Collections.EMPTY_LIST;
                } else {
                    arrayList.getClass();
                    if (((Throwable) this.U) == null && ((List) this.T).equals(arrayList)) {
                        z10 = false;
                        this.U = null;
                        this.T = arrayList;
                        z11 = z10;
                    }
                    z10 = true;
                    this.U = null;
                    this.T = arrayList;
                    z11 = z10;
                }
                unmodifiableList = Collections.unmodifiableList((List) this.T);
                th = (Throwable) this.U;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z11) {
            StringBuilder sb2 = new StringBuilder("Data changed. Notifying ");
            sb2.append(((CopyOnWriteArrayList) this.S).size());
            sb2.append(" observers. Error: ");
            if (th == null) {
                z3 = false;
            }
            sb2.append(z3);
            Log.d("CameraPresenceSrc", sb2.toString());
            Iterator it = ((CopyOnWriteArrayList) this.S).iterator();
            while (it.hasNext()) {
                f0.a aVar = (f0.a) it.next();
                aVar.f3122a.execute(new l0(th, aVar, unmodifiableList, 2));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object o(f1.q2 r6, f1.k1 r7, j8.c r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof f1.m1
            if (r0 == 0) goto L13
            r0 = r8
            f1.m1 r0 = (f1.m1) r0
            int r1 = r0.U
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.U = r1
            goto L18
        L13:
            f1.m1 r0 = new f1.m1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.S
            i8.a r1 = i8.a.P
            int r2 = r0.U
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            za.b.H(r8)
            goto L4f
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            za.b.H(r8)
            r5.P = r3
            b2.c r8 = new b2.c
            r2 = 0
            r4 = 22
            r8.<init>(r6, r7, r2, r4)
            r0.U = r3
            d9.q1 r6 = new d9.q1
            h8.h r7 = r0.Q
            s8.j.c(r7)
            r6.<init>(r0, r7)
            java.lang.Object r6 = f2.a.M(r6, r3, r6, r8)
            if (r6 != r1) goto L4f
            return r1
        L4f:
            r6 = 0
            r5.P = r6
            c8.a0 r5 = c8.a0.f1343a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: d6.a.o(f1.q2, f1.k1, j8.c):java.lang.Object");
    }

    public a(List list, t.d dVar, Executor executor) {
        s8.j.f("initialCameraIds", list);
        s8.j.f("systemCallbackExecutor", executor);
        this.R = new Object();
        this.S = new CopyOnWriteArrayList();
        this.U = null;
        this.P = false;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            s8.j.f("primaryCameraId", str);
            arrayList.add(new z.o(z.c.L(str), null));
        }
        this.T = arrayList;
        this.V = dVar;
        this.Q = executor;
    }

    /* JADX WARN: Type inference failed for: r12v18, types: [f0.z1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7, types: [f0.z1, java.lang.Object] */
    public a(ArrayList arrayList, List list) {
        String str;
        boolean z3;
        Object obj;
        String str2;
        String str3;
        String str4;
        boolean a10;
        s8.j.f("effects", list);
        Object obj2 = f0.l.f3224h;
        s8.j.f("frameRateRange", obj2);
        this.Q = list;
        this.R = obj2;
        this.S = x.P;
        this.T = v.P;
        List e02 = o.e0(arrayList);
        this.U = e02;
        this.V = new e0.c(5);
        h0.e N = f2.g.N();
        s8.j.e("mainThreadExecutor(...)", N);
        this.W = N;
        if (!obj2.equals(obj2)) {
            Iterator it = e02.iterator();
            while (it.hasNext()) {
                if (((z.p1) it.next()).e.a(u2.f3294z)) {
                    throw new IllegalArgumentException("Can't set target frame rate on a UseCase (by Preview.Builder.setTargetFrameRate() or VideoCapture.Builder.setTargetFrameRate()) if the frame rate range has already been set in the SessionConfig.");
                }
            }
        }
        List list2 = (List) this.T;
        Set set = (Set) this.S;
        if (!set.isEmpty() || !list2.isEmpty()) {
            Set set2 = set;
            ArrayList arrayList2 = new ArrayList(p.T(set2, 10));
            Iterator it2 = set2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((a0.b) it2.next()).a());
            }
            for (c0.b bVar : o.e0(arrayList2)) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : set2) {
                    if (((a0.b) obj3).a() == bVar) {
                        arrayList3.add(obj3);
                    }
                }
                if (arrayList3.size() > 1) {
                    throw new IllegalArgumentException(("requiredFeatures has conflicting feature values: " + arrayList3).toString());
                }
            }
            if (o.e0(list2).size() == list2.size()) {
                Collection X = t.X(list2);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                for (Object obj4 : set2) {
                    if (X.contains(obj4)) {
                        linkedHashSet.add(obj4);
                    }
                }
                if (linkedHashSet.isEmpty()) {
                    for (z.p1 p1Var : (List) this.U) {
                        b0.d.Q.getClass();
                        if (a4.a.j(p1Var) != b0.d.V) {
                            if (p1Var instanceof e1) {
                                str = "Preview";
                            } else if (p1Var instanceof r0) {
                                str = "ImageCapture";
                            } else if (p1Var instanceof f0) {
                                str = "ImageAnalysis";
                            } else {
                                str = j0.g.B(p1Var) ? "VideoCapture" : "UseCase";
                            }
                            ?? r22 = p1Var.e;
                            Iterator it3 = c0.b.U.iterator();
                            while (true) {
                                z3 = false;
                                if (!it3.hasNext()) {
                                    obj = null;
                                    break;
                                }
                                obj = it3.next();
                                b0.d.Q.getClass();
                                int ordinal = ((c0.b) obj).ordinal();
                                if (ordinal == 0) {
                                    a10 = r22.a(d1.f3142i);
                                } else if (ordinal == 1) {
                                    a10 = r22.a(u2.f3294z);
                                } else if (ordinal == 2) {
                                    a10 = r22.a(u2.E) || r22.a(u2.F);
                                } else if (ordinal == 3) {
                                    a10 = r22.a(c1.T);
                                } else {
                                    throw new RuntimeException();
                                }
                                if (a10) {
                                    break;
                                }
                            }
                            c0.b bVar2 = (c0.b) obj;
                            if (bVar2 == null) {
                                z3 = true;
                            }
                            if (!z3) {
                                StringBuilder sb2 = new StringBuilder("A ");
                                s8.j.c(bVar2);
                                sb2.append(bVar2.name());
                                sb2.append(" value is set to ");
                                sb2.append(str);
                                sb2.append(" despite using feature groups. Do not use APIs like ");
                                sb2.append(str);
                                sb2.append(".Builder.");
                                int ordinal2 = bVar2.ordinal();
                                if (ordinal2 == 0) {
                                    str2 = "setDynamicRange";
                                } else if (ordinal2 == 1) {
                                    str2 = "setTargetFrameRateRange";
                                } else if (ordinal2 != 2) {
                                    if (ordinal2 == 3) {
                                        str2 = "setOutputFormat";
                                    } else {
                                        throw new RuntimeException();
                                    }
                                } else if (j0.g.B(p1Var)) {
                                    str2 = "setVideoStabilizationEnabled";
                                } else {
                                    str2 = "setPreviewStabilizationEnabled";
                                }
                                sb2.append(str2);
                                sb2.append(" while using feature groups. If ");
                                int ordinal3 = bVar2.ordinal();
                                if (ordinal3 == 0) {
                                    str3 = "HDR";
                                } else if (ordinal3 == 1) {
                                    str3 = "60 FPS";
                                } else if (ordinal3 == 2) {
                                    str3 = "stabilization";
                                } else if (ordinal3 == 3) {
                                    str3 = "JPEG_R output format";
                                } else {
                                    throw new RuntimeException();
                                }
                                sb2.append(str3);
                                sb2.append(" is required, instead set ");
                                int ordinal4 = bVar2.ordinal();
                                if (ordinal4 == 0) {
                                    str4 = "GroupableFeature.HDR_HLG10";
                                } else if (ordinal4 == 1) {
                                    str4 = "GroupableFeature.FPS_60";
                                } else if (ordinal4 != 2) {
                                    if (ordinal4 != 3) {
                                        throw new RuntimeException();
                                    }
                                    str4 = "GroupableFeature.IMAGE_ULTRA_HDR";
                                } else {
                                    str4 = "GroupableFeature.PREVIEW_STABILIZATION";
                                }
                                throw new IllegalArgumentException(a1.a.p(sb2, str4, " as either a required or preferred feature.").toString());
                            }
                        } else {
                            throw new IllegalArgumentException((p1Var + " is not supported with feature group").toString());
                        }
                    }
                    if (!((List) this.Q).isEmpty()) {
                        throw new IllegalArgumentException("Effects aren't supported with feature group yet");
                    }
                } else {
                    throw new IllegalArgumentException(("requiredFeatures and preferredFeatures have duplicate values: " + linkedHashSet).toString());
                }
            } else {
                throw new IllegalArgumentException(("Duplicate values in preferredFeatures(" + list2 + ')').toString());
            }
        }
        this.P = true;
    }

    public a(AssetManager assetManager, Executor executor, d dVar, String str, File file) {
        byte[] bArr;
        this.P = false;
        this.Q = executor;
        this.R = dVar;
        this.V = str;
        this.U = file;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            bArr = e.f2903d;
        } else {
            bArr = (i10 == 29 || i10 == 30) ? e.e : null;
        }
        this.S = bArr;
    }
}
