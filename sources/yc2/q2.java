package yc2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class q2 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ q2[] f434343d;

    static {
        q2[] q2VarArr = {new q2("SEARCH_MUSIC", 0, 1), new q2("ADD_MUSIC", 1, 2), new q2("CLICK_VOLUME", 2, 3), new q2("DELETE_MUSIC_ITEM", 3, 4), new q2("CLICK_MENU", 4, 5), new q2("DELETE_MUSIC_LIST", 5, 6), new q2("FINISH_EDIT", 6, 7), new q2("PLAY_MUSIC", 7, 8), new q2("PAUSE_MUSIC", 8, 9), new q2("CLICK_CANCEL", 9, 10), new q2("SHOW_MUSIC_PANEL", 10, 11)};
        f434343d = q2VarArr;
        wh5.b.a(q2VarArr);
    }

    public q2(String str, int i16, int i17) {
    }

    public static q2 valueOf(String str) {
        return (q2) Enum.valueOf(q2.class, str);
    }

    public static q2[] values() {
        return (q2[]) f434343d.clone();
    }
}
