package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class e2 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ e2[] f433844d;

    static {
        e2[] e2VarArr = {new e2("SHOW", 0, 1), new e2("CLICK_GO_FINDER", 1, 2), new e2("CLICK_CHAT", 2, 3), new e2("CLICK_FOLLOW", 3, 4), new e2("LINK_CLICK_MORE", 4, 5), new e2("LINK_CLICK_MUTE", 5, 6), new e2("LINK_CLICK_CANCEL_MUTE", 6, 7)};
        f433844d = e2VarArr;
        wh5.b.a(e2VarArr);
    }

    public e2(String str, int i16, int i17) {
    }

    public static e2 valueOf(String str) {
        return (e2) Enum.valueOf(e2.class, str);
    }

    public static e2[] values() {
        return (e2[]) f433844d.clone();
    }
}
