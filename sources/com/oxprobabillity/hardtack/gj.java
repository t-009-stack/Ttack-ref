package com.oxprobabillity.hardtack;

import android.R;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.net.Uri;
import android.view.ContextThemeWrapper;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.github.luben.zstd.BuildConfig;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class gj implements AutoCloseable {
    public final String P;
    public final MutableContextWrapper Q;
    public final WebView R;
    public final k2.j1 S;
    public final k2.j1 T;
    public final k2.j1 U;
    public final k2.j1 V;
    public final k2.j1 W;
    public final k2.j1 X;
    public final k2.j1 Y;
    public volatile String Z;

    /* renamed from: a0, reason: collision with root package name */
    public r8.a f1675a0;

    public gj(String str, String str2) {
        s8.j.f("module", str);
        this.P = str;
        Context context = MainActivity.f1420k0;
        MutableContextWrapper mutableContextWrapper = new MutableContextWrapper(new ContextThemeWrapper(context == null ? h7.g() : context, R.style.Theme.Material.Light.NoActionBar));
        this.Q = mutableContextWrapper;
        WebView webView = new WebView(mutableContextWrapper);
        this.R = webView;
        this.S = k2.s.x(BuildConfig.FLAVOR);
        this.T = k2.s.x(BuildConfig.FLAVOR);
        Boolean bool = Boolean.FALSE;
        this.U = k2.s.x(bool);
        this.V = k2.s.x(bool);
        this.W = k2.s.x(bool);
        this.X = k2.s.x(null);
        this.Y = k2.s.x(null);
        this.Z = BuildConfig.FLAVOR;
        webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(false);
        settings.setBlockNetworkLoads(true);
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        settings.setCacheMode(2);
        settings.setGeolocationEnabled(false);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setMediaPlaybackRequiresUserGesture(true);
        settings.setSupportMultipleWindows(true);
        uk.f2252a.getClass();
        settings.setTextZoom((int) (uk.j() * 100));
        webView.setVerticalScrollBarEnabled(true);
        webView.setWebViewClient(new dj(this, 1));
        webView.setWebChromeClient(new ej(this));
        webView.setFindListener(new WebView.FindListener() { // from class: com.oxprobabillity.hardtack.cj
            @Override // android.webkit.WebView.FindListener
            public final void onFindResultReceived(int i10, int i11, boolean z3) {
                int i12;
                if (i11 == 0) {
                    i12 = 0;
                } else {
                    i12 = i10 + 1;
                }
                gj.this.Y.setValue(new c8.j(Integer.valueOf(i12), Integer.valueOf(i11)));
            }
        });
        g();
        if (str2 == null) {
            b8.y0 j7 = j();
            if (j7 != null) {
                str2 = j7.l();
            } else {
                str2 = null;
            }
            if (str2 == null) {
                str2 = BuildConfig.FLAVOR;
            }
        }
        l(str2);
    }

    public static final byte[] c(gj gjVar, byte[] bArr) {
        String str;
        Integer num;
        int i10;
        x8.d b10;
        x8.d b11;
        String str2 = new String(bArr, a9.b.f263a);
        a9.m[] mVarArr = a9.m.P;
        Pattern compile = Pattern.compile("<head[^>]*>", 66);
        s8.j.e("compile(...)", compile);
        Matcher matcher = compile.matcher(str2);
        s8.j.e("matcher(...)", matcher);
        a9.j b12 = za.b.b(matcher, 0, str2);
        String str3 = gjVar.Z;
        Pattern compile2 = Pattern.compile("<meta[^>]+name=[\"']?viewport", 66);
        s8.j.e("compile(...)", compile2);
        if (compile2.matcher(str2).find()) {
            str = BuildConfig.FLAVOR;
        } else {
            str = "<meta name=\"viewport\" content=\"width=device-width,initial-scale=1\">";
        }
        String str4 = "<style id=\"hardtack-theme\">" + str3 + "</style>" + str;
        if (b12 == null || (b11 = b12.b()) == null) {
            Pattern compile3 = Pattern.compile("<html[^>]*>", 66);
            s8.j.e("compile(...)", compile3);
            Matcher matcher2 = compile3.matcher(str2);
            s8.j.e("matcher(...)", matcher2);
            a9.j b13 = za.b.b(matcher2, 0, str2);
            if (b13 == null || (b11 = b13.b()) == null) {
                Pattern compile4 = Pattern.compile("^\\s*<!doctype[^>]*>", 66);
                s8.j.e("compile(...)", compile4);
                Matcher matcher3 = compile4.matcher(str2);
                s8.j.e("matcher(...)", matcher3);
                a9.j b14 = za.b.b(matcher3, 0, str2);
                if (b14 != null && (b10 = b14.b()) != null) {
                    num = Integer.valueOf(b10.Q + 1);
                } else {
                    num = null;
                }
                if (num != null) {
                    i10 = num.intValue();
                } else {
                    i10 = 0;
                }
                String substring = str2.substring(0, i10);
                s8.j.e("substring(...)", substring);
                String substring2 = str2.substring(i10);
                s8.j.e("substring(...)", substring2);
                return a9.u.I(substring + str4 + substring2);
            }
        }
        i10 = b11.Q + 1;
        String substring3 = str2.substring(0, i10);
        s8.j.e("substring(...)", substring3);
        String substring22 = str2.substring(i10);
        s8.j.e("substring(...)", substring22);
        return a9.u.I(substring3 + str4 + substring22);
    }

    public static final boolean e(gj gjVar, Uri uri, boolean z3) {
        if (s8.j.b(uri.getHost(), "book.hardtack.invalid")) {
            String f10 = lp.f(uri.getEncodedPath(), uri.getEncodedQuery());
            String lowerCase = f10.toLowerCase(Locale.ROOT);
            s8.j.e("toLowerCase(...)", lowerCase);
            if (a9.u.J(lowerCase, ".pdf")) {
                d9.z.r(h7.f1718b, null, null, new b2.c(gjVar, f10, (h8.c) null, 11), 3);
                return true;
            }
            return false;
        }
        if (d8.o.d0(d8.l.q0(new String[]{"about", "blob", "data", "javascript"}), uri.getScheme())) {
            return false;
        }
        if (z3) {
            gjVar.X.setValue(uri);
        }
        return true;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        ViewGroup viewGroup;
        WebView webView = this.R;
        ViewParent parent = webView.getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            viewGroup.removeView(webView);
        }
        webView.stopLoading();
        webView.destroy();
    }

    public final void g() {
        String str;
        Object obj;
        h1 d10;
        String a10;
        q a11 = qn.a();
        q qVar = q.T;
        String str2 = BuildConfig.FLAVOR;
        if (a11 == qVar) {
            str = "html{background:#0c0d0b!important}html::before{content:'';position:fixed;top:0;left:0;right:0;bottom:0;background:#fff;z-index:-2147483647;pointer-events:none}html{filter:invert(1) grayscale(1) brightness(.75)!important}img,video,svg.mw-ui-icon{filter:invert(1)}img{background-color:#fff}";
        } else if (pn.b().f1938q) {
            str = "html{background:#0c0d0b!important}html::before{content:'';position:fixed;top:0;left:0;right:0;bottom:0;background:#fff;z-index:-2147483647;pointer-events:none}html{filter:invert(.93) hue-rotate(180deg)!important}img:not(.mwe-math-fallback-image-inline):not([src$='.svg']),video,canvas,iframe,[style*='background-image']{filter:invert(1) hue-rotate(180deg)}img{background-color:#fff}";
        } else {
            str = BuildConfig.FLAVOR;
        }
        nb nbVar = nb.f1948a;
        Iterator it = nb.f().iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (s8.j.b(((ab) obj).f1444a.f1994a, this.P)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        ab abVar = (ab) obj;
        if (abVar != null) {
            of ofVar = abVar.f1444a;
            if (!a9.n.V(ofVar.f1994a, "hardtack_", false)) {
                h1.P.getClass();
                lf lfVar = ofVar.f1995b;
                String str3 = ofVar.f1994a;
                if (lfVar != lf.R) {
                    d10 = null;
                } else {
                    p1 p1Var = p1.f2026a;
                    s1 b10 = p1.b(str3);
                    if (b10 == null || (d10 = lp.d(b10)) == null) {
                        d10 = lp.d(new s1(e2.a.i(str3, ofVar.f2001i), null, 8189));
                    }
                }
                if (d10 != null && (a10 = d10.a()) != null) {
                    str2 = e2.a.t("body::before{content:\"", a9.u.P(a9.u.P(a10, "\\", BuildConfig.FLAVOR), "\"", "\\\""), "\";display:block;font:13px/1.45 sans-serif;color:#66665c;padding:12px 16px;text-align:start}");
                }
            }
        }
        this.Z = str2 + "@media screen{" + str + "} body{overflow-wrap:break-word} img{max-width:100%;height:auto} table{max-width:100%} pre{overflow-x:auto}";
        this.R.setBackgroundColor(f3.y.x(pn.b().f1923a));
        this.R.evaluateJavascript("(function(){var s=document.getElementById('hardtack-theme');if(s)s.textContent=" + JSONObject.quote(this.Z) + "})()", null);
    }

    public final b8.y0 j() {
        nb nbVar = nb.f1948a;
        return nb.a(this.P);
    }

    public final void l(String str) {
        Object d10;
        s8.j.f("p", str);
        h8.c cVar = null;
        try {
            b8.y0 j7 = j();
            if (j7 != null) {
                d10 = j7.n(str);
            } else {
                d10 = null;
            }
        } catch (Throwable th) {
            d10 = za.b.d(th);
        }
        if (d10 instanceof c8.l) {
            d10 = null;
        }
        String str2 = (String) d10;
        if (str2 != null && a9.u.R(str2, "application/pdf", false)) {
            d9.z.r(h7.f1718b, null, null, new b2.c(this, str, cVar, 11), 3);
        } else {
            this.R.loadUrl("https://book.hardtack.invalid/".concat(lp.b(str)));
        }
    }

    public final void m(double d10) {
        uk.f2252a.getClass();
        uk.f2267q.E(uk.f2253b[14], Double.valueOf(f2.e.j(uk.j() + d10, 0.7d, 2.2d)));
        this.R.getSettings().setTextZoom((int) (uk.j() * 100));
    }
}
