package yb5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class g {

    /* renamed from: e, reason: collision with root package name */
    public static final g f433679e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ g[] f433680f;

    /* renamed from: d, reason: collision with root package name */
    public final int f433681d;

    static {
        g gVar = new g("UNKNOWN", 0, -1);
        g gVar2 = new g("NO_ERROR", 1, 0);
        f433679e = gVar2;
        g[] gVarArr = {gVar, gVar2, new g("ENGINE_LOAD_ERROR", 2, 1), new g("JS_EXCEPTION", 3, 10), new g("RUNTIME_ERROR", 4, 11), new g("BINDER_ERROR", 5, 20)};
        f433680f = gVarArr;
        wh5.b.a(gVarArr);
    }

    public g(String str, int i16, int i17) {
        this.f433681d = i17;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f433680f.clone();
    }
}
