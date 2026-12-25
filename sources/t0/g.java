package t0;

import android.os.Trace;
import androidx.lifecycle.t;
import d8.l;
import d8.v;
import java.util.Arrays;
import s.m;
import s8.j;
import z.p;
import z.p1;
import z.s;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g {

    /* renamed from: b, reason: collision with root package name */
    public static final g f8556b = new g(new gb.a());

    /* renamed from: a, reason: collision with root package name */
    public final gb.a f8557a;

    public g(gb.a aVar) {
        this.f8557a = aVar;
    }

    public final b a(t tVar, p pVar, p1... p1VarArr) {
        int b10;
        j.f("lifecycleOwner", tVar);
        gb.a aVar = this.f8557a;
        p1[] p1VarArr2 = (p1[]) Arrays.copyOf(p1VarArr, p1VarArr.length);
        j.f("useCases", p1VarArr2);
        Trace.beginSection(f2.d.E("CX:bindToLifecycle"));
        try {
            s sVar = (s) aVar.e;
            if (sVar == null) {
                b10 = 0;
            } else {
                m mVar = sVar.f10551g;
                if (mVar != null) {
                    b10 = mVar.f8204b.b();
                } else {
                    throw new IllegalStateException("CameraX not initialized yet.");
                }
            }
            if (b10 != 2) {
                gb.a.b(aVar, 1);
                b c10 = gb.a.c(aVar, tVar, pVar, new d6.a(l.f0(p1VarArr2), v.P));
                Trace.endSection();
                return c10;
            }
            throw new UnsupportedOperationException("bindToLifecycle for single camera is not supported in concurrent camera mode, call unbindAll() first");
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }
}
