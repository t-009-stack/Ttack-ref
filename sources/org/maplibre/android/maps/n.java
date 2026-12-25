package org.maplibre.android.maps;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.os.Handler;
import android.os.Looper;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final m0 f7404a;

    /* renamed from: b, reason: collision with root package name */
    public final h0 f7405b;

    /* renamed from: c, reason: collision with root package name */
    public final n0 f7406c;

    /* renamed from: d, reason: collision with root package name */
    public final b f7407d;
    public final d e;

    /* renamed from: m, reason: collision with root package name */
    public PointF f7415m;

    /* renamed from: o, reason: collision with root package name */
    public gb.a f7417o;

    /* renamed from: p, reason: collision with root package name */
    public ValueAnimator f7418p;

    /* renamed from: q, reason: collision with root package name */
    public ValueAnimator f7419q;

    /* renamed from: t, reason: collision with root package name */
    public boolean f7422t;

    /* renamed from: f, reason: collision with root package name */
    public final CopyOnWriteArrayList f7408f = new CopyOnWriteArrayList();

    /* renamed from: g, reason: collision with root package name */
    public final CopyOnWriteArrayList f7409g = new CopyOnWriteArrayList();

    /* renamed from: h, reason: collision with root package name */
    public final CopyOnWriteArrayList f7410h = new CopyOnWriteArrayList();

    /* renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArrayList f7411i = new CopyOnWriteArrayList();

    /* renamed from: j, reason: collision with root package name */
    public final CopyOnWriteArrayList f7412j = new CopyOnWriteArrayList();

    /* renamed from: k, reason: collision with root package name */
    public final CopyOnWriteArrayList f7413k = new CopyOnWriteArrayList();

    /* renamed from: l, reason: collision with root package name */
    public final CopyOnWriteArrayList f7414l = new CopyOnWriteArrayList();

    /* renamed from: n, reason: collision with root package name */
    public PointF f7416n = new PointF();

    /* renamed from: r, reason: collision with root package name */
    public final ArrayList f7420r = new ArrayList();

    /* renamed from: s, reason: collision with root package name */
    public final Handler f7421s = new Handler(Looper.getMainLooper());

    /* renamed from: u, reason: collision with root package name */
    public final z f7423u = new z(1, this);

    public n(Context context, m0 m0Var, h0 h0Var, n0 n0Var, b bVar, d dVar) {
        this.f7407d = bVar;
        this.f7404a = m0Var;
        this.f7405b = h0Var;
        this.f7406c = n0Var;
        this.e = dVar;
        if (context != null) {
            e(new gb.a(context));
            d(context);
        }
    }

    public final void a() {
        this.f7421s.removeCallbacksAndMessages(null);
        this.f7420r.clear();
        ValueAnimator valueAnimator = this.f7418p;
        if (valueAnimator != null && valueAnimator.isStarted()) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.f7419q;
        if (valueAnimator2 != null && valueAnimator2.isStarted()) {
            valueAnimator2.cancel();
        }
        c();
    }

    public final ValueAnimator b(double d10, double d11, PointF pointF, long j7) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat((float) d10, (float) (d10 + d11));
        ofFloat.setDuration(j7);
        ofFloat.setInterpolator(new DecelerateInterpolator());
        ofFloat.addUpdateListener(new h(this, pointF, 1));
        ofFloat.addListener(new m.b(2, this));
        return ofFloat;
    }

    public final void c() {
        if (f()) {
            this.f7404a.g();
            this.e.b();
        }
    }

    public final void d(Context context) {
        l lVar = new l(this, context.getResources().getDimension(2131099743));
        g gVar = new g(this);
        j jVar = new j(this, context.getResources().getDimension(2131099748), context.getResources().getDimension(2131099759), context.getResources().getDimension(2131099755), context.getResources().getDimension(2131099760));
        i iVar = new i(this, context.getResources().getDimension(2131099758), context.getResources().getDimension(2131099748), context.getResources().getDimension(2131099747), context.getResources().getDimension(2131099756), context.getResources().getDimension(2131099743));
        k kVar = new k(this);
        m mVar = new m(this);
        gb.a aVar = this.f7417o;
        ((gb.o) aVar.f3944c).f3955h = lVar;
        ((gb.d) aVar.f3948h).f3955h = gVar;
        ((gb.q) aVar.f3945d).f3955h = jVar;
        ((gb.j) aVar.e).f3955h = iVar;
        ((gb.k) aVar.f3946f).f3955h = kVar;
        ((gb.g) aVar.f3947g).f3955h = mVar;
    }

    public final void e(gb.a aVar) {
        HashSet hashSet = new HashSet();
        hashSet.add(3);
        hashSet.add(1);
        HashSet hashSet2 = new HashSet();
        hashSet2.add(3);
        hashSet2.add(2);
        HashSet hashSet3 = new HashSet();
        hashSet3.add(1);
        hashSet3.add(6);
        aVar.getClass();
        List asList = Arrays.asList(hashSet, hashSet2, hashSet3);
        ArrayList arrayList = (ArrayList) aVar.f3942a;
        arrayList.clear();
        arrayList.addAll(asList);
        ((gb.j) aVar.e).f3988v = 3.0f;
        gb.d dVar = (gb.d) aVar.f3948h;
        dVar.f3963y = dVar.f3949a.getResources().getDimension(2131099757);
        this.f7417o = aVar;
    }

    public final boolean f() {
        n0 n0Var = this.f7406c;
        if (!n0Var.f7436n || !((gb.d) this.f7417o.f3948h).f3982q) {
            if (!n0Var.f7435m || !((gb.q) this.f7417o.f3945d).f3982q) {
                if (!n0Var.f7433k || !((gb.j) this.f7417o.e).f3982q) {
                    if (n0Var.f7434l && ((gb.k) this.f7417o.f3946f).f3982q) {
                        return false;
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void g(ValueAnimator valueAnimator) {
        this.f7420r.add(valueAnimator);
        Handler handler = this.f7421s;
        handler.removeCallbacksAndMessages(null);
        handler.postDelayed(this.f7423u, 150L);
    }

    public final void h(boolean z3, PointF pointF, boolean z10) {
        double d10;
        ValueAnimator valueAnimator = this.f7418p;
        if (valueAnimator != null && valueAnimator.isStarted()) {
            valueAnimator.cancel();
        }
        double e = this.f7404a.e();
        if (z3) {
            d10 = 1.0d;
        } else {
            d10 = -1.0d;
        }
        ValueAnimator b10 = b(e, d10, pointF, 300L);
        this.f7418p = b10;
        if (z10) {
            b10.start();
        } else {
            g(b10);
        }
    }
}
