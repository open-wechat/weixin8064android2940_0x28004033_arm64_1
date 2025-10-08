package yb5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class h {

    /* renamed from: e, reason: collision with root package name */
    public static final h f433682e;

    /* renamed from: f, reason: collision with root package name */
    public static final h f433683f;

    /* renamed from: g, reason: collision with root package name */
    public static final h f433684g;

    /* renamed from: h, reason: collision with root package name */
    public static final h f433685h;

    /* renamed from: i, reason: collision with root package name */
    public static final h f433686i;

    /* renamed from: m, reason: collision with root package name */
    public static final h f433687m;

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ h[] f433688n;

    /* renamed from: d, reason: collision with root package name */
    public final int f433689d;

    static {
        h hVar = new h("UNKNOWN", 0, -1);
        h hVar2 = new h("UPDATE_RES_SUCCESS", 1, 0);
        f433682e = hVar2;
        h hVar3 = new h("NO_CHANGE_SUCCESS", 2, 1);
        f433683f = hVar3;
        h hVar4 = new h("FORCE_DOWNLOAD_SUCCESS", 3, 2);
        f433684g = hVar4;
        h hVar5 = new h("REDOWNLOAD_SUCCESS", 4, 3);
        f433685h = hVar5;
        h hVar6 = new h("DOWNLOAD_FAIL", 5, 10);
        h hVar7 = new h("UNZIP_FAIL", 6, 11);
        h hVar8 = new h("NEED_NEWER_ENGINE", 7, 12);
        h hVar9 = new h("PREFER_NEWER_ENGINE", 8, 13);
        h hVar10 = new h("TIMEOUT_FAIL", 9, 14);
        h hVar11 = new h("ENGINE_BUSY_FAIL", 10, 15);
        h hVar12 = new h("PKG_NOT_READY_FAIL", 11, 16);
        f433686i = hVar12;
        h hVar13 = new h("BINDER_DEAD", 12, 1000);
        f433687m = hVar13;
        h[] hVarArr = {hVar, hVar2, hVar3, hVar4, hVar5, hVar6, hVar7, hVar8, hVar9, hVar10, hVar11, hVar12, hVar13};
        f433688n = hVarArr;
        wh5.b.a(hVarArr);
    }

    public h(String str, int i16, int i17) {
        this.f433689d = i17;
    }

    public static h valueOf(String str) {
        return (h) Enum.valueOf(h.class, str);
    }

    public static h[] values() {
        return (h[]) f433688n.clone();
    }
}
