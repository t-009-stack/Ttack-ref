package c;

import android.view.ActionMode;
import android.view.View;
import android.webkit.WebChromeClient;
import androidx.lifecycle.m0;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.ej;
import com.oxprobabillity.hardtack.h2;
import com.oxprobabillity.hardtack.sh;
import d2.d1;
import d2.v1;
import h2.j8;
import h2.w3;
import k2.h0;
import k2.j1;
import k2.t0;
import k2.z0;
import n1.k0;
import n1.o0;
import n1.y;
import org.maplibre.android.log.Logger;
import w2.u;
import y3.h1;
import y4.w;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b implements h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1162a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1163b;

    public /* synthetic */ b(int i10, Object obj) {
        this.f1162a = i10;
        this.f1163b = obj;
    }

    @Override // k2.h0
    public final void a() {
        int i10 = this.f1162a;
        Object obj = this.f1163b;
        switch (i10) {
            case 0:
                f.f fVar = ((a) obj).f1161a;
                if (fVar != null) {
                    fVar.f3121z.d(fVar.A);
                    return;
                }
                throw new IllegalStateException("Launcher has not been initialized");
            case BuildConfig.VERSION_CODE /* 1 */:
                h2 h2Var = h2.f1698a;
                j1 j1Var = h2.f1708l;
                if (s8.j.b((String) j1Var.getValue(), (String) obj)) {
                    j1Var.setValue(null);
                    return;
                }
                return;
            case Logger.VERBOSE /* 2 */:
                ((View) obj).setKeepScreenOn(false);
                return;
            case Logger.DEBUG /* 3 */:
                ((r8.a) obj).a();
                return;
            case Logger.INFO /* 4 */:
                sh shVar = (sh) ((z0) obj).getValue();
                if (shVar != null) {
                    shVar.close();
                    return;
                }
                return;
            case 5:
                ej ejVar = (ej) obj;
                WebChromeClient.CustomViewCallback customViewCallback = ejVar.f1595a;
                if (customViewCallback != null) {
                    customViewCallback.onCustomViewHidden();
                }
                ejVar.f1595a = null;
                return;
            case 6:
                d1 d1Var = (d1) obj;
                d1Var.i();
                d1Var.f2658i.setValue(Boolean.FALSE);
                return;
            case 7:
                w3 w3Var = (w3) obj;
                w3Var.dismiss();
                w3Var.X.d();
                return;
            case 8:
                d9.k kVar = ((j8) obj).f4200c;
                if (kVar != null) {
                    kVar.t(null);
                    return;
                }
                return;
            case j1.d.f4947d /* 9 */:
                ((y) obj).f6804d = null;
                return;
            case j1.d.f4948f /* 10 */:
                o0 o0Var = (o0) obj;
                t0 t0Var = o0Var.f6770c;
                if (t0Var != null) {
                    t0Var.f5672a = false;
                }
                o0Var.f6770c = null;
                return;
            case 11:
                ((k0) obj).f6755f = true;
                return;
            case 12:
                ((v1) obj).o();
                return;
            case 13:
                x1.f fVar2 = (x1.f) obj;
                u uVar = fVar2.e;
                b.y yVar = uVar.f9187h;
                if (yVar != null) {
                    yVar.d();
                }
                uVar.a();
                ActionMode actionMode = fVar2.f9243h;
                if (actionMode != null) {
                    actionMode.finish();
                }
                fVar2.f9243h = null;
                return;
            case 14:
                ((h1) obj).Q.a();
                return;
            case j1.d.f4950h /* 15 */:
                y4.u uVar2 = (y4.u) obj;
                uVar2.dismiss();
                uVar2.W.d();
                return;
            case 16:
                w wVar = (w) obj;
                wVar.d();
                wVar.getClass();
                m0.g(wVar, null);
                wVar.f9909g0.removeViewImmediate(wVar);
                return;
            default:
                z1.b bVar = (z1.b) ((z1.c) obj).f10579c.getValue();
                if (bVar != null) {
                    bVar.close();
                    return;
                }
                return;
        }
    }

    public b(String str) {
        this.f1162a = 1;
        h2 h2Var = h2.f1698a;
        this.f1163b = str;
    }
}
