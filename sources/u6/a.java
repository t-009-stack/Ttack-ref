package u6;

import com.github.luben.zstd.BuildConfig;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.Date;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a implements r6.v {
    public final /* synthetic */ int P;

    public /* synthetic */ a(int i10) {
        this.P = i10;
    }

    @Override // r6.v
    public final r6.u create(r6.l lVar, y6.a aVar) {
        Type componentType;
        switch (this.P) {
            case 0:
                Type type = aVar.f9928b;
                boolean z3 = type instanceof GenericArrayType;
                if (!z3 && (!(type instanceof Class) || !((Class) type).isArray())) {
                    return null;
                }
                if (z3) {
                    componentType = ((GenericArrayType) type).getGenericComponentType();
                } else {
                    componentType = ((Class) type).getComponentType();
                }
                return new b(lVar, lVar.c(new y6.a(componentType)), t6.d.g(componentType));
            case BuildConfig.VERSION_CODE /* 1 */:
                if (aVar.f9927a == Date.class) {
                    return new d();
                }
                return null;
            case Logger.VERBOSE /* 2 */:
                Class cls = aVar.f9927a;
                if (Enum.class.isAssignableFrom(cls) && cls != Enum.class) {
                    if (!cls.isEnum()) {
                        cls = cls.getSuperclass();
                    }
                    return new k(cls);
                }
                return null;
            case Logger.DEBUG /* 3 */:
                if (aVar.f9927a == java.sql.Date.class) {
                    return new x6.a(0);
                }
                return null;
            case Logger.INFO /* 4 */:
                if (aVar.f9927a == Time.class) {
                    return new x6.a(1);
                }
                return null;
            default:
                if (aVar.f9927a == Timestamp.class) {
                    return new x6.a(lVar.c(new y6.a(Date.class)));
                }
                return null;
        }
    }
}
