package u6;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.geojson.gson.BoundingBoxTypeAdapter;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s implements r6.v {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ r6.u R;

    public /* synthetic */ s(Object obj, r6.u uVar, int i10) {
        this.P = i10;
        this.Q = obj;
        this.R = uVar;
    }

    @Override // r6.v
    public final r6.u create(r6.l lVar, y6.a aVar) {
        switch (this.P) {
            case 0:
                if (aVar.f9927a == ((Class) this.Q)) {
                    return this.R;
                }
                return null;
            case BuildConfig.VERSION_CODE /* 1 */:
                Class<?> cls = aVar.f9927a;
                if (!((Class) this.Q).isAssignableFrom(cls)) {
                    return null;
                }
                return new b(this, cls);
            default:
                if (aVar.equals((y6.a) this.Q)) {
                    return (BoundingBoxTypeAdapter) this.R;
                }
                return null;
        }
    }

    public String toString() {
        switch (this.P) {
            case 0:
                return "Factory[type=" + ((Class) this.Q).getName() + ",adapter=" + this.R + "]";
            case BuildConfig.VERSION_CODE /* 1 */:
                return "Factory[typeHierarchy=" + ((Class) this.Q).getName() + ",adapter=" + this.R + "]";
            default:
                return super.toString();
        }
    }
}
