package z14;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class g {

    /* renamed from: d, reason: collision with root package name */
    public static final g f441072d;

    /* renamed from: e, reason: collision with root package name */
    public static final g f441073e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ g[] f441074f;

    static {
        g gVar = new g("NORMAL", 0);
        f441072d = gVar;
        g gVar2 = new g("UNREAD_FIRST", 1);
        f441073e = gVar2;
        g[] gVarArr = {gVar, gVar2};
        f441074f = gVarArr;
        wh5.b.a(gVarArr);
    }

    public g(String str, int i16) {
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f441074f.clone();
    }
}
