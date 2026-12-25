package y7;

import java.util.Locale;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class n0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f10105a = d8.c0.I(new c8.j("state_capital", "City"), new c8.j("capital", "Capital"), new c8.j("isolated_dwelling", "Farmstead"), new c8.j("residential", "Street"), new c8.j("unclassified", "Road"), new c8.j("tertiary", "Street"), new c8.j("secondary", "Main street"), new c8.j("primary", "Main road"), new c8.j("trunk", "Highway"), new c8.j("motorway", "Motorway"), new c8.j("living_street", "Street"), new c8.j("pedestrian", "Pedestrian street"), new c8.j("footway", "Footpath"), new c8.j("service", "Service road"), new c8.j("track", "Track"), new c8.j("doityourself", "Hardware store"), new c8.j("books", "Bookshop"), new c8.j("clothes", "Clothes shop"), new c8.j("atm", "ATM"), new c8.j("grave_yard", "Cemetery"), new c8.j("townhall", "Town hall"), new c8.j("general", "General store"), new c8.j("convenience", "Convenience store"), new c8.j("chemist", "Drugstore"), new c8.j("computer", "Computer shop"), new c8.j("video", "Video shop"), new c8.j("car", "Car dealer"), new c8.j("bicycle", "Bike shop"), new c8.j("sports", "Sports shop"), new c8.j("outdoor", "Outdoor shop"), new c8.j("shoes", "Shoe shop"), new c8.j("toys", "Toy shop"), new c8.j("gift", "Gift shop"), new c8.j("jewelry", "Jewelry shop"), new c8.j("furniture", "Furniture shop"), new c8.j("electronics", "Electronics shop"), new c8.j("mobile_phone", "Phone shop"), new c8.j("beauty", "Beauty salon"), new c8.j("alcohol", "Liquor store"), new c8.j("beverages", "Drinks shop"), new c8.j("confectionery", "Sweet shop"), new c8.j("stationery", "Stationery shop"), new c8.j("information", "Tourist information"), new c8.j("pitch", "Sports field"), new c8.j("diplomatic", "Embassy"), new c8.j("phone", "Emergency phone"), new c8.j("emergency_access_point", "Emergency meeting point"), new c8.j("water_works", "Waterworks"), new c8.j("wastewater_plant", "Sewage plant"), new c8.j("aerialway_station", "Cable car station"), new c8.j("surveillance", "Security camera"), new c8.j("telephone", "Phone box"), new c8.j("arts_centre", "Arts center"), new c8.j("community_centre", "Community center"), new c8.j("sports_centre", "Sports center"), new c8.j("garden_centre", "Garden center"));

    /* JADX WARN: Type inference failed for: r0v0, types: [java.util.Map, java.lang.Object] */
    public static String a(String str) {
        String str2 = (String) f10105a.get(str);
        if (str2 != null) {
            return str2;
        }
        if (a9.u.J(str, "_link")) {
            return a(a9.n.Y(5, str));
        }
        String O = a9.u.O(str, '_', ' ');
        if (O.length() > 0) {
            StringBuilder sb2 = new StringBuilder();
            String valueOf = String.valueOf(O.charAt(0));
            s8.j.d("null cannot be cast to non-null type java.lang.String", valueOf);
            String upperCase = valueOf.toUpperCase(Locale.ROOT);
            s8.j.e("toUpperCase(...)", upperCase);
            sb2.append((Object) upperCase);
            String substring = O.substring(1);
            s8.j.e("substring(...)", substring);
            sb2.append(substring);
            return sb2.toString();
        }
        return O;
    }
}
