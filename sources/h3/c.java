package h3;

import a8.u0;
import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import com.github.luben.zstd.BuildConfig;
import d2.s1;
import f3.b0;
import f3.r;
import i0.m;
import j1.g2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import k2.j1;
import k2.u2;
import l.n;
import l.s;
import l1.p;
import l1.w;
import l5.a1;
import l5.z0;
import m.k0;
import m.l;
import n1.n0;
import n1.o0;
import r3.u;
import r3.v;
import w2.q;
import y3.t;
import z4.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class c implements j, i0.a, kb.c, k0, n, l, ja.a {
    public final /* synthetic */ int P;
    public Object Q;

    public /* synthetic */ c(int i10, Object obj) {
        this.P = i10;
        this.Q = obj;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public static java.util.ArrayList p(h3.c r22, java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 924
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h3.c.p(h3.c, java.lang.String):java.util.ArrayList");
    }

    public static n0 v(c cVar, int i10) {
        r8.c cVar2;
        w wVar = (w) cVar.Q;
        w2.f e = q.e();
        if (e != null) {
            cVar2 = e.e();
        } else {
            cVar2 = null;
        }
        r8.c cVar3 = cVar2;
        w2.f h6 = q.h(e);
        try {
            p pVar = (p) wVar.f6088f.getValue();
            q.k(e, h6, cVar3);
            return wVar.f6098p.a(i10, pVar.f6046j, wVar.f6087d, new g2(i10, pVar));
        } catch (Throwable th) {
            q.k(e, h6, cVar3);
            throw th;
        }
    }

    @Override // l.n
    public void a(l.i iVar, boolean z3) {
        if (iVar instanceof s) {
            ((s) iVar).f5985w.j().c(false);
        }
        n nVar = ((m.i) this.Q).T;
        if (nVar != null) {
            nVar.a(iVar, z3);
        }
    }

    @Override // i0.a
    /* renamed from: apply */
    public q6.a mo0apply(Object obj) {
        return i0.i.c(((p.a) this.Q).apply(obj));
    }

    @Override // z4.j
    public Object b(z4.i iVar) {
        boolean z3;
        boolean z10;
        switch (this.P) {
            case BuildConfig.VERSION_CODE /* 1 */:
                i0.d dVar = (i0.d) this.Q;
                if (dVar.Q == null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                f2.c.m("The result can only set once!", z3);
                dVar.Q = iVar;
                return "FutureChain[" + dVar + "]";
            default:
                m mVar = (m) this.Q;
                if (mVar.U == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                f2.c.m("The result can only set once!", z10);
                mVar.U = iVar;
                return "ListFuture[" + this + "]";
        }
    }

    @Override // m.k0
    public void c(l.i iVar, l.j jVar) {
        l.f fVar = (l.f) this.Q;
        Handler handler = fVar.U;
        l.e eVar = null;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = fVar.W;
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 < size) {
                if (iVar == ((l.e) arrayList.get(i10)).f5903b) {
                    break;
                } else {
                    i10++;
                }
            } else {
                i10 = -1;
                break;
            }
        }
        if (i10 == -1) {
            return;
        }
        int i11 = i10 + 1;
        if (i11 < arrayList.size()) {
            eVar = (l.e) arrayList.get(i11);
        }
        handler.postAtTime(new l.d(this, eVar, jVar, iVar), iVar, SystemClock.uptimeMillis() + 200);
    }

    @Override // l.n
    public boolean d(l.i iVar) {
        m.i iVar2 = (m.i) this.Q;
        if (iVar == null) {
            return false;
        }
        ((s) iVar).f5986x.getClass();
        iVar2.getClass();
        n nVar = iVar2.T;
        if (nVar == null) {
            return false;
        }
        return nVar.d(iVar);
    }

    @Override // m.k0
    public void e(l.i iVar, MenuItem menuItem) {
        ((l.f) this.Q).U.removeCallbacksAndMessages(iVar);
    }

    public void g(f2.f fVar, byte[] bArr) {
        ((ra.h) this.Q).M((ra.i) fVar, bArr);
    }

    public m5.d h(int i10) {
        return null;
    }

    public void i() {
        ((k2.w) this.Q).getClass();
    }

    public m5.d j(int i10) {
        return null;
    }

    public int k() {
        return 32;
    }

    public u2 l() {
        u5.h a10 = u5.h.a();
        if (a10.c() == 1) {
            return new q4.j(true);
        }
        j1 x10 = k2.s.x(Boolean.FALSE);
        q4.f fVar = new q4.f(x10, this);
        a10.f8693a.writeLock().lock();
        try {
            if (a10.f8695c != 1 && a10.f8695c != 2) {
                a10.f8694b.add(fVar);
                a10.f8693a.writeLock().unlock();
                return x10;
            }
            a10.f8696d.post(new i5.a(Arrays.asList(fVar), a10.f8695c, null));
            a10.f8693a.writeLock().unlock();
            return x10;
        } catch (Throwable th) {
            a10.f8693a.writeLock().unlock();
            throw th;
        }
    }

    public void m() {
        View view = (View) this.Q;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public void n(f2.f fVar) {
        this.Q = (ra.h) fVar;
        ((ja.d) ja.f.f5500c.get()).getClass();
    }

    public void o(float f10, float f11, float f12, float f13) {
        boolean z3;
        u0 u0Var = (u0) this.Q;
        r n9 = u0Var.n();
        float intBitsToFloat = Float.intBitsToFloat((int) (u0Var.u() >> 32)) - (f12 + f10);
        float intBitsToFloat2 = Float.intBitsToFloat((int) (u0Var.u() & 4294967295L)) - (f13 + f11);
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
        if (Float.intBitsToFloat((int) (floatToRawIntBits >> 32)) >= 0.0f && Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L)) >= 0.0f) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            b0.a("Width and height must be greater than or equal to zero");
        }
        u0Var.O(floatToRawIntBits);
        n9.i(f10, f11);
    }

    public boolean q(int i10, int i11, Bundle bundle) {
        return false;
    }

    public s1 r(l0.a aVar, t tVar) {
        long j7;
        boolean z3;
        long D;
        y0.q qVar = (y0.q) this.Q;
        List list = (List) aVar.Q;
        y0.q qVar2 = new y0.q(list.size());
        int size = list.size();
        int i10 = 0;
        while (i10 < size) {
            r3.w wVar = (r3.w) list.get(i10);
            long j9 = wVar.f7950a;
            v vVar = (v) qVar.a(j9);
            if (vVar == null) {
                j7 = wVar.f7951b;
                D = wVar.f7953d;
                z3 = false;
            } else {
                long j10 = vVar.f7947a;
                j7 = j10;
                z3 = vVar.f7949c;
                D = tVar.D(vVar.f7948b);
            }
            long j11 = wVar.f7950a;
            int i11 = i10;
            List list2 = list;
            int i12 = size;
            qVar2.c(j11, new u(j11, wVar.f7951b, wVar.f7953d, wVar.e, wVar.f7954f, j7, D, z3, wVar.f7955g, wVar.f7957i, wVar.f7958j, wVar.f7959k));
            boolean z10 = wVar.e;
            if (z10) {
                qVar.c(j9, new v(wVar.f7951b, wVar.f7952c, z10));
            } else {
                qVar.d(j9);
            }
            i10 = i11 + 1;
            list = list2;
            size = i12;
        }
        return new s1(qVar2, aVar);
    }

    public void s(float f10, long j7) {
        r n9 = ((u0) this.Q).n();
        int i10 = (int) (j7 >> 32);
        int i11 = (int) (j7 & 4294967295L);
        n9.i(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11));
        n9.e(f10);
        n9.i(-Float.intBitsToFloat(i10), -Float.intBitsToFloat(i11));
    }

    public void t(float f10, float f11, long j7) {
        r n9 = ((u0) this.Q).n();
        int i10 = (int) (j7 >> 32);
        int i11 = (int) (j7 & 4294967295L);
        n9.i(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11));
        n9.c(f10, f11);
        n9.i(-Float.intBitsToFloat(i10), -Float.intBitsToFloat(i11));
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, s8.s] */
    public ArrayList u(int i10) {
        r8.c cVar;
        m1.n nVar;
        ArrayList arrayList = new ArrayList();
        m1.v vVar = (m1.v) this.Q;
        w2.f e = q.e();
        if (e != null) {
            cVar = e.e();
        } else {
            cVar = null;
        }
        w2.f h6 = q.h(e);
        try {
            if (vVar.f6543b) {
                nVar = vVar.f6544c;
            } else {
                nVar = (m1.n) vVar.e.getValue();
            }
            m1.n nVar2 = nVar;
            if (nVar2 != null) {
                ?? obj = new Object();
                obj.P = 1;
                List list = (List) nVar2.f6506k.g(Integer.valueOf(i10));
                int size = list.size();
                int i11 = 0;
                s8.s sVar = obj;
                while (i11 < size) {
                    c8.j jVar = (c8.j) list.get(i11);
                    o0 o0Var = vVar.f6555o;
                    int intValue = ((Number) jVar.P).intValue();
                    long j7 = ((u4.a) jVar.Q).f8670a;
                    l0.a aVar = m1.v.f6541w;
                    s8.s sVar2 = sVar;
                    arrayList.add(o0Var.a(intValue, j7, false, new b1.a((ArrayList) null, sVar2, list, i10, nVar2)));
                    i11++;
                    sVar = sVar2;
                }
            }
            q.k(e, h6, cVar);
            return arrayList;
        } catch (Throwable th) {
            q.k(e, h6, cVar);
            throw th;
        }
    }

    public void w() {
        View view;
        View view2 = (View) this.Q;
        if (view2 != null) {
            if (!view2.isInEditMode() && !view2.onCheckIsTextEditor()) {
                view = view2.getRootView().findFocus();
            } else {
                view2.requestFocus();
                view = view2;
            }
            if (view == null) {
                view = view2.getRootView().findViewById(R.id.content);
            }
            if (view != null && view.hasWindowFocus()) {
                view.post(new a3.a(16, view));
            }
        }
    }

    public void x(float f10, float f11) {
        ((u0) this.Q).n().i(f10, f11);
    }

    public /* synthetic */ c(int i10, boolean z3) {
        this.P = i10;
    }

    public c(byte[] bArr, int i10) {
        this.P = 29;
        byte[] bArr2 = new byte[i10];
        this.Q = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, i10);
    }

    public c(int i10) {
        this.P = i10;
        switch (i10) {
            case 21:
                this.Q = new m5.e(this);
                return;
            case 28:
                this.Q = new y0.q((Object) null);
                return;
            default:
                this.Q = new e0.g(20);
                return;
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [h3.c, l5.m, java.lang.Object] */
    public c(View view) {
        this.P = 13;
        if (Build.VERSION.SDK_INT >= 30) {
            ?? cVar = new c(12, view);
            cVar.R = view;
            this.Q = cVar;
            return;
        }
        this.Q = new c(12, view);
    }

    public c(b.c cVar) {
        this.P = 11;
        this.Q = new CopyOnWriteArrayList();
        new HashMap();
    }

    public c(Window window, View view) {
        this.P = 14;
        c cVar = new c(view);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 35) {
            this.Q = new a1(window, cVar);
        } else if (i10 >= 30) {
            this.Q = new a1(window, cVar);
        } else {
            this.Q = new z0(window, cVar);
        }
    }

    public c(org.maplibre.android.location.u uVar) {
        this.P = 25;
        this.Q = new WeakReference(uVar);
    }

    public void f(int i10, m5.d dVar, String str, Bundle bundle) {
    }
}
