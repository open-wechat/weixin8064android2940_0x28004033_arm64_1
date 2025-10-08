package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class l2 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ l2[] f434083d;

    static {
        l2[] l2VarArr = {new l2("LIVE_LIKE_SWITCH_ENABLE", 0, 1), new l2("LIVE_LIKE_SWITCH_DISABLE", 1, 2)};
        f434083d = l2VarArr;
        wh5.b.a(l2VarArr);
    }

    public l2(String str, int i16, int i17) {
    }

    public static l2 valueOf(String str) {
        return (l2) Enum.valueOf(l2.class, str);
    }

    public static l2[] values() {
        return (l2[]) f434083d.clone();
    }
}
