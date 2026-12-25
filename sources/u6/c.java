package u6;

import com.github.luben.zstd.BuildConfig;
import d2.s1;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c implements r6.v {
    public final /* synthetic */ int P;
    public final s1 Q;

    public /* synthetic */ c(s1 s1Var, int i10) {
        this.P = i10;
        this.Q = s1Var;
    }

    public static r6.u a(s1 s1Var, r6.l lVar, y6.a aVar, s6.a aVar2) {
        r6.u create;
        Object A = s1Var.t(new y6.a(aVar2.value())).A();
        boolean nullSafe = aVar2.nullSafe();
        if (A instanceof r6.u) {
            create = (r6.u) A;
        } else if (A instanceof r6.v) {
            create = ((r6.v) A).create(lVar, aVar);
        } else {
            throw new IllegalArgumentException("Invalid attempt to bind an instance of " + A.getClass().getName() + " as a @JsonAdapter for " + t6.d.j(aVar.f9928b) + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
        }
        if (create != null && nullSafe) {
            return create.nullSafe();
        }
        return create;
    }

    @Override // r6.v
    public final r6.u create(r6.l lVar, y6.a aVar) {
        Type[] typeArr;
        r6.u uVar;
        int i10 = this.P;
        Type type = Object.class;
        s1 s1Var = this.Q;
        switch (i10) {
            case 0:
                Type type2 = aVar.f9928b;
                Class cls = aVar.f9927a;
                if (!Collection.class.isAssignableFrom(cls)) {
                    return null;
                }
                if (type2 instanceof WildcardType) {
                    type2 = ((WildcardType) type2).getUpperBounds()[0];
                }
                t6.d.b(Collection.class.isAssignableFrom(cls));
                Type i11 = t6.d.i(type2, cls, t6.d.f(type2, cls, Collection.class), new HashMap());
                if (i11 instanceof ParameterizedType) {
                    type = ((ParameterizedType) i11).getActualTypeArguments()[0];
                }
                return new b(lVar, type, lVar.c(new y6.a(type)), s1Var.t(aVar));
            case BuildConfig.VERSION_CODE /* 1 */:
                s6.a aVar2 = (s6.a) aVar.f9927a.getAnnotation(s6.a.class);
                if (aVar2 == null) {
                    return null;
                }
                return a(s1Var, lVar, aVar, aVar2);
            default:
                Type type3 = aVar.f9928b;
                Class cls2 = aVar.f9927a;
                if (!Map.class.isAssignableFrom(cls2)) {
                    return null;
                }
                if (type3 == Properties.class) {
                    typeArr = new Type[]{String.class, String.class};
                } else {
                    if (type3 instanceof WildcardType) {
                        type3 = ((WildcardType) type3).getUpperBounds()[0];
                    }
                    t6.d.b(Map.class.isAssignableFrom(cls2));
                    Type i12 = t6.d.i(type3, cls2, t6.d.f(type3, cls2, Map.class), new HashMap());
                    if (i12 instanceof ParameterizedType) {
                        typeArr = ((ParameterizedType) i12).getActualTypeArguments();
                    } else {
                        typeArr = new Type[]{type, type};
                    }
                }
                Type type4 = typeArr[0];
                if (type4 != Boolean.TYPE && type4 != Boolean.class) {
                    uVar = lVar.c(new y6.a(type4));
                } else {
                    uVar = v.f8770c;
                }
                r6.u c10 = lVar.c(new y6.a(typeArr[1]));
                t6.p t3 = s1Var.t(aVar);
                Type[] typeArr2 = typeArr;
                return new k(this, lVar, typeArr2[0], uVar, typeArr2[1], c10, t3);
        }
    }
}
