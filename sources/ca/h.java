package ca;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h implements InvocationHandler {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f1356a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f1357b;

    /* renamed from: c, reason: collision with root package name */
    public String f1358c;

    public h(ArrayList arrayList) {
        this.f1356a = arrayList;
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        s8.j.f("proxy", obj);
        s8.j.f("method", method);
        if (objArr == null) {
            objArr = new Object[0];
        }
        String name = method.getName();
        Class<?> returnType = method.getReturnType();
        if (s8.j.b(name, "supports") && s8.j.b(Boolean.TYPE, returnType)) {
            return Boolean.TRUE;
        }
        if (s8.j.b(name, "unsupported") && s8.j.b(Void.TYPE, returnType)) {
            this.f1357b = true;
            return null;
        }
        boolean b10 = s8.j.b(name, "protocols");
        ArrayList arrayList = this.f1356a;
        if (b10 && objArr.length == 0) {
            return arrayList;
        }
        if ((s8.j.b(name, "selectProtocol") || s8.j.b(name, "select")) && String.class.equals(returnType) && objArr.length == 1) {
            Object obj2 = objArr[0];
            if (obj2 instanceof List) {
                List list = (List) obj2;
                int size = list.size();
                if (size >= 0) {
                    int i10 = 0;
                    while (true) {
                        Object obj3 = list.get(i10);
                        s8.j.d("null cannot be cast to non-null type kotlin.String", obj3);
                        String str = (String) obj3;
                        if (arrayList.contains(str)) {
                            this.f1358c = str;
                            return str;
                        }
                        if (i10 == size) {
                            break;
                        }
                        i10++;
                    }
                }
                String str2 = (String) arrayList.get(0);
                this.f1358c = str2;
                return str2;
            }
        }
        if ((s8.j.b(name, "protocolSelected") || s8.j.b(name, "selected")) && objArr.length == 1) {
            Object obj4 = objArr[0];
            s8.j.d("null cannot be cast to non-null type kotlin.String", obj4);
            this.f1358c = (String) obj4;
            return null;
        }
        return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
    }
}
