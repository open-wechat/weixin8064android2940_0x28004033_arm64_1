package yq0;

import com.google.android.gms.stats.netstats.NetstatsParserPatterns;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class g {

    /* renamed from: d, reason: collision with root package name */
    public static final g f438509d;

    /* renamed from: e, reason: collision with root package name */
    public static final g f438510e;

    /* renamed from: f, reason: collision with root package name */
    public static final g f438511f;

    /* renamed from: g, reason: collision with root package name */
    public static final g f438512g;

    /* renamed from: h, reason: collision with root package name */
    public static final g f438513h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ g[] f438514i;

    static {
        g gVar = new g(NetstatsParserPatterns.TYPE_BACKGROUND_PATTERN, 0);
        f438509d = gVar;
        g gVar2 = new g("BEAUTY", 1);
        f438510e = gVar2;
        g gVar3 = new g("MAKEUP", 2);
        f438511f = gVar3;
        g gVar4 = new g("FILTER", 3);
        f438512g = gVar4;
        g gVar5 = new g("FACE_EFFECT", 4);
        f438513h = gVar5;
        g[] gVarArr = {gVar, gVar2, gVar3, gVar4, gVar5};
        f438514i = gVarArr;
        wh5.b.a(gVarArr);
    }

    public g(String str, int i16) {
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f438514i.clone();
    }
}
