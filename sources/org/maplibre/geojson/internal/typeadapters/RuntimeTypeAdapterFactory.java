package org.maplibre.geojson.internal.typeadapters;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import h.a;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import r6.i;
import r6.l;
import r6.u;
import r6.v;
import z6.c;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
@a
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class RuntimeTypeAdapterFactory<T> implements v {
    private final Class<?> baseType;
    private final boolean maintainType;
    private final String typeFieldName;
    private final Map<String, Class<?>> labelToSubtype = new LinkedHashMap();
    private final Map<Class<?>, String> subtypeToLabel = new LinkedHashMap();

    private RuntimeTypeAdapterFactory(Class<?> cls, String str, boolean z3) {
        if (str != null && cls != null) {
            this.baseType = cls;
            this.typeFieldName = str;
            this.maintainType = z3;
            return;
        }
        throw null;
    }

    public static <T> RuntimeTypeAdapterFactory<T> of(Class<T> cls, String str, boolean z3) {
        return new RuntimeTypeAdapterFactory<>(cls, str, z3);
    }

    @Override // r6.v
    public <R> u create(l lVar, y6.a aVar) {
        if (aVar.f9927a != this.baseType) {
            return null;
        }
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        final LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<String, Class<?>> entry : this.labelToSubtype.entrySet()) {
            u d10 = lVar.d(this, new y6.a(entry.getValue()));
            linkedHashMap.put(entry.getKey(), d10);
            linkedHashMap2.put(entry.getValue(), d10);
        }
        return new u() { // from class: org.maplibre.geojson.internal.typeadapters.RuntimeTypeAdapterFactory.1
            /* JADX WARN: Removed duplicated region for block: B:11:0x0053  */
            /* JADX WARN: Removed duplicated region for block: B:18:0x008b  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
            /* JADX WARN: Type inference failed for: r3v13, types: [R, java.lang.Object] */
            @Override // r6.u
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public R read(z6.b r4) throws java.io.IOException {
                /*
                    r3 = this;
                    r4.O()     // Catch: java.lang.NumberFormatException -> Lf java.io.IOException -> L16 z6.d -> L1d java.io.EOFException -> L24
                    r0 = 0
                    r6.i r1 = u6.v.f8792z     // Catch: java.io.EOFException -> Ld java.lang.NumberFormatException -> Lf java.io.IOException -> L16 z6.d -> L1d
                    java.lang.Object r4 = r1.read(r4)     // Catch: java.io.EOFException -> Ld java.lang.NumberFormatException -> Lf java.io.IOException -> L16 z6.d -> L1d
                    com.google.gson.JsonElement r4 = (com.google.gson.JsonElement) r4     // Catch: java.io.EOFException -> Ld java.lang.NumberFormatException -> Lf java.io.IOException -> L16 z6.d -> L1d
                    goto L2a
                Ld:
                    r4 = move-exception
                    goto L26
                Lf:
                    r3 = move-exception
                    r6.n r4 = new r6.n
                    r4.<init>(r3)
                    throw r4
                L16:
                    r3 = move-exception
                    r6.n r4 = new r6.n
                    r4.<init>(r3)
                    throw r4
                L1d:
                    r3 = move-exception
                    r6.n r4 = new r6.n
                    r4.<init>(r3)
                    throw r4
                L24:
                    r4 = move-exception
                    r0 = 1
                L26:
                    if (r0 == 0) goto Lb1
                    r6.o r4 = r6.o.P
                L2a:
                    org.maplibre.geojson.internal.typeadapters.RuntimeTypeAdapterFactory r0 = org.maplibre.geojson.internal.typeadapters.RuntimeTypeAdapterFactory.this
                    boolean r0 = org.maplibre.geojson.internal.typeadapters.RuntimeTypeAdapterFactory.access$000(r0)
                    if (r0 == 0) goto L41
                    com.google.gson.JsonObject r0 = r4.getAsJsonObject()
                    org.maplibre.geojson.internal.typeadapters.RuntimeTypeAdapterFactory r1 = org.maplibre.geojson.internal.typeadapters.RuntimeTypeAdapterFactory.this
                    java.lang.String r1 = org.maplibre.geojson.internal.typeadapters.RuntimeTypeAdapterFactory.access$100(r1)
                    com.google.gson.JsonElement r0 = r0.get(r1)
                    goto L4f
                L41:
                    com.google.gson.JsonObject r0 = r4.getAsJsonObject()
                    org.maplibre.geojson.internal.typeadapters.RuntimeTypeAdapterFactory r1 = org.maplibre.geojson.internal.typeadapters.RuntimeTypeAdapterFactory.this
                    java.lang.String r1 = org.maplibre.geojson.internal.typeadapters.RuntimeTypeAdapterFactory.access$100(r1)
                    com.google.gson.JsonElement r0 = r0.remove(r1)
                L4f:
                    java.lang.String r1 = "cannot deserialize "
                    if (r0 == 0) goto L8b
                    java.lang.String r0 = r0.getAsString()
                    java.util.Map r2 = r2
                    java.lang.Object r2 = r2.get(r0)
                    r6.u r2 = (r6.u) r2
                    if (r2 == 0) goto L66
                    java.lang.Object r3 = r2.fromJsonTree(r4)
                    return r3
                L66:
                    c8.f r4 = new c8.f
                    java.lang.StringBuilder r2 = new java.lang.StringBuilder
                    r2.<init>(r1)
                    org.maplibre.geojson.internal.typeadapters.RuntimeTypeAdapterFactory r3 = org.maplibre.geojson.internal.typeadapters.RuntimeTypeAdapterFactory.this
                    java.lang.Class r3 = org.maplibre.geojson.internal.typeadapters.RuntimeTypeAdapterFactory.access$200(r3)
                    r2.append(r3)
                    java.lang.String r3 = " subtype named "
                    r2.append(r3)
                    r2.append(r0)
                    java.lang.String r3 = "; did you forget to register a subtype?"
                    r2.append(r3)
                    java.lang.String r3 = r2.toString()
                    r4.<init>(r3)
                    throw r4
                L8b:
                    c8.f r4 = new c8.f
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    r0.<init>(r1)
                    org.maplibre.geojson.internal.typeadapters.RuntimeTypeAdapterFactory r1 = org.maplibre.geojson.internal.typeadapters.RuntimeTypeAdapterFactory.this
                    java.lang.Class r1 = org.maplibre.geojson.internal.typeadapters.RuntimeTypeAdapterFactory.access$200(r1)
                    r0.append(r1)
                    java.lang.String r1 = " because it does not define a field named "
                    r0.append(r1)
                    org.maplibre.geojson.internal.typeadapters.RuntimeTypeAdapterFactory r3 = org.maplibre.geojson.internal.typeadapters.RuntimeTypeAdapterFactory.this
                    java.lang.String r3 = org.maplibre.geojson.internal.typeadapters.RuntimeTypeAdapterFactory.access$100(r3)
                    r0.append(r3)
                    java.lang.String r3 = r0.toString()
                    r4.<init>(r3)
                    throw r4
                Lb1:
                    r6.n r3 = new r6.n
                    r3.<init>(r4)
                    throw r3
                */
                throw new UnsupportedOperationException("Method not decompiled: org.maplibre.geojson.internal.typeadapters.RuntimeTypeAdapterFactory.AnonymousClass1.read(z6.b):java.lang.Object");
            }

            @Override // r6.u
            public void write(c cVar, R r4) throws IOException {
                Class<?> cls = r4.getClass();
                u uVar = (u) linkedHashMap2.get(cls);
                if (uVar != null) {
                    JsonObject asJsonObject = uVar.toJsonTree(r4).getAsJsonObject();
                    if (RuntimeTypeAdapterFactory.this.maintainType) {
                        u6.v.f8792z.getClass();
                        i.b(asJsonObject, cVar);
                        return;
                    }
                    JsonObject jsonObject = new JsonObject();
                    if (!asJsonObject.has(RuntimeTypeAdapterFactory.this.typeFieldName)) {
                        jsonObject.add(RuntimeTypeAdapterFactory.this.typeFieldName, new JsonPrimitive((String) RuntimeTypeAdapterFactory.this.subtypeToLabel.get(cls)));
                        for (Map.Entry<String, JsonElement> entry2 : asJsonObject.entrySet()) {
                            jsonObject.add(entry2.getKey(), entry2.getValue());
                        }
                        u6.v.f8792z.getClass();
                        i.b(jsonObject, cVar);
                        return;
                    }
                    throw new RuntimeException("cannot serialize " + cls.getName() + " because it already defines a field named " + RuntimeTypeAdapterFactory.this.typeFieldName);
                }
                throw new RuntimeException("cannot serialize " + cls.getName() + "; did you forget to register a subtype?");
            }
        }.nullSafe();
    }

    public RuntimeTypeAdapterFactory<T> registerSubtype(Class<? extends T> cls, String str) {
        if (cls != null && str != null) {
            if (!this.subtypeToLabel.containsKey(cls) && !this.labelToSubtype.containsKey(str)) {
                this.labelToSubtype.put(str, cls);
                this.subtypeToLabel.put(cls, str);
                return this;
            }
            throw new IllegalArgumentException("types and labels must be unique");
        }
        throw null;
    }

    public static <T> RuntimeTypeAdapterFactory<T> of(Class<T> cls, String str) {
        return new RuntimeTypeAdapterFactory<>(cls, str, false);
    }

    public static <T> RuntimeTypeAdapterFactory<T> of(Class<T> cls) {
        return new RuntimeTypeAdapterFactory<>(cls, "type", false);
    }

    public RuntimeTypeAdapterFactory<T> registerSubtype(Class<? extends T> cls) {
        return registerSubtype(cls, cls.getSimpleName());
    }
}
