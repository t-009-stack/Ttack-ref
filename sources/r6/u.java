package r6;

import com.google.gson.JsonElement;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class u {
    public final Object fromJson(Reader reader) throws IOException {
        return read(new z6.b(reader));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [z6.b, u6.h] */
    public final Object fromJsonTree(JsonElement jsonElement) {
        try {
            ?? bVar = new z6.b(u6.h.f8733i0);
            bVar.f8735e0 = new Object[32];
            bVar.f8736f0 = 0;
            bVar.f8737g0 = new String[32];
            bVar.f8738h0 = new int[32];
            bVar.c0(jsonElement);
            return read(bVar);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public final u nullSafe() {
        return new j(this, 2);
    }

    public abstract Object read(z6.b bVar) throws IOException;

    public final void toJson(Writer writer, Object obj) throws IOException {
        write(new z6.c(writer), obj);
    }

    public final JsonElement toJsonTree(Object obj) {
        try {
            u6.j jVar = new u6.j();
            write(jVar, obj);
            ArrayList arrayList = jVar.f8741a0;
            if (arrayList.isEmpty()) {
                return jVar.f8743c0;
            }
            throw new IllegalStateException("Expected one JSON element but was " + arrayList);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public abstract void write(z6.c cVar, Object obj) throws IOException;

    public final Object fromJson(String str) throws IOException {
        return fromJson(new StringReader(str));
    }

    public final String toJson(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            toJson(stringWriter, obj);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
