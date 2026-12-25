package com.oxprobabillity.hardtack;

import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class wk {

    /* renamed from: a, reason: collision with root package name */
    public static final List f2347a = z.c.K(new vk("essentials", "Essentials", "star.fill", z.c.K(new ki("hardtack_{l}_survival", "Survival encyclopedia", "backpack.fill", "The Wikipedia articles that matter most in an emergency: first aid, water, food, shelter, repairs. With pictures."), new ki("wikipedia_{l}_medicine", "WikiMed", "stethoscope", "Medical articles from Wikipedia."), new ki("zimgit-water_en", "Water treatment", "drop.fill", "Field manuals on finding, cleaning and storing water."), new ki("zimgit-medicine_en", "Medical library", "cross.case.fill", "First-aid and field medicine handbooks as PDFs."), new ki("nhs.uk_en_medicines", "Medicines A to Z", "pills.fill", "What each medicine does, doses and warnings. From the NHS."), new ki("zimgit-food-preparation_en", "Food for preppers", "fork.knife", "Cooking and preserving food when shops are empty."), new ki("zimgit-knots_en", "Library of knots", "lasso", "Step-by-step knots for rope, rescue and shelter."), new ki("zimgit-post-disaster_en", "After a disaster", "house.lodge.fill", "Rebuilding: shelter, sanitation, power, transport."), new ki("outdoors.stackexchange.com_en_all", "The Great Outdoors", "tent.fill", "Real answers about camping, weather and wildlife."))), new vk("wikipedia", "Wikipedia", "globe", z.c.K(new ki("wikipedia_{l}_top", "Best of Wikipedia", "rosette", "The most important articles. The best value for the space."), new ki("wikipedia_{l}_all", "All of Wikipedia", "globe", "Every article. The whole thing."), new ki("wikipedia_en_top1m", "Top million articles", "square.stack.3d.up.fill", "Nearly everything people actually look up."), new ki("wikipedia_en-simple_all", "Simple English", "textformat.size", "Short sentences, basic words. Good for kids and learners."), new ki("wikipedia_{l}_geography", "Geography", "mountain.2.fill", "Countries, cities, rivers, mountains."), new ki("wikipedia_{l}_history", "History", "building.columns.fill", "How people got through it last time."))), new vk("health", "Health", "cross.case.fill", z.c.K(new ki("wikipedia_{l}_medicine", "WikiMed", "stethoscope", "Medical articles from Wikipedia."), new ki("medlineplus.gov_{l}_all", "MedlinePlus", "heart.text.square.fill", "Conditions, tests and drugs in plain language. US National Library of Medicine."), new ki("mdwiki_en_all", "MDWiki", "stethoscope", "Medical encyclopedia edited by doctors."), new ki("irp.fas.org_en_military-medicine", "Military medicine", "shield.lefthalf.filled", "Field manuals for treating people far from a hospital."), new ki("wwwnc.cdc.gov_en_all", "Travelers' health", "airplane", "Diseases, vaccines and outbreaks by country. From the CDC."), new ki("medicalsciences.stackexchange.com_en_all", "Medical questions", "bubble.left.and.text.bubble.right.fill", "Answers with references."), new ki("wikivet.net_en_all", "WikiVet", "pawprint.fill", "Animal medicine, for livestock and pets."))), new vk("homestead", "Grow, cook, build", "leaf.fill", z.c.K(new ki("cd3wdproject.org_en_all", "CD3WD", "hammer.fill", "Low-tech village skills: farming, building, water, energy."), new ki("appropedia_en_all", "Appropedia", "leaf.arrow.circlepath", "Do-it-yourself sustainable technology."), new ki("gardening.stackexchange.com_en_all", "Gardening", "carrot.fill", "Growing food, soil, pests."), new ki("kochwiki.org_de_all", "Koch-Wiki", "fork.knife", "Recipes and kitchen basics, written by its readers."), new ki("cuisinelibre.org_fr_all", "Cuisine Libre", "fork.knife", "Recipes and kitchen basics, written by its readers."), new ki("based.cooking_en_all", "Based Cooking", "frying.pan.fill", "Simple recipes, no life stories."), new ki("cooking.stackexchange.com_en_all", "Cooking answers", "fork.knife", "Substitutions, storage, safety."), new ki("energypedia_en_all", "Energypedia", "bolt.fill", "Solar, biogas, wind and stoves off the grid."), new ki("diy.stackexchange.com_en_all", "Home improvement", "wrench.and.screwdriver.fill", "Plumbing, wiring, walls."), new ki("woodworking.stackexchange.com_en_all", "Woodworking", "tree.fill", "Joints, tools, wood."), new ki("ready.gov_{l}_all", "Ready.gov", "exclamationmark.shield.fill", "Official US preparedness site, complete."), new ki("urban-prepper_en_all", "Urban Prepper", "play.rectangle.fill", "Video channel on getting ready in a city."))), new vk("repair", "Fix things", "wrench.adjustable.fill", z.c.K(new ki("ifixit_{l}_all", "iFixit", "wrench.and.screwdriver.fill", "Every repair guide, with photos."), new ki("mechanics.stackexchange.com_en_all", "Car mechanics", "car.fill", "Keep the engine running."), new ki("electronics.stackexchange.com_en_all", "Electronics", "cpu.fill", "Circuits, power supplies, batteries."), new ki("bicycles.stackexchange.com_en_all", "Bicycles", "bicycle", "Transport that needs no fuel."), new ki("ham.stackexchange.com_en_all", "Amateur radio", "antenna.radiowaves.left.and.right", "Antennas, bands, talking without a network."), new ki("raspberrypi.stackexchange.com_en_all", "Raspberry Pi", "memorychip.fill", "Small computers that run on a battery."))), new vk("languages", "Words and travel", "character.book.closed.fill", z.c.K(new ki("wiktionary_en-simple_all", "Simple dictionary", "character.book.closed.fill", "Common English words explained simply. Tiny."), new ki("wiktionary_{l}_all", "Wiktionary", "character.book.closed.fill", "Full dictionary with translations into hundreds of languages."), new ki("wikivoyage_{l}_all", "Wikivoyage", "suitcase.fill", "Travel guide to the world, with phrasebooks."), new ki("theworldfactbook_en_all", "World Factbook", "flag.fill", "Every country in numbers. 2020 edition."))), new vk("books", "Books", "books.vertical.fill", z.c.K(new ki("gutenberg_{l}_all", "Project Gutenberg", "books.vertical.fill", "The public-domain library."), new ki("wikibooks_{l}_all", "Wikibooks", "book.fill", "Open textbooks and manuals."), new ki("wikisource_{l}_all", "Wikisource", "scroll.fill", "Original texts: laws, speeches, classics."))), new vk("learn", "School", "graduationcap.fill", z.c.K(new ki("phet_{l}_all", "PhET simulations", "atom", "Interactive physics, chemistry and maths."), new ki("klexikon_de_all", "Klexikon", "figure.and.child.holdinghands", "Encyclopedia for children."), new ki("vikidia_{l}_all", "Vikidia", "figure.and.child.holdinghands", "Encyclopedia for children."), new ki("wikiversity_{l}_all", "Wikiversity", "graduationcap.fill", "Courses at university level."), new ki("libretexts.org_en_math", "Maths textbooks", "function", "LibreTexts, complete."), new ki("libretexts.org_en_chem", "Chemistry textbooks", "flask.fill", "LibreTexts, complete."), new ki("physics.stackexchange.com_en_all", "Physics answers", "scalemass.fill", "Why things work."))), new vk("developers", "For programmers", "terminal.fill", z.c.K(new ki("stackoverflow.com_en_all", "Stack Overflow", "square.stack.3d.up.fill", "Every question and answer."), new ki("unix.stackexchange.com_en_all", "Unix & Linux", "terminal.fill", "Shell, kernels, daemons."), new ki("archlinux_en_all", "ArchWiki", "doc.plaintext.fill", "The best Linux manual there is."), new ki("devdocs_en_python", "Python docs", "curlybraces", "Language and library reference."), new ki("devdocs_en_c", "C docs", "c.square.fill", "Language and library reference."), new ki("devdocs_en_bash", "Bash docs", "terminal", "The shell manual."), new ki("devdocs_en_git", "Git docs", "arrow.triangle.branch", "Undo that commit."), new ki("devdocs_en_javascript", "JavaScript docs", "curlybraces.square.fill", "Language reference."))));

    /* JADX WARN: Multi-variable type inference failed */
    public static ki a(s1 s1Var) {
        ki kiVar;
        s8.j.f("e", s1Var);
        String str = s1Var.f2160b;
        Iterator it = f2347a.iterator();
        do {
            kiVar = null;
            if (!it.hasNext()) {
                break;
            }
            Iterator it2 = ((vk) it.next()).f2313d.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                ki kiVar2 = (ki) next;
                List r02 = a9.n.r0(kiVar2.f1879a, new String[]{"{l}"});
                boolean z3 = false;
                String str2 = (String) r02.get(0);
                String str3 = (String) d8.o.k0(r02, 1);
                if (str3 == null) {
                    z3 = s8.j.b(str, kiVar2.f1879a);
                } else if (a9.u.R(str, str2, false) && a9.u.J(str, str3)) {
                    if (str.length() > str3.length() + str2.length()) {
                        if (!a9.n.W(a9.n.Y(str3.length(), a9.n.X(str2.length(), str)), '_')) {
                            z3 = true;
                        }
                    }
                }
                if (z3) {
                    kiVar = next;
                    break;
                }
            }
            kiVar = kiVar;
        } while (kiVar == null);
        return kiVar;
    }

    public static of b(s1 s1Var) {
        String str;
        String str2;
        String c10;
        String i10;
        String str3;
        s8.j.f("e", s1Var);
        ki a10 = a(s1Var);
        String str4 = null;
        if (a10 != null) {
            str = a10.f1880b;
        } else {
            str = null;
        }
        if (a10 != null) {
            str2 = a10.f1882d;
        } else {
            str2 = null;
        }
        if (a10 != null) {
            c10 = a10.f1881c;
        } else {
            c10 = c(s1Var);
        }
        String str5 = c10;
        String c11 = s1Var.c();
        lf lfVar = lf.R;
        if (str == null) {
            str = s1Var.f2162d;
        }
        String str6 = str;
        if (str2 == null) {
            str2 = s1Var.e;
        }
        String str7 = str2;
        String f10 = s1Var.f();
        long j7 = s1Var.f2168k;
        String x02 = a9.n.x0(7, s1Var.f2169l);
        String str8 = s1Var.f2167j;
        String u02 = a9.n.u0(str8, '/', str8);
        if (s1Var.e()) {
            i10 = null;
        } else {
            i10 = e2.a.i(s1Var.f(), ".sha256");
        }
        String str9 = s1Var.f2170m;
        if (s1Var.e()) {
            str3 = "Hardtack";
        } else {
            str3 = "Kiwix";
        }
        String str10 = str3;
        if (s1Var.f2161c.length() != 0) {
            str4 = s1Var.b();
        }
        return new of(c11, lfVar, str6, str7, str5, f10, j7, x02, u02, i10, str9, str10, (String) null, str4, 20480);
    }

    public static String c(s1 s1Var) {
        s8.j.f("e", s1Var);
        String str = s1Var.f2165h;
        String str2 = s1Var.f2164g;
        String str3 = s1Var.f2160b;
        String j7 = e2.a.j(str, str2, str3);
        Locale locale = Locale.ROOT;
        s8.j.e("ROOT", locale);
        String lowerCase = j7.toLowerCase(locale);
        s8.j.e("toLowerCase(...)", lowerCase);
        if (a9.n.V(lowerCase, "medic", false)) {
            return "cross.case.fill";
        }
        if (a9.n.V(lowerCase, "wikipedia", false)) {
            return "globe";
        }
        if (a9.n.V(lowerCase, "wiktionary", false)) {
            return "character.book.closed.fill";
        }
        if (a9.n.V(lowerCase, "wikivoyage", false)) {
            return "suitcase.fill";
        }
        if (!a9.n.V(lowerCase, "gutenberg", false) && !a9.n.V(lowerCase, "wikisource", false) && !a9.n.V(lowerCase, "books", false)) {
            if (a9.n.V(lowerCase, "ted", false) && a9.u.R(str3, "ted", false)) {
                return "play.rectangle.fill";
            }
            if (a9.n.V(lowerCase, "stack_exchange", false)) {
                return "bubble.left.and.text.bubble.right.fill";
            }
            if (a9.n.V(lowerCase, "ifixit", false)) {
                return "wrench.and.screwdriver.fill";
            }
            if (a9.n.V(lowerCase, "devdocs", false)) {
                return "curlybraces";
            }
            if (a9.n.V(lowerCase, "phet", false)) {
                return "atom";
            }
            if (a9.n.V(lowerCase, "gaming", false)) {
                return "gamecontroller.fill";
            }
            return "book.closed.fill";
        }
        return "books.vertical.fill";
    }
}
