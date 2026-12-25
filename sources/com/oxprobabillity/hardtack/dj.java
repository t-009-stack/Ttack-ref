package com.oxprobabillity.hardtack;

import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.github.luben.zstd.BuildConfig;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class dj extends WebViewClient {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1566a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gj f1567b;

    public /* synthetic */ dj(gj gjVar, int i10) {
        this.f1566a = i10;
        this.f1567b = gjVar;
    }

    public static final WebResourceResponse a(gj gjVar, String str) {
        byte[] c10;
        Map H = d8.c0.H(new c8.j("Cache-Control", "no-store"));
        if (str.length() == 0) {
            c10 = new byte[0];
        } else {
            c10 = gj.c(gjVar, a9.u.I(str));
        }
        return new WebResourceResponse("text/html", "utf-8", 404, "Not Found", H, new ByteArrayInputStream(c10));
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z3) {
        switch (this.f1566a) {
            case BuildConfig.VERSION_CODE /* 1 */:
                s8.j.f("v", webView);
                boolean canGoBack = webView.canGoBack();
                gj gjVar = this.f1567b;
                gjVar.U.setValue(Boolean.valueOf(canGoBack));
                gjVar.V.setValue(Boolean.valueOf(webView.canGoForward()));
                return;
            default:
                super.doUpdateVisitedHistory(webView, str, z3);
                return;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0079, code lost:
    
        if (r7 == null) goto L23;
     */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onPageFinished(android.webkit.WebView r7, java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.dj.onPageFinished(android.webkit.WebView, java.lang.String):void");
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        switch (this.f1566a) {
            case BuildConfig.VERSION_CODE /* 1 */:
                s8.j.f("v", webView);
                this.f1567b.W.setValue(Boolean.TRUE);
                return;
            default:
                super.onPageStarted(webView, str, bitmap);
                return;
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        switch (this.f1566a) {
            case BuildConfig.VERSION_CODE /* 1 */:
                s8.j.f("v", webView);
                s8.j.f("d", renderProcessGoneDetail);
                k2.j1 j1Var = rk.f2143a;
                rk.c(e9.F1("The page used too much memory and was closed.", new Object[0], null, null, 28));
                r8.a aVar = this.f1567b.f1675a0;
                if (aVar != null) {
                    aVar.a();
                    return true;
                }
                return true;
            default:
                return super.onRenderProcessGone(webView, renderProcessGoneDetail);
        }
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        InputStream inputStream;
        String str;
        switch (this.f1566a) {
            case BuildConfig.VERSION_CODE /* 1 */:
                s8.j.f("v", webView);
                s8.j.f("r", webResourceRequest);
                boolean b10 = s8.j.b(webResourceRequest.getUrl().getHost(), "book.hardtack.invalid");
                String str2 = BuildConfig.FLAVOR;
                gj gjVar = this.f1567b;
                if (!b10) {
                    return a(gjVar, BuildConfig.FLAVOR);
                }
                b8.y0 j7 = gjVar.j();
                if (j7 == null) {
                    return a(gjVar, BuildConfig.FLAVOR);
                }
                String str3 = null;
                kp g5 = lp.g(j7, lp.f(webResourceRequest.getUrl().getEncodedPath(), webResourceRequest.getUrl().getEncodedQuery()), null);
                if (g5 == null) {
                    if (webResourceRequest.isForMainFrame()) {
                        List list = jb.f1817a;
                        String str4 = jb.f().f1657a;
                        if (jb.f().f1660d) {
                            str = "rtl";
                        } else {
                            str = "ltr";
                        }
                        String F1 = e9.F1("This page isn't in the book.", new Object[0], null, null, 28);
                        String F12 = e9.F1("Smaller versions leave some articles out.", new Object[0], null, null, 28);
                        StringBuilder e = s.y.e("<!doctype html><html lang=", str4, " dir=", str, "><meta name=viewport content='width=device-width,initial-scale=1'><body style='font:17px sans-serif;padding:40px 24px;color:#777;text-align:center'><p><b>");
                        e.append(F1);
                        e.append("</b></p><p>");
                        e.append(F12);
                        e.append("</p>");
                        str2 = e.toString();
                    }
                    return a(gjVar, str2);
                }
                r8.a aVar = (r8.a) g5.e;
                String str5 = (String) g5.f1887c;
                String obj = a9.n.y0(a9.n.v0(str5, ';')).toString();
                if ((webResourceRequest.isForMainFrame() && s8.j.b(obj, "text/html")) || (s8.j.b(obj, "application/xhtml+xml") && webResourceRequest.isForMainFrame())) {
                    inputStream = new ByteArrayInputStream(gj.c(gjVar, f2.c.O((InputStream) aVar.a())));
                } else {
                    inputStream = (InputStream) aVar.a();
                }
                InputStream inputStream2 = inputStream;
                if (a9.u.R(obj, "text/", false) || a9.n.V(str5, "charset", false)) {
                    str3 = "utf-8";
                }
                return new WebResourceResponse(obj, str3, 200, "OK", d8.c0.I(new c8.j("Cache-Control", "no-store"), new c8.j("Access-Control-Allow-Origin", "*")), inputStream2);
            default:
                return super.shouldInterceptRequest(webView, webResourceRequest);
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        boolean z3;
        switch (this.f1566a) {
            case 0:
                s8.j.f("p", webView);
                s8.j.f("r", webResourceRequest);
                Uri url = webResourceRequest.getUrl();
                s8.j.e("getUrl(...)", url);
                gj gjVar = this.f1567b;
                if (!gj.e(gjVar, url, true)) {
                    gjVar.R.loadUrl(webResourceRequest.getUrl().toString());
                }
                webView.destroy();
                return true;
            default:
                s8.j.f("v", webView);
                s8.j.f("r", webResourceRequest);
                Uri url2 = webResourceRequest.getUrl();
                s8.j.e("getUrl(...)", url2);
                if (!webResourceRequest.hasGesture() && webResourceRequest.isRedirect()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                return gj.e(this.f1567b, url2, z3);
        }
    }
}
