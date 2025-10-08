package yx1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class h {

    /* renamed from: d, reason: collision with root package name */
    public static final h f440232d;

    /* renamed from: e, reason: collision with root package name */
    public static final h f440233e;

    /* renamed from: f, reason: collision with root package name */
    public static final h f440234f;

    /* renamed from: g, reason: collision with root package name */
    public static final h f440235g;

    /* renamed from: h, reason: collision with root package name */
    public static final h f440236h;

    /* renamed from: i, reason: collision with root package name */
    public static final h f440237i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ h[] f440238m;

    static {
        h hVar = new h("MATCH_INVALIDATE", 0);
        h hVar2 = new h("MATCH_PAGE_RESUME", 1);
        f440232d = hVar2;
        h hVar3 = new h("MATCH_PAGE_FINISH", 2);
        f440233e = hVar3;
        h hVar4 = new h("MATCH_PAGE_SLIENCE_POP_STACK", 3);
        f440234f = hVar4;
        h hVar5 = new h("MATCH_PAGE_8_EVENT", 4);
        f440235g = hVar5;
        h hVar6 = new h("MATCH_PAGE_MM_PROCESS_RESTEART", 5);
        f440236h = hVar6;
        h hVar7 = new h("MATCH_PAGE_SESSION_CLOSE", 6);
        f440237i = hVar7;
        h[] hVarArr = {hVar, hVar2, hVar3, hVar4, hVar5, hVar6, hVar7};
        f440238m = hVarArr;
        wh5.b.a(hVarArr);
    }

    public h(String str, int i16) {
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f440238m.clone();
    }
}
