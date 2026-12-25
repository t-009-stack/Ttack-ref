package com.oxprobabillity.hardtack;

import android.R;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.n;
import androidx.lifecycle.t;
import b.k;
import b.y;
import java.util.LinkedHashMap;
import java.util.Locale;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class MainActivity extends b.l {

    /* renamed from: k0, reason: collision with root package name */
    public static MainActivity f1420k0;

    /* renamed from: i0, reason: collision with root package name */
    public b1.f1 f1421i0;

    /* renamed from: j0, reason: collision with root package name */
    public final f.f f1422j0;

    public MainActivity() {
        final g.b bVar = new g.b(1);
        final b.y yVar = new b.y(2, this);
        final b.k kVar = this.X;
        s8.j.f("registry", kVar);
        final String str = "activity_rq#" + this.W.getAndIncrement();
        LinkedHashMap linkedHashMap = kVar.f533c;
        s8.j.f("key", str);
        androidx.lifecycle.v vVar = this.P;
        if (vVar.f495c.compareTo(androidx.lifecycle.o.S) < 0) {
            kVar.c(str);
            f.e eVar = (f.e) linkedHashMap.get(str);
            eVar = eVar == null ? new f.e(vVar) : eVar;
            androidx.lifecycle.r rVar = new androidx.lifecycle.r() { // from class: f.b
                @Override // androidx.lifecycle.r
                public final void g(t tVar, n nVar) {
                    n nVar2 = n.ON_START;
                    k kVar2 = k.this;
                    String str2 = str;
                    if (nVar2 == nVar) {
                        LinkedHashMap linkedHashMap2 = kVar2.e;
                        Bundle bundle = kVar2.f536g;
                        LinkedHashMap linkedHashMap3 = kVar2.f535f;
                        y yVar2 = yVar;
                        g.b bVar2 = bVar;
                        linkedHashMap2.put(str2, new d(yVar2, bVar2));
                        if (linkedHashMap3.containsKey(str2)) {
                            Object obj = linkedHashMap3.get(str2);
                            linkedHashMap3.remove(str2);
                            yVar2.e(obj);
                        }
                        a aVar = (a) f2.b.l(str2, bundle);
                        if (aVar != null) {
                            bundle.remove(str2);
                            yVar2.e(bVar2.K(aVar.Q, aVar.P));
                            return;
                        }
                        return;
                    }
                    if (n.ON_STOP == nVar) {
                        kVar2.e.remove(str2);
                    } else if (n.ON_DESTROY == nVar) {
                        kVar2.d(str2);
                    }
                }
            };
            eVar.f3118a.a(rVar);
            eVar.f3119b.add(rVar);
            linkedHashMap.put(str, eVar);
            this.f1422j0 = new f.f(kVar, str, bVar, 0);
            return;
        }
        throw new IllegalStateException(("LifecycleOwner " + this + " is attempting to register while current state is " + vVar.f495c + ". LifecycleOwners must call register before they are STARTED.").toString());
    }

    public static void j(Intent intent) {
        String str;
        sn snVar;
        jn jnVar;
        String stringExtra = intent.getStringExtra("show");
        if (stringExtra != null) {
            if (a9.u.R(stringExtra, "chat:", false)) {
                h2 h2Var = h2.f1698a;
                String X = a9.n.X(5, stringExtra);
                h2.j();
                k2.j1 j1Var = rk.f2143a;
                jn jnVar2 = jn.R;
                rk.d(jnVar2);
                Object obj = rk.f2144b.get(jnVar2);
                s8.j.c(obj);
                om omVar = (om) obj;
                omVar.c();
                omVar.b(new jh(sn.f2192l0));
                omVar.b(new pg(X));
            } else if (!stringExtra.equals("chat") && !stringExtra.equals("beacon")) {
                if (stringExtra.equals("library")) {
                    k2.j1 j1Var2 = rk.f2143a;
                    jnVar = jn.S;
                } else if (stringExtra.equals("map")) {
                    k2.j1 j1Var3 = rk.f2143a;
                    jnVar = jn.T;
                }
                rk.d(jnVar);
            } else {
                k2.j1 j1Var4 = rk.f2143a;
                jn jnVar3 = jn.R;
                rk.d(jnVar3);
                Object obj2 = rk.f2144b.get(jnVar3);
                s8.j.c(obj2);
                om omVar2 = (om) obj2;
                omVar2.c();
                if (stringExtra.equals("chat")) {
                    snVar = sn.f2192l0;
                } else {
                    snVar = sn.f2193m0;
                }
                omVar2.b(new jh(snVar));
            }
        }
        Uri data = intent.getData();
        if (data != null) {
            h2 h2Var2 = h2.f1698a;
            String scheme = data.getScheme();
            h8.c cVar = null;
            if (scheme != null) {
                str = scheme.toLowerCase(Locale.ROOT);
                s8.j.e("toLowerCase(...)", str);
            } else {
                str = null;
            }
            if (!s8.j.b(str, "hardtack")) {
                if (s8.j.b(data.getScheme(), "content")) {
                    d9.z.r(h7.f1718b, null, null, new b2.c(data, cVar, 9), 3);
                    return;
                }
                return;
            }
            byte[] bArr = a8.c.f159g;
            String uri = data.toString();
            s8.j.e("toString(...)", uri);
            a8.c e = ca.k.e(uri);
            if (e != null) {
                h2.f1707k.setValue(e);
                LinkedHashMap linkedHashMap = rk.f2144b;
                jn jnVar4 = jn.R;
                Object obj3 = linkedHashMap.get(jnVar4);
                s8.j.c(obj3);
                om omVar3 = (om) obj3;
                if (rk.a() != jnVar4 || !s8.j.b(((m8) d8.o.o0(omVar3.f2024c)).f1914a, new jh(sn.f2192l0))) {
                    rk.d(jnVar4);
                    omVar3.c();
                    omVar3.b(new jh(sn.f2192l0));
                    return;
                }
                return;
            }
            k2.j1 j1Var5 = rk.f2143a;
            rk.c(e9.F1("That isn't a Hardtack code", new Object[0], null, null, 28));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // b.l, android.app.Activity
    public final void onCreate(Bundle bundle) {
        y3.d1 d1Var;
        b.r rVar;
        super.onCreate(bundle);
        f1420k0 = this;
        int i10 = 1;
        a8.g gVar = new a8.g(i10);
        b.e0 e0Var = new b.e0(0, 0, gVar);
        int i11 = b.o.f546a;
        int i12 = b.o.f547b;
        a8.g gVar2 = new a8.g(i10);
        b.e0 e0Var2 = new b.e0(i11, i12, gVar2);
        View decorView = getWindow().getDecorView();
        s8.j.e("getDecorView(...)", decorView);
        Resources resources = decorView.getResources();
        s8.j.e("getResources(...)", resources);
        boolean booleanValue = ((Boolean) gVar.g(resources)).booleanValue();
        Resources resources2 = decorView.getResources();
        s8.j.e("getResources(...)", resources2);
        boolean booleanValue2 = ((Boolean) gVar2.g(resources2)).booleanValue();
        b.r rVar2 = b.o.f548c;
        b.r rVar3 = rVar2;
        if (rVar2 == null) {
            int i13 = Build.VERSION.SDK_INT;
            if (i13 >= 35) {
                rVar = new Object();
            } else if (i13 >= 30) {
                rVar = new Object();
            } else {
                rVar = new Object();
            }
            b.o.f548c = rVar;
            rVar3 = rVar;
        }
        Window window = getWindow();
        s8.j.e("getWindow(...)", window);
        rVar3.a(e0Var, e0Var2, window, decorView, booleanValue, booleanValue2);
        Window window2 = getWindow();
        s8.j.e("getWindow(...)", window2);
        rVar3.b(window2);
        getWindow().setNavigationBarContrastEnforced(false);
        if (bundle == null) {
            Intent intent = getIntent();
            s8.j.e("getIntent(...)", intent);
            j(intent);
        }
        s2.d dVar = new s2.d(new a9.v(12, this), true, 1034155210);
        ViewGroup.LayoutParams layoutParams = c.g.f1167a;
        View childAt = ((ViewGroup) getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
        if (childAt instanceof y3.d1) {
            d1Var = (y3.d1) childAt;
        } else {
            d1Var = null;
        }
        if (d1Var != null) {
            d1Var.setParentCompositionContext(null);
            d1Var.setContent(dVar);
            return;
        }
        y3.d1 d1Var2 = new y3.d1(this);
        d1Var2.setParentCompositionContext(null);
        d1Var2.setContent(dVar);
        View decorView2 = getWindow().getDecorView();
        if (androidx.lifecycle.m0.d(decorView2) == null) {
            androidx.lifecycle.m0.g(decorView2, this);
        }
        if (androidx.lifecycle.m0.e(decorView2) == null) {
            decorView2.setTag(2131296492, this);
        }
        if (d8.h0.e(decorView2) == null) {
            decorView2.setTag(2131296491, this);
        }
        setContentView(d1Var2, c.g.f1167a);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        if (f1420k0 == this) {
            f1420k0 = null;
        }
        super.onDestroy();
    }

    @Override // b.l, android.app.Activity
    public final void onNewIntent(Intent intent) {
        s8.j.f("i", intent);
        super.onNewIntent(intent);
        j(intent);
    }

    @Override // android.app.Activity
    public final void onStart() {
        Object d10;
        d9.p1 p1Var;
        super.onStart();
        f1420k0 = this;
        h8.c cVar = null;
        ui.p(null);
        nb nbVar = nb.f1948a;
        nb.m();
        wc.f2330a.l();
        h2 h2Var = h2.f1698a;
        h2.m(true);
        b8 b8Var = b8.f1465a;
        b8.r();
        if (((xo) zo.f2449b.getValue()) == xo.R) {
            try {
                d10 = Boolean.valueOf(h7.g().getPackageManager().canRequestPackageInstalls());
            } catch (Throwable th) {
                d10 = za.b.d(th);
            }
            Object obj = Boolean.FALSE;
            if (d10 instanceof c8.l) {
                d10 = obj;
            }
            if (((Boolean) d10).booleanValue()) {
                zo.e();
            }
        }
        k2.j1 j1Var = zo.f2448a;
        long currentTimeMillis = System.currentTimeMillis();
        uk.f2252a.getClass();
        if (Math.abs(currentTimeMillis - ((Number) uk.K.u(uk.f2253b[34])).longValue()) > 43200000 && ((p1Var = zo.e) == null || !p1Var.c())) {
            zo.e = d9.z.r(h7.f1718b, null, null, new b2.c(cVar, cVar, 14), 3);
        }
        pk.a();
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        h2 h2Var = h2.f1698a;
        h2.m(false);
    }
}
