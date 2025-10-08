package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class g3 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ g3[] f433899d;

    static {
        g3[] g3VarArr = {new g3("LIVE_RULE_ALREADY_OK", 0, 1), new g3("LIVE_RULE_SHOW", 1, 2), new g3("LIVE_RULE_CHECK_YES", 2, 3), new g3("LIVE_RULE_CHECK_NO", 3, 4)};
        f433899d = g3VarArr;
        wh5.b.a(g3VarArr);
    }

    public g3(String str, int i16, int i17) {
    }

    public static g3 valueOf(String str) {
        return (g3) Enum.valueOf(g3.class, str);
    }

    public static g3[] values() {
        return (g3[]) f433899d.clone();
    }
}
