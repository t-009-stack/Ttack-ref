package b2;

import a1.e0;
import a8.e1;
import a8.u0;
import android.graphics.Rect;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.Bundle;
import android.text.TextPaint;
import android.util.Pair;
import android.util.Range;
import android.util.Size;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import android.view.inputmethod.InputMethodManager;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.bj;
import com.oxprobabillity.hardtack.e9;
import com.oxprobabillity.hardtack.l1;
import com.oxprobabillity.hardtack.np;
import d1.g1;
import d8.c0;
import f0.f2;
import f0.g2;
import f0.j2;
import f0.m2;
import f0.o2;
import f0.p2;
import f0.s2;
import f0.t0;
import f0.u2;
import f0.x2;
import f1.m0;
import f1.s0;
import h2.l6;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.Inflater;
import k2.j1;
import k2.y0;
import org.maplibre.android.log.Logger;
import s.g0;
import s.j0;
import y0.d0;
import y0.h0;
import z.h1;
import z.p1;
import z.w0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s implements b9.i, g1.k, g9.f, s0, k2.g {
    public final /* synthetic */ int P;
    public Object Q;
    public Object R;

    public /* synthetic */ s(int i10, Object obj) {
        this.P = i10;
        this.Q = obj;
    }

    public static a7.p G(a7.p pVar, a7.p pVar2, int i10) {
        float f10 = pVar2.f156a;
        float f11 = pVar.f156a;
        float f12 = i10 + 1;
        float f13 = pVar2.f157b;
        float f14 = pVar.f157b;
        return new a7.p(f11 + ((f10 - f11) / f12), f14 + ((f13 - f14) / f12));
    }

    public static final int b(int i10, s sVar, int i11) {
        if (i11 >= 0 && i11 + 2 <= i10) {
            return ((ByteBuffer) sVar.R).getShort(i11) & 65535;
        }
        return 0;
    }

    public static final long c(int i10, s sVar, int i11) {
        if (i11 >= 0 && i11 + 4 <= i10) {
            return ((ByteBuffer) sVar.R).getInt(i11) & 4294967295L;
        }
        return 0L;
    }

    public static final long d(int i10, s sVar, int i11) {
        return ((c(i10, sVar, i11 + 4) & 2147483647L) << 32) | c(i10, sVar, i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AudioTrack q(double d10) {
        c8.l lVar;
        try {
            short[] sArr = new short[3500];
            for (int i10 = 0; i10 < 3500; i10++) {
                double d11 = i10 / 44100;
                sArr[i10] = (short) (Math.sin(6.283185307179586d * d10 * d11) * Math.exp((-d11) * 55) * 32000);
            }
            AudioTrack build = new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(4).build()).setAudioFormat(new AudioFormat.Builder().setSampleRate(44100).setEncoding(2).setChannelMask(4).build()).setBufferSizeInBytes(7000).setTransferMode(0).build();
            build.write(sArr, 0, 3500);
            lVar = build;
        } catch (Throwable th) {
            lVar = za.b.d(th);
        }
        boolean z3 = lVar instanceof c8.l;
        Object obj = lVar;
        if (z3) {
            obj = null;
        }
        return (AudioTrack) obj;
    }

    public static a7.p r(a7.p pVar, float f10, float f11) {
        float f12;
        float f13;
        float f14 = pVar.f156a;
        float f15 = pVar.f157b;
        if (f14 < f10) {
            f12 = f14 - 1.0f;
        } else {
            f12 = f14 + 1.0f;
        }
        if (f15 < f11) {
            f13 = f15 - 1.0f;
        } else {
            f13 = f15 + 1.0f;
        }
        return new a7.p(f12, f13);
    }

    public String A(h1 h1Var) {
        a7.i iVar = (a7.i) this.Q;
        w0 w0Var = h1Var.Q.f()[0];
        ByteBuffer t3 = w0Var.t();
        s8.j.e("getBuffer(...)", t3);
        t3.rewind();
        if (((byte[]) this.R).length != t3.remaining()) {
            this.R = new byte[t3.remaining()];
        }
        t3.get((byte[]) this.R);
        int min = Math.min(h1Var.V, ((byte[]) this.R).length / w0Var.p());
        if (min >= 50) {
            a7.k kVar = new a7.k(w0Var.p(), min, Math.min(h1Var.U, w0Var.p()), (byte[]) this.R, min);
            Iterator it = z.c.K(kVar, new a7.g(kVar)).iterator();
            while (it.hasNext()) {
                try {
                    a7.b bVar = new a7.b(new e7.f((a7.h) it.next()));
                    if (iVar.f146b == null) {
                        iVar.c(null);
                    }
                    return iVar.b(bVar).f149a;
                } catch (Exception unused) {
                } finally {
                    iVar.reset();
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x019f, code lost:
    
        if (java.lang.Math.abs(r10) <= java.lang.Math.abs(r9)) goto L87;
     */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List, java.util.Collection, java.lang.Object] */
    @Override // g1.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public float B(float r18) {
        /*
            Method dump skipped, instructions count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.s.B(float):float");
    }

    public byte[] C(np npVar, int i10) {
        long j7 = npVar.f1972c;
        ByteBuffer byteBuffer = (ByteBuffer) this.R;
        int limit = byteBuffer.limit();
        long j9 = npVar.f1971b;
        if (j9 >= 0 && j9 <= limit - 30) {
            ByteBuffer order = byteBuffer.duplicate().order(ByteOrder.LITTLE_ENDIAN);
            int i11 = (int) j9;
            int i12 = i11 + 30 + (order.getShort(i11 + 26) & 65535) + (order.getShort(i11 + 28) & 65535);
            if (j7 >= 0 && i12 <= limit && j7 <= limit - i12) {
                order.position(i12);
                int i13 = npVar.e;
                if (i13 == 0) {
                    byte[] bArr = new byte[(int) Math.min(j7, i10)];
                    order.get(bArr);
                    return bArr;
                }
                if (i13 == 8) {
                    int min = (int) Math.min(npVar.f1973d, i10);
                    if (min <= 0) {
                        return new byte[0];
                    }
                    byte[] bArr2 = new byte[min];
                    Inflater inflater = new Inflater(true);
                    byte[] bArr3 = new byte[32768];
                    int i14 = 0;
                    while (i14 < min) {
                        try {
                            if (inflater.finished()) {
                                break;
                            }
                            if (inflater.needsInput()) {
                                int min2 = (int) Math.min(j7, 32768);
                                if (min2 <= 0) {
                                    break;
                                }
                                order.get(bArr3, 0, min2);
                                j7 -= min2;
                                inflater.setInput(bArr3, 0, min2);
                            }
                            i14 += inflater.inflate(bArr2, i14, min - i14);
                        } catch (Exception unused) {
                            inflater.end();
                            return null;
                        } catch (Throwable th) {
                            inflater.end();
                            throw th;
                        }
                    }
                    inflater.end();
                    if (i14 == min) {
                        return bArr2;
                    }
                    if (i14 > 0) {
                        byte[] copyOf = Arrays.copyOf(bArr2, i14);
                        s8.j.e("copyOf(...)", copyOf);
                        return copyOf;
                    }
                }
            }
        }
        return null;
    }

    public void D(String str, e6.d dVar) {
        s8.j.f("provider", dVar);
        g6.a aVar = (g6.a) this.Q;
        synchronized (aVar.f3908c) {
            if (!aVar.f3909d.containsKey(str)) {
                aVar.f3909d.put(str, dVar);
            } else {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
        }
    }

    public void E() {
        if (((o3.b) this.R) != null) {
            this.R = null;
            ((d1.f) this.Q).V0(true);
        }
    }

    public void F() {
        if (((g6.a) this.Q).f3912h) {
            e6.a aVar = (e6.a) this.R;
            if (aVar == null) {
                aVar = new e6.a(this);
            }
            this.R = aVar;
            try {
                androidx.lifecycle.k.class.getDeclaredConstructor(null);
                e6.a aVar2 = (e6.a) this.R;
                if (aVar2 != null) {
                    aVar2.f3075a.add(androidx.lifecycle.k.class.getName());
                    return;
                }
                return;
            } catch (NoSuchMethodException e) {
                throw new IllegalArgumentException("Class " + androidx.lifecycle.k.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
            }
        }
        throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
    }

    public int H(a7.p pVar, a7.p pVar2) {
        boolean z3;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15 = (int) pVar.f156a;
        int i16 = (int) pVar.f157b;
        int i17 = (int) pVar2.f156a;
        e7.b bVar = (e7.b) this.Q;
        int i18 = 1;
        int min = Math.min(bVar.Q - 1, (int) pVar2.f157b);
        int i19 = 0;
        if (Math.abs(min - i16) > Math.abs(i17 - i15)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            i15 = i16;
            i16 = i15;
            i17 = min;
            min = i17;
        }
        int abs = Math.abs(i17 - i15);
        int abs2 = Math.abs(min - i16);
        int i20 = (-abs) / 2;
        if (i16 < min) {
            i10 = 1;
        } else {
            i10 = -1;
        }
        if (i15 >= i17) {
            i18 = -1;
        }
        if (z3) {
            i11 = i16;
        } else {
            i11 = i15;
        }
        if (z3) {
            i12 = i15;
        } else {
            i12 = i16;
        }
        boolean b10 = bVar.b(i11, i12);
        while (i15 != i17) {
            if (z3) {
                i13 = i16;
            } else {
                i13 = i15;
            }
            if (z3) {
                i14 = i15;
            } else {
                i14 = i16;
            }
            boolean b11 = bVar.b(i13, i14);
            if (b11 != b10) {
                i19++;
                b10 = b11;
            }
            i20 += abs2;
            if (i20 > 0) {
                if (i16 == min) {
                    return i19;
                }
                i16 += i10;
                i20 -= abs;
            }
            i15 += i18;
        }
        return i19;
    }

    public void I(String str, g2 g2Var, u2 u2Var, f0.l lVar, List list) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.R;
        if (!linkedHashMap.containsKey(str)) {
            return;
        }
        s2 s2Var = new s2(g2Var, u2Var, lVar, list);
        s2 s2Var2 = (s2) linkedHashMap.get(str);
        s2Var.e = s2Var2.e;
        s2Var.f3283f = s2Var2.f3283f;
        linkedHashMap.put(str, s2Var);
    }

    public void J(y0 y0Var) {
        Object g5 = ((h0) this.R).g(y0Var);
        if (g5 != null) {
            if (g5 instanceof d0) {
                d0 d0Var = (d0) g5;
                Object[] objArr = d0Var.f9559a;
                if (d0Var.f9560b > 0) {
                    s8.j.d("null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap", objArr[0]);
                    throw new ClassCastException();
                }
                return;
            }
            throw new ClassCastException();
        }
    }

    @Override // f1.s0
    public Object a(e0 e0Var, m0 m0Var) {
        Object a10 = ((i2.o) this.R).a(g1.Q, new i2.n(this, e0Var, null), m0Var);
        if (a10 == i8.a.P) {
            return a10;
        }
        return c8.a0.f1343a;
    }

    @Override // k2.g
    public void cancel() {
        if (!((s2.a) this.R).compareAndSet(1, 1)) {
            ((e1) this.Q).a();
        }
    }

    @Override // g9.f
    public Object e(g9.g gVar, h8.c cVar) {
        Object e = ((g9.c) this.Q).e(new a1.d0(new Object(), gVar, (l1) this.R, 3), cVar);
        if (e == i8.a.P) {
            return e;
        }
        return c8.a0.f1343a;
    }

    public j0.j f(int i10, f0.a0 a0Var, ArrayList arrayList, ArrayList arrayList2, f0.u uVar, Range range, boolean z3) {
        int i11;
        Rect rect;
        Size size;
        boolean z10;
        boolean z11;
        Size size2;
        boolean z12;
        Size size3;
        s8.j.f("cameraInfoInternal", a0Var);
        s8.j.f("cameraConfig", uVar);
        s8.j.f("targetFrameRate", range);
        ArrayList arrayList3 = new ArrayList();
        String g5 = a0Var.g();
        s8.j.e("getCameraId(...)", g5);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        int size4 = arrayList2.size();
        int i12 = 0;
        while (i12 < size4) {
            Object obj = arrayList2.get(i12);
            int i13 = i12 + 1;
            p1 p1Var = (p1) obj;
            int i14 = size4;
            f0.l lVar = p1Var.f10526h;
            if (lVar != null) {
                g0 g0Var = (g0) this.R;
                if (g0Var != null) {
                    int u10 = p1Var.f10525g.u();
                    f0.l lVar2 = p1Var.f10526h;
                    if (lVar2 != null) {
                        size2 = lVar2.f3225a;
                    } else {
                        size2 = null;
                    }
                    if (size2 != null) {
                        j2 j7 = p1Var.f10525g.j();
                        s.g1 g1Var = (s.g1) g0Var.f8117b.get(g5);
                        if (g1Var != null) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        f2.c.d("No such camera id in supported combination list: ".concat(g5), z12);
                        f0.m l10 = g1Var.l(u10);
                        m2 m2Var = m2.Q;
                        j2 j2Var = o2.e;
                        o2 B = a.a.B(u10, size2, l10, i10, m2Var, j7);
                        int u11 = p1Var.f10525g.u();
                        f0.l lVar3 = p1Var.f10526h;
                        if (lVar3 != null) {
                            size3 = lVar3.f3225a;
                        } else {
                            size3 = null;
                        }
                        s8.j.c(size3);
                        z.w wVar = lVar.f3227c;
                        ArrayList G = r0.d.G(p1Var);
                        t0 t0Var = lVar.f3229f;
                        int intValue = ((Integer) p1Var.f10525g.i(u2.f3293y, 0)).intValue();
                        Range range2 = (Range) p1Var.f10525g.i(u2.f3294z, f0.l.f3224h);
                        if (range2 != null) {
                            Boolean bool = (Boolean) p1Var.f10525g.i(u2.A, Boolean.FALSE);
                            Objects.requireNonNull(bool);
                            f0.e eVar = new f0.e(B, u11, size3, wVar, G, t0Var, intValue, range2, bool.booleanValue());
                            arrayList3.add(eVar);
                            linkedHashMap2.put(eVar, p1Var);
                            linkedHashMap.put(p1Var, lVar);
                            size4 = i14;
                            i12 = i13;
                        } else {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                    } else {
                        throw new IllegalArgumentException("Attached surface resolution cannot be null for already attached use cases.");
                    }
                } else {
                    throw new IllegalStateException("Required value was null.");
                }
            } else {
                throw new IllegalArgumentException("Attached stream spec cannot be null for already attached use cases.");
            }
        }
        Pair pair = new Pair(linkedHashMap, linkedHashMap2);
        Object obj2 = pair.second;
        s8.j.e("second", obj2);
        Map map = (Map) obj2;
        HashMap x10 = j0.g.x(arrayList, (x2) uVar.i(f0.u.f3284b, x2.f3315a), (j0) this.Q, range);
        String g10 = a0Var.g();
        s8.j.e("getCameraId(...)", g10);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        if (!arrayList.isEmpty()) {
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            try {
                rect = a0Var.p();
            } catch (NullPointerException unused) {
                rect = null;
            }
            if (rect != null) {
                size = g0.f.f(rect);
            } else {
                size = null;
            }
            u0 u0Var = new u0(a0Var, size);
            int size5 = arrayList.size();
            int i15 = 0;
            boolean z13 = false;
            while (i15 < size5) {
                Object obj3 = arrayList.get(i15);
                i15++;
                p1 p1Var2 = (p1) obj3;
                Object obj4 = x10.get(p1Var2);
                if (obj4 != null) {
                    HashMap hashMap = x10;
                    j0.f fVar = (j0.f) obj4;
                    int i16 = size5;
                    u2 n9 = p1Var2.n(a0Var, fVar.f4910a, fVar.f4911b);
                    s8.j.e("mergeConfigs(...)", n9);
                    linkedHashMap4.put(n9, p1Var2);
                    linkedHashMap5.put(n9, u0Var.w(n9));
                    if (n9.w() == 2) {
                        x10 = hashMap;
                        size5 = i16;
                        z13 = true;
                    } else {
                        x10 = hashMap;
                        size5 = i16;
                    }
                } else {
                    throw new IllegalArgumentException("Required value was null.");
                }
            }
            g0 g0Var2 = (g0) this.R;
            if (g0Var2 != null) {
                ArrayList arrayList4 = new ArrayList(map.keySet());
                int size6 = arrayList.size();
                int i17 = 0;
                while (true) {
                    if (i17 < size6) {
                        Object obj5 = arrayList.get(i17);
                        i17++;
                        if (j0.g.B((p1) obj5)) {
                            z10 = true;
                            break;
                        }
                    } else {
                        z10 = false;
                        break;
                    }
                }
                f2.c.d("No new use cases to be bound.", !linkedHashMap5.isEmpty());
                s.g1 g1Var2 = (s.g1) g0Var2.f8117b.get(g10);
                if (g1Var2 != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                f2.c.d("No such camera id in supported combination list: ".concat(g10), z11);
                p2 j9 = g1Var2.j(i10, arrayList4, linkedHashMap5, z13, z10, z3);
                HashMap hashMap2 = j9.f3263a;
                HashMap hashMap3 = j9.f3264b;
                i11 = j9.f3265c;
                for (Map.Entry entry : linkedHashMap4.entrySet()) {
                    Object value = entry.getValue();
                    Object obj6 = hashMap2.get(entry.getKey());
                    if (obj6 != null) {
                        linkedHashMap3.put(value, obj6);
                    } else {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                }
                for (Map.Entry entry2 : hashMap3.entrySet()) {
                    if (map.containsKey(entry2.getKey())) {
                        Object obj7 = map.get(entry2.getKey());
                        if (obj7 != null) {
                            linkedHashMap3.put(obj7, entry2.getValue());
                        } else {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                    }
                }
            } else {
                throw new IllegalStateException("Required value was null.");
            }
        } else {
            i11 = Integer.MAX_VALUE;
        }
        Object obj8 = pair.first;
        s8.j.e("first", obj8);
        return new j0.j(i11, c0.K((Map) obj8, linkedHashMap3));
    }

    public Bundle g(String str) {
        Bundle bundle;
        s8.j.f("key", str);
        g6.a aVar = (g6.a) this.Q;
        if (aVar.f3911g) {
            Bundle bundle2 = aVar.f3910f;
            if (bundle2 == null) {
                return null;
            }
            if (bundle2.containsKey(str)) {
                bundle = a.a.y(str, bundle2);
            } else {
                bundle = null;
            }
            bundle2.remove(str);
            if (bundle2.isEmpty()) {
                aVar.f3910f = null;
            }
            return bundle;
        }
        throw new IllegalStateException("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
    }

    public f2 h() {
        f2 f2Var = new f2();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) this.R).entrySet()) {
            s2 s2Var = (s2) entry.getValue();
            if (s2Var.f3283f && s2Var.e) {
                String str = (String) entry.getKey();
                f2Var.a(s2Var.f3279a);
                arrayList.add(str);
            }
        }
        f2.c.q("UseCaseAttachState", "Active and attached use case: " + arrayList + " for camera: " + ((String) this.Q));
        return f2Var;
    }

    public f2 i() {
        f2 f2Var = new f2();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) this.R).entrySet()) {
            s2 s2Var = (s2) entry.getValue();
            if (s2Var.e) {
                f2Var.a(s2Var.f3279a);
                arrayList.add((String) entry.getKey());
            }
        }
        f2.c.q("UseCaseAttachState", "All use case: " + arrayList + " for camera: " + ((String) this.Q));
        return f2Var;
    }

    public Collection j() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) this.R).entrySet()) {
            if (((s2) entry.getValue()).e) {
                arrayList.add(((s2) entry.getValue()).f3279a);
            }
        }
        return Collections.unmodifiableCollection(arrayList);
    }

    public Collection k() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) this.R).entrySet()) {
            if (((s2) entry.getValue()).e) {
                arrayList.add(((s2) entry.getValue()).f3280b);
            }
        }
        return Collections.unmodifiableCollection(arrayList);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [c8.g, java.lang.Object] */
    public InputMethodManager l() {
        return (InputMethodManager) this.R.getValue();
    }

    public e6.d m() {
        e6.d dVar;
        g6.a aVar = (g6.a) this.Q;
        synchronized (aVar.f3908c) {
            Iterator it = aVar.f3909d.entrySet().iterator();
            do {
                dVar = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                e6.d dVar2 = (e6.d) entry.getValue();
                if (s8.j.b(str, "androidx.lifecycle.internal.SavedStateHandlesProvider")) {
                    dVar = dVar2;
                }
            } while (dVar == null);
        }
        return dVar;
    }

    public boolean n(String str) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.R;
        if (!linkedHashMap.containsKey(str)) {
            return false;
        }
        return ((s2) linkedHashMap.get(str)).e;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.util.List, java.lang.Object, java.lang.Iterable] */
    @Override // g1.k
    public float o(float f10, float f11) {
        int i10;
        switch (this.P) {
            case 16:
                float abs = Math.abs(f11);
                l1.p h6 = ((l1.w) this.Q).h();
                int i11 = 0;
                if (!h6.f6047k.isEmpty()) {
                    ?? r12 = h6.f6047k;
                    int size = r12.size();
                    Iterator it = r12.iterator();
                    while (it.hasNext()) {
                        i11 += ((l1.q) it.next()).f6067n;
                    }
                    i11 /= size;
                }
                float f12 = abs - i11;
                if (f12 < 0.0f) {
                    f12 = 0.0f;
                }
                return Math.signum(f11) * f12;
            default:
                o1.b bVar = (o1.b) this.Q;
                int n9 = bVar.n();
                j1 j1Var = bVar.f6958p;
                int i12 = ((o1.r) j1Var.getValue()).f7014c + n9;
                if (i12 == 0) {
                    return 0.0f;
                }
                if (f10 < 0.0f) {
                    i10 = bVar.e + 1;
                } else {
                    i10 = bVar.e;
                }
                int i13 = 0;
                int l10 = f2.e.l(((int) (f11 / i12)) + i10, 0, bVar.m());
                bVar.n();
                int i14 = ((o1.r) j1Var.getValue()).f7014c;
                long j7 = i10;
                long j9 = 1;
                long j10 = j7 - j9;
                if (j10 < 0) {
                    j10 = 0;
                }
                int i15 = (int) j10;
                long j11 = j7 + j9;
                if (j11 > 2147483647L) {
                    j11 = 2147483647L;
                }
                int abs2 = Math.abs((f2.e.l(f2.e.l(l10, i15, (int) j11), 0, bVar.m()) - i10) * i12) - i12;
                if (abs2 >= 0) {
                    i13 = abs2;
                }
                if (i13 == 0) {
                    return i13;
                }
                return Math.signum(f10) * i13;
        }
    }

    public boolean p(a7.p pVar) {
        float f10 = pVar.f156a;
        if (f10 >= 0.0f) {
            e7.b bVar = (e7.b) this.Q;
            if (f10 <= bVar.P - 1) {
                float f11 = pVar.f157b;
                if (f11 > 0.0f && f11 <= bVar.Q - 1) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public AutofillId s(long j7) {
        return ((ContentCaptureSession) this.R).newAutofillId(((View) this.Q).getAutofillId(), j7);
    }

    public int t(int i10) {
        switch (this.P) {
            case 28:
                TextPaint textPaint = (TextPaint) this.R;
                CharSequence charSequence = (CharSequence) this.Q;
                return textPaint.getTextRunCursor(charSequence, 0, charSequence.length(), false, i10, 0);
        }
        do {
            i10 = ((b8.b) this.R).j(i10);
            if (i10 == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.Q).charAt(i10 - 1)));
        return i10;
    }

    @Override // b9.i
    public b9.d toInstant() {
        throw new b9.e(((String) this.Q) + " when parsing an Instant from \"" + b9.g.k(64, (String) this.R) + '\"');
    }

    public int u(int i10) {
        switch (this.P) {
            case 28:
                TextPaint textPaint = (TextPaint) this.R;
                CharSequence charSequence = (CharSequence) this.Q;
                int textRunCursor = textPaint.getTextRunCursor(charSequence, 0, charSequence.length(), false, i10, 0);
                if (textRunCursor == -1 || ((TextPaint) this.R).getTextRunCursor(charSequence, 0, charSequence.length(), false, textRunCursor, 0) == -1) {
                    return -1;
                }
                return textRunCursor;
            default:
                CharSequence charSequence2 = (CharSequence) this.Q;
                do {
                    i10 = ((b8.b) this.R).j(i10);
                    if (i10 == -1 || i10 == charSequence2.length()) {
                        return -1;
                    }
                } while (Character.isWhitespace(charSequence2.charAt(i10)));
                return i10;
        }
    }

    public void v(i5.g gVar) {
        h0.g gVar2 = (h0.g) this.R;
        a1.p1 p1Var = (a1.p1) this.Q;
        int i10 = gVar.f4835b;
        if (i10 == 0) {
            gVar2.execute(new i0.h(3, p1Var, gVar.f4834a));
        } else {
            gVar2.execute(new i5.a(p1Var, i10));
        }
    }

    public void w(Bundle bundle) {
        g6.a aVar = (g6.a) this.Q;
        e6.e eVar = aVar.f3906a;
        if (!aVar.e) {
            aVar.a();
        }
        if (eVar.g().f495c.compareTo(androidx.lifecycle.o.S) < 0) {
            if (!aVar.f3911g) {
                Bundle bundle2 = null;
                if (bundle != null && bundle.containsKey("androidx.lifecycle.BundlableSavedStateRegistry.key")) {
                    bundle2 = a.a.y("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle);
                }
                aVar.f3910f = bundle2;
                aVar.f3911g = true;
                return;
            }
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        throw new IllegalStateException(("performRestore cannot be called when owner is " + eVar.g().f495c).toString());
    }

    public void x(Bundle bundle) {
        g6.a aVar = (g6.a) this.Q;
        Bundle c10 = f2.c.c((c8.j[]) Arrays.copyOf(new c8.j[0], 0));
        Bundle bundle2 = aVar.f3910f;
        if (bundle2 != null) {
            c10.putAll(bundle2);
        }
        synchronized (aVar.f3908c) {
            for (Map.Entry entry : aVar.f3909d.entrySet()) {
                String str = (String) entry.getKey();
                Bundle a10 = ((e6.d) entry.getValue()).a();
                s8.j.f("key", str);
                c10.putBundle(str, a10);
            }
        }
        if (!c10.isEmpty()) {
            bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", c10);
        }
    }

    public int y(int i10) {
        switch (this.P) {
            case 28:
                TextPaint textPaint = (TextPaint) this.R;
                CharSequence charSequence = (CharSequence) this.Q;
                int textRunCursor = textPaint.getTextRunCursor(charSequence, 0, charSequence.length(), false, i10, 2);
                if (textRunCursor == -1 || ((TextPaint) this.R).getTextRunCursor(charSequence, 0, charSequence.length(), false, textRunCursor, 2) == -1) {
                    return -1;
                }
                return textRunCursor;
        }
        do {
            i10 = ((b8.b) this.R).k(i10);
            if (i10 == -1 || i10 == 0) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.Q).charAt(i10 - 1)));
        return i10;
    }

    public int z(int i10) {
        switch (this.P) {
            case 28:
                TextPaint textPaint = (TextPaint) this.R;
                CharSequence charSequence = (CharSequence) this.Q;
                return textPaint.getTextRunCursor(charSequence, 0, charSequence.length(), false, i10, 2);
        }
        do {
            i10 = ((b8.b) this.R).k(i10);
            if (i10 == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.Q).charAt(i10)));
        return i10;
    }

    public /* synthetic */ s(int i10, Object obj, Object obj2) {
        this.P = i10;
        this.Q = obj;
        this.R = obj2;
    }

    public s(File file) {
        bj bjVar;
        long j7;
        this.P = 9;
        String str = null;
        bj bjVar2 = new bj(e9.F1("This zip file can't be read.", new Object[0], null, null, 28));
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            if (randomAccessFile.length() <= 2147483647L) {
                MappedByteBuffer map = randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, randomAccessFile.length());
                randomAccessFile.close();
                ByteBuffer order = map.order(ByteOrder.LITTLE_ENDIAN);
                s8.j.e("order(...)", order);
                this.R = order;
                int limit = order.limit();
                if (limit > 22) {
                    int i10 = limit - 22;
                    int max = Math.max(0, limit - 70000);
                    while (i10 >= max && c(limit, this, i10) != 101010256) {
                        i10--;
                    }
                    if (i10 >= max) {
                        long b10 = b(limit, this, i10 + 10);
                        long c10 = c(limit, this, i10 + 16);
                        long j9 = 4294967295L;
                        if ((b10 == 65535 || c10 == 4294967295L) && i10 >= 20 && c(limit, this, i10 - 20) == 117853008) {
                            long d10 = d(limit, this, i10 - 12);
                            if (limit < 56) {
                                throw bjVar2;
                            }
                            if (d10 > limit - 56) {
                                throw bjVar2;
                            }
                            int i11 = (int) d10;
                            if (c(limit, this, i11) == 101075792) {
                                b10 = d(limit, this, i11 + 32);
                                c10 = d(limit, this, i11 + 48);
                            } else {
                                throw bjVar2;
                            }
                        }
                        ArrayList arrayList = new ArrayList((int) Math.min(b10, 200000L));
                        byte[] bArr = new byte[256];
                        long j10 = 0;
                        while (j10 < b10) {
                            long j11 = j9;
                            if (c10 > limit - 46) {
                                break;
                            }
                            int i12 = (int) c10;
                            if (c(limit, this, i12) != 33639248) {
                                break;
                            }
                            int b11 = b(limit, this, i12 + 28);
                            int b12 = b(limit, this, i12 + 30);
                            long c11 = c(limit, this, i12 + 20);
                            long c12 = c(limit, this, i12 + 24);
                            long c13 = c(limit, this, i12 + 42);
                            bjVar = bjVar2;
                            if (46 + c10 + b11 + b12 > limit) {
                                break;
                            }
                            bArr = bArr.length < b11 ? new byte[b11] : bArr;
                            int i13 = 0;
                            while (i13 < b11) {
                                int i14 = i13;
                                bArr[i14] = ((ByteBuffer) this.R).get(i12 + 46 + i14);
                                i13 = i14 + 1;
                            }
                            String str2 = str;
                            String str3 = new String(bArr, 0, b11, a9.b.f263a);
                            if (c11 == j11 || c12 == j11 || c13 == j11) {
                                int i15 = i12 + 46 + b11;
                                int i16 = i15 + b12;
                                while (true) {
                                    j7 = b10;
                                    int i17 = i15 + 4;
                                    if (i17 > i16) {
                                        break;
                                    }
                                    int i18 = i15;
                                    if (b(limit, this, i15) == 1) {
                                        if (c12 == j11) {
                                            c12 = d(limit, this, i17);
                                            i17 = i18 + 12;
                                        }
                                        if (c11 == j11) {
                                            c11 = d(limit, this, i17);
                                            i17 += 8;
                                        }
                                        if (c13 == j11) {
                                            c13 = d(limit, this, i17);
                                        }
                                    }
                                    i15 = b(limit, this, i18 + 2) + 4 + i18;
                                    b10 = j7;
                                }
                            } else {
                                j7 = b10;
                            }
                            long j12 = c11;
                            long j13 = c12;
                            long j14 = c13;
                            str = (str2 == null && a9.n.W(str3, '/')) ? a9.n.v0(str3, '/').concat("/") : str2;
                            if (!a9.u.J(str3, "/")) {
                                arrayList.add(new np(str3, j14, j12, j13, b(limit, this, i12 + 10)));
                            }
                            c10 += b(limit, this, i12 + 32) + b11 + 46 + b12;
                            j10++;
                            j9 = j11;
                            bjVar2 = bjVar;
                            b10 = j7;
                        }
                        bjVar = bjVar2;
                        String str4 = str;
                        if (!arrayList.isEmpty()) {
                            String str5 = str4 == null ? BuildConfig.FLAVOR : str4;
                            if (str5.length() > 0) {
                                if (!arrayList.isEmpty()) {
                                    int size = arrayList.size();
                                    int i19 = 0;
                                    while (i19 < size) {
                                        Object obj = arrayList.get(i19);
                                        i19++;
                                        if (!a9.u.R(((np) obj).f1970a, str5, false)) {
                                            break;
                                        }
                                    }
                                }
                                ArrayList arrayList2 = new ArrayList(d8.p.T(arrayList, 10));
                                int size2 = arrayList.size();
                                int i20 = 0;
                                while (i20 < size2) {
                                    Object obj2 = arrayList.get(i20);
                                    i20++;
                                    np npVar = (np) obj2;
                                    String substring = npVar.f1970a.substring(str5.length());
                                    s8.j.e("substring(...)", substring);
                                    arrayList2.add(new np(substring, npVar.f1971b, npVar.f1972c, npVar.f1973d, npVar.e));
                                }
                                arrayList = arrayList2;
                            }
                            this.Q = arrayList;
                            return;
                        }
                        throw bjVar;
                    }
                    throw bjVar2;
                }
                throw bjVar2;
            }
            throw new bj(e9.F1("This file is larger than 2 GB, that's too big to open.", new Object[0], null, null, 28));
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                f2.d.j(randomAccessFile, th);
                throw th2;
            }
        }
    }

    public s(g6.a aVar) {
        this.P = 13;
        this.Q = aVar;
        this.R = new s(12, aVar);
    }

    public s(e7.b bVar) {
        this.P = 24;
        this.Q = bVar;
        this.R = new f7.a(bVar);
    }

    public s(o1.b bVar, com.oxprobabillity.hardtack.e eVar, o1.u uVar) {
        this.P = 17;
        this.Q = bVar;
        this.R = eVar;
    }

    public s(e1 e1Var) {
        this.P = 27;
        this.Q = e1Var;
        this.R = new AtomicInteger(0);
    }

    public s(String str) {
        this.P = 14;
        this.R = new LinkedHashMap();
        this.Q = str;
    }

    public s(View view) {
        this.P = 0;
        this.Q = view;
        this.R = z.c.H(c8.h.Q, new a0.a(6, this));
    }

    public s(ContentCaptureSession contentCaptureSession, View view) {
        this.P = 2;
        this.R = contentCaptureSession;
        this.Q = view;
    }

    public s(b8.b bVar) {
        this.P = 6;
        this.R = bVar;
        this.Q = new short[768];
    }

    public s(j0 j0Var) {
        this.P = 23;
        this.Q = j0Var;
        this.R = null;
    }

    public s(ArrayList arrayList, ArrayList arrayList2) {
        this.P = 11;
        int size = arrayList.size();
        this.Q = new int[size];
        this.R = new float[size];
        for (int i10 = 0; i10 < size; i10++) {
            ((int[]) this.Q)[i10] = ((Integer) arrayList.get(i10)).intValue();
            ((float[]) this.R)[i10] = ((Float) arrayList2.get(i10)).floatValue();
        }
    }

    public s(int i10, int i11) {
        this.P = 11;
        this.Q = new int[]{i10, i11};
        this.R = new float[]{0.0f, 1.0f};
    }

    public s(int i10, int i11, int i12) {
        this.P = 11;
        this.Q = new int[]{i10, i11, i12};
        this.R = new float[]{0.0f, 0.5f, 1.0f};
    }

    public s(i2.o oVar) {
        this.P = 21;
        this.R = oVar;
        this.Q = new l6(1, oVar);
    }

    public s(String str, String str2) {
        this.P = 5;
        s8.j.f("error", str);
        this.Q = str;
        this.R = str2;
    }

    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Object, a7.i] */
    public s(int i10) {
        this.P = i10;
        switch (i10) {
            case Logger.INFO /* 4 */:
                this.Q = new ArrayList();
                this.R = new ArrayList();
                return;
            case 7:
                this.Q = q(1050.0d);
                this.R = q(1600.0d);
                return;
            case 8:
                ?? obj = new Object();
                obj.c(c0.I(new c8.j(a7.d.Q, z.c.J(a7.a.f131a0)), new c8.j(a7.d.R, Boolean.TRUE)));
                this.Q = obj;
                this.R = new byte[0];
                return;
            case j1.d.f4950h /* 15 */:
                this.Q = new s3.d(0);
                this.R = new s3.d(0);
                return;
            case 18:
                this.Q = new LinkedHashMap();
                this.R = new LinkedHashMap();
                return;
            case 26:
                this.Q = new h0();
                this.R = new h0();
                return;
            default:
                return;
        }
    }
}
