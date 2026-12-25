package z;

import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseArray;
import b1.e2;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s {

    /* renamed from: r, reason: collision with root package name */
    public static final Object f10544r = new Object();

    /* renamed from: s, reason: collision with root package name */
    public static final SparseArray f10545s = new SparseArray();

    /* renamed from: c, reason: collision with root package name */
    public final u f10548c;

    /* renamed from: d, reason: collision with root package name */
    public final Executor f10549d;
    public final Handler e;

    /* renamed from: f, reason: collision with root package name */
    public final HandlerThread f10550f;

    /* renamed from: g, reason: collision with root package name */
    public s.m f10551g;

    /* renamed from: h, reason: collision with root package name */
    public s.g0 f10552h;

    /* renamed from: i, reason: collision with root package name */
    public s.j0 f10553i;

    /* renamed from: j, reason: collision with root package name */
    public b2.s f10554j;

    /* renamed from: k, reason: collision with root package name */
    public e2 f10555k;

    /* renamed from: l, reason: collision with root package name */
    public final g1 f10556l;

    /* renamed from: m, reason: collision with root package name */
    public final z4.l f10557m;

    /* renamed from: n, reason: collision with root package name */
    public final f0.f0 f10558n;

    /* renamed from: o, reason: collision with root package name */
    public int f10559o;

    /* renamed from: q, reason: collision with root package name */
    public final Integer f10561q;

    /* renamed from: a, reason: collision with root package name */
    public final f0.j0 f10546a = new f0.j0();

    /* renamed from: b, reason: collision with root package name */
    public final Object f10547b = new Object();

    /* renamed from: p, reason: collision with root package name */
    public q6.a f10560p = i0.k.R;

    /* JADX WARN: Code restructure failed: missing block: B:87:0x024e, code lost:
    
        r5 = r1;
        r1 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public s(android.content.Context r9, t0.d r10) {
        /*
            Method dump skipped, instructions count: 612
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z.s.<init>(android.content.Context, t0.d):void");
    }

    public static void a(Integer num) {
        synchronized (f10544r) {
            try {
                if (num == null) {
                    return;
                }
                SparseArray sparseArray = f10545s;
                int intValue = ((Integer) sparseArray.get(num.intValue())).intValue() - 1;
                if (intValue == 0) {
                    sparseArray.remove(num.intValue());
                } else {
                    sparseArray.put(num.intValue(), Integer.valueOf(intValue));
                }
                b();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void b() {
        SparseArray sparseArray = f10545s;
        if (sparseArray.size() == 0) {
            f2.c.f3489g = 3;
            return;
        }
        if (sparseArray.get(3) != null) {
            f2.c.f3489g = 3;
            return;
        }
        if (sparseArray.get(4) != null) {
            f2.c.f3489g = 4;
        } else if (sparseArray.get(5) != null) {
            f2.c.f3489g = 5;
        } else if (sparseArray.get(6) != null) {
            f2.c.f3489g = 6;
        }
    }
}
