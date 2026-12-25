package org.maplibre.android.http;

import android.content.res.AssetManager;
import f2.c;
import h.a;
import hb.b;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.locks.ReentrantLock;
import org.maplibre.android.MapLibre;
import s.b1;
import s8.j;
import t6.e;
import u9.l;
import u9.m;
import u9.q;
import y9.i;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
@a
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class NativeHttpRequest {
    private final hb.a httpRequest;
    private final ReentrantLock lock;

    @a
    private long nativePtr;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [nb.a, java.lang.Object, hb.a] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, u9.d, hb.c] */
    @a
    private NativeHttpRequest(long j7, String str, String str2, String str3, String str4, boolean z3) {
        int i10;
        String concat;
        ((e) MapLibre.getModuleProvider()).getClass();
        ?? obj = new Object();
        this.httpRequest = obj;
        this.lock = new ReentrantLock();
        this.nativePtr = j7;
        if (str.startsWith("local://")) {
            executeLocalRequest(str);
            return;
        }
        ?? obj2 = new Object();
        obj2.f4530a = this;
        m mVar = null;
        try {
            try {
                l lVar = new l();
                lVar.c(null, str);
                mVar = lVar.a();
            } catch (IllegalArgumentException unused) {
            }
            if (mVar == null) {
                c.K(6, "[HTTP] Unable to parse resourceUrl ".concat(str));
                return;
            }
            String str5 = mVar.f8900d;
            Locale locale = db.a.f2996a;
            String lowerCase = str5.toLowerCase(locale);
            List list = mVar.f8901f;
            if (list != null) {
                i10 = list.size() / 2;
            } else {
                i10 = 0;
            }
            if (lowerCase.equals("mapbox.com") || lowerCase.endsWith(".mapbox.com") || lowerCase.equals("mapbox.cn") || lowerCase.endsWith(".mapbox.cn")) {
                if (i10 == 0) {
                    concat = str.concat("?");
                } else {
                    concat = str.concat("&");
                }
                str = concat;
                if (z3) {
                    str = e2.a.i(str, "offline=true");
                }
            }
            cc.a aVar = new cc.a(10);
            aVar.F(str);
            String lowerCase2 = str.toLowerCase(locale);
            if (lowerCase2 == null) {
                ((LinkedHashMap) aVar.e).remove(Object.class);
            } else {
                if (((LinkedHashMap) aVar.e).isEmpty()) {
                    aVar.e = new LinkedHashMap();
                }
                LinkedHashMap linkedHashMap = (LinkedHashMap) aVar.e;
                Object cast = Object.class.cast(lowerCase2);
                j.c(cast);
                linkedHashMap.put(Object.class, cast);
            }
            aVar.e("User-Agent", nb.a.f6919b);
            if (str2.length() > 0) {
                aVar.e("Range", str2);
            }
            if (str3.length() > 0) {
                aVar.e("If-None-Match", str3);
            } else if (str4.length() > 0) {
                aVar.e("If-Modified-Since", str4);
            }
            b1 k10 = aVar.k();
            if (nb.a.f6921d == null) {
                synchronized (nb.a.class) {
                    try {
                        if (nb.a.f6921d == null) {
                            nb.a.f6921d = nb.a.a();
                        }
                    } finally {
                    }
                }
            }
            q qVar = nb.a.f6921d;
            qVar.getClass();
            i iVar = new i(qVar, k10);
            obj.f6922a = iVar;
            iVar.e(obj2);
        } catch (Exception e) {
            obj2.c(obj.f6922a, e);
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, hb.c] */
    private void executeLocalRequest(String str) {
        AssetManager assets = MapLibre.getApplicationContext().getAssets();
        ?? obj = new Object();
        obj.f4530a = this;
        new b(assets, obj).execute(str);
    }

    @a
    private native void nativeOnFailure(int i10, String str);

    /* JADX INFO: Access modifiers changed from: private */
    @a
    public native void nativeOnResponse(int i10, String str, String str2, String str3, String str4, String str5, String str6, byte[] bArr);

    public void cancel() {
        nb.a aVar = (nb.a) this.httpRequest;
        i iVar = aVar.f6922a;
        if (iVar != null) {
            c.K(3, "[HTTP] This request was cancelled (" + ((m) iVar.Q.f8083b) + "). This is expected for tiles that were being prefetched but are no longer needed for the map to render.");
            aVar.f6922a.d();
        }
        this.lock.lock();
        this.nativePtr = 0L;
        this.lock.unlock();
    }

    public void handleFailure(int i10, String str) {
        this.lock.lock();
        if (this.nativePtr != 0) {
            nativeOnFailure(i10, str);
        }
        this.lock.unlock();
    }

    public void onResponse(int i10, String str, String str2, String str3, String str4, String str5, String str6, byte[] bArr) {
        this.lock.lock();
        if (this.nativePtr != 0) {
            nativeOnResponse(i10, str, str2, str3, str4, str5, str6, bArr);
        }
        this.lock.unlock();
    }
}
