package wa;

import com.github.luben.zstd.BuildConfig;
import java.io.Serializable;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.security.PrivilegedAction;
import java.security.Security;
import java.util.ArrayList;

/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b implements PrivilegedAction {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9211a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Serializable f9212b;

    public /* synthetic */ b(int i10, Serializable serializable) {
        this.f9211a = i10;
        this.f9212b = serializable;
    }

    @Override // java.security.PrivilegedAction
    public final Object run() {
        switch (this.f9211a) {
            case 0:
                return Security.getProperty((String) this.f9212b);
            case BuildConfig.VERSION_CODE /* 1 */:
                return System.getProperty((String) this.f9212b);
            default:
                Field[] declaredFields = ((Class) this.f9212b).getDeclaredFields();
                ArrayList arrayList = new ArrayList(declaredFields.length);
                for (Field field : declaredFields) {
                    if (field.isEnumConstant()) {
                        arrayList.add(field);
                    }
                }
                Field[] fieldArr = (Field[]) arrayList.toArray(new Field[0]);
                AccessibleObject.setAccessible(fieldArr, true);
                return fieldArr;
        }
    }
}
