package com.oxprobabillity.hardtack;

import android.os.Message;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import java.util.ListIterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class ej extends WebChromeClient {

    /* renamed from: a, reason: collision with root package name */
    public WebChromeClient.CustomViewCallback f1595a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gj f1596b;

    public ej(gj gjVar) {
        this.f1596b = gjVar;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z3, boolean z10, Message message) {
        s8.j.f("v", webView);
        s8.j.f("m", message);
        WebView webView2 = new WebView(webView.getContext());
        webView2.setWebViewClient(new dj(this.f1596b, 0));
        Object obj = message.obj;
        s8.j.d("null cannot be cast to non-null type android.webkit.WebView.WebViewTransport", obj);
        ((WebView.WebViewTransport) obj).setWebView(webView2);
        message.sendToTarget();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        ListIterator listIterator = j7.f1810a.listIterator();
        while (true) {
            e8.a aVar = (e8.a) listIterator;
            if (aVar.hasNext()) {
                ((i7) aVar.next()).f1773b.setValue(Boolean.FALSE);
            } else {
                return;
            }
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        s8.j.f("view", view);
        s8.j.f("cb", customViewCallback);
        this.f1595a = customViewCallback;
        j7.a(new s2.d(new e(15, this, view), true, -1613081413));
    }
}
