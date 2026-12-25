package x2;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f extends RuntimeException {
    public final a P;

    public f(a aVar) {
        this.P = aVar;
        if (!aVar.a()) {
            ArrayList e = f2.b.e(aVar);
            int size = e.size();
            StackTraceElement[] stackTraceElementArr = new StackTraceElement[size];
            for (int i10 = 0; i10 < size; i10++) {
                stackTraceElementArr[i10] = new StackTraceElement("$$compose", "m$" + ((b) e.get(i10)).f9253a, "SourceFile", 1);
            }
            setStackTrace(stackTraceElementArr);
        }
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        a aVar = this.P;
        if (aVar.a()) {
            StringBuilder sb2 = new StringBuilder("Composition stack when thrown:\n");
            int i10 = 0;
            if (aVar.a()) {
                e8.c e = z.c.e();
                List list = aVar.f9252a;
                s8.j.f("<this>", list);
                a9.h hVar = new a9.h(list);
                int a10 = hVar.a();
                for (int i11 = 0; i11 < a10; i11++) {
                    ((b) hVar.get(i11)).getClass();
                }
                e8.c c10 = z.c.c(e);
                s8.j.f("<this>", c10);
                a9.h hVar2 = new a9.h(c10);
                int a11 = hVar2.a();
                while (i10 < a11) {
                    String str = (String) hVar2.get(i10);
                    sb2.append("\tat ");
                    sb2.append(str);
                    sb2.append('\n');
                    i10++;
                }
            } else {
                ArrayList e10 = f2.b.e(aVar);
                int size = e10.size();
                while (i10 < size) {
                    b bVar = (b) e10.get(i10);
                    sb2.append("\tat $$compose.m$");
                    sb2.append(bVar.f9253a);
                    sb2.append("(SourceFile:1)\n");
                    i10++;
                }
            }
            String sb3 = sb2.toString();
            s8.j.e("toString(...)", sb3);
            return sb3;
        }
        return "Composition stack when thrown:";
    }
}
