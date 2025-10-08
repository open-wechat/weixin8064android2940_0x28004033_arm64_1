package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class b1 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ b1[] f433758d;

    static {
        b1[] b1VarArr = {new b1("LIVE_ALL_COMMENT_CLOSE", 0, 1), new b1("LIVE_ALL_COMMENT_OPEN", 1, 2), new b1("LIVE_COMMENT_MANAGEMENT_EXPOSE", 2, 3), new b1("LIVE_COMMENT_SENSITIVE_WORDS_CLICK", 3, 4), new b1("LIVE_COMMENT_MANAGER_CLICK", 4, 5), new b1("LIVE_FAST_COMMENT_CLICK", 5, 6)};
        f433758d = b1VarArr;
        wh5.b.a(b1VarArr);
    }

    public b1(String str, int i16, int i17) {
    }

    public static b1 valueOf(String str) {
        return (b1) Enum.valueOf(b1.class, str);
    }

    public static b1[] values() {
        return (b1[]) f433758d.clone();
    }
}
