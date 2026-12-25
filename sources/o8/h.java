package o8;

import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.w0;
import d8.s;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h implements z8.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7100a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f7101b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f7102c;

    public /* synthetic */ h(int i10, Object obj, Object obj2) {
        this.f7100a = i10;
        this.f7101b = obj;
        this.f7102c = obj2;
    }

    @Override // z8.h
    public final Iterator iterator() {
        switch (this.f7100a) {
            case 0:
                return new f(this);
            case BuildConfig.VERSION_CODE /* 1 */:
                return new q2.c(this);
            case Logger.VERBOSE /* 2 */:
                z8.f fVar = (z8.f) this.f7101b;
                ArrayList arrayList = new ArrayList();
                z8.e eVar = new z8.e(fVar);
                while (eVar.hasNext()) {
                    arrayList.add(eVar.next());
                }
                s.V(arrayList, (w0) this.f7102c);
                return arrayList.iterator();
            default:
                return new z8.e(this);
        }
    }

    public h(File file) {
        this.f7100a = 0;
        i iVar = i.P;
        s8.j.f("start", file);
        this.f7101b = file;
        this.f7102c = iVar;
    }
}
