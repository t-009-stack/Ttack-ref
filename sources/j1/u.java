package j1;

import android.view.View;
import com.github.luben.zstd.BuildConfig;
import java.util.WeakHashMap;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u implements g {

    /* renamed from: b, reason: collision with root package name */
    public static final u f5059b = new u(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5060a;

    public /* synthetic */ u(int i10) {
        this.f5060a = i10;
    }

    public static final b c(int i10, String str) {
        WeakHashMap weakHashMap = f2.f4969w;
        return new b(i10, str);
    }

    public static final d2 d(int i10, String str) {
        WeakHashMap weakHashMap = f2.f4969w;
        return new d2(new w0(0, 0, 0, 0), str);
    }

    public static f2 f(k2.r rVar) {
        View view = (View) rVar.k(y3.k0.f9749f);
        f2 g5 = g(view);
        boolean i10 = rVar.i(g5) | rVar.i(view);
        Object Q = rVar.Q();
        if (i10 || Q == k2.m.f5607a) {
            Q = new d2.d0(19, g5, view);
            rVar.m0(Q);
        }
        k2.s.d(g5, (r8.c) Q, rVar);
        return g5;
    }

    public static f2 g(View view) {
        f2 f2Var;
        WeakHashMap weakHashMap = f2.f4969w;
        synchronized (weakHashMap) {
            try {
                Object obj = weakHashMap.get(view);
                if (obj == null) {
                    obj = new f2(view);
                    weakHashMap.put(view, obj);
                }
                f2Var = (f2) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        return f2Var;
    }

    @Override // j1.g
    public void b(u4.c cVar, int i10, int[] iArr, u4.m mVar, int[] iArr2) {
        switch (this.f5060a) {
            case BuildConfig.VERSION_CODE /* 1 */:
                j.b(iArr, iArr2, false);
                return;
            case Logger.VERBOSE /* 2 */:
                j.c(i10, iArr, iArr2, false);
                return;
            case Logger.DEBUG /* 3 */:
                if (mVar == u4.m.P) {
                    j.c(i10, iArr, iArr2, false);
                    return;
                } else {
                    j.b(iArr, iArr2, true);
                    return;
                }
            default:
                if (mVar == u4.m.P) {
                    j.b(iArr, iArr2, false);
                    return;
                } else {
                    j.c(i10, iArr, iArr2, true);
                    return;
                }
        }
    }

    public y2.r e(y2.r rVar, y2.j jVar) {
        return rVar.e(new m(jVar));
    }

    public String toString() {
        switch (this.f5060a) {
            case BuildConfig.VERSION_CODE /* 1 */:
                return "AbsoluteArrangement#Left";
            case Logger.VERBOSE /* 2 */:
                return "AbsoluteArrangement#Right";
            case Logger.DEBUG /* 3 */:
                return "Arrangement#End";
            case Logger.INFO /* 4 */:
                return "Arrangement#Start";
            default:
                return super.toString();
        }
    }
}
