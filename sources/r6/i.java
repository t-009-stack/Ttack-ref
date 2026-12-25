package r6;

import com.github.luben.zstd.BuildConfig;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicIntegerArray;
import org.maplibre.android.log.Logger;
import s.y;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i extends u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7963a;

    public /* synthetic */ i(int i10) {
        this.f7963a = i10;
    }

    public static JsonElement a(z6.b bVar, int i10) {
        int h6 = y.h(i10);
        if (h6 != 5) {
            if (h6 != 6) {
                if (h6 != 7) {
                    if (h6 == 8) {
                        bVar.K();
                        return o.P;
                    }
                    throw new IllegalStateException("Unexpected token: ".concat(e2.a.v(i10)));
                }
                return new JsonPrimitive(Boolean.valueOf(bVar.A()));
            }
            return new JsonPrimitive(new t6.j(bVar.M()));
        }
        return new JsonPrimitive(bVar.M());
    }

    public static void b(JsonElement jsonElement, z6.c cVar) {
        if (jsonElement != null && !jsonElement.isJsonNull()) {
            if (jsonElement.isJsonPrimitive()) {
                JsonPrimitive asJsonPrimitive = jsonElement.getAsJsonPrimitive();
                if (asJsonPrimitive.isNumber()) {
                    cVar.C(asJsonPrimitive.getAsNumber());
                    return;
                } else if (asJsonPrimitive.isBoolean()) {
                    cVar.G(asJsonPrimitive.getAsBoolean());
                    return;
                } else {
                    cVar.E(asJsonPrimitive.getAsString());
                    return;
                }
            }
            if (jsonElement.isJsonArray()) {
                cVar.e();
                Iterator<JsonElement> it = jsonElement.getAsJsonArray().iterator();
                while (it.hasNext()) {
                    b(it.next(), cVar);
                }
                cVar.l();
                return;
            }
            if (jsonElement.isJsonObject()) {
                cVar.g();
                for (Map.Entry<String, JsonElement> entry : jsonElement.getAsJsonObject().entrySet()) {
                    cVar.n(entry.getKey());
                    b(entry.getValue(), cVar);
                }
                cVar.m();
                return;
            }
            throw new IllegalArgumentException("Couldn't write " + jsonElement.getClass());
        }
        cVar.p();
    }

    @Override // r6.u
    public final Object read(z6.b bVar) {
        String str;
        String str2;
        JsonElement jsonArray;
        String str3;
        JsonElement jsonArray2;
        boolean z3;
        boolean z10;
        switch (this.f7963a) {
            case 0:
                if (bVar.O() == 9) {
                    bVar.K();
                    return null;
                }
                return Double.valueOf(bVar.C());
            case BuildConfig.VERSION_CODE /* 1 */:
                if (bVar.O() == 9) {
                    bVar.K();
                    return null;
                }
                return Float.valueOf((float) bVar.C());
            case Logger.VERBOSE /* 2 */:
                if (bVar.O() == 9) {
                    bVar.K();
                    return null;
                }
                return Long.valueOf(bVar.G());
            case Logger.DEBUG /* 3 */:
                ArrayList arrayList = new ArrayList();
                bVar.c();
                while (bVar.v()) {
                    try {
                        arrayList.add(Integer.valueOf(bVar.E()));
                    } catch (NumberFormatException e) {
                        throw new RuntimeException(e);
                    }
                }
                bVar.l();
                int size = arrayList.size();
                AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
                for (int i10 = 0; i10 < size; i10++) {
                    atomicIntegerArray.set(i10, ((Integer) arrayList.get(i10)).intValue());
                }
                return atomicIntegerArray;
            case Logger.INFO /* 4 */:
                if (bVar.O() == 9) {
                    bVar.K();
                    return null;
                }
                try {
                    return Long.valueOf(bVar.G());
                } catch (NumberFormatException e10) {
                    throw new RuntimeException(e10);
                }
            case 5:
                if (bVar.O() == 9) {
                    bVar.K();
                    return null;
                }
                return Float.valueOf((float) bVar.C());
            case 6:
                if (bVar.O() == 9) {
                    bVar.K();
                    return null;
                }
                return Double.valueOf(bVar.C());
            case 7:
                if (bVar.O() == 9) {
                    bVar.K();
                    return null;
                }
                String M = bVar.M();
                if (M.length() == 1) {
                    return Character.valueOf(M.charAt(0));
                }
                StringBuilder m10 = e2.a.m("Expecting character, got: ", M, "; at ");
                m10.append(bVar.u());
                throw new RuntimeException(m10.toString());
            case 8:
                int O = bVar.O();
                if (O == 9) {
                    bVar.K();
                    return null;
                }
                if (O == 8) {
                    return Boolean.toString(bVar.A());
                }
                return bVar.M();
            case j1.d.f4947d /* 9 */:
                if (bVar.O() == 9) {
                    bVar.K();
                    return null;
                }
                String M2 = bVar.M();
                try {
                    return new BigDecimal(M2);
                } catch (NumberFormatException e11) {
                    StringBuilder m11 = e2.a.m("Failed parsing '", M2, "' as BigDecimal; at path ");
                    m11.append(bVar.u());
                    throw new RuntimeException(m11.toString(), e11);
                }
            case j1.d.f4948f /* 10 */:
                if (bVar.O() == 9) {
                    bVar.K();
                    return null;
                }
                String M3 = bVar.M();
                try {
                    return new BigInteger(M3);
                } catch (NumberFormatException e12) {
                    StringBuilder m12 = e2.a.m("Failed parsing '", M3, "' as BigInteger; at path ");
                    m12.append(bVar.u());
                    throw new RuntimeException(m12.toString(), e12);
                }
            case 11:
                if (bVar.O() == 9) {
                    bVar.K();
                    return null;
                }
                return new t6.j(bVar.M());
            case 12:
                if (bVar.O() == 9) {
                    bVar.K();
                    return null;
                }
                return new StringBuilder(bVar.M());
            case 13:
                throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
            case 14:
                if (bVar.O() == 9) {
                    bVar.K();
                    return null;
                }
                return new StringBuffer(bVar.M());
            case j1.d.f4950h /* 15 */:
                if (bVar.O() == 9) {
                    bVar.K();
                    return null;
                }
                String M4 = bVar.M();
                if ("null".equals(M4)) {
                    return null;
                }
                return new URL(M4);
            case 16:
                if (bVar.O() == 9) {
                    bVar.K();
                    return null;
                }
                try {
                    String M5 = bVar.M();
                    if ("null".equals(M5)) {
                        return null;
                    }
                    return new URI(M5);
                } catch (URISyntaxException e13) {
                    throw new RuntimeException(e13);
                }
            case 17:
                if (bVar.O() == 9) {
                    bVar.K();
                    return null;
                }
                return InetAddress.getByName(bVar.M());
            case 18:
                if (bVar.O() == 9) {
                    bVar.K();
                    return null;
                }
                String M6 = bVar.M();
                try {
                    return UUID.fromString(M6);
                } catch (IllegalArgumentException e14) {
                    StringBuilder m13 = e2.a.m("Failed parsing '", M6, "' as UUID; at path ");
                    m13.append(bVar.u());
                    throw new RuntimeException(m13.toString(), e14);
                }
            case 19:
                String M7 = bVar.M();
                try {
                    return Currency.getInstance(M7);
                } catch (IllegalArgumentException e15) {
                    StringBuilder m14 = e2.a.m("Failed parsing '", M7, "' as Currency; at path ");
                    m14.append(bVar.u());
                    throw new RuntimeException(m14.toString(), e15);
                }
            case 20:
                if (bVar.O() == 9) {
                    bVar.K();
                    return null;
                }
                bVar.e();
                int i11 = 0;
                int i12 = 0;
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                while (bVar.O() != 4) {
                    String I = bVar.I();
                    int E = bVar.E();
                    if ("year".equals(I)) {
                        i11 = E;
                    } else if ("month".equals(I)) {
                        i12 = E;
                    } else if ("dayOfMonth".equals(I)) {
                        i13 = E;
                    } else if ("hourOfDay".equals(I)) {
                        i14 = E;
                    } else if ("minute".equals(I)) {
                        i15 = E;
                    } else if ("second".equals(I)) {
                        i16 = E;
                    }
                }
                bVar.m();
                return new GregorianCalendar(i11, i12, i13, i14, i15, i16);
            case 21:
                String str4 = null;
                if (bVar.O() == 9) {
                    bVar.K();
                    return null;
                }
                StringTokenizer stringTokenizer = new StringTokenizer(bVar.M(), "_");
                if (stringTokenizer.hasMoreElements()) {
                    str = stringTokenizer.nextToken();
                } else {
                    str = null;
                }
                if (stringTokenizer.hasMoreElements()) {
                    str2 = stringTokenizer.nextToken();
                } else {
                    str2 = null;
                }
                if (stringTokenizer.hasMoreElements()) {
                    str4 = stringTokenizer.nextToken();
                }
                if (str2 == null && str4 == null) {
                    return new Locale(str);
                }
                if (str4 == null) {
                    return new Locale(str, str2);
                }
                return new Locale(str, str2, str4);
            case 22:
                if (bVar instanceof u6.h) {
                    u6.h hVar = (u6.h) bVar;
                    int O2 = hVar.O();
                    if (O2 != 5 && O2 != 2 && O2 != 4 && O2 != 10) {
                        JsonElement jsonElement = (JsonElement) hVar.a0();
                        hVar.U();
                        return jsonElement;
                    }
                    throw new IllegalStateException("Unexpected " + e2.a.v(O2) + " when reading a JsonElement.");
                }
                int O3 = bVar.O();
                int h6 = y.h(O3);
                if (h6 != 0) {
                    if (h6 != 2) {
                        jsonArray = null;
                    } else {
                        bVar.e();
                        jsonArray = new JsonObject();
                    }
                } else {
                    bVar.c();
                    jsonArray = new JsonArray();
                }
                if (jsonArray == null) {
                    return a(bVar, O3);
                }
                ArrayDeque arrayDeque = new ArrayDeque();
                while (true) {
                    if (bVar.v()) {
                        if (jsonArray instanceof JsonObject) {
                            str3 = bVar.I();
                        } else {
                            str3 = null;
                        }
                        int O4 = bVar.O();
                        int h10 = y.h(O4);
                        if (h10 != 0) {
                            if (h10 != 2) {
                                jsonArray2 = null;
                            } else {
                                bVar.e();
                                jsonArray2 = new JsonObject();
                            }
                        } else {
                            bVar.c();
                            jsonArray2 = new JsonArray();
                        }
                        if (jsonArray2 != null) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (jsonArray2 == null) {
                            jsonArray2 = a(bVar, O4);
                        }
                        if (jsonArray instanceof JsonArray) {
                            ((JsonArray) jsonArray).add(jsonArray2);
                        } else {
                            ((JsonObject) jsonArray).add(str3, jsonArray2);
                        }
                        if (z3) {
                            arrayDeque.addLast(jsonArray);
                            jsonArray = jsonArray2;
                        }
                    } else {
                        if (jsonArray instanceof JsonArray) {
                            bVar.l();
                        } else {
                            bVar.m();
                        }
                        if (arrayDeque.isEmpty()) {
                            return jsonArray;
                        }
                        jsonArray = (JsonElement) arrayDeque.removeLast();
                    }
                }
            case 23:
                BitSet bitSet = new BitSet();
                bVar.c();
                int O5 = bVar.O();
                int i17 = 0;
                while (O5 != 2) {
                    int h11 = y.h(O5);
                    if (h11 != 5 && h11 != 6) {
                        if (h11 == 7) {
                            z10 = bVar.A();
                        } else {
                            throw new RuntimeException("Invalid bitset value type: " + e2.a.v(O5) + "; at path " + bVar.o());
                        }
                    } else {
                        int E2 = bVar.E();
                        if (E2 == 0) {
                            z10 = false;
                        } else if (E2 == 1) {
                            z10 = true;
                        } else {
                            StringBuilder l10 = e2.a.l(E2, "Invalid bitset value ", ", expected 0 or 1; at path ");
                            l10.append(bVar.u());
                            throw new RuntimeException(l10.toString());
                        }
                    }
                    if (z10) {
                        bitSet.set(i17);
                    }
                    i17++;
                    O5 = bVar.O();
                }
                bVar.l();
                return bitSet;
            case 24:
                int O6 = bVar.O();
                if (O6 == 9) {
                    bVar.K();
                    return null;
                }
                if (O6 == 6) {
                    return Boolean.valueOf(Boolean.parseBoolean(bVar.M()));
                }
                return Boolean.valueOf(bVar.A());
            case 25:
                if (bVar.O() == 9) {
                    bVar.K();
                    return null;
                }
                return Boolean.valueOf(bVar.M());
            case 26:
                if (bVar.O() == 9) {
                    bVar.K();
                    return null;
                }
                try {
                    int E3 = bVar.E();
                    if (E3 <= 255 && E3 >= -128) {
                        return Byte.valueOf((byte) E3);
                    }
                    StringBuilder l11 = e2.a.l(E3, "Lossy conversion from ", " to byte; at path ");
                    l11.append(bVar.u());
                    throw new RuntimeException(l11.toString());
                } catch (NumberFormatException e16) {
                    throw new RuntimeException(e16);
                }
            case 27:
                if (bVar.O() == 9) {
                    bVar.K();
                    return null;
                }
                try {
                    int E4 = bVar.E();
                    if (E4 <= 65535 && E4 >= -32768) {
                        return Short.valueOf((short) E4);
                    }
                    StringBuilder l12 = e2.a.l(E4, "Lossy conversion from ", " to short; at path ");
                    l12.append(bVar.u());
                    throw new RuntimeException(l12.toString());
                } catch (NumberFormatException e17) {
                    throw new RuntimeException(e17);
                }
            default:
                if (bVar.O() == 9) {
                    bVar.K();
                    return null;
                }
                try {
                    return Integer.valueOf(bVar.E());
                } catch (NumberFormatException e18) {
                    throw new RuntimeException(e18);
                }
        }
    }

    @Override // r6.u
    public final void write(z6.c cVar, Object obj) {
        String valueOf;
        String sb2;
        String stringBuffer;
        String externalForm;
        String aSCIIString;
        String hostAddress;
        String uuid;
        String locale;
        String bool;
        switch (this.f7963a) {
            case 0:
                Number number = (Number) obj;
                if (number == null) {
                    cVar.p();
                    return;
                }
                double doubleValue = number.doubleValue();
                l.a(doubleValue);
                cVar.y(doubleValue);
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                Number number2 = (Number) obj;
                if (number2 == null) {
                    cVar.p();
                    return;
                }
                float floatValue = number2.floatValue();
                l.a(floatValue);
                if (!(number2 instanceof Float)) {
                    number2 = Float.valueOf(floatValue);
                }
                cVar.C(number2);
                return;
            case Logger.VERBOSE /* 2 */:
                Number number3 = (Number) obj;
                if (number3 == null) {
                    cVar.p();
                    return;
                } else {
                    cVar.E(number3.toString());
                    return;
                }
            case Logger.DEBUG /* 3 */:
                cVar.e();
                int length = ((AtomicIntegerArray) obj).length();
                for (int i10 = 0; i10 < length; i10++) {
                    cVar.z(r5.get(i10));
                }
                cVar.l();
                return;
            case Logger.INFO /* 4 */:
                Number number4 = (Number) obj;
                if (number4 == null) {
                    cVar.p();
                    return;
                } else {
                    cVar.z(number4.longValue());
                    return;
                }
            case 5:
                Number number5 = (Number) obj;
                if (number5 == null) {
                    cVar.p();
                    return;
                }
                if (!(number5 instanceof Float)) {
                    number5 = Float.valueOf(number5.floatValue());
                }
                cVar.C(number5);
                return;
            case 6:
                Number number6 = (Number) obj;
                if (number6 == null) {
                    cVar.p();
                    return;
                } else {
                    cVar.y(number6.doubleValue());
                    return;
                }
            case 7:
                Character ch = (Character) obj;
                if (ch == null) {
                    valueOf = null;
                } else {
                    valueOf = String.valueOf(ch);
                }
                cVar.E(valueOf);
                return;
            case 8:
                cVar.E((String) obj);
                return;
            case j1.d.f4947d /* 9 */:
                cVar.C((BigDecimal) obj);
                return;
            case j1.d.f4948f /* 10 */:
                cVar.C((BigInteger) obj);
                return;
            case 11:
                cVar.C((t6.j) obj);
                return;
            case 12:
                StringBuilder sb3 = (StringBuilder) obj;
                if (sb3 == null) {
                    sb2 = null;
                } else {
                    sb2 = sb3.toString();
                }
                cVar.E(sb2);
                return;
            case 13:
                throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + ((Class) obj).getName() + ". Forgot to register a type adapter?");
            case 14:
                StringBuffer stringBuffer2 = (StringBuffer) obj;
                if (stringBuffer2 == null) {
                    stringBuffer = null;
                } else {
                    stringBuffer = stringBuffer2.toString();
                }
                cVar.E(stringBuffer);
                return;
            case j1.d.f4950h /* 15 */:
                URL url = (URL) obj;
                if (url == null) {
                    externalForm = null;
                } else {
                    externalForm = url.toExternalForm();
                }
                cVar.E(externalForm);
                return;
            case 16:
                URI uri = (URI) obj;
                if (uri == null) {
                    aSCIIString = null;
                } else {
                    aSCIIString = uri.toASCIIString();
                }
                cVar.E(aSCIIString);
                return;
            case 17:
                InetAddress inetAddress = (InetAddress) obj;
                if (inetAddress == null) {
                    hostAddress = null;
                } else {
                    hostAddress = inetAddress.getHostAddress();
                }
                cVar.E(hostAddress);
                return;
            case 18:
                UUID uuid2 = (UUID) obj;
                if (uuid2 == null) {
                    uuid = null;
                } else {
                    uuid = uuid2.toString();
                }
                cVar.E(uuid);
                return;
            case 19:
                cVar.E(((Currency) obj).getCurrencyCode());
                return;
            case 20:
                if (((Calendar) obj) == null) {
                    cVar.p();
                    return;
                }
                cVar.g();
                cVar.n("year");
                cVar.z(r5.get(1));
                cVar.n("month");
                cVar.z(r5.get(2));
                cVar.n("dayOfMonth");
                cVar.z(r5.get(5));
                cVar.n("hourOfDay");
                cVar.z(r5.get(11));
                cVar.n("minute");
                cVar.z(r5.get(12));
                cVar.n("second");
                cVar.z(r5.get(13));
                cVar.m();
                return;
            case 21:
                Locale locale2 = (Locale) obj;
                if (locale2 == null) {
                    locale = null;
                } else {
                    locale = locale2.toString();
                }
                cVar.E(locale);
                return;
            case 22:
                b((JsonElement) obj, cVar);
                return;
            case 23:
                BitSet bitSet = (BitSet) obj;
                cVar.e();
                int length2 = bitSet.length();
                for (int i11 = 0; i11 < length2; i11++) {
                    cVar.z(bitSet.get(i11) ? 1L : 0L);
                }
                cVar.l();
                return;
            case 24:
                cVar.A((Boolean) obj);
                return;
            case 25:
                Boolean bool2 = (Boolean) obj;
                if (bool2 == null) {
                    bool = "null";
                } else {
                    bool = bool2.toString();
                }
                cVar.E(bool);
                return;
            case 26:
                if (((Number) obj) == null) {
                    cVar.p();
                    return;
                } else {
                    cVar.z(r5.byteValue());
                    return;
                }
            case 27:
                if (((Number) obj) == null) {
                    cVar.p();
                    return;
                } else {
                    cVar.z(r5.shortValue());
                    return;
                }
            default:
                if (((Number) obj) == null) {
                    cVar.p();
                    return;
                } else {
                    cVar.z(r5.intValue());
                    return;
                }
        }
    }
}
