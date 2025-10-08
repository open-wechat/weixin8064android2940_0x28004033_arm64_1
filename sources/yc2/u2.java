package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class u2 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ u2[] f434605d;

    static {
        u2[] u2VarArr = {new u2("LIVE_PERSONAL_VIEW_SHOW", 0, 1), new u2("LIVE_PERSONAL_COMMENT_CLOSE", 1, 2), new u2("LIVE_PERSONAL_COMMENT_OPEN", 2, 3), new u2("LIVE_PERSONAL_COMPLAIN", 3, 4), new u2("LIVE_PERSONAL_KICK_OUT", 4, 5)};
        f434605d = u2VarArr;
        wh5.b.a(u2VarArr);
    }

    public u2(String str, int i16, int i17) {
    }

    public static u2 valueOf(String str) {
        return (u2) Enum.valueOf(u2.class, str);
    }

    public static u2[] values() {
        return (u2[]) f434605d.clone();
    }
}
