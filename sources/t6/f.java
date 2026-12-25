package t6;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.EnumMap;
import java.util.EnumSet;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f implements p {
    public final /* synthetic */ int P;
    public final /* synthetic */ Type Q;

    public /* synthetic */ f(Type type, int i10) {
        this.P = i10;
        this.Q = type;
    }

    @Override // t6.p
    public final Object A() {
        switch (this.P) {
            case 0:
                Type type = this.Q;
                if (type instanceof ParameterizedType) {
                    Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                    if (type2 instanceof Class) {
                        return EnumSet.noneOf((Class) type2);
                    }
                    throw new RuntimeException("Invalid EnumSet type: " + type.toString());
                }
                throw new RuntimeException("Invalid EnumSet type: " + type.toString());
            default:
                Type type3 = this.Q;
                if (type3 instanceof ParameterizedType) {
                    Type type4 = ((ParameterizedType) type3).getActualTypeArguments()[0];
                    if (type4 instanceof Class) {
                        return new EnumMap((Class) type4);
                    }
                    throw new RuntimeException("Invalid EnumMap type: " + type3.toString());
                }
                throw new RuntimeException("Invalid EnumMap type: " + type3.toString());
        }
    }
}
