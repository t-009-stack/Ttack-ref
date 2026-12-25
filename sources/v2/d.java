package v2;

import c8.a0;
import com.github.luben.zstd.BuildConfig;
import java.util.Map;
import org.maplibre.android.log.Logger;
import y7.g2;
import y7.y;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class d implements r8.c {
    public final /* synthetic */ int P;

    public /* synthetic */ d(int i10) {
        this.P = i10;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.List, java.util.Collection, java.lang.Object] */
    @Override // r8.c
    public final Object g(Object obj) {
        boolean z3 = false;
        switch (this.P) {
            case 0:
                return new e((Map) obj);
            case BuildConfig.VERSION_CODE /* 1 */:
                return obj;
            case Logger.VERBOSE /* 2 */:
                synchronized (w2.l.f9156c) {
                    ?? r12 = w2.l.f9161i;
                    int size = r12.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        ((r8.c) r12.get(i10)).g(obj);
                    }
                }
                return a0.f1343a;
            case Logger.DEBUG /* 3 */:
                d dVar = w2.l.f9154a;
                return a0.f1343a;
            case Logger.INFO /* 4 */:
                g2 g2Var = (g2) obj;
                s8.j.f("it", g2Var);
                x8.d dVar2 = y7.i.Y;
                return y.d(g2Var);
            case 5:
                String str = (String) obj;
                s8.j.f("it", str);
                return "{\"id\":\"" + str + "\",\"fields\":{}}";
            case 6:
                String str2 = (String) obj;
                s8.j.f("it", str2);
                return "'" + str2 + "'";
            case 7:
                z8.h hVar = (z8.h) obj;
                s8.j.f("it", hVar);
                return hVar.iterator();
            default:
                if (obj == null) {
                    z3 = true;
                }
                return Boolean.valueOf(z3);
        }
    }
}
