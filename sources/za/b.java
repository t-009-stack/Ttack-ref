package za;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.window.BackEvent;
import c8.l;
import com.oxprobabillity.hardtack.i1;
import f0.w1;
import f3.q0;
import f3.s;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Matcher;
import k3.g0;
import k3.i;
import k3.j;
import k3.k;
import k3.m;
import k3.o;
import k3.q;
import k3.r;
import k3.u;
import k3.y;
import k3.z;
import s8.w;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class b implements p.a {
    public static volatile boolean P;
    public static k3.e Q;
    public static k3.e R;
    public static k3.e S;
    public static k3.e T;
    public static k3.e U;
    public static k3.e V;
    public static k3.e W;
    public static k3.e X;
    public static k3.e Y;
    public static k3.e Z;

    /* renamed from: a0, reason: collision with root package name */
    public static k3.e f10729a0;

    /* renamed from: b0, reason: collision with root package name */
    public static k3.e f10730b0;

    /* renamed from: c0, reason: collision with root package name */
    public static k3.e f10731c0;

    /* renamed from: d0, reason: collision with root package name */
    public static k3.e f10732d0;

    /* renamed from: e0, reason: collision with root package name */
    public static k3.e f10733e0;

    /* renamed from: f0, reason: collision with root package name */
    public static k3.e f10734f0;

    /* renamed from: g0, reason: collision with root package name */
    public static k3.e f10735g0;

    /* renamed from: h0, reason: collision with root package name */
    public static k3.e f10736h0;

    /* renamed from: i0, reason: collision with root package name */
    public static k3.e f10737i0;

    /* renamed from: j0, reason: collision with root package name */
    public static k3.e f10738j0;

    /* renamed from: k0, reason: collision with root package name */
    public static k3.e f10739k0;

    /* renamed from: l0, reason: collision with root package name */
    public static k3.e f10740l0;

    /* renamed from: m0, reason: collision with root package name */
    public static k3.e f10741m0;

    public static final k3.e A() {
        k3.e eVar = f10741m0;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.SevereCold", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        long j7 = s.f3582b;
        q0 q0Var = new q0(j7);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new m(20.0f, 2.0f));
        arrayList.add(new r(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f));
        arrayList.add(new y(3.0f));
        arrayList.add(new r(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f));
        arrayList.add(new r(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f));
        arrayList.add(new z(3.0f));
        arrayList.add(new j(21.0f, 2.45f, 20.55f, 2.0f, 20.0f, 2.0f));
        arrayList.add(i.f5820c);
        k3.d.a(dVar, arrayList, q0Var);
        q0 q0Var2 = new q0(j7);
        ArrayList arrayList2 = new ArrayList(32);
        arrayList2.add(new m(20.0f, 9.0f));
        arrayList2.add(new u(-1.0f, 0.0f));
        arrayList2.add(new q(1.0f, 1.0f, 0.0f, true, true, 2.0f, 0.0f));
        arrayList2.add(new q(1.0f, 1.0f, 0.0f, true, true, -2.0f, 0.0f));
        k3.d.a(dVar, arrayList2, q0Var2);
        q0 q0Var3 = new q0(j7);
        i1 e = e2.a.e(12.0f, 10.41f, 3.29f, -3.29f);
        e.i(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        e.p(0.0f, 0.0f);
        e.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        e.o(12.0f, 7.59f);
        e.v(5.0f);
        e.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        e.m(0.0f);
        e.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        e.w(2.59f);
        e.o(8.12f, 5.71f);
        e.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        e.p(0.0f, 0.0f);
        e.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        e.o(10.0f, 10.41f);
        e.v(12.0f);
        e.l(8.41f);
        e.o(5.12f, 8.71f);
        e.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        e.p(0.0f, 0.0f);
        e.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        e.o(5.59f, 12.0f);
        e.l(3.0f);
        e.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        e.w(0.0f);
        e.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        e.m(2.59f);
        e.p(-1.88f, 1.88f);
        e.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        e.p(0.0f, 0.0f);
        e.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        e.o(8.41f, 14.0f);
        e.l(10.0f);
        e.w(1.59f);
        e.p(-3.29f, 3.29f);
        e.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        e.p(0.0f, 0.0f);
        e.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        e.o(10.0f, 18.41f);
        e.v(21.0f);
        e.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        e.m(0.0f);
        e.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        e.w(-2.59f);
        e.p(1.88f, 1.88f);
        e.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        e.p(0.0f, 0.0f);
        e.i(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        e.o(12.0f, 15.59f);
        e.v(14.0f);
        e.m(1.59f);
        e.p(3.29f, 3.29f);
        e.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        e.p(0.0f, 0.0f);
        e.i(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        e.o(16.41f, 14.0f);
        e.l(19.0f);
        e.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        e.w(0.0f);
        e.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        e.m(-7.0f);
        e.v(10.41f);
        e.e();
        k3.d.a(dVar, e.P, q0Var3);
        k3.e b10 = dVar.b();
        f10741m0 = b10;
        return b10;
    }

    public static final k3.e B() {
        k3.e eVar = R;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("AutoMirrored.Rounded.VolumeUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(3.0f, 10.0f);
        i1Var.w(4.0f);
        i1Var.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i1Var.m(3.0f);
        i1Var.p(3.29f, 3.29f);
        i1Var.i(0.63f, 0.63f, 1.71f, 0.18f, 1.71f, -0.71f);
        i1Var.o(12.0f, 6.41f);
        i1Var.i(0.0f, -0.89f, -1.08f, -1.34f, -1.71f, -0.71f);
        i1Var.o(7.0f, 9.0f);
        i1Var.o(4.0f, 9.0f);
        i1Var.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        i1Var.e();
        i1Var.q(16.5f, 12.0f);
        i1Var.i(0.0f, -1.77f, -1.02f, -3.29f, -2.5f, -4.03f);
        i1Var.w(8.05f);
        i1Var.i(1.48f, -0.73f, 2.5f, -2.25f, 2.5f, -4.02f);
        i1Var.e();
        i1Var.q(14.0f, 4.45f);
        i1Var.w(0.2f);
        i1Var.i(0.0f, 0.38f, 0.25f, 0.71f, 0.6f, 0.85f);
        i1Var.h(17.18f, 6.53f, 19.0f, 9.06f, 19.0f, 12.0f);
        i1Var.s(-1.82f, 5.47f, -4.4f, 6.5f);
        i1Var.i(-0.36f, 0.14f, -0.6f, 0.47f, -0.6f, 0.85f);
        i1Var.w(0.2f);
        i1Var.i(0.0f, 0.63f, 0.63f, 1.07f, 1.21f, 0.85f);
        i1Var.h(18.6f, 19.11f, 21.0f, 15.84f, 21.0f, 12.0f);
        i1Var.s(-2.4f, -7.11f, -5.79f, -8.4f);
        i1Var.i(-0.58f, -0.23f, -1.21f, 0.22f, -1.21f, 0.85f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        R = b10;
        return b10;
    }

    public static String[] C(Context context, Bundle bundle, String str) {
        if (!bundle.containsKey(str)) {
            return new String[0];
        }
        int i10 = bundle.getInt(str, -1);
        if (i10 == -1) {
            f2.c.T("QuirkSettingsLoader", "Resource ID not found for key: ".concat(str));
            return new String[0];
        }
        try {
            return context.getResources().getStringArray(i10);
        } catch (Resources.NotFoundException e) {
            f2.c.U("QuirkSettingsLoader", "Quirk class names resource not found: " + i10, e);
            return new String[0];
        }
    }

    public static MappedByteBuffer D(Context context, Uri uri) {
        ParcelFileDescriptor openFileDescriptor;
        try {
            openFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r", null);
        } catch (IOException unused) {
        }
        if (openFileDescriptor == null) {
            if (openFileDescriptor != null) {
                openFileDescriptor.close();
                return null;
            }
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(openFileDescriptor.getFileDescriptor());
            try {
                FileChannel channel = fileInputStream.getChannel();
                MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                fileInputStream.close();
                openFileDescriptor.close();
                return map;
            } finally {
            }
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0047 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.HashSet E(java.lang.String[] r8) {
        /*
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            int r1 = r8.length
            r2 = 0
        L7:
            if (r2 >= r1) goto L4a
            r3 = r8[r2]
            java.lang.String r4 = "QuirkSettingsLoader"
            java.lang.Class r5 = java.lang.Class.forName(r3)     // Catch: java.lang.ClassNotFoundException -> L2f
            java.lang.Class<f0.v1> r6 = f0.v1.class
            boolean r6 = r6.isAssignableFrom(r5)     // Catch: java.lang.ClassNotFoundException -> L2f
            if (r6 == 0) goto L1a
            goto L42
        L1a:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.ClassNotFoundException -> L2f
            r5.<init>()     // Catch: java.lang.ClassNotFoundException -> L2f
            r5.append(r3)     // Catch: java.lang.ClassNotFoundException -> L2f
            java.lang.String r6 = " does not implement the Quirk interface."
            r5.append(r6)     // Catch: java.lang.ClassNotFoundException -> L2f
            java.lang.String r5 = r5.toString()     // Catch: java.lang.ClassNotFoundException -> L2f
            f2.c.T(r4, r5)     // Catch: java.lang.ClassNotFoundException -> L2f
            goto L41
        L2f:
            r5 = move-exception
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Class not found: "
            r6.<init>(r7)
            r6.append(r3)
            java.lang.String r3 = r6.toString()
            f2.c.U(r4, r3, r5)
        L41:
            r5 = 0
        L42:
            if (r5 == 0) goto L47
            r0.add(r5)
        L47:
            int r2 = r2 + 1
            goto L7
        L4a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: za.b.E(java.lang.String[]):java.util.HashSet");
    }

    public static void F(Exception exc) {
        if (!P) {
        } else {
            throw new c8.f(String.format("%s", exc), 13);
        }
    }

    public static void G(String str, Throwable th) {
        if (!P) {
        } else {
            throw new c8.f(String.format("%s - %s", str, th), 13);
        }
    }

    public static final void H(Object obj) {
        if (!(obj instanceof l)) {
        } else {
            throw ((l) obj).P;
        }
    }

    public static final b6.b a(BackEvent backEvent) {
        float touchX;
        float touchY;
        float progress;
        int swipeEdge;
        long j7;
        touchX = backEvent.getTouchX();
        touchY = backEvent.getTouchY();
        progress = backEvent.getProgress();
        swipeEdge = backEvent.getSwipeEdge();
        if (Build.VERSION.SDK_INT >= 36) {
            j7 = backEvent.getFrameTimeMillis();
        } else {
            j7 = 0;
        }
        return new b6.b(swipeEdge, progress, touchX, touchY, j7);
    }

    public static final a9.j b(Matcher matcher, int i10, CharSequence charSequence) {
        if (!matcher.find(i10)) {
            return null;
        }
        return new a9.j(matcher, charSequence);
    }

    public static w1 c(Context context, Bundle bundle) {
        boolean z3 = bundle.getBoolean("androidx.camera.core.quirks.DEFAULT_QUIRK_ENABLED", true);
        String[] C = C(context, bundle, "androidx.camera.core.quirks.FORCE_ENABLED");
        String[] C2 = C(context, bundle, "androidx.camera.core.quirks.FORCE_DISABLED");
        f2.c.q("QuirkSettingsLoader", "Loaded quirk settings from metadata:");
        f2.c.q("QuirkSettingsLoader", "  KEY_DEFAULT_QUIRK_ENABLED = " + z3);
        f2.c.q("QuirkSettingsLoader", "  KEY_QUIRK_FORCE_ENABLED = " + Arrays.toString(C));
        f2.c.q("QuirkSettingsLoader", "  KEY_QUIRK_FORCE_DISABLED = " + Arrays.toString(C2));
        return new w1(z3, new HashSet(E(C)), new HashSet(E(C2)));
    }

    public static final l d(Throwable th) {
        s8.j.f("exception", th);
        return new l(th);
    }

    public static Map e(d8.y yVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator D = yVar.D();
        while (D.hasNext()) {
            String f10 = yVar.f(D.next());
            Object obj = linkedHashMap.get(f10);
            if (obj == null && !linkedHashMap.containsKey(f10)) {
                obj = new Object();
            }
            s8.s sVar = (s8.s) obj;
            sVar.P++;
            linkedHashMap.put(f10, sVar);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            s8.j.d("null cannot be cast to non-null type kotlin.collections.MutableMap.MutableEntry<K of kotlin.collections.GroupingKt__GroupingJVMKt.mapValuesInPlace, R of kotlin.collections.GroupingKt__GroupingJVMKt.mapValuesInPlace>", entry);
            if ((entry instanceof t8.a) && !(entry instanceof t8.c)) {
                w.f("kotlin.collections.MutableMap.MutableEntry", entry);
                throw null;
            }
            entry.setValue(Integer.valueOf(((s8.s) entry.getValue()).P));
        }
        return w.a(linkedHashMap);
    }

    public static final k3.e f() {
        k3.e eVar = S;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Agriculture", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        long j7 = s.f3582b;
        q0 q0Var = new q0(j7);
        i1 h6 = a1.a.h(19.5f, 11.97f);
        h6.i(0.93f, 0.0f, 1.78f, 0.28f, 2.5f, 0.76f);
        h6.v(7.97f);
        h6.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        h6.m(-6.29f);
        h6.p(-1.06f, -1.06f);
        h6.p(1.06f, -1.06f);
        h6.i(0.2f, -0.2f, 0.2f, -0.51f, 0.0f, -0.71f);
        h6.s(-0.51f, -0.2f, -0.71f, 0.0f);
        h6.p(-2.83f, 2.83f);
        h6.i(-0.2f, 0.2f, -0.2f, 0.51f, 0.0f, 0.71f);
        h6.p(0.0f, 0.0f);
        h6.i(0.2f, 0.2f, 0.51f, 0.2f, 0.71f, 0.0f);
        h6.p(1.06f, -1.06f);
        h6.o(13.0f, 6.68f);
        h6.w(2.29f);
        h6.i(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        h6.m(-0.54f);
        h6.i(0.95f, 1.06f, 1.54f, 2.46f, 1.54f, 4.0f);
        h6.i(0.0f, 0.34f, -0.04f, 0.67f, -0.09f, 1.0f);
        h6.m(3.14f);
        h6.h(15.3f, 13.73f, 17.19f, 11.97f, 19.5f, 11.97f);
        h6.e();
        q0 f10 = e2.a.f(dVar, h6.P, q0Var, j7);
        i1 h10 = a1.a.h(19.5f, 12.97f);
        h10.i(-1.93f, 0.0f, -3.5f, 1.57f, -3.5f, 3.5f);
        h10.s(1.57f, 3.5f, 3.5f, 3.5f);
        h10.s(3.5f, -1.57f, 3.5f, -3.5f);
        h10.r(21.43f, 12.97f, 19.5f, 12.97f);
        h10.e();
        h10.q(19.5f, 17.97f);
        h10.i(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        h10.s(0.67f, -1.5f, 1.5f, -1.5f);
        h10.s(1.5f, 0.67f, 1.5f, 1.5f);
        h10.r(20.33f, 17.97f, 19.5f, 17.97f);
        h10.e();
        q0 f11 = e2.a.f(dVar, h10.P, f10, j7);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new m(4.0f, 8.97f));
        arrayList.add(new k3.s(5.0f));
        arrayList.add(new r(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f));
        arrayList.add(new k(4.0f));
        arrayList.add(new r(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f));
        arrayList.add(new j(3.0f, 8.53f, 3.45f, 8.97f, 4.0f, 8.97f));
        arrayList.add(i.f5820c);
        k3.d.a(dVar, arrayList, f11);
        q0 q0Var2 = new q0(j7);
        i1 e = e2.a.e(9.83f, 13.79f, -0.18f, -0.47f);
        e.p(0.93f, -0.35f);
        e.i(-0.46f, -1.06f, -1.28f, -1.91f, -2.31f, -2.43f);
        e.p(-0.4f, 0.89f);
        e.p(-0.46f, -0.21f);
        e.p(0.4f, -0.9f);
        e.h(7.26f, 10.11f, 6.64f, 9.97f, 6.0f, 9.97f);
        e.i(-0.53f, 0.0f, -1.04f, 0.11f, -1.52f, 0.26f);
        e.p(0.34f, 0.91f);
        e.p(-0.47f, 0.18f);
        e.o(4.0f, 10.4f);
        e.i(-1.06f, 0.46f, -1.91f, 1.28f, -2.43f, 2.31f);
        e.p(0.89f, 0.4f);
        e.p(-0.21f, 0.46f);
        e.p(-0.9f, -0.4f);
        e.h(1.13f, 13.72f, 1.0f, 14.33f, 1.0f, 14.97f);
        e.i(0.0f, 0.53f, 0.11f, 1.04f, 0.26f, 1.52f);
        e.p(0.91f, -0.34f);
        e.p(0.18f, 0.47f);
        e.p(-0.93f, 0.35f);
        e.i(0.46f, 1.06f, 1.28f, 1.91f, 2.31f, 2.43f);
        e.p(0.4f, -0.89f);
        e.p(0.46f, 0.21f);
        e.p(-0.4f, 0.9f);
        e.i(0.57f, 0.22f, 1.18f, 0.35f, 1.82f, 0.35f);
        e.i(0.53f, 0.0f, 1.04f, -0.11f, 1.52f, -0.26f);
        e.o(7.18f, 18.8f);
        e.p(0.47f, -0.18f);
        e.o(8.0f, 19.55f);
        e.i(1.06f, -0.46f, 1.91f, -1.28f, 2.43f, -2.31f);
        e.p(-0.89f, -0.4f);
        e.p(0.21f, -0.46f);
        e.p(0.9f, 0.4f);
        e.i(0.22f, -0.57f, 0.35f, -1.18f, 0.35f, -1.82f);
        e.i(0.0f, -0.53f, -0.11f, -1.04f, -0.26f, -1.52f);
        a1.a.B(e, 9.83f, 13.79f, 7.15f, 17.75f);
        e.i(-1.53f, 0.63f, -3.29f, -0.09f, -3.92f, -1.62f);
        e.i(-0.63f, -1.53f, 0.09f, -3.29f, 1.62f, -3.92f);
        e.i(1.53f, -0.63f, 3.29f, 0.09f, 3.92f, 1.62f);
        e.h(9.41f, 15.36f, 8.68f, 17.11f, 7.15f, 17.75f);
        e.e();
        k3.d.a(dVar, e.P, q0Var2);
        k3.e b10 = dVar.b();
        S = b10;
        return b10;
    }

    public static final k3.e g() {
        k3.e eVar = T;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Autorenew", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(12.0f, 6.0f);
        i1Var.w(1.79f);
        i1Var.i(0.0f, 0.45f, 0.54f, 0.67f, 0.85f, 0.35f);
        i1Var.p(2.79f, -2.79f);
        i1Var.i(0.2f, -0.2f, 0.2f, -0.51f, 0.0f, -0.71f);
        i1Var.p(-2.79f, -2.79f);
        i1Var.i(-0.31f, -0.31f, -0.85f, -0.09f, -0.85f, 0.36f);
        i1Var.o(12.0f, 4.0f);
        i1Var.i(-4.42f, 0.0f, -8.0f, 3.58f, -8.0f, 8.0f);
        i1Var.i(0.0f, 1.04f, 0.2f, 2.04f, 0.57f, 2.95f);
        i1Var.i(0.27f, 0.67f, 1.13f, 0.85f, 1.64f, 0.34f);
        i1Var.i(0.27f, -0.27f, 0.38f, -0.68f, 0.23f, -1.04f);
        i1Var.h(6.15f, 13.56f, 6.0f, 12.79f, 6.0f, 12.0f);
        i1Var.i(0.0f, -3.31f, 2.69f, -6.0f, 6.0f, -6.0f);
        i1Var.e();
        i1Var.q(17.79f, 8.71f);
        i1Var.i(-0.27f, 0.27f, -0.38f, 0.69f, -0.23f, 1.04f);
        i1Var.i(0.28f, 0.7f, 0.44f, 1.46f, 0.44f, 2.25f);
        i1Var.i(0.0f, 3.31f, -2.69f, 6.0f, -6.0f, 6.0f);
        i1Var.w(-1.79f);
        i1Var.i(0.0f, -0.45f, -0.54f, -0.67f, -0.85f, -0.35f);
        i1Var.p(-2.79f, 2.79f);
        i1Var.i(-0.2f, 0.2f, -0.2f, 0.51f, 0.0f, 0.71f);
        i1Var.p(2.79f, 2.79f);
        i1Var.i(0.31f, 0.31f, 0.85f, 0.09f, 0.85f, -0.35f);
        i1Var.o(12.0f, 20.0f);
        i1Var.i(4.42f, 0.0f, 8.0f, -3.58f, 8.0f, -8.0f);
        i1Var.i(0.0f, -1.04f, -0.2f, -2.04f, -0.57f, -2.95f);
        i1Var.i(-0.27f, -0.67f, -1.13f, -0.85f, -1.64f, -0.34f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        T = b10;
        return b10;
    }

    public static final k3.e h() {
        k3.e eVar = U;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.BluetoothDisabled", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i11 = a1.a.i(19.29f, 17.89f, 6.11f, 4.7f);
        i11.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        i11.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        i11.o(10.59f, 12.0f);
        i11.o(5.7f, 16.89f);
        i11.i(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
        i11.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        i11.o(11.0f, 14.41f);
        i11.w(6.18f);
        i11.i(0.0f, 0.89f, 1.08f, 1.34f, 1.71f, 0.71f);
        i11.p(3.59f, -3.59f);
        i11.p(1.59f, 1.59f);
        i11.i(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
        i11.i(0.38f, -0.39f, 0.38f, -1.03f, -0.01f, -1.41f);
        i11.e();
        i11.q(13.0f, 18.17f);
        i11.w(-3.76f);
        i11.p(1.88f, 1.88f);
        i11.o(13.0f, 18.17f);
        i11.e();
        i11.q(13.0f, 5.83f);
        i11.p(1.88f, 1.88f);
        i11.p(-1.47f, 1.47f);
        i11.p(1.41f, 1.41f);
        i11.o(17.0f, 8.42f);
        i11.i(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.42f);
        i11.p(-4.29f, -4.29f);
        i11.i(-0.63f, -0.63f, -1.71f, -0.19f, -1.71f, 0.7f);
        i11.w(3.36f);
        i11.p(2.0f, 2.0f);
        i11.o(13.0f, 5.83f);
        i11.e();
        k3.d.a(dVar, i11.P, q0Var);
        k3.e b10 = dVar.b();
        U = b10;
        return b10;
    }

    public static final k3.e i() {
        k3.e eVar = V;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Cabin", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(4.37f, 3.55f);
        h6.h(4.89f, 2.62f, 5.87f, 2.0f, 7.0f, 2.0f);
        h6.i(0.38f, 0.0f, 0.72f, -0.22f, 0.89f, -0.53f);
        h6.h(8.04f, 1.16f, 8.39f, 1.0f, 8.73f, 1.0f);
        h6.i(0.74f, 0.0f, 1.26f, 0.8f, 0.9f, 1.45f);
        h6.h(9.11f, 3.38f, 8.13f, 4.0f, 7.0f, 4.0f);
        h6.h(6.62f, 4.0f, 6.28f, 4.22f, 6.11f, 4.53f);
        h6.h(5.96f, 4.84f, 5.61f, 5.0f, 5.27f, 5.0f);
        h6.h(4.53f, 5.0f, 4.01f, 4.2f, 4.37f, 3.55f);
        h6.e();
        h6.q(22.39f, 12.19f);
        h6.i(-0.34f, 0.44f, -0.96f, 0.52f, -1.4f, 0.19f);
        h6.o(20.0f, 11.62f);
        h6.v(20.0f);
        h6.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        h6.l(5.0f);
        h6.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        h6.w(-8.38f);
        h6.p(-0.99f, 0.76f);
        h6.i(-0.44f, 0.34f, -1.07f, 0.25f, -1.4f, -0.19f);
        h6.i(-0.33f, -0.44f, -0.25f, -1.07f, 0.19f, -1.4f);
        h6.o(4.0f, 9.11f);
        h6.v(7.0f);
        h6.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        h6.s(1.0f, 0.45f, 1.0f, 1.0f);
        h6.w(0.58f);
        h6.p(5.39f, -4.12f);
        h6.i(0.36f, -0.27f, 0.86f, -0.27f, 1.21f, 0.0f);
        h6.p(9.6f, 7.33f);
        h6.h(22.64f, 11.13f, 22.73f, 11.76f, 22.39f, 12.19f);
        a1.a.t(h6, 10.06f, 7.0f, 3.89f);
        h6.o(12.0f, 5.52f);
        h6.o(10.06f, 7.0f);
        h6.e();
        h6.q(6.0f, 10.1f);
        h6.v(11.0f);
        h6.m(12.0f);
        h6.w(-0.9f);
        h6.o(16.56f, 9.0f);
        h6.l(7.44f);
        a1.a.B(h6, 6.0f, 10.1f, 6.0f, 13.0f);
        h6.w(2.0f);
        h6.m(12.0f);
        h6.w(-2.0f);
        h6.l(6.0f);
        h6.e();
        h6.q(18.0f, 19.0f);
        h6.w(-2.0f);
        h6.l(6.0f);
        h6.w(2.0f);
        h6.l(18.0f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        V = b10;
        return b10;
    }

    public static final k3.e j() {
        k3.e eVar = W;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Circle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new m(12.0f, 2.0f));
        arrayList.add(new j(6.47f, 2.0f, 2.0f, 6.47f, 2.0f, 12.0f));
        arrayList.add(new k3.w(4.47f, 10.0f, 10.0f, 10.0f));
        arrayList.add(new k3.w(10.0f, -4.47f, 10.0f, -10.0f));
        arrayList.add(new o(17.53f, 2.0f, 12.0f, 2.0f));
        arrayList.add(i.f5820c);
        k3.d.a(dVar, arrayList, q0Var);
        k3.e b10 = dVar.b();
        W = b10;
        return b10;
    }

    public static final k3.e k() {
        k3.e eVar = X;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Coronavirus", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(21.25f, 10.5f);
        h6.i(-0.41f, 0.0f, -0.75f, 0.34f, -0.75f, 0.75f);
        h6.m(-1.54f);
        h6.i(-0.15f, -1.37f, -0.69f, -2.63f, -1.52f, -3.65f);
        h6.p(1.09f, -1.09f);
        h6.p(0.01f, 0.01f);
        h6.i(0.29f, 0.29f, 0.77f, 0.29f, 1.06f, 0.0f);
        h6.s(0.29f, -0.77f, 0.0f, -1.06f);
        h6.o(18.54f, 4.4f);
        h6.i(-0.29f, -0.29f, -0.77f, -0.29f, -1.06f, 0.0f);
        h6.i(-0.29f, 0.29f, -0.29f, 0.76f, -0.01f, 1.05f);
        h6.p(-1.09f, 1.09f);
        h6.i(-1.02f, -0.82f, -2.27f, -1.36f, -3.64f, -1.51f);
        h6.v(3.5f);
        h6.m(0.01f);
        h6.i(0.41f, 0.0f, 0.75f, -0.34f, 0.75f, -0.75f);
        h6.h(13.5f, 2.34f, 13.16f, 2.0f, 12.75f, 2.0f);
        h6.m(-1.5f);
        h6.i(-0.41f, 0.0f, -0.75f, 0.34f, -0.75f, 0.75f);
        h6.i(0.0f, 0.41f, 0.33f, 0.74f, 0.74f, 0.75f);
        h6.w(1.55f);
        h6.h(9.87f, 5.19f, 8.62f, 5.74f, 7.6f, 6.56f);
        h6.o(6.51f, 5.47f);
        h6.p(0.01f, -0.01f);
        h6.i(0.29f, -0.29f, 0.29f, -0.77f, 0.0f, -1.06f);
        h6.i(-0.29f, -0.29f, -0.77f, -0.29f, -1.06f, 0.0f);
        h6.o(4.4f, 5.46f);
        h6.i(-0.29f, 0.29f, -0.29f, 0.77f, 0.0f, 1.06f);
        h6.i(0.29f, 0.29f, 0.76f, 0.29f, 1.05f, 0.01f);
        h6.p(1.09f, 1.09f);
        h6.i(-0.82f, 1.02f, -1.36f, 2.26f, -1.5f, 3.63f);
        h6.l(3.5f);
        h6.i(0.0f, -0.41f, -0.34f, -0.75f, -0.75f, -0.75f);
        h6.h(2.34f, 10.5f, 2.0f, 10.84f, 2.0f, 11.25f);
        h6.w(1.5f);
        h6.i(0.0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f);
        h6.i(0.41f, 0.0f, 0.75f, -0.34f, 0.75f, -0.75f);
        h6.m(1.54f);
        h6.i(0.15f, 1.37f, 0.69f, 2.61f, 1.5f, 3.63f);
        h6.p(-1.09f, 1.09f);
        h6.i(-0.29f, -0.29f, -0.76f, -0.28f, -1.05f, 0.01f);
        h6.i(-0.29f, 0.29f, -0.29f, 0.77f, 0.0f, 1.06f);
        h6.p(1.06f, 1.06f);
        h6.i(0.29f, 0.29f, 0.77f, 0.29f, 1.06f, 0.0f);
        h6.i(0.29f, -0.29f, 0.29f, -0.77f, 0.0f, -1.06f);
        h6.p(-0.01f, -0.01f);
        h6.p(1.09f, -1.09f);
        h6.i(1.02f, 0.82f, 2.26f, 1.36f, 3.63f, 1.51f);
        h6.w(1.55f);
        h6.i(-0.41f, 0.01f, -0.74f, 0.34f, -0.74f, 0.75f);
        h6.i(0.0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f);
        h6.m(1.5f);
        h6.i(0.41f, 0.0f, 0.75f, -0.34f, 0.75f, -0.75f);
        h6.i(0.0f, -0.41f, -0.34f, -0.75f, -0.75f, -0.75f);
        h6.m(-0.01f);
        h6.w(-1.54f);
        h6.i(1.37f, -0.14f, 2.62f, -0.69f, 3.64f, -1.51f);
        h6.p(1.09f, 1.09f);
        h6.i(-0.29f, 0.29f, -0.28f, 0.76f, 0.01f, 1.05f);
        h6.i(0.29f, 0.29f, 0.77f, 0.29f, 1.06f, 0.0f);
        h6.p(1.06f, -1.06f);
        h6.i(0.29f, -0.29f, 0.29f, -0.77f, 0.0f, -1.06f);
        h6.i(-0.29f, -0.29f, -0.77f, -0.29f, -1.06f, 0.0f);
        h6.p(-0.01f, 0.01f);
        h6.p(-1.09f, -1.09f);
        h6.i(0.82f, -1.02f, 1.37f, -2.27f, 1.52f, -3.65f);
        h6.m(1.54f);
        h6.i(0.0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f);
        h6.i(0.41f, 0.0f, 0.75f, -0.34f, 0.75f, -0.75f);
        h6.w(-1.5f);
        h6.h(22.0f, 10.84f, 21.66f, 10.5f, 21.25f, 10.5f);
        h6.e();
        h6.q(13.75f, 8.0f);
        h6.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        h6.s(-0.45f, 1.0f, -1.0f, 1.0f);
        h6.s(-1.0f, -0.45f, -1.0f, -1.0f);
        h6.r(13.2f, 8.0f, 13.75f, 8.0f);
        h6.e();
        h6.q(12.0f, 13.0f);
        h6.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        h6.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        h6.s(1.0f, 0.45f, 1.0f, 1.0f);
        h6.h(13.0f, 12.55f, 12.55f, 13.0f, 12.0f, 13.0f);
        h6.e();
        h6.q(10.25f, 8.0f);
        h6.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        h6.s(-0.45f, 1.0f, -1.0f, 1.0f);
        h6.s(-1.0f, -0.45f, -1.0f, -1.0f);
        h6.r(9.7f, 8.0f, 10.25f, 8.0f);
        h6.e();
        h6.q(8.5f, 13.0f);
        h6.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        h6.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        h6.s(1.0f, 0.45f, 1.0f, 1.0f);
        h6.h(9.5f, 12.55f, 9.05f, 13.0f, 8.5f, 13.0f);
        h6.e();
        h6.q(10.25f, 16.0f);
        h6.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        h6.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        h6.s(1.0f, 0.45f, 1.0f, 1.0f);
        h6.h(11.25f, 15.55f, 10.8f, 16.0f, 10.25f, 16.0f);
        h6.e();
        h6.q(13.75f, 16.0f);
        h6.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        h6.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        h6.s(1.0f, 0.45f, 1.0f, 1.0f);
        h6.h(14.75f, 15.55f, 14.3f, 16.0f, 13.75f, 16.0f);
        h6.e();
        h6.q(14.5f, 12.0f);
        h6.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        h6.s(1.0f, 0.45f, 1.0f, 1.0f);
        h6.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        h6.r(14.5f, 12.55f, 14.5f, 12.0f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        X = b10;
        return b10;
    }

    public static final k3.e l() {
        k3.e eVar = Y;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.DeveloperBoard", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(22.0f, 8.0f);
        h6.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        h6.m(-1.0f);
        h6.o(20.0f, 5.0f);
        h6.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        h6.o(4.0f, 3.0f);
        h6.i(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        h6.w(14.0f);
        h6.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        h6.m(14.0f);
        h6.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        h6.w(-2.0f);
        h6.m(1.0f);
        h6.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        h6.s(-0.45f, -1.0f, -1.0f, -1.0f);
        h6.m(-1.0f);
        h6.w(-2.0f);
        h6.m(1.0f);
        h6.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        h6.s(-0.45f, -1.0f, -1.0f, -1.0f);
        h6.m(-1.0f);
        h6.o(20.0f, 9.0f);
        h6.m(1.0f);
        h6.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        a1.a.u(h6, 17.0f, 19.0f, 5.0f, 19.0f);
        h6.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        h6.o(4.0f, 6.0f);
        h6.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        h6.m(12.0f);
        h6.i(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        h6.w(12.0f);
        h6.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        a1.a.t(h6, 6.5f, 13.0f, 4.0f);
        h6.i(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        h6.w(3.0f);
        h6.i(0.0f, 0.28f, -0.22f, 0.5f, -0.5f, 0.5f);
        h6.m(-4.0f);
        h6.i(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        h6.w(-3.0f);
        h6.i(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
        a1.a.t(h6, 12.5f, 7.0f, 3.0f);
        h6.i(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        h6.w(2.0f);
        h6.i(0.0f, 0.28f, -0.22f, 0.5f, -0.5f, 0.5f);
        h6.m(-3.0f);
        h6.i(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        h6.w(-2.0f);
        h6.i(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
        a1.a.t(h6, 6.5f, 7.0f, 4.0f);
        h6.i(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        h6.w(4.0f);
        h6.i(0.0f, 0.28f, -0.22f, 0.5f, -0.5f, 0.5f);
        h6.m(-4.0f);
        h6.i(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        h6.w(-4.0f);
        h6.i(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
        a1.a.t(h6, 12.5f, 11.0f, 3.0f);
        h6.i(0.28f, 0.0f, 0.5f, 0.22f, 0.5f, 0.5f);
        h6.w(5.0f);
        h6.i(0.0f, 0.28f, -0.22f, 0.5f, -0.5f, 0.5f);
        h6.m(-3.0f);
        h6.i(-0.28f, 0.0f, -0.5f, -0.22f, -0.5f, -0.5f);
        h6.w(-5.0f);
        h6.i(0.0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        Y = b10;
        return b10;
    }

    public static final k3.e m() {
        k3.e eVar = Q;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("AutoMirrored.Rounded.DirectionsBike", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(15.5f, 5.5f);
        h6.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        h6.s(-0.9f, -2.0f, -2.0f, -2.0f);
        h6.s(-2.0f, 0.9f, -2.0f, 2.0f);
        h6.s(0.9f, 2.0f, 2.0f, 2.0f);
        h6.e();
        h6.q(5.0f, 12.0f);
        h6.i(-2.8f, 0.0f, -5.0f, 2.2f, -5.0f, 5.0f);
        h6.s(2.2f, 5.0f, 5.0f, 5.0f);
        h6.s(5.0f, -2.2f, 5.0f, -5.0f);
        h6.s(-2.2f, -5.0f, -5.0f, -5.0f);
        h6.e();
        h6.q(5.0f, 20.5f);
        h6.i(-1.9f, 0.0f, -3.5f, -1.6f, -3.5f, -3.5f);
        h6.s(1.6f, -3.5f, 3.5f, -3.5f);
        h6.s(3.5f, 1.6f, 3.5f, 3.5f);
        h6.s(-1.6f, 3.5f, -3.5f, 3.5f);
        a1.a.A(h6, 10.8f, 10.5f, 2.4f, -2.4f);
        h6.p(0.8f, 0.8f);
        h6.i(1.06f, 1.06f, 2.38f, 1.78f, 3.96f, 2.02f);
        h6.i(0.6f, 0.09f, 1.14f, -0.39f, 1.14f, -1.0f);
        h6.i(0.0f, -0.49f, -0.37f, -0.91f, -0.85f, -0.99f);
        h6.i(-1.11f, -0.18f, -2.02f, -0.71f, -2.75f, -1.43f);
        h6.p(-1.9f, -1.9f);
        h6.i(-0.5f, -0.4f, -1.0f, -0.6f, -1.6f, -0.6f);
        h6.s(-1.1f, 0.2f, -1.4f, 0.6f);
        h6.o(7.8f, 8.4f);
        h6.i(-0.4f, 0.4f, -0.6f, 0.9f, -0.6f, 1.4f);
        h6.i(0.0f, 0.6f, 0.2f, 1.1f, 0.6f, 1.4f);
        h6.o(11.0f, 14.0f);
        h6.w(4.0f);
        h6.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        h6.s(1.0f, -0.45f, 1.0f, -1.0f);
        h6.w(-4.4f);
        h6.i(0.0f, -0.52f, -0.2f, -1.01f, -0.55f, -1.38f);
        a1.a.B(h6, 10.8f, 10.5f, 19.0f, 12.0f);
        h6.i(-2.8f, 0.0f, -5.0f, 2.2f, -5.0f, 5.0f);
        h6.s(2.2f, 5.0f, 5.0f, 5.0f);
        h6.s(5.0f, -2.2f, 5.0f, -5.0f);
        h6.s(-2.2f, -5.0f, -5.0f, -5.0f);
        h6.e();
        h6.q(19.0f, 20.5f);
        h6.i(-1.9f, 0.0f, -3.5f, -1.6f, -3.5f, -3.5f);
        h6.s(1.6f, -3.5f, 3.5f, -3.5f);
        h6.s(3.5f, 1.6f, 3.5f, 3.5f);
        h6.s(-1.6f, 3.5f, -3.5f, 3.5f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        Q = b10;
        return b10;
    }

    public static final k3.e n() {
        k3.e eVar = Z;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Edit", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i1Var = new i1(3);
        i1Var.q(3.0f, 17.46f);
        i1Var.w(3.04f);
        i1Var.i(0.0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f);
        i1Var.m(3.04f);
        i1Var.i(0.13f, 0.0f, 0.26f, -0.05f, 0.35f, -0.15f);
        i1Var.o(17.81f, 9.94f);
        i1Var.p(-3.75f, -3.75f);
        i1Var.o(3.15f, 17.1f);
        i1Var.i(-0.1f, 0.1f, -0.15f, 0.22f, -0.15f, 0.36f);
        i1Var.e();
        i1Var.q(20.71f, 7.04f);
        i1Var.i(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        i1Var.p(-2.34f, -2.34f);
        i1Var.i(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
        i1Var.p(-1.83f, 1.83f);
        i1Var.p(3.75f, 3.75f);
        i1Var.p(1.83f, -1.83f);
        i1Var.e();
        k3.d.a(dVar, i1Var.P, q0Var);
        k3.e b10 = dVar.b();
        Z = b10;
        return b10;
    }

    public static final k3.e o() {
        k3.e eVar = f10729a0;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Feedback", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i11 = a1.a.i(20.0f, 2.0f, 4.01f, 2.0f);
        i11.i(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        i11.w(18.0f);
        i11.o(6.0f, 18.0f);
        i11.m(14.0f);
        i11.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        i11.o(22.0f, 4.0f);
        i11.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        a1.a.z(i11, 13.0f, 14.0f, -2.0f, -2.0f);
        i11.m(2.0f);
        i11.w(2.0f);
        i11.e();
        i11.q(13.0f, 9.0f);
        i11.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        i11.s(-1.0f, -0.45f, -1.0f, -1.0f);
        i11.o(11.0f, 7.0f);
        i11.i(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        i11.s(1.0f, 0.45f, 1.0f, 1.0f);
        i11.w(2.0f);
        i11.e();
        k3.d.a(dVar, i11.P, q0Var);
        k3.e b10 = dVar.b();
        f10729a0 = b10;
        return b10;
    }

    public static final k3.e p() {
        k3.e eVar = f10730b0;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Folder", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(10.59f, 4.59f);
        h6.h(10.21f, 4.21f, 9.7f, 4.0f, 9.17f, 4.0f);
        h6.l(4.0f);
        h6.i(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        h6.o(2.0f, 18.0f);
        h6.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        h6.m(16.0f);
        h6.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        h6.v(8.0f);
        h6.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        h6.m(-8.0f);
        h6.p(-1.41f, -1.41f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f10730b0 = b10;
        return b10;
    }

    public static final k3.e q() {
        k3.e eVar = f10731c0;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Groups", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(12.0f, 12.75f);
        h6.i(1.63f, 0.0f, 3.07f, 0.39f, 4.24f, 0.9f);
        h6.i(1.08f, 0.48f, 1.76f, 1.56f, 1.76f, 2.73f);
        h6.o(18.0f, 17.0f);
        h6.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        h6.l(7.0f);
        h6.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        h6.p(0.0f, -0.61f);
        h6.i(0.0f, -1.18f, 0.68f, -2.26f, 1.76f, -2.73f);
        h6.h(8.93f, 13.14f, 10.37f, 12.75f, 12.0f, 12.75f);
        h6.e();
        h6.q(4.0f, 13.0f);
        h6.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        h6.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        h6.s(-2.0f, 0.9f, -2.0f, 2.0f);
        h6.h(2.0f, 12.1f, 2.9f, 13.0f, 4.0f, 13.0f);
        h6.e();
        h6.q(5.13f, 14.1f);
        h6.h(4.76f, 14.04f, 4.39f, 14.0f, 4.0f, 14.0f);
        h6.i(-0.99f, 0.0f, -1.93f, 0.21f, -2.78f, 0.58f);
        h6.h(0.48f, 14.9f, 0.0f, 15.62f, 0.0f, 16.43f);
        h6.o(0.0f, 17.0f);
        h6.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        h6.p(3.5f, 0.0f);
        h6.w(-1.61f);
        h6.h(4.5f, 15.56f, 4.73f, 14.78f, 5.13f, 14.1f);
        h6.e();
        h6.q(20.0f, 13.0f);
        h6.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        h6.i(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        h6.s(-2.0f, 0.9f, -2.0f, 2.0f);
        h6.h(18.0f, 12.1f, 18.9f, 13.0f, 20.0f, 13.0f);
        h6.e();
        h6.q(24.0f, 16.43f);
        h6.i(0.0f, -0.81f, -0.48f, -1.53f, -1.22f, -1.85f);
        h6.h(21.93f, 14.21f, 20.99f, 14.0f, 20.0f, 14.0f);
        h6.i(-0.39f, 0.0f, -0.76f, 0.04f, -1.13f, 0.1f);
        h6.i(0.4f, 0.68f, 0.63f, 1.46f, 0.63f, 2.29f);
        h6.v(18.0f);
        h6.p(3.5f, 0.0f);
        h6.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        a1.a.B(h6, 24.0f, 16.43f, 12.0f, 6.0f);
        h6.i(1.66f, 0.0f, 3.0f, 1.34f, 3.0f, 3.0f);
        h6.i(0.0f, 1.66f, -1.34f, 3.0f, -3.0f, 3.0f);
        h6.s(-3.0f, -1.34f, -3.0f, -3.0f);
        h6.h(9.0f, 7.34f, 10.34f, 6.0f, 12.0f, 6.0f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f10731c0 = b10;
        return b10;
    }

    public static final k3.e r() {
        k3.e eVar = f10732d0;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Hub", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(8.4f, 18.2f);
        h6.h(8.78f, 18.7f, 9.0f, 19.32f, 9.0f, 20.0f);
        h6.i(0.0f, 1.66f, -1.34f, 3.0f, -3.0f, 3.0f);
        h6.s(-3.0f, -1.34f, -3.0f, -3.0f);
        h6.s(1.34f, -3.0f, 3.0f, -3.0f);
        h6.i(0.44f, 0.0f, 0.85f, 0.09f, 1.23f, 0.26f);
        h6.p(1.41f, -1.77f);
        h6.i(-0.92f, -1.03f, -1.29f, -2.39f, -1.09f, -3.69f);
        h6.p(-2.03f, -0.68f);
        h6.h(4.98f, 11.95f, 4.06f, 12.5f, 3.0f, 12.5f);
        h6.i(-1.66f, 0.0f, -3.0f, -1.34f, -3.0f, -3.0f);
        h6.s(1.34f, -3.0f, 3.0f, -3.0f);
        h6.s(3.0f, 1.34f, 3.0f, 3.0f);
        h6.i(0.0f, 0.07f, 0.0f, 0.14f, -0.01f, 0.21f);
        h6.p(2.03f, 0.68f);
        h6.i(0.64f, -1.21f, 1.82f, -2.09f, 3.22f, -2.32f);
        h6.p(0.0f, -2.16f);
        h6.h(9.96f, 5.57f, 9.0f, 4.4f, 9.0f, 3.0f);
        h6.i(0.0f, -1.66f, 1.34f, -3.0f, 3.0f, -3.0f);
        h6.s(3.0f, 1.34f, 3.0f, 3.0f);
        h6.i(0.0f, 1.4f, -0.96f, 2.57f, -2.25f, 2.91f);
        h6.w(2.16f);
        h6.i(1.4f, 0.23f, 2.58f, 1.11f, 3.22f, 2.32f);
        h6.p(2.03f, -0.68f);
        h6.h(18.0f, 9.64f, 18.0f, 9.57f, 18.0f, 9.5f);
        h6.i(0.0f, -1.66f, 1.34f, -3.0f, 3.0f, -3.0f);
        h6.s(3.0f, 1.34f, 3.0f, 3.0f);
        h6.s(-1.34f, 3.0f, -3.0f, 3.0f);
        h6.i(-1.06f, 0.0f, -1.98f, -0.55f, -2.52f, -1.37f);
        h6.p(-2.03f, 0.68f);
        h6.i(0.2f, 1.29f, -0.16f, 2.65f, -1.09f, 3.69f);
        h6.p(1.41f, 1.77f);
        h6.h(17.15f, 17.09f, 17.56f, 17.0f, 18.0f, 17.0f);
        h6.i(1.66f, 0.0f, 3.0f, 1.34f, 3.0f, 3.0f);
        h6.s(-1.34f, 3.0f, -3.0f, 3.0f);
        h6.s(-3.0f, -1.34f, -3.0f, -3.0f);
        h6.i(0.0f, -0.68f, 0.22f, -1.3f, 0.6f, -1.8f);
        h6.p(-1.41f, -1.77f);
        h6.i(-1.35f, 0.75f, -3.01f, 0.76f, -4.37f, 0.0f);
        h6.o(8.4f, 18.2f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f10732d0 = b10;
        return b10;
    }

    public static final k3.e s() {
        k3.e eVar = f10733e0;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.LightMode", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(12.0f, 7.0f);
        h6.i(-2.76f, 0.0f, -5.0f, 2.24f, -5.0f, 5.0f);
        h6.s(2.24f, 5.0f, 5.0f, 5.0f);
        h6.s(5.0f, -2.24f, 5.0f, -5.0f);
        h6.r(14.76f, 7.0f, 12.0f, 7.0f);
        a1.a.B(h6, 12.0f, 7.0f, 2.0f, 13.0f);
        h6.p(2.0f, 0.0f);
        h6.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        h6.s(-0.45f, -1.0f, -1.0f, -1.0f);
        h6.p(-2.0f, 0.0f);
        h6.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        h6.r(1.45f, 13.0f, 2.0f, 13.0f);
        a1.a.A(h6, 20.0f, 13.0f, 2.0f, 0.0f);
        h6.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        h6.s(-0.45f, -1.0f, -1.0f, -1.0f);
        h6.p(-2.0f, 0.0f);
        h6.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        h6.r(19.45f, 13.0f, 20.0f, 13.0f);
        h6.e();
        h6.q(11.0f, 2.0f);
        h6.w(2.0f);
        h6.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        h6.s(1.0f, -0.45f, 1.0f, -1.0f);
        h6.v(2.0f);
        h6.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        h6.r(11.0f, 1.45f, 11.0f, 2.0f);
        h6.e();
        h6.q(11.0f, 20.0f);
        h6.w(2.0f);
        h6.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        h6.s(1.0f, -0.45f, 1.0f, -1.0f);
        h6.w(-2.0f);
        h6.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        h6.h(11.45f, 19.0f, 11.0f, 19.45f, 11.0f, 20.0f);
        h6.e();
        h6.q(5.99f, 4.58f);
        h6.i(-0.39f, -0.39f, -1.03f, -0.39f, -1.41f, 0.0f);
        h6.i(-0.39f, 0.39f, -0.39f, 1.03f, 0.0f, 1.41f);
        h6.p(1.06f, 1.06f);
        h6.i(0.39f, 0.39f, 1.03f, 0.39f, 1.41f, 0.0f);
        h6.s(0.39f, -1.03f, 0.0f, -1.41f);
        a1.a.B(h6, 5.99f, 4.58f, 18.36f, 16.95f);
        h6.i(-0.39f, -0.39f, -1.03f, -0.39f, -1.41f, 0.0f);
        h6.i(-0.39f, 0.39f, -0.39f, 1.03f, 0.0f, 1.41f);
        h6.p(1.06f, 1.06f);
        h6.i(0.39f, 0.39f, 1.03f, 0.39f, 1.41f, 0.0f);
        h6.i(0.39f, -0.39f, 0.39f, -1.03f, 0.0f, -1.41f);
        a1.a.B(h6, 18.36f, 16.95f, 19.42f, 5.99f);
        h6.i(0.39f, -0.39f, 0.39f, -1.03f, 0.0f, -1.41f);
        h6.i(-0.39f, -0.39f, -1.03f, -0.39f, -1.41f, 0.0f);
        h6.p(-1.06f, 1.06f);
        h6.i(-0.39f, 0.39f, -0.39f, 1.03f, 0.0f, 1.41f);
        h6.s(1.03f, 0.39f, 1.41f, 0.0f);
        a1.a.B(h6, 19.42f, 5.99f, 7.05f, 18.36f);
        h6.i(0.39f, -0.39f, 0.39f, -1.03f, 0.0f, -1.41f);
        h6.i(-0.39f, -0.39f, -1.03f, -0.39f, -1.41f, 0.0f);
        h6.p(-1.06f, 1.06f);
        h6.i(-0.39f, 0.39f, -0.39f, 1.03f, 0.0f, 1.41f);
        h6.s(1.03f, 0.39f, 1.41f, 0.0f);
        h6.o(7.05f, 18.36f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f10733e0 = b10;
        return b10;
    }

    public static final k3.e t() {
        k3.e eVar = f10734f0;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.LocationSearching", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(20.94f, 11.0f);
        h6.i(-0.46f, -4.17f, -3.77f, -7.48f, -7.94f, -7.94f);
        h6.v(2.0f);
        h6.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        h6.s(-1.0f, 0.45f, -1.0f, 1.0f);
        h6.w(1.06f);
        h6.h(6.83f, 3.52f, 3.52f, 6.83f, 3.06f, 11.0f);
        h6.l(2.0f);
        h6.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        h6.s(0.45f, 1.0f, 1.0f, 1.0f);
        h6.m(1.06f);
        h6.i(0.46f, 4.17f, 3.77f, 7.48f, 7.94f, 7.94f);
        h6.v(22.0f);
        h6.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        h6.s(1.0f, -0.45f, 1.0f, -1.0f);
        h6.w(-1.06f);
        h6.i(4.17f, -0.46f, 7.48f, -3.77f, 7.94f, -7.94f);
        h6.l(22.0f);
        h6.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        h6.s(-0.45f, -1.0f, -1.0f, -1.0f);
        h6.m(-1.06f);
        h6.e();
        h6.q(12.0f, 19.0f);
        h6.i(-3.87f, 0.0f, -7.0f, -3.13f, -7.0f, -7.0f);
        h6.s(3.13f, -7.0f, 7.0f, -7.0f);
        h6.s(7.0f, 3.13f, 7.0f, 7.0f);
        h6.s(-3.13f, 7.0f, -7.0f, 7.0f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f10734f0 = b10;
        return b10;
    }

    public static final k3.e u() {
        k3.e eVar = f10735g0;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Medication", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        long j7 = s.f3582b;
        q0 q0Var = new q0(j7);
        i1 i1Var = new i1(3);
        i1Var.q(17.0f, 3.0f);
        i1Var.l(7.0f);
        i1Var.h(6.45f, 3.0f, 6.0f, 3.45f, 6.0f, 4.0f);
        i1Var.w(0.0f);
        i1Var.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i1Var.m(10.0f);
        i1Var.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i1Var.w(0.0f);
        i1Var.h(18.0f, 3.45f, 17.55f, 3.0f, 17.0f, 3.0f);
        i1Var.e();
        q0 f10 = e2.a.f(dVar, i1Var.P, q0Var, j7);
        i1 i1Var2 = new i1(3);
        i1Var2.q(17.0f, 6.0f);
        i1Var2.l(7.0f);
        i1Var2.h(5.9f, 6.0f, 5.0f, 6.9f, 5.0f, 8.0f);
        i1Var2.w(11.0f);
        i1Var2.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        i1Var2.m(10.0f);
        i1Var2.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        i1Var2.v(8.0f);
        i1Var2.h(19.0f, 6.9f, 18.1f, 6.0f, 17.0f, 6.0f);
        a1.a.z(i1Var2, 14.5f, 15.0f, -1.0f, 1.0f);
        i1Var2.i(0.0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f);
        i1Var2.m(0.0f);
        i1Var2.i(-0.83f, 0.0f, -1.5f, -0.67f, -1.5f, -1.5f);
        i1Var2.w(-1.0f);
        i1Var2.m(-1.0f);
        i1Var2.h(8.67f, 15.0f, 8.0f, 14.33f, 8.0f, 13.5f);
        i1Var2.w(0.0f);
        i1Var2.h(8.0f, 12.67f, 8.67f, 12.0f, 9.5f, 12.0f);
        i1Var2.m(1.0f);
        i1Var2.w(-1.0f);
        i1Var2.i(0.0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f);
        i1Var2.m(0.0f);
        i1Var2.i(0.83f, 0.0f, 1.5f, 0.67f, 1.5f, 1.5f);
        i1Var2.w(1.0f);
        i1Var2.m(1.0f);
        i1Var2.i(0.83f, 0.0f, 1.5f, 0.67f, 1.5f, 1.5f);
        i1Var2.w(0.0f);
        i1Var2.h(16.0f, 14.33f, 15.33f, 15.0f, 14.5f, 15.0f);
        i1Var2.e();
        k3.d.a(dVar, i1Var2.P, f10);
        k3.e b10 = dVar.b();
        f10735g0 = b10;
        return b10;
    }

    public static final k3.e v() {
        k3.e eVar = f10736h0;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.NoAccounts", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        long j7 = s.f3582b;
        q0 q0Var = new q0(j7);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new m(15.18f, 10.94f));
        arrayList.add(new r(0.2f, -0.44f, 0.32f, -0.92f, 0.32f, -1.44f));
        arrayList.add(new j(15.5f, 7.57f, 13.93f, 6.0f, 12.0f, 6.0f));
        arrayList.add(new r(-0.52f, 0.0f, -1.0f, 0.12f, -1.44f, 0.32f));
        arrayList.add(new k3.l(15.18f, 10.94f));
        arrayList.add(i.f5820c);
        k3.d.a(dVar, arrayList, q0Var);
        q0 q0Var2 = new q0(j7);
        i1 h6 = a1.a.h(12.0f, 2.0f);
        h6.h(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        h6.s(4.48f, 10.0f, 10.0f, 10.0f);
        h6.s(10.0f, -4.48f, 10.0f, -10.0f);
        h6.r(17.52f, 2.0f, 12.0f, 2.0f);
        h6.e();
        h6.q(12.0f, 15.0f);
        h6.i(-2.32f, 0.0f, -4.45f, 0.8f, -6.14f, 2.12f);
        h6.h(4.7f, 15.73f, 4.0f, 13.95f, 4.0f, 12.0f);
        h6.i(0.0f, -1.85f, 0.63f, -3.55f, 1.69f, -4.9f);
        h6.p(2.86f, 2.86f);
        h6.i(0.21f, 1.56f, 1.43f, 2.79f, 2.99f, 2.99f);
        h6.p(2.2f, 2.2f);
        h6.h(13.17f, 15.05f, 12.59f, 15.0f, 12.0f, 15.0f);
        a1.a.u(h6, 18.31f, 16.9f, 7.1f, 5.69f);
        h6.h(8.45f, 4.63f, 10.15f, 4.0f, 12.0f, 4.0f);
        h6.i(4.42f, 0.0f, 8.0f, 3.58f, 8.0f, 8.0f);
        h6.h(20.0f, 13.85f, 19.37f, 15.54f, 18.31f, 16.9f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var2);
        k3.e b10 = dVar.b();
        f10736h0 = b10;
        return b10;
    }

    public static final k3.e w() {
        k3.e eVar = f10737i0;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.PersonalInjury", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(8.0f, 6.0f);
        h6.i(0.0f, -2.21f, 1.79f, -4.0f, 4.0f, -4.0f);
        h6.s(4.0f, 1.79f, 4.0f, 4.0f);
        h6.i(0.0f, 2.21f, -1.79f, 4.0f, -4.0f, 4.0f);
        h6.r(8.0f, 8.21f, 8.0f, 6.0f);
        a1.a.t(h6, 17.0f, 22.0f, 1.0f);
        h6.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        h6.p(0.0f, -4.78f);
        h6.i(0.0f, -1.12f, -0.61f, -2.15f, -1.61f, -2.66f);
        h6.i(-0.43f, -0.22f, -0.9f, -0.43f, -1.39f, -0.62f);
        a1.a.B(h6, 17.0f, 22.0f, 12.34f, 17.0f);
        h6.o(15.0f, 11.33f);
        h6.h(14.07f, 11.12f, 13.07f, 11.0f, 12.0f, 11.0f);
        h6.i(-2.53f, 0.0f, -4.71f, 0.7f, -6.39f, 1.56f);
        h6.h(4.61f, 13.07f, 4.0f, 14.1f, 4.0f, 15.22f);
        h6.o(4.0f, 22.0f);
        h6.m(2.34f);
        h6.h(6.12f, 21.55f, 6.0f, 21.04f, 6.0f, 20.5f);
        h6.h(6.0f, 18.57f, 7.57f, 17.0f, 9.5f, 17.0f);
        h6.l(12.34f);
        h6.e();
        h6.q(10.0f, 22.0f);
        h6.p(1.41f, -3.0f);
        h6.l(9.5f);
        h6.h(8.67f, 19.0f, 8.0f, 19.67f, 8.0f, 20.5f);
        h6.r(8.67f, 22.0f, 9.5f, 22.0f);
        h6.l(10.0f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f10737i0 = b10;
        return b10;
    }

    public static final k3.e x() {
        k3.e eVar = f10738j0;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Print", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 i11 = a1.a.i(19.0f, 8.0f, 5.0f, 8.0f);
        i11.i(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
        i11.w(4.0f);
        i11.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        i11.m(2.0f);
        i11.w(2.0f);
        i11.i(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        i11.m(8.0f);
        i11.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        i11.w(-2.0f);
        i11.m(2.0f);
        i11.i(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        i11.w(-4.0f);
        i11.i(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
        a1.a.u(i11, 15.0f, 19.0f, 9.0f, 19.0f);
        i11.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        i11.w(-4.0f);
        i11.m(8.0f);
        i11.w(4.0f);
        i11.i(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        i11.e();
        i11.q(19.0f, 12.0f);
        i11.i(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        i11.s(0.45f, -1.0f, 1.0f, -1.0f);
        i11.s(1.0f, 0.45f, 1.0f, 1.0f);
        i11.s(-0.45f, 1.0f, -1.0f, 1.0f);
        a1.a.u(i11, 17.0f, 3.0f, 7.0f, 3.0f);
        i11.i(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        i11.w(2.0f);
        i11.i(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        i11.m(10.0f);
        i11.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        i11.o(18.0f, 4.0f);
        i11.i(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        i11.e();
        k3.d.a(dVar, i11.P, q0Var);
        k3.e b10 = dVar.b();
        f10738j0 = b10;
        return b10;
    }

    public static final k3.e y() {
        k3.e eVar = f10739k0;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Refresh", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(17.65f, 6.35f);
        h6.i(-1.63f, -1.63f, -3.94f, -2.57f, -6.48f, -2.31f);
        h6.i(-3.67f, 0.37f, -6.69f, 3.35f, -7.1f, 7.02f);
        h6.h(3.52f, 15.91f, 7.27f, 20.0f, 12.0f, 20.0f);
        h6.i(3.19f, 0.0f, 5.93f, -1.87f, 7.21f, -4.56f);
        h6.i(0.32f, -0.67f, -0.16f, -1.44f, -0.9f, -1.44f);
        h6.i(-0.37f, 0.0f, -0.72f, 0.2f, -0.88f, 0.53f);
        h6.i(-1.13f, 2.43f, -3.84f, 3.97f, -6.8f, 3.31f);
        h6.i(-2.22f, -0.49f, -4.01f, -2.3f, -4.48f, -4.52f);
        h6.h(5.31f, 9.44f, 8.26f, 6.0f, 12.0f, 6.0f);
        h6.i(1.66f, 0.0f, 3.14f, 0.69f, 4.22f, 1.78f);
        h6.p(-1.51f, 1.51f);
        h6.i(-0.63f, 0.63f, -0.19f, 1.71f, 0.7f, 1.71f);
        h6.l(19.0f);
        h6.i(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        h6.v(6.41f);
        h6.i(0.0f, -0.89f, -1.08f, -1.34f, -1.71f, -0.71f);
        h6.p(-0.64f, 0.65f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f10739k0 = b10;
        return b10;
    }

    public static final k3.e z() {
        k3.e eVar = f10740l0;
        if (eVar != null) {
            return eVar;
        }
        k3.d dVar = new k3.d("Rounded.Schedule", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i10 = g0.f5813a;
        q0 q0Var = new q0(s.f3582b);
        i1 h6 = a1.a.h(11.99f, 2.0f);
        h6.h(6.47f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        h6.s(4.47f, 10.0f, 9.99f, 10.0f);
        h6.h(17.52f, 22.0f, 22.0f, 17.52f, 22.0f, 12.0f);
        h6.r(17.52f, 2.0f, 11.99f, 2.0f);
        h6.e();
        h6.q(12.0f, 20.0f);
        h6.i(-4.42f, 0.0f, -8.0f, -3.58f, -8.0f, -8.0f);
        h6.s(3.58f, -8.0f, 8.0f, -8.0f);
        h6.s(8.0f, 3.58f, 8.0f, 8.0f);
        h6.s(-3.58f, 8.0f, -8.0f, 8.0f);
        a1.a.t(h6, 11.78f, 7.0f, -0.06f);
        h6.i(-0.4f, 0.0f, -0.72f, 0.32f, -0.72f, 0.72f);
        h6.w(4.72f);
        h6.i(0.0f, 0.35f, 0.18f, 0.68f, 0.49f, 0.86f);
        h6.p(4.15f, 2.49f);
        h6.i(0.34f, 0.2f, 0.78f, 0.1f, 0.98f, -0.24f);
        h6.i(0.21f, -0.34f, 0.1f, -0.79f, -0.25f, -0.99f);
        h6.p(-3.87f, -2.3f);
        h6.o(12.5f, 7.72f);
        h6.i(0.0f, -0.4f, -0.32f, -0.72f, -0.72f, -0.72f);
        h6.e();
        k3.d.a(dVar, h6.P, q0Var);
        k3.e b10 = dVar.b();
        f10740l0 = b10;
        return b10;
    }
}
