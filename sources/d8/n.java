package d8;

import com.github.luben.zstd.BuildConfig;
import java.util.Iterator;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n implements z8.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2950a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f2951b;

    public /* synthetic */ n(int i10, Object obj) {
        this.f2950a = i10;
        this.f2951b = obj;
    }

    /* JADX WARN: Type inference failed for: r1v8, types: [j8.h, r8.e] */
    @Override // z8.h
    public final Iterator iterator() {
        switch (this.f2950a) {
            case 0:
                return s8.j.i((Object[]) this.f2951b);
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((Iterable) this.f2951b).iterator();
            case Logger.VERBOSE /* 2 */:
                return new o8.k(this);
            case Logger.DEBUG /* 3 */:
                return f2.b.x((j8.h) this.f2951b);
            case Logger.INFO /* 4 */:
                return (Iterator) this.f2951b;
            default:
                return new z8.m(this.f2951b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public n(r8.e eVar) {
        this.f2950a = 3;
        this.f2951b = (j8.h) eVar;
    }
}
