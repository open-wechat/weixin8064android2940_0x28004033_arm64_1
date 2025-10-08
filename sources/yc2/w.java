package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class w {

    /* renamed from: d, reason: collision with root package name */
    public static final w f434642d;

    /* renamed from: e, reason: collision with root package name */
    public static final w f434643e;

    /* renamed from: f, reason: collision with root package name */
    public static final w f434644f;

    /* renamed from: g, reason: collision with root package name */
    public static final w f434645g;

    /* renamed from: h, reason: collision with root package name */
    public static final w f434646h;

    /* renamed from: i, reason: collision with root package name */
    public static final w f434647i;

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ w[] f434648m;

    static {
        w wVar = new w("EVENT_INVALIDATE", 0);
        w wVar2 = new w("EVENT_ON_SCROLL", 1);
        f434642d = wVar2;
        w wVar3 = new w("EVENT_ON_RESUME", 2);
        f434643e = wVar3;
        w wVar4 = new w("EVENT_ON_PAUSE", 3);
        f434644f = wVar4;
        w wVar5 = new w("EVENT_ON_REFRESH", 4);
        f434645g = wVar5;
        w wVar6 = new w("EVENT_ON_CREATE", 5);
        w wVar7 = new w("EVENT_ON_LOADMORE", 6);
        w wVar8 = new w("EVENT_ON_SCROLL_HORIZONTAL", 7);
        f434646h = wVar8;
        w wVar9 = new w("EVENT_ON_DESTROY", 8);
        f434647i = wVar9;
        w[] wVarArr = {wVar, wVar2, wVar3, wVar4, wVar5, wVar6, wVar7, wVar8, wVar9};
        f434648m = wVarArr;
        wh5.b.a(wVarArr);
    }

    public w(String str, int i16) {
    }

    public static w valueOf(String str) {
        return (w) Enum.valueOf(w.class, str);
    }

    public static w[] values() {
        return (w[]) f434648m.clone();
    }
}
